# -*- coding: utf-8 -*-
"""Translate Chinese UI strings in front/pages/**/*.vue (recursive).

Preserves:
  - isAuthFront(...) / isAuth(...) calls (permission keywords stay Chinese)
  - onAcrossTap(...) arguments (cross-table literals stay Chinese)
  - queryChange([...]) role literals
  - Quoted audit literals: '是' | '否' | '待审核' (DB / logic)
  - sfshOptions: ['待审核','通过','不通过'] style arrays
  - child.menu.split(\"列表\") delimiter from backend menu naming
  - button=='查看' front-menu visibility check

Run: python tools_translate_front_pages.py   (from front/)
"""
from __future__ import annotations

import re
from pathlib import Path

BASE = Path(__file__).resolve().parent
PAGES = BASE / "pages"

AUDIT_QUOTED_RE = re.compile(r"(?<![\w])(['\"])(是|否|待审核)\1")
ENUM_AGG_RE = re.compile(r"(['\"])是,否,待审核\1")
POPUP_ENUM_RE = re.compile(r"(['\"])(个人|全局)\1")
SFSH_OPTS_RE = re.compile(r"\bsfshOptions\s*:\s*\[[^\]]*\]")
SPLIT_LIST_RE = re.compile(r'\.split\(\"列表\"\)')
BUTTON_VIEW_RE = re.compile(r"button\s*==\s*'查看'")


def _matching_paren_close(s: str, open_idx: int) -> int | None:
    depth = 0
    i = open_idx
    while i < len(s):
        if s[i] == "(":
            depth += 1
        elif s[i] == ")":
            depth -= 1
            if depth == 0:
                return i
        i += 1
    return None


class _Masker:
    """Stable placeholders to avoid collisions between regex/call protections."""

    def __init__(self) -> None:
        self._chunks: list[str] = []

    def put(self, snippet: str) -> str:
        i = len(self._chunks)
        self._chunks.append(snippet)
        return f"__MASK_{i}__"

    def restore(self, text: str) -> str:
        for i in range(len(self._chunks) - 1, -1, -1):
            text = text.replace(f"__MASK_{i}__", self._chunks[i])
        return text


def protect_keyword_call(text: str, keyword: str, masker: _Masker) -> str:
    kw = keyword + "("
    pos = 0
    parts: list[str] = []
    while True:
        idx = text.find(kw, pos)
        if idx == -1:
            parts.append(text[pos:])
            break
        p0 = idx + len(keyword)
        p1 = _matching_paren_close(text, p0)
        if p1 is None:
            parts.append(text[pos:])
            break
        parts.append(text[pos:idx])
        parts.append(masker.put(text[idx : p1 + 1]))
        pos = p1 + 1
    return "".join(parts)


def mask_regex(pattern: re.Pattern[str], text: str, masker: _Masker) -> str:
    def repl(m: re.Match[str]) -> str:
        return masker.put(m.group(0))

    return pattern.sub(repl, text)


def protect_query_change(text: str, masker: _Masker) -> str:
    pattern = re.compile(r"queryChange\s*\(\s*\[[^\]]*\]\s*\)")
    return mask_regex(pattern, text, masker)


