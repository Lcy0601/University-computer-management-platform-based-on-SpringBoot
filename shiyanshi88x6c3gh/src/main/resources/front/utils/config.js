const config = {
	list() {
		return [
			{
				name: '实验室',
				value: 'laboratory'
			},
			{
				name: '实验指导',
				value: 'experimentalguide'
			},
			{
				name: '实验室',
				value: 'discusslaboratory'
			},
			{
				name: '实验指导',
				value: 'discussexperimentalguide'
			},
		]
	},
	roleList() {
		return [
			{
				roleName: 'student',
				tableName: '学生',
			},
			{
				roleName: 'teacher',
				tableName: '教师',
			},
		]
	},
}
export default config;
