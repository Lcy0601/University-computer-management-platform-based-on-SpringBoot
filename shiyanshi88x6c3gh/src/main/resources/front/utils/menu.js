const menu = {
    list() {
        return [{
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "学生预约次数", "院系预约次数", "设备预约次数", "设备归还占比", "导出", "首页总数", "首页统计", "归还", "取消"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "修改", "删除", "归还", "取消", "报修", "导出"],
                    "menu": "Equipment Reservation",
                    "menuJump": "列表",
                    "tableName": "equipmentreservation"
                }],
                "menu": "Equipment Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "导出", "设备使用报告"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "删除", "修改", "使用报告", "导出", "设备使用报告"],
                    "menu": "Equipment Return",
                    "menuJump": "列表",
                    "tableName": "equipmentreturn"
                }],
                "menu": "Equipment Return Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "导出", "首页总数"],
                    "appFrontIcon": "cuIcon-skin",
                    "buttons": ["查看", "删除", "修改", "导出"],
                    "menu": "Scrap Application",
                    "menuJump": "列表",
                    "tableName": "scrapapplication"
                }],
                "menu": "Scrap Application Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "导出"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Cancel Equipment Reservation",
                    "menuJump": "列表",
                    "tableName": "canceldevicereservation"
                }],
                "menu": "Cancel Equipment Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Equipment Usage Report",
                    "menuJump": "列表",
                    "tableName": "equipmentusagereport"
                }],
                "menu": "Equipment Usage Report Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "实验室预约次数", "实验室类型预约次数", "日实验室预约次数", "院系预约实验室次数", "首页总数", "首页统计", "签到", "取消预约"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看", "修改", "删除", "取消预约", "签到"],
                    "menu": "Lab Reservation",
                    "menuJump": "列表",
                    "tableName": "labreservation"
                }],
                "menu": "Lab Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "实验室评价", "安全隐患"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "删除", "签退"],
                    "menu": "Lab Check-in",
                    "menuJump": "列表",
                    "tableName": "laboratorysignin"
                }],
                "menu": "Lab Check-in Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Cancel Lab Reservation",
                    "menuJump": "列表",
                    "tableName": "cancellaboratoryreservation"
                }],
                "menu": "Cancel Lab Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-wenzi",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Lab Evaluation",
                    "menuJump": "列表",
                    "tableName": "laboratoryevaluation"
                }],
                "menu": "Lab Evaluation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "首页总数", "隐患处理"],
                    "appFrontIcon": "cuIcon-goodsnew",
                    "buttons": ["删除", "修改", "查看"],
                    "menu": "Potential Safety Hazard",
                    "menuJump": "列表",
                    "tableName": "potentialsafetyhazard"
                }],
                "menu": "Potential Safety Hazard Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "首页总数"],
                    "appFrontIcon": "cuIcon-skin",
                    "buttons": ["查看"],
                    "menu": "Hazard Handling",
                    "menuJump": "列表",
                    "tableName": "hiddendangerhandling"
                }],
                "menu": "Hazard Handling Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-camera",
                    "buttons": ["查看"],
                    "menu": "Popup Reminder",
                    "tableName": "popupremind"
                }],
                "menu": "Popup Reminder Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-favor",
                    "buttons": ["查看", "删除"],
                    "menu": "My Favorites",
                    "menuJump": "1",
                    "tableName": "storeup"
                }],
                "menu": "My Favorites Management"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "预约", "报废", "维护"],
                    "appFrontIcon": "cuIcon-explore",
                    "buttons": ["查看", "预约", "报废"],
                    "menu": "Experimental Equipment",
                    "menuJump": "列表",
                    "tableName": "experimentalequipment"
                }],
                "menu": "Experimental Equipment Module"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论", "预约", "巡查记录"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看", "预约"],
                    "menu": "Laboratory",
                    "menuJump": "列表",
                    "tableName": "laboratory"
                }],
                "menu": "Laboratory Module"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看"],
                    "menu": "Experimental Guide",
                    "menuJump": "列表",
                    "tableName": "experimentalguide"
                }],
                "menu": "Experimental Guide Module"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-wenzi",
                    "buttons": ["查看"],
                    "menu": "Announcements",
                    "menuJump": "列表",
                    "tableName": "news"
                }],
                "menu": "Announcements Module"
            }],
            "hasBackLogin": "否",
            "hasBackRegister": "否",
            "hasFrontLogin": "是",
            "hasFrontRegister": "是",
            "roleName": "学生",
            "tableName": "student"
        },
        {
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出"],
                    "appFrontIcon": "cuIcon-full",
                    "buttons": ["新增", "查看", "修改", "删除", "导出"],
                    "menu": "Equipment Classification",
                    "menuJump": "列表",
                    "tableName": "equipmentclassification"
                }],
                "menu": "Equipment Classification Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "预约", "报废", "维护"],
                    "appFrontIcon": "cuIcon-medal",
                    "buttons": ["新增", "查看", "修改", "删除", "导出", "报废"],
                    "menu": "Experimental Equipment",
                    "menuJump": "列表",
                    "tableName": "experimentalequipment"
                }],
                "menu": "Experimental Equipment Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "学生预约次数", "院系预约次数", "设备预约次数", "设备归还占比", "导出", "首页总数", "首页统计", "归还", "取消"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "修改", "删除", "审核", "学生预约次数", "院系预约次数", "设备预约次数", "设备归还占比", "导出", "首页统计", "首页总数"],
                    "menu": "Equipment Reservation",
                    "menuJump": "列表",
                    "tableName": "equipmentreservation"
                }],
                "menu": "Equipment Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "导出", "设备使用报告"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "修改", "删除", "审核", "导出"],
                    "menu": "Equipment Return",
                    "menuJump": "列表",
                    "tableName": "equipmentreturn"
                }],
                "menu": "Equipment Return Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "导出", "首页总数"],
                    "appFrontIcon": "cuIcon-skin",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Scrap Application",
                    "menuJump": "列表",
                    "tableName": "scrapapplication"
                }],
                "menu": "Scrap Application Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "导出"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看", "修改", "删除", "审核", "导出"],
                    "menu": "Cancel Equipment Reservation",
                    "menuJump": "列表",
                    "tableName": "canceldevicereservation"
                }],
                "menu": "Cancel Equipment Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "修改", "删除", "导出"],
                    "menu": "Equipment Usage Report",
                    "menuJump": "列表",
                    "tableName": "equipmentusagereport"
                }],
                "menu": "Equipment Usage Report Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论", "预约", "巡查记录"],
                    "appFrontIcon": "cuIcon-explore",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论", "巡查记录"],
                    "menu": "Laboratory",
                    "menuJump": "列表",
                    "tableName": "laboratory"
                }],
                "menu": "Laboratory Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "实验室预约次数", "实验室类型预约次数", "日实验室预约次数", "院系预约实验室次数", "首页总数", "首页统计", "签到", "取消预约"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看", "修改", "删除", "审核", "实验室预约次数", "实验室类型预约次数", "日实验室预约次数", "院系预约实验室次数", "首页总数", "首页统计"],
                    "menu": "Lab Reservation",
                    "menuJump": "列表",
                    "tableName": "labreservation"
                }],
                "menu": "Lab Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "实验室评价", "安全隐患"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Lab Check-in",
                    "menuJump": "列表",
                    "tableName": "laboratorysignin"
                }],
                "menu": "Lab Check-in Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["查看", "修改", "删除", "审核"],
                    "menu": "Cancel Lab Reservation",
                    "menuJump": "列表",
                    "tableName": "cancellaboratoryreservation"
                }],
                "menu": "Cancel Lab Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-wenzi",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Lab Evaluation",
                    "menuJump": "列表",
                    "tableName": "laboratoryevaluation"
                }],
                "menu": "Lab Evaluation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "首页总数", "隐患处理"],
                    "appFrontIcon": "cuIcon-goodsnew",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Potential Safety Hazard",
                    "menuJump": "列表",
                    "tableName": "potentialsafetyhazard"
                }],
                "menu": "Potential Safety Hazard Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "首页总数"],
                    "appFrontIcon": "cuIcon-skin",
                    "buttons": ["查看", "修改", "删除", "首页总数"],
                    "menu": "Hazard Handling",
                    "menuJump": "列表",
                    "tableName": "hiddendangerhandling"
                }],
                "menu": "Hazard Handling Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "首页总数"],
                    "appFrontIcon": "cuIcon-list",
                    "buttons": ["查看", "修改", "删除", "首页总数"],
                    "menu": "Inspection Record",
                    "menuJump": "列表",
                    "tableName": "inspectionrecord"
                }],
                "menu": "Inspection Record Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论"],
                    "menu": "Experimental Guide",
                    "menuJump": "列表",
                    "tableName": "experimentalguide"
                }],
                "menu": "Experimental Guide Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-brand",
                    "buttons": ["查看"],
                    "menu": "Announcements",
                    "menuJump": "列表",
                    "tableName": "news"
                }],
                "menu": "Announcements Management"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "预约", "报废", "维护"],
                    "appFrontIcon": "cuIcon-explore",
                    "buttons": ["查看", "预约", "报废"],
                    "menu": "Experimental Equipment",
                    "menuJump": "列表",
                    "tableName": "experimentalequipment"
                }],
                "menu": "Experimental Equipment Module"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论", "预约", "巡查记录"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看", "预约"],
                    "menu": "Laboratory",
                    "menuJump": "列表",
                    "tableName": "laboratory"
                }],
                "menu": "Laboratory Module"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看"],
                    "menu": "Experimental Guide",
                    "menuJump": "列表",
                    "tableName": "experimentalguide"
                }],
                "menu": "Experimental Guide Module"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-wenzi",
                    "buttons": ["查看"],
                    "menu": "Announcements",
                    "menuJump": "列表",
                    "tableName": "news"
                }],
                "menu": "Announcements Module"
            }],
            "hasBackLogin": "是",
            "hasBackRegister": "是",
            "hasFrontLogin": "否",
            "hasFrontRegister": "否",
            "roleName": "教师",
            "tableName": "teacher"
        },
        {
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出"],
                    "appFrontIcon": "cuIcon-full",
                    "buttons": ["新增", "查看", "修改", "删除", "导出"],
                    "menu": "Students",
                    "menuJump": "列表",
                    "tableName": "student"
                }],
                "menu": "Student Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出"],
                    "appFrontIcon": "cuIcon-time",
                    "buttons": ["新增", "查看", "修改", "删除", "导出"],
                    "menu": "Teachers",
                    "menuJump": "列表",
                    "tableName": "teacher"
                }],
                "menu": "Teacher Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-addressbook",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "Department",
                    "menuJump": "列表",
                    "tableName": "department"
                }],
                "menu": "Department Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出"],
                    "appFrontIcon": "cuIcon-full",
                    "buttons": ["新增", "查看", "修改", "删除", "导出"],
                    "menu": "Equipment Classification",
                    "menuJump": "列表",
                    "tableName": "equipmentclassification"
                }],
                "menu": "Equipment Classification Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "预约", "报废", "维护"],
                    "appFrontIcon": "cuIcon-medal",
                    "buttons": ["查看", "修改", "删除", "导出", "维护"],
                    "menu": "Experimental Equipment",
                    "menuJump": "列表",
                    "tableName": "experimentalequipment"
                }],
                "menu": "Experimental Equipment Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "学生预约次数", "院系预约次数", "设备预约次数", "设备归还占比", "导出", "首页总数", "首页统计", "归还", "取消"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "修改", "删除", "学生预约次数", "院系预约次数", "设备预约次数", "设备归还占比", "导出", "首页统计", "首页总数", "审核"],
                    "menu": "Equipment Reservation",
                    "menuJump": "列表",
                    "tableName": "equipmentreservation"
                }],
                "menu": "Equipment Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "导出", "设备使用报告"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "修改", "删除", "导出", "审核"],
                    "menu": "Equipment Return",
                    "menuJump": "列表",
                    "tableName": "equipmentreturn"
                }],
                "menu": "Equipment Return Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "导出", "首页总数"],
                    "appFrontIcon": "cuIcon-skin",
                    "buttons": ["查看", "修改", "删除", "导出", "审核", "首页总数"],
                    "menu": "Scrap Application",
                    "menuJump": "列表",
                    "tableName": "scrapapplication"
                }],
                "menu": "Scrap Application Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出"],
                    "appFrontIcon": "cuIcon-camera",
                    "buttons": ["查看", "修改", "删除", "导出"],
                    "menu": "Maintenance Record",
                    "menuJump": "列表",
                    "tableName": "maintenancerecord"
                }],
                "menu": "Maintenance Record Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "导出"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看", "修改", "删除", "导出", "审核"],
                    "menu": "Cancel Equipment Reservation",
                    "menuJump": "列表",
                    "tableName": "canceldevicereservation"
                }],
                "menu": "Cancel Equipment Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "修改", "删除", "导出"],
                    "menu": "Equipment Usage Report",
                    "menuJump": "列表",
                    "tableName": "equipmentusagereport"
                }],
                "menu": "Equipment Usage Report Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论", "预约", "巡查记录"],
                    "appFrontIcon": "cuIcon-explore",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论"],
                    "menu": "Laboratory",
                    "menuJump": "列表",
                    "tableName": "laboratory"
                }],
                "menu": "Laboratory Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "实验室预约次数", "实验室类型预约次数", "日实验室预约次数", "院系预约实验室次数", "首页总数", "首页统计", "签到", "取消预约"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看", "修改", "删除", "实验室预约次数", "实验室类型预约次数", "日实验室预约次数", "院系预约实验室次数", "首页总数", "首页统计"],
                    "menu": "Lab Reservation",
                    "menuJump": "列表",
                    "tableName": "labreservation"
                }],
                "menu": "Lab Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "实验室评价", "安全隐患"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Lab Check-in",
                    "menuJump": "列表",
                    "tableName": "laboratorysignin"
                }],
                "menu": "Lab Check-in Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Cancel Lab Reservation",
                    "menuJump": "列表",
                    "tableName": "cancellaboratoryreservation"
                }],
                "menu": "Cancel Lab Reservation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-wenzi",
                    "buttons": ["查看", "删除"],
                    "menu": "Lab Evaluation",
                    "menuJump": "列表",
                    "tableName": "laboratoryevaluation"
                }],
                "menu": "Lab Evaluation Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "首页总数", "隐患处理"],
                    "appFrontIcon": "cuIcon-goodsnew",
                    "buttons": ["查看", "修改", "删除", "首页总数", "审核", "隐患处理"],
                    "menu": "Potential Safety Hazard",
                    "menuJump": "列表",
                    "tableName": "potentialsafetyhazard"
                }],
                "menu": "Potential Safety Hazard Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "首页总数"],
                    "appFrontIcon": "cuIcon-skin",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Hazard Handling",
                    "menuJump": "列表",
                    "tableName": "hiddendangerhandling"
                }],
                "menu": "Hazard Handling Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "首页总数"],
                    "appFrontIcon": "cuIcon-list",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "Inspection Record",
                    "menuJump": "列表",
                    "tableName": "inspectionrecord"
                }],
                "menu": "Inspection Record Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论"],
                    "menu": "Experimental Guide",
                    "menuJump": "列表",
                    "tableName": "experimentalguide"
                }],
                "menu": "Experimental Guide Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-brand",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "Announcements",
                    "menuJump": "列表",
                    "tableName": "news"
                }],
                "menu": "Announcements Management"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-camera",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "Popup Reminder",
                    "tableName": "popupremind"
                }],
                "menu": "Popup Reminder Management"
            },
            {
                "child": [{
                    "allButtons": ["查看", "删除"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看", "删除"],
                    "menu": "System Log",
                    "tableName": "syslog"
                },
                {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-shop",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "Smart Assistant",
                    "tableName": "chathelper"
                },
                {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-service",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "Smart Q&A",
                    "tableName": "chat"
                },
                {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-keyboard",
                    "buttons": ["查看", "修改"],
                    "menu": "Carousel Management",
                    "tableName": "config/1"
                }],
                "menu": "System Management"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "预约", "报废", "维护"],
                    "appFrontIcon": "cuIcon-explore",
                    "buttons": ["查看", "预约", "报废"],
                    "menu": "Experimental Equipment",
                    "menuJump": "列表",
                    "tableName": "experimentalequipment"
                }],
                "menu": "Experimental Equipment Module"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论", "预约", "巡查记录"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看", "预约"],
                    "menu": "Laboratory",
                    "menuJump": "列表",
                    "tableName": "laboratory"
                }],
                "menu": "Laboratory Module"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论", "删除评论"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看"],
                    "menu": "Experimental Guide",
                    "menuJump": "列表",
                    "tableName": "experimentalguide"
                }],
                "menu": "Experimental Guide Module"
            },
            {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-wenzi",
                    "buttons": ["查看"],
                    "menu": "Announcements",
                    "menuJump": "列表",
                    "tableName": "news"
                }],
                "menu": "Announcements Module"
            }],
            "hasBackLogin": "是",
            "hasBackRegister": "否",
            "hasFrontLogin": "否",
            "hasFrontRegister": "否",
            "roleName": "管理员",
            "tableName": "users"
        }]
    }
}
export default menu;
