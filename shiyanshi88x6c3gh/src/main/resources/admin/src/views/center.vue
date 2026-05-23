<template>
	<div :style='{"width":"100%","padding":"10px","fontSize":"14px","color":"#666","height":"auto"}'>
		<el-form
			:style='{"border":"0px solid #e5e7eb","padding":"50px 20% 30px 10%","boxShadow":"none","borderRadius":"10px","flexWrap":"wrap","background":"#fff","display":"flex"}'
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			label-width="220px"
		>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}'   v-if="flag=='student'"  label="Student ID" prop="studentid">
					<el-input v-model="ruleForm.studentid" :readonly="ro.studentid" placeholder="Student ID" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}'   v-if="flag=='student'"  label="Student name" prop="studentname">
					<el-input v-model="ruleForm.studentname" :readonly="ro.studentname" placeholder="Student name" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}' v-if="flag=='student'"  label="Gender" prop="gender">
					<el-select filterable v-model="ruleForm.gender" :disabled="ro.gender" placeholder="Select gender">
						<el-option
							v-for="(item,index) in studentgenderOptions"
							v-bind:key="index"
							:label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}'   v-if="flag=='student'"  label="Mobile number" prop="mobilephonenumber">
					<el-input v-model="ruleForm.mobilephonenumber" :readonly="ro.mobilephonenumber" placeholder="Mobile number" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}' v-if="flag=='student'" label="Avatar" prop="headportrait">
					<file-upload
						tip="Click to upload avatar"
						action="file/upload"
						:limit="1"
						accept="image/*"
						:multiple="false"
						:fileUrls="ruleForm.headportrait?ruleForm.headportrait:''"
						@change="studentheadportraitUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}' v-if="flag=='student'"  label="Department / college" prop="department">
					<el-select filterable v-model="ruleForm.department" :disabled="ro.department" placeholder="Select department">
						<el-option
							v-for="(item,index) in studentdepartmentOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}'   v-if="flag=='teacher'"  label="Teacher account" prop="teacheraccount">
					<el-input v-model="ruleForm.teacheraccount" :readonly="ro.teacheraccount" placeholder="Teacher account" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}'   v-if="flag=='teacher'"  label="Teacher name" prop="teachersname">
					<el-input v-model="ruleForm.teachersname" :readonly="ro.teachersname" placeholder="Teacher name" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}' v-if="flag=='teacher'"  label="Gender" prop="gender">
					<el-select filterable v-model="ruleForm.gender" :disabled="ro.gender" placeholder="Select gender">
						<el-option
							v-for="(item,index) in teachergenderOptions"
							v-bind:key="index"
							:label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}'   v-if="flag=='teacher'"  label="Contact number" prop="contactnumber">
					<el-input v-model="ruleForm.contactnumber" :readonly="ro.contactnumber" placeholder="Contact number" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}' v-if="flag=='teacher'" label="Avatar" prop="headportrait">
					<file-upload
						tip="Click to upload avatar"
						action="file/upload"
						:limit="1"
						accept="image/*"
						:multiple="false"
						:fileUrls="ruleForm.headportrait?ruleForm.headportrait:''"
						@change="teacherheadportraitUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}'   v-if="flag=='teacher'"  label="Department / college" prop="department">
					<el-input v-model="ruleForm.department" :readonly="ro.department" placeholder="Department / college" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}'   v-if="flag=='teacher'"  label="Specialization" prop="specialization">
					<el-input v-model="ruleForm.specialization" :readonly="ro.specialization" placeholder="Specialization" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}' v-if="flag=='users'" label="Username" prop="username">
					<el-input v-model="ruleForm.username" placeholder="Username"></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"49%","margin":"0 0 20px 0"}' v-if="flag=='users'" label="Avatar" prop="image">
					<file-upload
						tip="Click to upload avatar"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.image?ruleForm.image:''"
						@change="usersimageUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"100%","padding":"0","margin":"10px auto 0","justifyContent":"center","display":"flex"}'>
					<el-button class="btn3" type="primary" @click="onUpdateHandler">
						<span class="icon iconfont icon-queren15"></span>
						Submit
					</el-button>
				</el-form-item>
		</el-form>
	</div>