# --- Phrases: longest first after merge sort below.
_EXTRA_FRONT_PAIRS: list[tuple[str, str]] = [
    ("~ 没有更多了 ~", "~ No more ~"),
    ("按日期", "By date"),
    ("型号:", "Model:"),
    ("筛", "Filter"),
    ("已审核完成,不能修改", "Review is finalized; editing is disabled."),
    ("请输入用户名", "Please enter username"),
    ("请输入用户密码", "Please enter password"),
    ("请选择登录用户类型", "Please select login role"),
    ("原密码不能为空", "Current password is required"),
    ("新密码不能为空", "New password is required"),
    ("确认密码不能为空", "Confirm password is required"),
    ("原密码不正确", "Current password is incorrect"),
    ("两次密码不一致", "The two passwords do not match"),
    ("新密码与原密码相同！", "New password must differ from the current password."),
    ("修改密码成功,下次登录系统生效", "Password updated. It takes effect on next login."),
    ("请输入账号", "Please enter account"),
    ("请选择角色", "Please select role"),
    ("用户不存在", "User does not exist"),
    ("密保答案不正确", "Security answer is incorrect"),
    ("验证成功", "Verified successfully"),
    ("密码修改成功", "Password updated successfully"),
    ("内容不能为空", "Content cannot be empty"),
    ("已经是第一篇了", "This is already the first article"),
    ("已经是最后一篇了", "This is already the last article"),
    ("请先登录", "Please sign in first"),
    ("下载成功", "Download completed"),
    ("点赞成功", "Liked"),
    ("取消成功", "Canceled"),
    ("点踩成功", "Disliked"),
    ("类型应输入整数", "Type must be an integer"),
    ("登录/注册", "Login / Register"),
    ("我的服务", "My services"),
    ("设置", "Settings"),
    ("智能问答", "AI assistant"),
    ("修改密码", "Change password"),
    ("原密码", "Current password"),
    ("新密码", "New password"),
    ("更新", "Update"),
    ("点赞 ", "Likes "),
    ("收藏 ", "Favorites "),
    ("手机号：", "Mobile: "),
    ("联系电话：", "Contact: "),
    ("积分：", "Points: "),
    ("更多 +", "More +"),
    ("注：", "Note: "),
    ("图片Video", "Image / video"),
    ("实验仪器设备的环境介绍等。", "Lab equipment environment overview, etc."),
    ("人工客服功能后台手动审核回复", "Human support replies after manual review"),
    ("有什么可以帮助你的？", "How can I help you?"),
    ("请输入您的问题", "Type your question"),
    ("提交咨询", "Send"),
    ("关闭窗口", "Close"),
    ("请选择时间段", "Select time slot"),
    ("请选择签到状态", "Select check-in status"),
    ("请选择归还状态", "Select return status"),
    ("请选择审核状态", "Select review status"),
    ("请输入名称", "Enter name"),
    ("请输入值", "Enter value"),
    ("请输入链接", "Enter URL"),
    ("请输入邮箱", "Enter email"),
    ("请输入标题", "Enter title"),
    ("请输入内容", "Enter content"),
    ("请输入理由", "Enter reason"),
    ("请输入编号", "Enter number"),
    ("请输入备注", "Enter remarks"),
    ("请输入简介", "Enter introduction"),
    ("请输入描述", "Enter description"),
    ("请输入地址", "Enter address"),
    ("请输入密码", "Enter password"),
    ("请输入用户名", "Enter username"),
    ("请输入账号", "Enter account"),
    ("请输入联系电话", "Enter contact number"),
    ("请输入手机号", "Enter mobile number"),
    ("请输入教师账号", "Enter teacher account"),
    ("请输入教师姓名", "Enter teacher name"),
    ("请输入学生学号", "Enter student ID"),
    ("请输入学生姓名", "Enter student name"),
    ("请输入实验室名称", "Enter laboratory name"),
    ("请输入设备名称", "Enter device name"),
    ("请输入型号", "Enter model"),
    ("请输入院系", "Enter department"),
    ("请输入设备分类", "Enter equipment category"),
    ("请输入巡查项目", "Enter inspection items"),
    ("请输入知识标题", "Enter knowledge title"),
    ("请输入知识点要求", "Enter knowledge requirements"),
    ("请输入注意事项", "Enter precautions"),
    ("请输入使用情况", "Enter usage description"),
    ("请输入耗损反馈", "Enter wear feedback"),
    ("请输入取消说明", "Enter cancellation note"),
    ("请输入报废说明", "Enter scrap description"),
    ("请输入评价内容", "Enter evaluation"),
    ("请输入留言", "Enter comment"),
    ("请输入回复", "Enter reply"),
    ("名称不能为空", "Name is required"),
    ("用户名不能为空", "Username is required"),
    ("密码不能为空", "Password is required"),
    ("学生学号不能为空", "Student ID is required"),
    ("学生姓名不能为空", "Student name is required"),
    ("教师账号不能为空", "Teacher account is required"),
    ("教师姓名不能为空", "Teacher name is required"),
    ("手机号应输入手机格式", "Enter a valid mobile number"),
    ("联系电话应输入手机格式", "Enter a valid mobile number"),
    ("两次密码输入不一致", "Passwords do not match"),
    ("注册成功", "Registered successfully"),
    ("修改成功", "Updated successfully"),
    ("删除成功", "Deleted successfully"),
    ("提交成功", "Submitted successfully"),
    ("是否确认删除", "Delete this record?"),
    ("提示", "Notice"),
    ("用途", "Purpose"),
    ("时间段", "Time slot"),
    ("隐患地点", "Hazard location"),
    ("隐患类型", "Hazard type"),
    ("上报时间", "Reported at"),
    ("巡查时间", "Inspection time"),
    ("巡查项目", "Inspection items"),
    ("处理时间", "Handled at"),
    ("现场照片", "Site photos"),
    ("实拍照片", "Site photo"),
    ("维护时间", "Maintenance time"),
    ("维护编号", "Maintenance No."),
    ("归还编号", "Return No."),
    ("归还时间", "Returned at"),
    ("归还说明", "Return notes"),
    ("借阅编号", "Borrow No."),
    ("借阅时间", "Borrow time"),
    ("借阅数量", "Borrow quantity"),
    ("报废编号", "Scrap No."),
    ("报废原因", "Scrap reason"),
    ("预约编号", "Reservation No."),
    ("预约次数", "Reservation quota"),
    ("开放时间", "Opening hours"),
    ("仪器配置", "Equipment setup"),
    ("预约规则", "Booking rules"),
    ("环境介绍", "Environment overview"),
    ("容量", "Capacity"),
    ("最小可预约次数", "Min reservations"),
    ("最大可预约次数", "Max reservations"),
    ("取消编号", "Cancel No."),
    ("取消时间", "Canceled at"),
    ("签到编号", "Check-in No."),
    ("评价编号", "Evaluation No."),
    ("评分", "Rating"),
    ("隐患编号", "Hazard No."),
    ("隐患描述", "Hazard description"),
    ("处理结果", "Handling result"),
    ("提醒标题", "Reminder title"),
    ("提醒内容", "Reminder body"),
    ("提醒时间", "Remind at"),
    ("提醒类型", "Reminder type"),
    ("关键字", "Keyword"),
    ("公告标题", "Announcement title"),
    ("公告简介", "Announcement summary"),
    ("公告内容", "Announcement body"),
    ("发布人", "Publisher"),
    ("简介", "Summary"),
    ("封面", "Cover"),
    ("头像", "Avatar"),
    ("附件", "Attachment"),
    ("聊天记录", "Chat history"),
    ("日志标题", "Log title"),
    ("日志内容", "Log content"),
    ("存储名称", "Stored name"),
    ("存储图片", "Stored image"),
    ("存储类型", "Stored type"),
    ("推荐类型", "Recommend type"),
    ("论坛标题", "Forum title"),
    ("论坛内容", "Forum content"),
    ("父级编号", "Parent id"),
    ("用户名", "Username"),
    ("角色", "Role"),
    ("配置名称", "Config name"),
    ("配置值", "Config value"),
    ("你提交的“取消实验室预约”申请", 'Your request to cancel a lab reservation '),
    ("你提交的“实验室预约”申请", "Your lab reservation request "),
    ("你提交的“取消设备预约”申请", "Your equipment reservation cancellation "),
    ("你提交的“设备预约”申请", "Your equipment reservation request "),
    ("你提交的“设备归还”申请", "Your equipment return request "),
    ("你提交的“报废申请”申请", "Your scrap application "),
]

