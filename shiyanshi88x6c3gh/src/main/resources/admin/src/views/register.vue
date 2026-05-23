<template>
	<div>
		<div class="register-container" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
			<el-form v-if="pageFlag=='register'" ref="ruleForm" class="rgs-form animate__animated animate__" :model="ruleForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">Open Computer Lab Management Platform (Spring Boot)</div>
					<el-form-item class="list-item" v-if="tableName=='student'">
						<div class="lable" :class="changeRules('studentid')?'required':''">Student ID:</div>
						<el-input  v-model="ruleForm.studentid" :readonly="ro.studentid" autocomplete="off" placeholder="Student ID"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='student'">
						<div class="lable" :class="changeRules('studentname')?'required':''">Student name:</div>
						<el-input  v-model="ruleForm.studentname" :readonly="ro.studentname" autocomplete="off" placeholder="Student name"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='student'">
						<div class="lable" :class="changeRules('password')?'required':''">Password:</div>
						<el-input  v-model="ruleForm.password" :readonly="ro.password" autocomplete="off" placeholder="Password"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='student'">
						<div class="lable" :class="changeRules('password')?'required':''">Confirm password:</div>
						<el-input  v-model="ruleForm.password2" autocomplete="off" placeholder="Confirm password" type="password" :readonly="ro.password" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='student'">
						<div class="lable" :class="changeRules('gender')?'required':''">Gender:</div>
						<el-select filterable v-model="ruleForm.gender" placeholder="Select gender" :disabled="ro.gender">
							<el-option
								v-for="(item,index) in studentgenderOptions"
								v-bind:key="index"
								:label="item.label"
								:value="item.value">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='student'">
						<div class="lable" :class="changeRules('mobilephonenumber')?'required':''">Mobile number:</div>
						<el-input  v-model="ruleForm.mobilephonenumber" :readonly="ro.mobilephonenumber" autocomplete="off" placeholder="Mobile number"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='student'">
						<div class="lable" :class="changeRules('headportrait')?'required':''">Avatar:</div>
						<file-upload
							tip="Click to upload avatar"
							action="file/upload"
							:limit="3"
							accept="image/*"
							:multiple="true"
							:fileUrls="ruleForm.headportrait?ruleForm.headportrait:''"
							@change="studentheadportraitUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='student'">
						<div class="lable" :class="changeRules('department')?'required':''">Department / college:</div>
						<el-select filterable v-model="ruleForm.department" placeholder="Select department" :disabled="ro.department">
							<el-option
								v-for="(item,index) in studentdepartmentOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='teacher'">
						<div class="lable" :class="changeRules('teacheraccount')?'required':''">Teacher account:</div>
						<el-input  v-model="ruleForm.teacheraccount" :readonly="ro.teacheraccount" autocomplete="off" placeholder="Teacher account"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='teacher'">
						<div class="lable" :class="changeRules('teachersname')?'required':''">Teacher name:</div>
						<el-input  v-model="ruleForm.teachersname" :readonly="ro.teachersname" autocomplete="off" placeholder="Teacher name"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='teacher'">
						<div class="lable" :class="changeRules('password')?'required':''">Password:</div>
						<el-input  v-model="ruleForm.password" :readonly="ro.password" autocomplete="off" placeholder="Password"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='teacher'">
						<div class="lable" :class="changeRules('password')?'required':''">Confirm password:</div>
						<el-input  v-model="ruleForm.password2" autocomplete="off" placeholder="Confirm password" type="password" :readonly="ro.password" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='teacher'">
						<div class="lable" :class="changeRules('gender')?'required':''">Gender:</div>
						<el-select filterable v-model="ruleForm.gender" placeholder="Select gender" :disabled="ro.gender">
							<el-option
								v-for="(item,index) in teachergenderOptions"
								v-bind:key="index"
								:label="item.label"
								:value="item.value">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='teacher'">
						<div class="lable" :class="changeRules('contactnumber')?'required':''">Contact number:</div>
						<el-input  v-model="ruleForm.contactnumber" :readonly="ro.contactnumber" autocomplete="off" placeholder="Contact number"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='teacher'">
						<div class="lable" :class="changeRules('headportrait')?'required':''">Avatar:</div>
						<file-upload
							tip="Click to upload avatar"
							action="file/upload"
							:limit="3"
							accept="image/*"
							:multiple="true"
							:fileUrls="ruleForm.headportrait?ruleForm.headportrait:''"
							@change="teacherheadportraitUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='teacher'">
						<div class="lable" :class="changeRules('department')?'required':''">Department / college:</div>
						<el-input  v-model="ruleForm.department" :readonly="ro.department" autocomplete="off" placeholder="Department / college"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='teacher'">
						<div class="lable" :class="changeRules('specialization')?'required':''">Specialization:</div>
						<el-input  v-model="ruleForm.specialization" :readonly="ro.specialization" autocomplete="off" placeholder="Specialization"  type="text"  />
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<button type="button" class="r-btn" @click="login()">Register</button>
						</div>
						<div class="register-btn2">
							<div class="r-login" @click="close()">Already have an account? Log in</div>
						</div>
					</div>
				</div>
			</el-form>
		</div>
	</div>
