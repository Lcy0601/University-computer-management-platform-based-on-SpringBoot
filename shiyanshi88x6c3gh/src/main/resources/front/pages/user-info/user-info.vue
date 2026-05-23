<template>
<view class="content">
	<view class="box" :style='{"minHeight":"100%","width":"100%","padding":"0","position":"relative","background":"#ECECEC","height":"auto"}'>
		<view :style='{"width":"100%","padding":"24rpx","background":"none","display":"block","height":"auto"}'>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='student'" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Student ID</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#000","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.studentid"  v-model="ruleForm.studentid" placeholder="Student ID"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='student'" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Student name</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#000","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.studentname"  v-model="ruleForm.studentname" placeholder="Student name"></input>
			</view>
			<view v-if="tableName=='student'" :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Gender</view>
				<picker :style='{"width":"100%","flex":"1","height":"auto"}' :disabled="ro.gender" @change="studentgenderChange" :value="studentgenderIndex" :range="studentgenderOptions" range-key="label">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#298284"}' class="uni-input picker-select-input">{{ studentGenderDisplayLabel }}</view>
				</picker>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='student'" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Mobile number</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#000","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.mobilephonenumber"  v-model="ruleForm.mobilephonenumber" placeholder="Mobile number"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='student'" @tap="studentheadportraitTap" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Avatar</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-if="ruleForm.headportrait" style="margin: 0;" class="avator" :src="baseUrl+ruleForm.headportrait" mode=""></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" style="margin: 0;" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view v-if="tableName=='student'" :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Department</view>
				<picker :style='{"width":"100%","flex":"1","height":"auto"}' :disabled="ro.department" @change="studentdepartmentChange" :value="studentdepartmentIndex" :range="studentdepartmentOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#298284"}' class="uni-input picker-select-input">{{ruleForm.department?ruleForm.department:"Select department"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='teacher'" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Teacher account</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#000","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.teacheraccount"  v-model="ruleForm.teacheraccount" placeholder="Teacher account"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='teacher'" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Teacher name</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#000","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.teachersname"  v-model="ruleForm.teachersname" placeholder="Teacher name"></input>
			</view>
			<view v-if="tableName=='teacher'" :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Gender</view>
				<picker :style='{"width":"100%","flex":"1","height":"auto"}' :disabled="ro.gender" @change="teachergenderChange" :value="teachergenderIndex" :range="teachergenderOptions" range-key="label">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#298284"}' class="uni-input picker-select-input">{{ teacherGenderDisplayLabel }}</view>
				</picker>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='teacher'" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Contact number</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#000","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.contactnumber"  v-model="ruleForm.contactnumber" placeholder="Contact number"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='teacher'" @tap="teacherheadportraitTap" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Avatar</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-if="ruleForm.headportrait" style="margin: 0;" class="avator" :src="baseUrl+ruleForm.headportrait" mode=""></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" style="margin: 0;" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='teacher'" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Department</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#000","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.department"  v-model="ruleForm.department" placeholder="Department"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='teacher'" class="">
				<view class="title" :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}'>Specialization</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"#000","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.specialization"  v-model="ruleForm.specialization" placeholder="Specialization"></input>
			</view>
			<view :style='{"width":"100%","padding":"0","flexDirection":"column","justifyContent":"center","display":"flex","height":"auto"}' class="btn">
				<button @tap="update()" class="cu-btn lg" :style='{"border":"0","padding":"0px","margin":"0","color":"#fff","borderRadius":"50rpx","background":"linear-gradient(45deg, #37969b 0%,#77e6e6 100%)","width":"100%","lineHeight":"80rpx","fontSize":"28rpx","height":"80rpx"}'>Save</button>
				<button @tap="logout()" class="cu-btn lg" :style='{"border":"#BED3D4","padding":"0px","margin":"20rpx 0 0","color":"#298284","borderRadius":"50rpx","background":"#BED3D4","width":"100%","lineHeight":"80rpx","fontSize":"28rpx","height":"80rpx"}'>Sign out</button>
			</view>
		</view>
	</view>
</view>
</template>