_RAW_MODULES_PAIRS: list[tuple[str, str]] = [
    (
        "是否存在已审核数据，不能继续操作",
        "Some selected rows are already reviewed and cannot be processed.",
    ),
    ("存在已审核数据，不能继续操作", "Some rows are already reviewed and cannot be processed."),
    ("请输入整数", "Please enter an integer"),
    ("请输入数字", "Please enter a valid number"),
    ("审核状态不能为空", "Review status is required"),
    ("密码不能为空", "Password is required"),
    ("用户名不能为空", "Username is required"),
    ("修改页面", "Edit page"),
    ("列表页", "List page"),
    ("添加/修改页面", "Add / edit"),
    ("导出excel", "Export Excel"),
    ("预览图", "Image preview"),
    ("常规字段", "field"),
    ("操作成功", "Operation succeeded"),
    ("提示", "Notice"),
    ("取 消", "Cancel"),
    ("确 定", "OK"),
    ("批量删除", "Batch delete"),
    ("批量审核", "Batch review"),
    ("一键审核", "Batch review"),
    ("选中数据", "selected row(s)"),
    ("是否存在已审核数据", "Whether reviewed data exists"),
    ("点击上传封面", "Click to upload cover"),
    ("点击上传头像", "Click to upload avatar"),
    ("点击上传图片", "Click to upload image"),
    ("点击上传视频", "Click to upload video"),
    ("点击上传文件", "Click to upload file"),
    ("点击上传主图", "Click to upload main image"),
    ("点击上传详情图", "Click to upload detail images"),
    ("取消设备预约", "Cancel equipment reservation"),
    ("取消实验室预约", "Cancel lab reservation"),
    ("审核通过", "Approved"),
    ("审核不通过", "Rejected"),
    ("审核回复", "Review reply"),
    ("审核状态", "Review status"),
    ("是否审核", "Reviewed"),
    ("是否通过", "Approval status"),
    ("预约编号", "Reservation No."),
    ("预约时间", "Appointment time"),
    ("预约日期", "Appointment date"),
    ("借用时间", "Borrow time"),
    ("借用数量", "Borrow quantity"),
    ("取消说明", "Cancellation note"),
    ("报废说明", "Scrap description"),
    ("设备编号", "Equipment No."),
    ("设备名称", "Device name"),
    ("设备分类", "Equipment category"),
    ("设备归还", "Equipment return"),
    ("设备预约", "Equipment reservation"),
    ("设备使用报告", "Equipment usage report"),
    ("维护记录", "Maintenance record"),
    ("巡查记录", "Inspection record"),
    ("隐患处理", "Hazard handling"),
    ("安全隐患", "Safety hazard"),
    ("实验室预约", "Lab reservation"),
    ("实验室签到", "Lab check-in"),
    ("实验室评价", "Lab evaluation"),
    ("实验室类型", "Laboratory type"),
    ("实验室名称", "Laboratory name"),
    ("实验室位置", "Laboratory location"),
    ("实验指导", "Experimental guide"),
    ("实验设备", "Experimental equipment"),
    ("通知公告", "Announcement"),
    ("学生学号", "Student ID"),
    ("学生姓名", "Student name"),
    ("学生预约次数", "Student reservations"),
    ("院系预约次数", "Department reservations"),
    ("院系预约实验室次数", "Department lab reservations"),
    ("设备预约次数", "Equipment reservations"),
    ("设备归还占比", "Return ratio"),
    ("实验室预约次数", "Lab reservations"),
    ("实验室类型预约次数", "Lab type reservations"),
    ("日实验室预约次数", "Daily lab reservations"),
    ("教师账号", "Teacher account"),
    ("教师姓名", "Teacher name"),
    ("专业方向", "Specialization"),
    ("联系电话", "Contact number"),
    ("手机号", "Mobile number"),
    ("签到时间", "Check-in time"),
    ("签退时间", "Check-out time"),
    ("签到状态", "Check-in status"),
    ("归还状态", "Return status"),
    ("归还时间", "Return time"),
    ("封面", "Cover"),
    ("头像", "Avatar"),
    ("简介", "Introduction"),
    ("发布时间", "Published at"),
    ("创建时间", "Created at"),
    ("更新时间", "Updated at"),
    ("添加时间", "Added at"),
    ("评价内容", "Evaluation"),
    ("评分", "Rating"),
    ("留言", "Comment"),
    ("回复", "Reply"),
    ("用户名", "Username"),
    ("密码", "Password"),
    ("确认密码", "Confirm password"),
    ("请选择性别", "Select gender"),
    ("请选择院系", "Select department"),
    ("请选择", "Select "),
    ("请输入", "Enter "),
    ("不能为空", " is required"),
    ("未通过", "Rejected"),
    ("待审核", "Pending"),
    ("批量删除", "Batch delete"),
    ("批量审核", "Batch review"),
    ("详情页", "Detail"),
    ("详情", "Details"),
    ("下一步", "Next"),
    ("上一步", "Previous"),
    ("重置", "Reset"),
    ("打印", "Print"),
    ("下载", "Download"),
    ("上传", "Upload"),
    ("保存", "Save"),
    ("关闭", "Close"),
    ("确认", "Confirm"),
    ("提交", "Submit"),
    ("返回", "Back"),
    ("查询", "Search"),
    ("新增", "Add"),
    ("导出", "Export"),
    ("查看", "View"),
    ("编辑", "Edit"),
    ("删除", "Delete"),
    ("序号", "#"),
    ("内容", "Content"),
    ("无图片", "No image"),
    ("院系", "Department"),
    ("型号", "Model"),
    ("标题", "Title"),
    ("类型", "Type"),
    ("分类", "Category"),
    ("编号", "No."),
    ("数量", "Qty"),
    ("性别", "Gender"),
    ("年龄", "Age"),
    ("地址", "Address"),
    ("邮箱", "Email"),
    ("备注", "Remarks"),
    ("描述", "Description"),
    ("说明", "Notes"),
    ("理由", "Reason"),
    ("原因", "Reason"),
    ("价格", "Price"),
    ("库存", "Stock"),
    ("点赞数", "Likes"),
    ("点击数", "Views"),
    ("确定", "OK"),
    ("不通过", "Rejected"),
    ("通过", "Approved"),
    ("修改", "Edit"),
    ("搜索", "Search"),
]

