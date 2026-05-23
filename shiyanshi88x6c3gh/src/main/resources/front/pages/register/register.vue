<template>
<view class="content">
	<view class="register-box" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
		<view :style='{"border":"2rpx solid #ffffff","padding":"40rpx 40rpx 24rpx 40rpx","margin":"60rpx 0 0 0","borderRadius":"20rpx","background":"url(http://codegen.caihongy.cn/20251217/9976d1c4a87244068dec1fd4f984c227.png)","display":"block","width":"600rpx","position":"relative","height":"auto"}'>
			<image :style='{"border":"2rpx solid rgba(255, 255, 255, 0.5)","margin":"0 auto","transform":"translate(0 , -70rpx)","borderRadius":"50%","objectFit":"cover","display":"none","width":"140rpx","position":"relative","height":"140rpx"}' :src="indexLogoUrl?($base.url + indexLogoUrl):'http://codegen.caihongy.cn/20241217/dd3277f778034c7b8fa2649d48df74d6.png'" mode="aspectFill"></image>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Student ID：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.studentid" v-model="ruleForm.studentid"  type="text"  class="uni-input" name="" placeholder="Student ID" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Student name：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.studentname" v-model="ruleForm.studentname"  type="text"  class="uni-input" name="" placeholder="Student name" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Password：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.password" v-model="ruleForm.password" password  class="uni-input" name="" placeholder="Password" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Confirm password：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' v-model="ruleForm.password2" password class="uni-input" name="" placeholder="Confirm password" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" class="">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Gender：</view>
				<picker :style='{"width":"100%","margin":"0 0 24rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" :disabled="ro.gender" @change="studentgenderChange" :value="studentgenderIndex" :range="studentgenderOptions" range-key="label">
					<view>
						<view :style='{"lineHeight":"40rpx","fontSize":"28rpx","color":"rgb(55, 150, 153)","flex":"none"}' class="uni-input">{{ studentGenderDisplayLabel }}</view>
					</view>
				</picker>
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Mobile: </view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.mobilephonenumber" v-model="ruleForm.mobilephonenumber"  type="text"  class="uni-input" name="" placeholder="Mobile number" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" @tap="studentheadportraitTap" class="">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Avatar：</view>
				<image :style='{"width":"120rpx","borderRadius":"20rpx","display":"block","height":"120rpx"}' v-if="ruleForm.headportrait" class="avator" :src="baseUrl+ruleForm.headportrait" mode=""></image>
				<image :style='{"width":"120rpx","borderRadius":"20rpx","display":"block","height":"120rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" class="">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Department：</view>
				<picker :style='{"width":"100%","margin":"0 0 24rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='student'" :disabled="ro.department" @change="studentdepartmentChange" :value="studentdepartmentIndex" :range="studentdepartmentOptions">
					<view>
						<view :style='{"lineHeight":"40rpx","fontSize":"28rpx","color":"rgb(55, 150, 153)","flex":"none"}' class="uni-input">{{ruleForm.department?ruleForm.department:"Select department"}}</view>
					</view>
				</picker>
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Teacher account：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.teacheraccount" v-model="ruleForm.teacheraccount"  type="text"  class="uni-input" name="" placeholder="Teacher account" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Teacher name：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.teachersname" v-model="ruleForm.teachersname"  type="text"  class="uni-input" name="" placeholder="Teacher name" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Password：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.password" v-model="ruleForm.password" password  class="uni-input" name="" placeholder="Password" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Confirm password：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' v-model="ruleForm.password2" password class="uni-input" name="" placeholder="Confirm password" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" class="">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Gender：</view>
				<picker :style='{"width":"100%","margin":"0 0 24rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" :disabled="ro.gender" @change="teachergenderChange" :value="teachergenderIndex" :range="teachergenderOptions" range-key="label">
					<view>
						<view :style='{"lineHeight":"40rpx","fontSize":"28rpx","color":"rgb(55, 150, 153)","flex":"none"}' class="uni-input">{{ teacherGenderDisplayLabel }}</view>
					</view>
				</picker>
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Contact: </view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.contactnumber" v-model="ruleForm.contactnumber"  type="text"  class="uni-input" name="" placeholder="Contact number" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" @tap="teacherheadportraitTap" class="">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Avatar：</view>
				<image :style='{"width":"120rpx","borderRadius":"20rpx","display":"block","height":"120rpx"}' v-if="ruleForm.headportrait" class="avator" :src="baseUrl+ruleForm.headportrait" mode=""></image>
				<image :style='{"width":"120rpx","borderRadius":"20rpx","display":"block","height":"120rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Department：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.department" v-model="ruleForm.department"  type="text"  class="uni-input" name="" placeholder="Department" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' v-if="tableName=='teacher'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Specialization：</view>
				<input :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.specialization" v-model="ruleForm.specialization"  type="text"  class="uni-input" name="" placeholder="Specialization" />
			</view>
			<button :style='{"border":"0","padding":"0px","margin":"0 0 24rpx 0","color":"#fff","borderRadius":"40rpx","background":"#379699","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","fontWeight":"600","height":"88rpx"}' class="btn-submit" @tap="register" type="primary">register</button>
			
			<view class="idea1" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea1</view>
			<view class="idea2" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea2</view>
			<view class="idea3" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea3</view>
		</view>
	</view>