</template>

<script>
	import 'animate.css'
export default {
	data() {
		return {
			ruleForm: {
			},
			forgetForm: {},
            pageFlag : '',
			tableName:"",
			rules: {},
			ro: {},
            studentgenderOptions: [],
            studentdepartmentOptions: [],
            teachergenderOptions: [],
			indexBgUrl: '',
		};
	},
	mounted(){
		this.pageFlag = this.$route.query.pageFlag
		if(this.$route.query.pageFlag=='register'){
			
			let table = this.$storage.get("loginTable");
			this.tableName = table;
			if(this.tableName=='student'){
				this.ruleForm = {
					studentid: '',
					studentname: '',
					password: '',
					gender: '',
					mobilephonenumber: '',
					headportrait: '',
					department: '',
				}
				this.ro = {
					studentid: false,
					studentname: false,
					password: false,
					gender: false,
					mobilephonenumber: false,
					headportrait: false,
					department: false,
				}
			}
			if(this.tableName=='teacher'){
				this.ruleForm = {
					teacheraccount: '',
					teachersname: '',
					password: '',
					gender: '',
					contactnumber: '',
					headportrait: '',
					department: '',
					specialization: '',
				}
				this.ro = {
					teacheraccount: false,
					teachersname: false,
					password: false,
					gender: false,
					contactnumber: false,
					headportrait: false,
					department: false,
					specialization: false,
				}
			}
			if ('student' == this.tableName) {
				this.rules.studentid = [{ required: true, message: 'Please enter student ID', trigger: 'blur' }]
			}
			if ('student' == this.tableName) {
				this.rules.studentname = [{ required: true, message: 'Please enter student name', trigger: 'blur' }]
			}
			if ('student' == this.tableName) {
				this.rules.password = [{ required: true, message: 'Please enter password', trigger: 'blur' }]
			}
			if ('teacher' == this.tableName) {
				this.rules.teacheraccount = [{ required: true, message: 'Please enter teacher account', trigger: 'blur' }]
			}
			if ('teacher' == this.tableName) {
				this.rules.teachersname = [{ required: true, message: 'Please enter teacher name', trigger: 'blur' }]
			}
			if ('teacher' == this.tableName) {
				this.rules.password = [{ required: true, message: 'Please enter password', trigger: 'blur' }]
			}
			this.studentgenderOptions = [
				{ value: '男', label: 'Male' },
				{ value: '女', label: 'Female' },
			];
			this.$http({
				url: `option/department/department`,
				method: "get",
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.studentdepartmentOptions = data.data;
				} else {
					this.$message.error(data.msg);
				}
			});
			this.teachergenderOptions = [
				{ value: '男', label: 'Male' },
				{ value: '女', label: 'Female' },
			];
		}
	},
	created() {
		this.$http.get('config/info?name=bRegisterBackgroundImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
	},
	destroyed() {
		  	},
	methods: {
		changeRules(name){
			if(this.rules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
		close(){
			this.$router.push({ path: "/login" });
		},
        studentheadportraitUploadChange(fileUrls) {
            this.ruleForm.headportrait = fileUrls;
        },
        teacherheadportraitUploadChange(fileUrls) {
            this.ruleForm.headportrait = fileUrls;
        },

        // 多级联动参数


		// 注册
		login() {
			var url=this.tableName+"/register";
			if((!this.ruleForm.studentid) && `student` == this.tableName){
				this.$message.error(`Student ID is required`);
				return
			}
			if((!this.ruleForm.studentname) && `student` == this.tableName){
				this.$message.error(`Student name is required`);
				return
			}
			if((!this.ruleForm.password) && `student` == this.tableName){
				this.$message.error(`Password is required`);
				return
			}
			if((this.ruleForm.password!=this.ruleForm.password2) && `student` == this.tableName){
				this.$message.error(`The two passwords do not match`);
				return
			}
			if(`student` == this.tableName && this.ruleForm.mobilephonenumber &&(!this.$validate.isMobile(this.ruleForm.mobilephonenumber))){
				this.$message.error(`Please enter a valid mobile number`);
				return
			}
            if(this.ruleForm.headportrait!=null) {
                this.ruleForm.headportrait = this.ruleForm.headportrait.replace(new RegExp(this.$base.url,"g"),"");
            }
			if((!this.ruleForm.teacheraccount) && `teacher` == this.tableName){
				this.$message.error(`Teacher account is required`);
				return
			}
			if((!this.ruleForm.teachersname) && `teacher` == this.tableName){
				this.$message.error(`Teacher name is required`);
				return
			}
			if((!this.ruleForm.password) && `teacher` == this.tableName){
				this.$message.error(`Password is required`);
				return
			}
			if((this.ruleForm.password!=this.ruleForm.password2) && `teacher` == this.tableName){
				this.$message.error(`The two passwords do not match`);
				return
			}
			if(`teacher` == this.tableName && this.ruleForm.contactnumber &&(!this.$validate.isMobile(this.ruleForm.contactnumber))){
				this.$message.error(`Please enter a valid contact number`);
				return
			}
            if(this.ruleForm.headportrait!=null) {
                this.ruleForm.headportrait = this.ruleForm.headportrait.replace(new RegExp(this.$base.url,"g"),"");
            }
			this.$http({
				url: url,
				method: "post",
				data:this.ruleForm
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.$message({
						message: "Registration successful",
						type: "success",
						duration: 1500,
						onClose: () => {
							this.$router.replace({ path: "/login" });
						}
					});
				} else {
					this.$message.error(data.msg);
				}
			});
		},
	}
};
</script>

<style lang="scss" scoped>
.register-container {
	position: relative;
	background: url(http://codegen.caihongy.cn/20260124/ae5e9c9ced4449f1a151ccbcbb3aa048.jpg);
	background-repeat: no-repeat;
	background-size: cover !important;
	background: url(http://codegen.caihongy.cn/20260124/ae5e9c9ced4449f1a151ccbcbb3aa048.jpg);
	display: flex;
	width: 100%;
	min-height: 100vh;
	justify-content: center;
	align-items: center;
	background-position: top center;
	.rgs-form {
		.rgs-form2 {
		width: 100%;
		}
		border-radius: 16px;
		padding: 30px 0 20px 0;
		box-shadow: none;
		margin: 20px auto;
		z-index: 1;
		align-content: center;
		background: #fff;
		display: flex;
		width: 600px;
		align-items: center;
		flex-wrap: wrap;
		height: auto;
		.title {
			margin: 0 0 20px 0;
			text-shadow: none;
			color: #1678ff;
			font-weight: 600;
			width: auto;
			font-size: 18px;
			line-height: 1;
			text-align: center;
			order: -2;
		}
		.list-item {
			border: 1px solid #ddd;
			border-radius: 8px;
			padding: 0 0 0 130px;
			margin: 0 auto 15px;
			width: 80%;
			position: relative;
			height: auto;
			/deep/ .el-form-item__content {
				display: block;
			}
			.lable {
				padding: 0 10px 0 0;
				color: #333;
				left: -130px;
				width: 130px;
				font-size: 14px;
				line-height: 44px;
				position: absolute !important;
				text-align: right;
			}
			.el-input {
				width: 100%;
			}
			.el-input /deep/ .el-input__inner {
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input-number {
				width: 100%;
			}
			.el-input-number /deep/ .el-input__inner {
				text-align: center;
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input-number /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input-number /deep/ .el-input-number__decrease {
				display: none;
			}
			.el-input-number /deep/ .el-input-number__increase {
				display: none;
			}
			.el-select {
				width: 100%;
			}
			.el-select /deep/ .el-input__inner {
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-select /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-date-editor {
				width: 100%;
			}
			.el-date-editor /deep/ .el-input__inner {
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-date-editor /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-date-editor.el-input {
				width: 100%;
			}
			/deep/ .el-upload--picture-card {
				background: transparent;
				border: 0;
				border-radius: 0;
				width: auto;
				height: auto;
				line-height: initial;
				vertical-align: middle;
			}
			/deep/ .upload .upload-img {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 8px;
				margin: 5px 0 0 0;
				color: #999;
				width: 60px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload-list .el-upload-list__item {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 8px;
				margin: 5px 0 0 0;
				color: #999;
				width: 60px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload .el-icon-plus {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 8px;
				margin: 5px 0 0 0;
				color: #999;
				width: 60px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload__tip {
				margin: 0;
				color: #838fa1;
				line-height: 24px;
			}
			/deep/ .el-input__inner::placeholder {
				color: #999;
				font-size: 14px;
			}
			.required {
				position: relative;
			}
			.required::after{
				color: red;
				left: 120px;
				position: absolute;
				content: "*";
			}
			.editor {
				border-radius: 10px;
				margin: 10px;
				width: auto;
				height: auto;
			}
			.editor>.avatar-uploader {
				line-height: 0;
				height: 0;
			}
		}
		.list-item.email {
			input {
				border: 0px solid #ddd;
				border-radius: 0px 0 0 0px;
				padding: 0 10px;
				box-shadow: none;
				margin: 0;
				outline: none;
				color: #606266;
				background: none;
				flex: 1;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			input:focus {
				border: none;
				border-radius: 0px 0 0 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				flex: 1;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			input::placeholder {
				color: #999;
				font-size: 14px;
			}
			button {
				border: 0;
				cursor: pointer;
				border-radius: 0 6px 6px 0;
				padding: 0;
				box-shadow: none;
				margin: 0;
				outline: none;
				color: #fff;
				background: #1678ff;
				width: 110px;
				font-size: 15px;
				height: 44px;
			}
			button:hover {
				opacity: 0.8;
			}
		}
		.register-btn {
			margin: 0 auto;
			width: 80%;
		}
		.register-btn1 {
			width: 100%;
		}
		.register-btn2 {
			margin: 10px 0;
			width: 100%;
			text-align: center;
		}
		.r-btn {
			border: 0;
			cursor: pointer;
			padding: 0 10px;
			margin: 20px auto 5px;
			color: #fff;
			display: block;
			font-size: 16px;
			border-radius: 8px;
			box-shadow: none;
			outline: none;
			background: #1678ff;
			width: 100%;
			height: 50px;
		}
		.r-btn:hover {
			opacity: 0.8;
		}
		.r-login {
			cursor: pointer;
			padding: 0 10%;
			color: rgba(159, 159, 159, 1);
			display: inline-block;
			text-decoration: underline;
			font-size: 14px;
			line-height: 1;
		}
		.r-login:hover {
			opacity: 0.5;
		}
	}
}
	
	::-webkit-scrollbar {
	  display: none;
	}
</style>