<script>

	import xiaEditor from '@/components/xia-editor/xia-editor';
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				ruleForm: {
				},
				tableName:"",
				ro: {},
				studentgenderOptions: [],
				studentgenderIndex: 0,
				studentdepartmentOptions: [],
				studentdepartmentIndex: 0,
				teachergenderOptions: [],
				teachergenderIndex: 0,
			}
		},
		components: {
			multipleSelect,
			xiaEditor
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
			studentGenderDisplayLabel() {
				const v = this.ruleForm.gender;
				if (!v) return 'Select gender';
				const row = this.studentgenderOptions.find(o => o.value === v);
				return row ? row.label : 'Select gender';
			},
			teacherGenderDisplayLabel() {
				const v = this.ruleForm.gender;
				if (!v) return 'Select gender';
				const row = this.teachergenderOptions.find(o => o.value === v);
				return row ? row.label : 'Select gender';
			},
		},
		async onLoad() {
			let table = uni.getStorageSync("nowTable");
			let that = this
			let res = {}
			this.tableName = table;
			await this.getSession();
			if(this.tableName=='student'){
				// Select options
				this.studentgenderOptions = [
					{ value: '男', label: 'Male' },
					{ value: '女', label: 'Female' },
				];
				this.studentgenderOptions.forEach((item, index) => {
					if(item.value==this.ruleForm.gender) {
						this.studentgenderIndex = index;
					}
				});
				// Picker
				var departmentRefParams = {}
				res = await this.$api.option(`department`,`department`,departmentRefParams);
				this.studentdepartmentOptions = res.data;
				this.studentdepartmentOptions.unshift("Select department");
				this.studentdepartmentOptions.forEach((item, index) => {
					if(item==this.ruleForm.department) {
						this.studentdepartmentIndex = index;
					}
				});
				this.ro = {
					studentid: true,
					studentname: false,
					password: false,
					gender: false,
					mobilephonenumber: false,
					headportrait: false,
					department: false,
				}
			}
			if(this.tableName=='teacher'){
				// Select options
				this.teachergenderOptions = [
					{ value: '男', label: 'Male' },
					{ value: '女', label: 'Female' },
				];
				this.teachergenderOptions.forEach((item, index) => {
					if(item.value==this.ruleForm.gender) {
						this.teachergenderIndex = index;
					}
				});
				this.ro = {
					teacheraccount: true,
					teachersname: false,
					password: false,
					gender: false,
					contactnumber: false,
					headportrait: false,
					department: false,
					specialization: false,
				}
			}
			this.styleChange()
			this.$forceUpdate()
		},
		methods: {
			async getSession(){
				let res = await this.$api.session(this.tableName)
				this.ruleForm = res.data;
				uni.setStorageSync('userSession',JSON.stringify(res.data))
			},
			// Picker change
			studentgenderChange(e) {
				const idx = e.detail.value !== undefined ? Number(e.detail.value) : Number(e.target.value);
				this.studentgenderIndex = idx;
				this.ruleForm.gender = this.studentgenderOptions[idx].value;
			},
			studentheadportraitTap() {
				if(this.ro.headportrait){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.headportrait = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			// Picker change
			studentdepartmentChange(e) {
				this.studentdepartmentIndex = e.target.value
				this.ruleForm.department = this.studentdepartmentOptions[this.studentdepartmentIndex]
			},
			// Picker change
			teachergenderChange(e) {
				const idx = e.detail.value !== undefined ? Number(e.detail.value) : Number(e.target.value);
				this.teachergenderIndex = idx;
				this.ruleForm.gender = this.teachergenderOptions[idx].value;
			},
			teacherheadportraitTap() {
				if(this.ro.headportrait){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.headportrait = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			toggleTab(str,str1) {
				if(this.ro[str1]){
					return false
				}
				this.$refs[str + str1].show();
			},

			styleChange() {
				this.$nextTick(()=>{
					// document.querySelectorAll('. .uni-input-input').forEach(el=>{
					//   el.style.backgroundColor = this.userInfoForm.list.input.backgroundColor
					// })
				})
			},
			// UUID helper
			getUUID () {
				return new Date().getTime();
			},
			logout() {
				uni.clearStorageSync()
				this.$utils.jump('../login/login');
			},
			// Register
			async update() {
				if(`student` == this.tableName&&(!this.ruleForm.studentid)){
					this.$utils.msg(`Student ID is required`);
					return
				}
				if(`student` == this.tableName&&(!this.ruleForm.studentname)){
					this.$utils.msg(`Student name is required`);
					return
				}
				if(`student` == this.tableName&&(!this.ruleForm.password)){
					this.$utils.msg(`Password is required`);
					return
				}
				if(`student` == this.tableName && this.ruleForm.mobilephonenumber&&(!this.$validate.isMobile(this.ruleForm.mobilephonenumber))){
					this.$utils.msg(`Enter a valid mobile number`);
					return
				}
				if(`teacher` == this.tableName&&(!this.ruleForm.teacheraccount)){
					this.$utils.msg(`Teacher account is required`);
					return
				}
				if(`teacher` == this.tableName&&(!this.ruleForm.teachersname)){
					this.$utils.msg(`Teacher name is required`);
					return
				}
				if(`teacher` == this.tableName&&(!this.ruleForm.password)){
					this.$utils.msg(`Password is required`);
					return
				}
				if(`teacher` == this.tableName && this.ruleForm.contactnumber&&(!this.$validate.isMobile(this.ruleForm.contactnumber))){
					this.$utils.msg(`Enter a valid mobile number`);
					return
				}
				let table = uni.getStorageSync("nowTable");
				await this.$api.update(table, this.ruleForm);
				this.$utils.msgBack('Updated successfully');;
				this.getSession()
			},
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
</style>