</view>
</template>

<script>
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				studentgenderOptions: [],
				studentgenderIndex: 0,
				studentdepartmentOptions: [],
				studentdepartmentIndex: 0,
				teachergenderOptions: [],
				teachergenderIndex: 0,
				ruleForm: {
				studentid: '',
				studentname: '',
				password: '',
				gender: '',
				mobilephonenumber: '',
				headportrait: '',
				department: '',
				teacheraccount: '',
				teachersname: '',
				password: '',
				gender: '',
				contactnumber: '',
				headportrait: '',
				department: '',
				specialization: '',
				},
				ro: {},
				tableName:"",
				indexBgUrl: '',
				indexLogoUrl: '',
			}
		},
		components: {
			multipleSelect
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
			let res = [];
			let table = uni.getStorageSync("loginTable");
			this.tableName = table;

			if(this.tableName=='student'){
				// Select options
				this.studentgenderOptions = [
					{ value: '男', label: 'Male' },
					{ value: '女', label: 'Female' },
				];
				this.ruleForm.gender=this.studentgenderOptions[0].value
				var departmentRefParams = {}
				res = await this.$api.option(`department`,`department`,departmentRefParams);
				this.studentdepartmentOptions = res.data;
				this.studentdepartmentOptions.unshift("Select department");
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
				// Select options
				this.teachergenderOptions = [
					{ value: '男', label: 'Male' },
					{ value: '女', label: 'Female' },
				];
				this.ruleForm.gender=this.teachergenderOptions[0].value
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
			
			this.styleChange()
		},
		methods: {

			// Picker change
			studentgenderChange(e) {
					const idx = e.detail.value !== undefined ? Number(e.detail.value) : Number(e.target.value);
					this.studentgenderIndex = idx;
					this.ruleForm.gender = this.studentgenderOptions[idx].value;
			},
			studentheadportraitTap() {
				if(this.ro.headportrait) {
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
				if(this.ro.headportrait) {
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

			async styleChange() {
				let rs = await this.$api.getPublic('config/info?name=appRegisterBackgroudImg')
				this.indexBgUrl = rs.data?rs.data.value:''
				rs = await this.$api.getPublic('config/info?name=appRegLogo')
				this.indexLogoUrl = rs.data?rs.data.value:''
			},
			// UUID helper
			getUUID () {
				return new Date().getTime();
			},
			// Register
			async register() {
				
				if((!this.ruleForm.studentid) && `student` == this.tableName){
					this.$utils.msg(`Student ID is required`);
					return
				}
				if((!this.ruleForm.studentname) && `student` == this.tableName){
					this.$utils.msg(`Student name is required`);
					return
				}
				if((!this.ruleForm.password) && `student` == this.tableName){
					this.$utils.msg(`Password is required`);
					return
				}
				if(`student` == this.tableName && (this.ruleForm.password!=this.ruleForm.password2)){
					this.$utils.msg(`Passwords do not match`);
					return
				}
				if(`student` == this.tableName && this.ruleForm.mobilephonenumber&&(!this.$validate.isMobile(this.ruleForm.mobilephonenumber))){
					this.$utils.msg(`Enter a valid mobile number`);
					return
				}
				if((!this.ruleForm.teacheraccount) && `teacher` == this.tableName){
					this.$utils.msg(`Teacher account is required`);
					return
				}
				if((!this.ruleForm.teachersname) && `teacher` == this.tableName){
					this.$utils.msg(`Teacher name is required`);
					return
				}
				if((!this.ruleForm.password) && `teacher` == this.tableName){
					this.$utils.msg(`Password is required`);
					return
				}
				if(`teacher` == this.tableName && (this.ruleForm.password!=this.ruleForm.password2)){
					this.$utils.msg(`Passwords do not match`);
					return
				}
				if(`teacher` == this.tableName && this.ruleForm.contactnumber&&(!this.$validate.isMobile(this.ruleForm.contactnumber))){
					this.$utils.msg(`Enter a valid mobile number`);
					return
				}
				await this.$api.register(`${this.tableName}`, this.ruleForm);
				this.$utils.msgBack('Registered successfully');;
			}
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
	.register-box{
		padding: 24rpx;
		background: url(http://codegen.caihongy.cn/20251217/11a917b614e14e09bb55c5797bd392cf.jpg) no-repeat center / cover;
		display: flex;
		width: 100%;
		min-height: 100vh;
		justify-content: center;
		align-items: center;
		height: auto;
	}
</style>