</template>
<script>
// 校验引入
	import { 
		isMobile,
	} from "@/utils/validate";

	export default {
		data() {
			return {
				ruleForm: {},
				ro: {},
				flag: '',
				usersFlag: false,
				studentgenderOptions: [],
				studentdepartmentOptions: [],
				teachergenderOptions: [],
			};
		},
		mounted() {
			var table = this.$storage.get("sessionTable");
			this.flag = table;
			this.$http({
				url: `${this.$storage.get("sessionTable")}/session`,
				method: "get"
			}).then(({ data }) => {
				if (data && data.code === 0) {
					if(table == 'student') {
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
					if(table == 'teacher') {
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

					this.ruleForm = data.data;
				} else {
					this.$message.error(data.msg);
				}
			});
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
		},
		methods: {
			studentheadportraitUploadChange(fileUrls) {
				this.ruleForm.headportrait = fileUrls;
			},
			teacherheadportraitUploadChange(fileUrls) {
				this.ruleForm.headportrait = fileUrls;
			},
			usersimageUploadChange(fileUrls) {
				this.ruleForm.image = fileUrls;
			},
			onUpdateHandler() {
				if((!this.ruleForm.studentid)&& 'student'==this.flag){
					this.$message.error('Student ID is required');
					return
				}
				if((!this.ruleForm.studentname)&& 'student'==this.flag){
					this.$message.error('Student name is required');
					return
				}
				if((!this.ruleForm.password)&& 'student'==this.flag){
					this.$message.error('Password is required');
					return
				}
				if('student' ==this.flag && this.ruleForm.mobilephonenumber&&(!isMobile(this.ruleForm.mobilephonenumber))){
					this.$message.error(`Please enter a valid mobile number`);
					return
				}
				if(this.ruleForm.headportrait!=null) {
					this.ruleForm.headportrait = this.ruleForm.headportrait.replace(new RegExp(this.$base.url,"g"),"");
				}
				if((!this.ruleForm.teacheraccount)&& 'teacher'==this.flag){
					this.$message.error('Teacher account is required');
					return
				}
				if((!this.ruleForm.teachersname)&& 'teacher'==this.flag){
					this.$message.error('Teacher name is required');
					return
				}
				if((!this.ruleForm.password)&& 'teacher'==this.flag){
					this.$message.error('Password is required');
					return
				}
				if('teacher' ==this.flag && this.ruleForm.contactnumber&&(!isMobile(this.ruleForm.contactnumber))){
					this.$message.error(`Please enter a valid contact number`);
					return
				}
				if(this.ruleForm.headportrait!=null) {
					this.ruleForm.headportrait = this.ruleForm.headportrait.replace(new RegExp(this.$base.url,"g"),"");
				}
				if('users'==this.flag && this.ruleForm.username.trim().length<1) {
					this.$message.error(`Username is required`);
					return	
				}
				if(this.flag=='users'){
					this.ruleForm.image = this.ruleForm.image.replace(new RegExp(this.$base.url,"g"),"")
				}
				this.$http({
					url: `${this.$storage.get("sessionTable")}/update`,
					method: "post",
					data: this.ruleForm
				}).then(({ data }) => {
					if (data && data.code === 0) {
						if(this.flag=='users'){
							this.$storage.set('headportrait',this.ruleForm.image)
						}else {
							if(this.flag == 'student') {
								this.$storage.set('headportrait',this.ruleForm.headportrait)
							}
							if(this.flag == 'teacher') {
								this.$storage.set('headportrait',this.ruleForm.headportrait)
							}
						}
						this.$message({
							message: "Profile updated successfully",
							type: "success",
							duration: 1500,
							onClose: () => {
								window.location.reload();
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
	.el-date-editor.el-input {
		width: auto;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
				padding: 0 10px 0 0;
				color: #666;
				white-space: nowrap;
				font-weight: 500;
				width: 220px;
				font-size: 16px;
				line-height: 40px;
				text-align: right;
			}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
	
	.add-update-preview .el-input /deep/ .el-input__inner {
				border: 1px solid #eee;
				border-radius: 4px;
				padding: 0 12px;
				box-shadow: none;
				outline: none;
				color: #333;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
	
	.add-update-preview .el-select /deep/ .el-input__inner {
				border: 1px solid #eee;
				border-radius: 4px;
				padding: 0 10px;
				box-shadow: none;
				outline: none;
				color: #333;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
	
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
				border: 1px solid #eee;
				border-radius: 4px;
				padding: 0 10px 0 30px;
				box-shadow: none;
				outline: none;
				color: #333;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
	
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
				border: 1px solid #eee;
				cursor: pointer;
				border-radius: 6px;
				color: #999;
				width: 80px;
				font-size: 26px;
				line-height: 80px;
				text-align: center;
				height: 80px;
			}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
				border: 1px solid #eee;
				cursor: pointer;
				border-radius: 6px;
				color: #999;
				width: 80px;
				font-size: 26px;
				line-height: 80px;
				text-align: center;
				height: 80px;
			}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
				border: 1px solid #eee;
				border-radius: 4px;
				padding: 12px;
				box-shadow: none;
				outline: none;
				color: #666;
				width: 100%;
				font-size: 16px;
				height: auto;
			}
	
	.add-update-preview .btn3 {
				border: 0;
				cursor: pointer;
				border-radius: 4px;
				padding: 0 24px;
				margin: 4px;
				outline: none;
				color: #fff;
				background: #1678ff;
				width: auto;
				font-size: 16px;
				min-width: 110px;
				height: 40px;
				.iconfont {
						margin: 0 2px;
						color: #fff;
						display: none;
						font-size: 16px;
						height: 40px;
					}
	}
	
	.add-update-preview .btn3:hover {
				opacity: 0.8;
			}
	.editor>.avatar-uploader {
		line-height: 0;
		height: 0;
	}
</style>
