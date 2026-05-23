  

<template>
<view class="content">
	<view :style='{"minHeight":"100%","width":"100%","padding":"0","position":"relative","background":"#ECECEC","height":"auto"}' v-if="showType==1">
		<form :style='{"width":"100%","padding":"24rpx","background":"none","display":"block","height":"auto"}' class="app-update-pv">




























			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Reservation No.</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.reservationnumber" v-model="ruleForm.reservationnumber" placeholder="Reservation No."  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Equipment No.</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.equipmentnumber" v-model="ruleForm.equipmentnumber" placeholder="Equipment No."  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Device name</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.devicename" v-model="ruleForm.devicename" placeholder="Device name"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Equipment category</view>
				<picker :disabled="ro.equipmentclassification" :style='{"width":"100%","flex":"1","height":"auto"}' @change="equipmentclassificationChange" :value="equipmentclassificationIndex" :range="equipmentclassificationOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#298284"}' class="uni-input">{{ruleForm.equipmentclassification?ruleForm.equipmentclassification:"Select Equipment category"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Department</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.department" v-model="ruleForm.department" placeholder="Department"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Return Qty</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.quantity" v-model="ruleForm.quantity" placeholder="Return Qty" type="number" @input="(e)=>numberChange(e,'quantity')"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="" @tap="coverTap">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Cover</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.cover" :src="baseUrl+ruleForm.cover.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Model</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.model" v-model="ruleForm.model" placeholder="Model"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Student ID</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.studentid" v-model="ruleForm.studentid" placeholder="Student ID"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Student name</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.studentname" v-model="ruleForm.studentname" placeholder="Student name"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Mobile number</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.mobilephonenumber" v-model="ruleForm.mobilephonenumber" placeholder="Mobile number"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Returned at</view>
				<input :disabled="ro.returntime" :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' v-model="ruleForm.returntime" placeholder="Returned at" @tap="toggleTab('returntime')"></input>
			</view>
              
			
			<view :style='{"width":"100%","padding":"0","flexDirection":"column","justifyContent":"center","display":"flex","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0px","margin":"0","color":"rgb(255, 255, 255)","borderRadius":"50rpx","background":"linear-gradient(117.51deg, rgb(55, 150, 153) 4.058%,rgb(119, 230, 232) 98.305%)","width":"100%","lineHeight":"80rpx","fontSize":"28rpx","height":"80rpx"}' @tap="onSubmitTap(null)" class="bg-red">Submit</button>
			</view>
		</form>
		<w-picker  mode="dateTime" step="1" :current="false" :hasSecond="false" @confirm="returntimeConfirm" ref="returntime" themeColor="#333333"></w-picker>
	</view>
</view>
</template>

