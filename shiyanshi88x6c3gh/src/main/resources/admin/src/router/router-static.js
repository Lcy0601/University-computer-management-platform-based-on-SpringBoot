	import Vue from 'vue';
//配置路由
	import VueRouter from 'vue-router'
	Vue.use(VueRouter);
//1.创建组件
	import Index from '@/views/index'
	import Home from '@/views/home'
	import Login from '@/views/login'
	import NotFound from '@/views/404'
	import UpdatePassword from '@/views/update-password'
	import pay from '@/views/pay'
	import register from '@/views/register'
	import center from '@/views/center'
	import student from '@/views/modules/student/list'
	import teacher from '@/views/modules/teacher/list'
	import department from '@/views/modules/department/list'
	import equipmentclassification from '@/views/modules/equipmentclassification/list'
	import experimentalequipment from '@/views/modules/experimentalequipment/list'
	import equipmentreservation from '@/views/modules/equipmentreservation/list'
	import equipmentreturn from '@/views/modules/equipmentreturn/list'
	import scrapapplication from '@/views/modules/scrapapplication/list'
	import maintenancerecord from '@/views/modules/maintenancerecord/list'
	import canceldevicereservation from '@/views/modules/canceldevicereservation/list'
	import equipmentusagereport from '@/views/modules/equipmentusagereport/list'
	import laboratory from '@/views/modules/laboratory/list'
	import labreservation from '@/views/modules/labreservation/list'
	import laboratorysignin from '@/views/modules/laboratorysignin/list'
	import cancellaboratoryreservation from '@/views/modules/cancellaboratoryreservation/list'
	import laboratoryevaluation from '@/views/modules/laboratoryevaluation/list'
	import potentialsafetyhazard from '@/views/modules/potentialsafetyhazard/list'
	import hiddendangerhandling from '@/views/modules/hiddendangerhandling/list'
	import inspectionrecord from '@/views/modules/inspectionrecord/list'
	import experimentalguide from '@/views/modules/experimentalguide/list'
	import news from '@/views/modules/news/list'
	import chat from '@/views/modules/chat/list'
	import chathelper from '@/views/modules/chathelper/list'
	import syslog from '@/views/modules/syslog/list'
	import popupremind from '@/views/modules/popupremind/list'
	import users from '@/views/modules/users/list'
	import discusslaboratory from '@/views/modules/discusslaboratory/list'
	import discussexperimentalguide from '@/views/modules/discussexperimentalguide/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/student',
		name: '学生',
		component: student
	}
	,{
		path: '/teacher',
		name: '教师',
		component: teacher
	}
	,{
		path: '/department',
		name: '院系',
		component: department
	}
	,{
		path: '/equipmentclassification',
		name: '设备分类',
		component: equipmentclassification
	}
	,{
		path: '/experimentalequipment',
		name: '实验设备',
		component: experimentalequipment
	}
	,{
		path: '/equipmentreservation',
		name: '设备预约',
		component: equipmentreservation
	}
	,{
		path: '/equipmentreservationstat',
		name: '设备预约统计',
		component: equipmentreservation
	}
	,{
		path: '/equipmentreturn',
		name: '设备归还',
		component: equipmentreturn
	}
	,{
		path: '/scrapapplication',
		name: '报废申请',
		component: scrapapplication
	}
	,{
		path: '/maintenancerecord',
		name: '维护记录',
		component: maintenancerecord
	}
	,{
		path: '/canceldevicereservation',
		name: '取消设备预约',
		component: canceldevicereservation
	}
	,{
		path: '/equipmentusagereport',
		name: '设备使用报告',
		component: equipmentusagereport
	}
	,{
		path: '/laboratory',
		name: '实验室',
		component: laboratory
	}
	,{
		path: '/labreservation',
		name: '实验室预约',
		component: labreservation
	}
	,{
		path: '/laboratorysignin',
		name: '实验室签到',
		component: laboratorysignin
	}
	,{
		path: '/cancellaboratoryreservation',
		name: '取消实验室预约',
		component: cancellaboratoryreservation
	}
	,{
		path: '/laboratoryevaluation',
		name: '实验室评价',
		component: laboratoryevaluation
	}
	,{
		path: '/potentialsafetyhazard',
		name: '安全隐患',
		component: potentialsafetyhazard
	}
	,{
		path: '/hiddendangerhandling',
		name: '隐患处理',
		component: hiddendangerhandling
	}
	,{
		path: '/inspectionrecord',
		name: '巡查记录',
		component: inspectionrecord
	}
	,{
		path: '/experimentalguide',
		name: '实验指导',
		component: experimentalguide
	}
	,{
		path: '/news',
		name: '通知公告',
		component: news
	}
	,{
		path: '/chat',
		name: '智能问答',
		component: chat
	}
	,{
		path: '/chathelper',
		name: '聊天助手表',
		component: chathelper
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/popupremind',
		name: '弹窗提醒',
		component: popupremind
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discusslaboratory',
		name: '实验室',
		component: discusslaboratory
	}
	,{
		path: '/discussexperimentalguide',
		name: '实验指导',
		component: discussexperimentalguide
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