# Merge pairs; front extras override generic module pairs on duplicate Chinese keys
_all_lists = _RAW_MODULES_PAIRS + _EXTRA_FRONT_PAIRS + [
    ("审核通过", "was approved"),
    ("审核不通过", "was rejected"),
]
_zh_seen: dict[str, str] = {}
for zh, en in _all_lists:
    _zh_seen[zh] = en
RAW_PAIRS: list[tuple[str, str]] = sorted(_zh_seen.items(), key=lambda p: len(p[0]), reverse=True)


def translate_text(text: str) -> str:
    masker = _Masker()

    text = protect_keyword_call(text, "isAuthFront", masker)
    text = protect_keyword_call(text, "isAuth", masker)
    text = protect_keyword_call(text, "onAcrossTap", masker)
    text = protect_query_change(text, masker)

    text = mask_regex(SFSH_OPTS_RE, text, masker)
    text = mask_regex(SPLIT_LIST_RE, text, masker)
    text = mask_regex(BUTTON_VIEW_RE, text, masker)

    text = text.replace("=='修改'", masker.put("=='修改'"))
    text = text.replace("=='删除'", masker.put("=='删除'"))

    text = mask_regex(ENUM_AGG_RE, text, masker)
    text = mask_regex(POPUP_ENUM_RE, text, masker)
    text = mask_regex(AUDIT_QUOTED_RE, text, masker)

    for zh, en in RAW_PAIRS:
        text = text.replace(zh, en)

    text = masker.restore(text)
    return text


def main() -> None:
    paths = sorted(PAGES.rglob("*.vue"))
    n = 0
    for path in paths:
        raw = path.read_text(encoding="utf-8")
        out = translate_text(raw)
        if out != raw:
            path.write_text(out, encoding="utf-8")
            n += 1
            print("updated", path.relative_to(BASE))
    print("done.", n, "files changed of", len(paths))


if __name__ == "__main__":
    main()