<script>
	import wPicker from "@/components/w-picker/w-picker.vue";
	import xiaEditor from '@/components/xia-editor/xia-editor';
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				cross:'',
				ruleForm: {
				reservationnumber: '',
				equipmentnumber: '',
				devicename: '',
				equipmentclassification: '',
				department: '',
				quantity: '',
				cover: '',
				model: '',
				studentid: '',
				studentname: '',
				mobilephonenumber: '',
				returntime: '',
				shhf: '',
				},
				equipmentclassificationOptions: [],
				equipmentclassificationIndex: 0,
				// Session user
				user: {},
				ro:{
				   reservationnumber : false,
				   equipmentnumber : false,
				   devicename : false,
				   equipmentclassification : false,
				   department : false,
				   quantity : false,
				   cover : false,
				   model : false,
				   studentid : false,
				   studentname : false,
				   mobilephonenumber : false,
				   returntime : false,
				   sfsh : false,
				   shhf : false,
				},
				virtualPay: false,
				showType: 1,
			}
		},
		components: {
			wPicker,
			xiaEditor,
			multipleSelect,
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
			sessionForm() {
				return uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
			},



		},
		async onLoad(options) {
			if(options.virtualPay){
				this.virtualPay = true
			}
			this.ruleForm.returntime =  this.$utils.getCurDateTime();
			let table = uni.getStorageSync("nowTable");
			// Load user context
			let res = await this.$api.session(table);
			this.user = res.data;
			
			// Storage read
			this.ruleForm.studentid = this.user.studentid
			this.ro.studentid = true;
			this.ruleForm.studentname = this.user.studentname
			this.ro.studentname = true;
			this.ruleForm.mobilephonenumber = this.user.mobilephonenumber
			this.ro.mobilephonenumber = true;

			// Cross-table
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
					if(o=='reservationnumber'){
						this.ruleForm.reservationnumber = obj[o];
						this.ro.reservationnumber = true;
						continue;
					}
					if(o=='equipmentnumber'){
						this.ruleForm.equipmentnumber = obj[o];
						this.ro.equipmentnumber = true;
						continue;
					}
					if(o=='devicename'){
						this.ruleForm.devicename = obj[o];
						this.ro.devicename = true;
						continue;
					}
					if(o=='equipmentclassification'){
						this.ruleForm.equipmentclassification = obj[o];
						for(let x in this.equipmentclassificationOptions) {
							if(this.equipmentclassificationOptions[x] == this.ruleForm.equipmentclassification) {
								this.equipmentclassificationIndex = Number(x)
							}
						}
						this.ro.equipmentclassification = true;
						continue;
					}
					if(o=='department'){
						this.ruleForm.department = obj[o];
						this.ro.department = true;
						continue;
					}
					if(o=='quantity'){
						this.ruleForm.quantity = obj[o];
						this.ro.quantity = true;
						continue;
					}
					if(o=='cover'){
						this.ruleForm.cover = obj[o].split(",")[0];
						this.ro.cover = true;
						continue;
					}
					if(o=='model'){
						this.ruleForm.model = obj[o];
						this.ro.model = true;
						continue;
					}
					if(o=='studentid'){
						this.ruleForm.studentid = obj[o];
						this.ro.studentid = true;
						continue;
					}
					if(o=='studentname'){
						this.ruleForm.studentname = obj[o];
						this.ro.studentname = true;
						continue;
					}
					if(o=='mobilephonenumber'){
						this.ruleForm.mobilephonenumber = obj[o];
						this.ro.mobilephonenumber = true;
						continue;
					}
					if(o=='returntime'){
						this.ruleForm.returntime = obj[o];
						this.ro.returntime = true;
						continue;
					}
				}
			}

			var equipmentclassificationRefParams = {}
			// Picker
			res = await this.$api.option(`equipmentclassification`,`equipmentclassification`,equipmentclassificationRefParams);
			this.equipmentclassificationOptions = res.data;
			this.equipmentclassificationOptions.unshift("Select Equipment category");
			if(this.ruleForm.equipmentclassification) {
				for(let x in this.equipmentclassificationOptions) {
					if(this.equipmentclassificationOptions[x] == this.ruleForm.equipmentclassification) {
						this.equipmentclassificationIndex = Number(x)
					}
				}
			}

			// If logged in, load saved userid
			this.ruleForm.userid = uni.getStorageSync("appUserid")
			if (options.refid) {
				// Load ref row when refid passed
				this.ruleForm.refid = Number(options.refid);
				this.ruleForm.nickname = uni.getStorageSync("nickname");
			}
			// Update flow
			if (options.id) {
				this.ruleForm.id = options.id;
				// Fetch row
				res = await this.$api.info(`equipmentreturn`, this.ruleForm.id);
				if(res.data.equipmentclassification) {
					for(let x in this.equipmentclassificationOptions) {
						if(this.equipmentclassificationOptions[x] == res.data.equipmentclassification) {
							this.equipmentclassificationIndex = Number(x)
						}
					}
				}
				this.ruleForm = res.data;
			}
			this.$forceUpdate()
			if (uni.getStorageSync('raffleType') && uni.getStorageSync('raffleType') != null) {
				uni.removeStorageSync('raffleType')
				setTimeout(() => {
					this.onSubmitTap(null)
				}, 300)
			}
		},
		methods: {
			numberChange(e) {
				e = Number(e)
			},

			// Cascading params


			// 日长控件选择日期时间
			returntimeConfirm(val) {
				this.ruleForm.returntime = val.result;
				this.$forceUpdate();
			},

			// Picker change
			equipmentclassificationChange(e) {
				this.equipmentclassificationIndex = e.target.value
				this.ruleForm.equipmentclassification = this.equipmentclassificationOptions[this.equipmentclassificationIndex]
			},

			coverTap() {
				if(this.ro.cover){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.cover = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			getUUID () {
				return new Date().getTime();
			},
			async onSubmitTap(subMitType=null) {
				let that = this
				// Cross-table rule
				var obj;
				if(this.ruleForm.quantity&&(!this.$validate.isIntNumer(this.ruleForm.quantity))){
					this.$utils.msg(`Return Qty should be an integer`);
					return
				}
				// Cross-table update
				var crossuserid;
				var crossrefid;
				var crossoptnum;
				if(this.cross){
					var statusColumnName = uni.getStorageSync('statusColumnName');
					var statusColumnValue = uni.getStorageSync('statusColumnValue');
					if(statusColumnName!='') {
						if(!obj) {
							obj = uni.getStorageSync('crossObj');
						}
						if(!statusColumnName.startsWith("[")) {
							for (var o in obj){
								if(o==statusColumnName){
									obj[o] = statusColumnValue;
								}
							}
							var table = uni.getStorageSync('crossTable');
							await this.$api.update(`${table}`, obj);
						} else {
								crossuserid=Number(uni.getStorageSync('appUserid'));
								crossrefid=obj['id'];
								crossoptnum=uni.getStorageSync('statusColumnName');
								crossoptnum=crossoptnum.replace(/\[/,"").replace(/\]/,"");
						}
					}
					if(crossrefid && crossuserid) {
						this.ruleForm.crossuserid=crossuserid;
						this.ruleForm.crossrefid=crossrefid;
						let params = {
							page: 1,
							limit:10,
							crossuserid:crossuserid,
							crossrefid:crossrefid,
						}
						let res = await this.$api.list(`equipmentreturn`, params);
						if (res.data.total >= crossoptnum) {
							this.$utils.msg(uni.getStorageSync('tips'));
							uni.removeStorageSync('crossCleanType');
							return false;
						}
					}
					// Cross-table calc
				}
				let oet = {}
				if(this.ruleForm.id){
					await this.$api.update(`equipmentreturn`, this.ruleForm);
				}else{
					oet = await this.$api.add(`equipmentreturn`, this.ruleForm);
				}
				if(this.cross){
					uni.setStorageSync('crossCleanType',true);
				}
				that.$utils.msgBack('Submitted successfully');
			},
			optionsChange(e) {
				this.index = e.target.value
			},
			bindDateChange(e) {
				this.date = e.target.value
			},
			getDate(type) {
				const date = new Date();
				let year = date.getFullYear();
				let month = date.getMonth() + 1;
				let day = date.getDate();
				if (type === 'start') {
					year = year - 60;
				} else if (type === 'end') {
					year = year + 2;
				}
				month = month > 9 ? month : '0' + month;;
				day = day > 9 ? day : '0' + day;
				return `${year}-${month}-${day}`;
			},
			toggleTab(str) {
				if(this.ro[str]){
					return false
				}
				this.$refs[str].show();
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
