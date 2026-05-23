# -*- coding: utf-8 -*-
from __future__ import annotations

from pathlib import Path

PAGES_JSON = Path(__file__).resolve().parent / "pages.json"

PAIRS: list[tuple[str, str]] = [
    (
        '"navigationBarTitleText": "基于SpringBoot的高校开放式计算机实验室综合管理平台的设计与实现"',
        '"navigationBarTitleText": "Open Computer Lab Management Platform"',
    ),
    ('"navigationBarTitleText": "取消实验室预约"', '"navigationBarTitleText": "Cancel lab reservation"'),
    ('"navigationBarTitleText": "取消设备预约"', '"navigationBarTitleText": "Cancel equipment reservation"'),
    ('"navigationBarTitleText": "实验室预约"', '"navigationBarTitleText": "Lab reservation"'),
    ('"navigationBarTitleText": "实验室签到"', '"navigationBarTitleText": "Lab check-in"'),
    ('"navigationBarTitleText": "实验室评价"', '"navigationBarTitleText": "Lab evaluation"'),
    ('"navigationBarTitleText": "通知公告详情"', '"navigationBarTitleText": "Announcement detail"'),
    ('"navigationBarTitleText": "设备使用报告"', '"navigationBarTitleText": "Equipment usage report"'),
    ('"navigationBarTitleText": "设备分类"', '"navigationBarTitleText": "Equipment categories"'),
    ('"navigationBarTitleText": "设备预约"', '"navigationBarTitleText": "Equipment reservation"'),
    ('"navigationBarTitleText": "设备归还"', '"navigationBarTitleText": "Equipment return"'),
    ('"navigationBarTitleText": "实验设备"', '"navigationBarTitleText": "Experimental equipment"'),
    ('"navigationBarTitleText": "实验指导"', '"navigationBarTitleText": "Experimental guide"'),
    ('"navigationBarTitleText": "报废申请"', '"navigationBarTitleText": "Scrap application"'),
    ('"navigationBarTitleText": "维护记录"', '"navigationBarTitleText": "Maintenance records"'),
    ('"navigationBarTitleText": "巡查记录"', '"navigationBarTitleText": "Inspection records"'),
    ('"navigationBarTitleText": "安全隐患"', '"navigationBarTitleText": "Safety hazards"'),
    ('"navigationBarTitleText": "隐患处理"', '"navigationBarTitleText": "Hazard handling"'),
    ('"navigationBarTitleText": "通知公告"', '"navigationBarTitleText": "Announcements"'),
    ('"navigationBarTitleText": "聊天助手表"', '"navigationBarTitleText": "Chat assistant"'),
    ('"navigationBarTitleText": "系统日志"', '"navigationBarTitleText": "System log"'),
    ('"navigationBarTitleText": "弹窗提醒"', '"navigationBarTitleText": "Popup reminders"'),
    ('"navigationBarTitleText": "收藏表"', '"navigationBarTitleText": "Favorites"'),
    ('"navigationBarTitleText": "管理员"', '"navigationBarTitleText": "Administrators"'),
    ('"navigationBarTitleText": "院系"', '"navigationBarTitleText": "Departments"'),
    ('"navigationBarTitleText": "学生"', '"navigationBarTitleText": "Students"'),
    ('"navigationBarTitleText": "教师"', '"navigationBarTitleText": "Teachers"'),
    ('"navigationBarTitleText": "实验室"', '"navigationBarTitleText": "Laboratory"'),
    ('"navigationBarTitleText": "用户信息"', '"navigationBarTitleText": "User profile"'),
    ('"navigationBarTitleText": "智能问答"', '"navigationBarTitleText": "AI assistant"'),
    ('"navigationBarTitleText": "忘记密码"', '"navigationBarTitleText": "Forgot password"'),
    ('"navigationBarTitleText": "注册"', '"navigationBarTitleText": "Register"'),
    ('"navigationBarTitleText": "登录"', '"navigationBarTitleText": "Sign in"'),
    ('"navigationBarTitleText": "首页"', '"navigationBarTitleText": "Home"'),
    ('"navigationBarTitleText": "我的"', '"navigationBarTitleText": "Profile"'),
    ('"text": "首页"', '"text": "Home"'),
    ('"text": "我的"', '"text": "Profile"'),
]


def main() -> None:
    text = PAGES_JSON.read_text(encoding="utf-8")
    for zh, en in PAIRS:
        if zh not in text:
            print("warning: substring not found:", zh[:72])
        text = text.replace(zh, en)
    PAGES_JSON.write_text(text, encoding="utf-8")
    print("updated", PAGES_JSON)


if __name__ == "__main__":
    main()
