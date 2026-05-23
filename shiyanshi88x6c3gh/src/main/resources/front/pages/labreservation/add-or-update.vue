  

<template>
<view class="content">
	<view :style='{"minHeight":"100%","width":"100%","padding":"0","position":"relative","background":"#ECECEC","height":"auto"}' v-if="showType==1">
		<form :style='{"width":"100%","padding":"24rpx","background":"none","display":"block","height":"auto"}' class="app-update-pv">
































			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">No.</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.num" v-model="ruleForm.num" placeholder="No."  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Reservation No.</view>
				<view :style='{"padding":"0px 24rpx","margin":"0px","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(0, 0, 0)","flex":"1"}' class="right-input">
					{{ruleForm.reservationnumber}}
				</view>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Laboratory name</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.laboratoryname" v-model="ruleForm.laboratoryname" placeholder="Laboratory name"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Laboratory type</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.laboratorytype" v-model="ruleForm.laboratorytype" placeholder="Laboratory type"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="" @tap="pictureTap">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">图片</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.picture" :src="baseUrl+ruleForm.picture.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Laboratory location</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.laboratorylocation" v-model="ruleForm.laboratorylocation" placeholder="Laboratory location"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Student ID</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.studentid" v-model="ruleForm.studentid" placeholder="Student ID"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Department</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.department" v-model="ruleForm.department" placeholder="Department"  type="text"></input>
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
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Appointment time</view>
				<input :disabled="ro.appointmentdate" :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' v-model="ruleForm.appointmentdate" placeholder="Appointment time" @tap="toggleTab('appointmentdate')"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Time slot</view>
				<picker :disabled="ro.timeperiod" :style='{"width":"100%","flex":"1","height":"auto"}' @change="timeperiodChange" :value="timeperiodIndex" :range="timeperiodOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#298284"}' class="uni-input">{{ruleForm.timeperiod?ruleForm.timeperiod:"Select time slot"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Check-in status</view>
				<picker :disabled="ro.checkinstatus" :style='{"width":"100%","flex":"1","height":"auto"}' @change="checkinstatusChange" :value="checkinstatusIndex" :range="checkinstatusOptions" range-key="label">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#298284"}' class="uni-input">{{ checkinstatusDisplayText }}</view>
				</picker>
			</view>
                
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Purpose</view>
				<textarea :style='{"border":"0","padding":"24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"240rpx"}' v-model="ruleForm.purpose" placeholder="Purpose" :maxlength="-1" :disabled="ro.purpose"></textarea>
			</view>
			
			<view :style='{"width":"100%","padding":"0","flexDirection":"column","justifyContent":"center","display":"flex","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0px","margin":"0","color":"rgb(255, 255, 255)","borderRadius":"50rpx","background":"linear-gradient(117.51deg, rgb(55, 150, 153) 4.058%,rgb(119, 230, 232) 98.305%)","width":"100%","lineHeight":"80rpx","fontSize":"28rpx","height":"80rpx"}' @tap="onSubmitTap(null)" class="bg-red">Submit</button>
			</view>
		</form>
		<w-picker  mode="date" step="1" :current="false" :hasSecond="false" @confirm="appointmentdateConfirm" ref="appointmentdate" themeColor="#333333"></w-picker>
	</view>
	<view v-else-if="showType==2">
		<view style="width: 100%;display: flex;flex-wrap: wrap;padding: 10px;">
			<button style="margin: 0 10px 0 0" v-if="(userid&&isAuth('labreservation','实验室预约次数'))||(!userid&&isAuthFront('labreservation','实验室预约次数'))" size="mini" type="primary" @click="chartClick1()">
				Lab reservations
			</button>
			<button style="margin: 0 10px 0 0" v-if="(userid&&isAuth('labreservation','实验室类型预约次数'))||(!userid&&isAuthFront('labreservation','实验室类型预约次数'))" size="mini" type="primary" @click="chartClick2()">
				Lab type reservations
			</button>
			<button style="margin: 0 10px 0 0" v-if="(userid&&isAuth('labreservation','日实验室预约次数'))||(!userid&&isAuthFront('labreservation','日实验室预约次数'))" size="mini" type="primary" @click="chartClick3()">
				Daily lab reservations
			</button>
			<button style="margin: 0 10px 0 0" v-if="(userid&&isAuth('labreservation','院系预约实验室次数'))||(!userid&&isAuthFront('labreservation','院系预约实验室次数'))" size="mini" type="primary" @click="chartClick4()">
				Department lab reservations
			</button>
		</view>
		<view style="width: 100%;">
			<view v-if="chartType1" style="width: 100%;text-align: center;line-height: 2;font-size: 12px;color: #000">
				Lab reservations
			</view>
			<qiun-data-charts
				v-if="chartType1"
				style="width: 100%;height:"
				type="column"
				:opts="opts1"
				:chartData="chartData1">
			</qiun-data-charts>
			<view v-if="chartType2" style="width: 100%;text-align: center;line-height: 2;font-size: 12px;color: #000">
				Lab type reservations
			</view>
			<qiun-data-charts
				v-if="chartType2"
				style="width: 100%;height:"
				type="ring"
				:opts="opts2"
				:chartData="chartData2">
			</qiun-data-charts>
			<view v-if="chartType3" style="width: 100%;text-align: center;line-height: 2;font-size: 12px;color: #000">
				Daily lab reservations
			</view>
			<qiun-data-charts
				v-if="chartType3"
				style="width: 100%;height:"
				type="line"
				:opts="opts3"
				:chartData="chartData3">
			</qiun-data-charts>
			<view v-if="chartType4" style="width: 100%;text-align: center;line-height: 2;font-size: 12px;color: #000">
				Department lab reservations
			</view>
			<qiun-data-charts
				v-if="chartType4"
				style="width: 100%;height:"
				type="column"
				:opts="opts4"
				:chartData="chartData4">
			</qiun-data-charts>
		</view>
	</view>
</view>
</template>

<script>
	import wPicker from "@/components/w-picker/w-picker.vue";
	import xiaEditor from '@/components/xia-editor/xia-editor';
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	import qiunDataCharts from '@/components/qiun-data-charts/components/qiun-data-charts/qiun-data-charts.vue';
	export default {
		data() {
			return {
				cross:'',
				ruleForm: {
				num: '',
				reservationnumber: this.getUUID(),
				laboratoryname: '',
				laboratorytype: '',
				picture: '',
				laboratorylocation: '',
				studentid: '',
				department: '',
				studentname: '',
				mobilephonenumber: '',
				purpose: '',
				appointmentdate: '',
				timeperiod: '',
				checkinstatus: '待签到' ,
				shhf: '',
				},
				timeperiodOptions: [],
				timeperiodIndex: 0,
				checkinstatusOptions: [],
				checkinstatusIndex: 0,
				// Session user
				user: {},
				ro:{
				   num : false,
				   reservationnumber : false,
				   laboratoryname : false,
				   laboratorytype : false,
				   picture : false,
				   laboratorylocation : false,
				   studentid : false,
				   department : false,
				   studentname : false,
				   mobilephonenumber : false,
				   purpose : false,
				   appointmentdate : false,
				   timeperiod : false,
				   checkinstatus : false,
				   sfsh : false,
				   shhf : false,
				},
				virtualPay: false,
				showType: 1,
				userid: '',
				chartData1: {},
				opts1: {},
				chartType1: false,
				chartData2: {},
				opts2: {},
				chartType2: false,
				chartData3: {},
				opts3: {},
				chartType3: false,
				chartData4: {},
				opts4: {},
				chartType4: false,
			}
		},
		components: {
			wPicker,
			xiaEditor,
			multipleSelect,
			qiunDataCharts,
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
			sessionForm() {
				return uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
			},
			checkinstatusDisplayText() {
				const v = this.ruleForm.checkinstatus;
				if (v === '' || v === undefined || v === null) return 'Select check-in status';
				const row = this.checkinstatusOptions.find(o => o.value === v);
				return row ? row.label : 'Select check-in status';
			},

		},
		async onLoad(options) {
			if(options.showType) {
				this.showType = 2
				if(options.userid&&options.userid!='') {
					this.userid = options.userid
				}
				return false
			}else {
				this.showType = 1
			}
			if(options.virtualPay){
				this.virtualPay = true
			}
			let table = uni.getStorageSync("nowTable");
			// Load user context
			let res = await this.$api.session(table);
			this.user = res.data;
			
			// Storage read
			this.ruleForm.studentid = this.user.studentid
			this.ro.studentid = true;
			this.ruleForm.department = this.user.department
			this.ro.department = true;
			this.ruleForm.studentname = this.user.studentname
			this.ro.studentname = true;
			this.ruleForm.mobilephonenumber = this.user.mobilephonenumber
			this.ro.mobilephonenumber = true;

			this.checkinstatusOptions = [
				{ value: '', label: 'Select check-in status' },
				{ value: '已签到', label: 'Checked in' },
				{ value: '已取消', label: 'Canceled' },
				{ value: '待签到', label: 'Pending check-in' },
			];

			// Cross-table
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
					if(o=='num'){
						this.ruleForm.num = obj[o];
						this.ro.num = true;
						continue;
					}
					if(o=='reservationnumber'){
						this.ruleForm.reservationnumber = obj[o];
						this.ro.reservationnumber = true;
						continue;
					}
					if(o=='laboratoryname'){
						this.ruleForm.laboratoryname = obj[o];
						this.ro.laboratoryname = true;
						continue;
					}
					if(o=='laboratorytype'){
						this.ruleForm.laboratorytype = obj[o];
						this.ro.laboratorytype = true;
						continue;
					}
					if(o=='picture'){
						this.ruleForm.picture = obj[o].split(",")[0];
						this.ro.picture = true;
						continue;
					}
					if(o=='laboratorylocation'){
						this.ruleForm.laboratorylocation = obj[o];
						this.ro.laboratorylocation = true;
						continue;
					}
					if(o=='studentid'){
						this.ruleForm.studentid = obj[o];
						this.ro.studentid = true;
						continue;
					}
					if(o=='department'){
						this.ruleForm.department = obj[o];
						this.ro.department = true;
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
					if(o=='purpose'){
						this.ruleForm.purpose = obj[o];
						this.ro.purpose = true;
						continue;
					}
					if(o=='appointmentdate'){
						this.ruleForm.appointmentdate = obj[o];
						this.ro.appointmentdate = true;
						continue;
					}
					if(o=='timeperiod'){
						this.ruleForm.timeperiod = obj[o];
						for(let x in this.timeperiodOptions) {
							if(this.timeperiodOptions[x] == this.ruleForm.timeperiod) {
								this.timeperiodIndex = Number(x)
							}
						}
						this.ro.timeperiod = true;
						continue;
					}
					if(o=='checkinstatus'){
						this.ruleForm.checkinstatus = obj[o];
						for(let x in this.checkinstatusOptions) {
							if(this.checkinstatusOptions[x].value == this.ruleForm.checkinstatus) {
								this.checkinstatusIndex = Number(x)
							}
						}
						this.ro.checkinstatus = true;
						continue;
					}
				}
			}

			// Select options
			this.timeperiodOptions = "8:00-10:00,10:01-12:00,12:01-14:00,14:01-16:00,16:01-18:00,18:01-20:00,20:01-22:00".split(',')
			this.timeperiodOptions.unshift("Select time slot");
			if(this.ruleForm.timeperiod) {
				for(let x in this.timeperiodOptions) {
					if(this.timeperiodOptions[x] == this.ruleForm.timeperiod) {
						this.timeperiodIndex = Number(x)
					}
				}
			}
			if(this.ruleForm.checkinstatus !== '' && this.ruleForm.checkinstatus !== undefined && this.ruleForm.checkinstatus !== null) {
				for(let x in this.checkinstatusOptions) {
					if(this.checkinstatusOptions[x].value == this.ruleForm.checkinstatus) {
						this.checkinstatusIndex = Number(x)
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
				res = await this.$api.info(`labreservation`, this.ruleForm.id);
				if(res.data.timeperiod) {
					for(let x in this.timeperiodOptions) {
						if(this.timeperiodOptions[x] == res.data.timeperiod) {
							this.timeperiodIndex = Number(x)
						}
					}
				}
				if(res.data.checkinstatus) {
					for(let x in this.checkinstatusOptions) {
						if(this.checkinstatusOptions[x].value == res.data.checkinstatus) {
							this.checkinstatusIndex = Number(x)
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

			appointmentdateChange(e) {
				this.ruleForm.appointmentdate = e.target.value;
				this.$forceUpdate();
			},

			// 日长控件选择日期时间
			appointmentdateConfirm(val) {
				this.ruleForm.appointmentdate = val.result;
				this.$forceUpdate();
			},

			// Picker change
			timeperiodChange(e) {
				this.timeperiodIndex = e.target.value
				this.ruleForm.timeperiod = this.timeperiodOptions[this.timeperiodIndex]
			},
			// Picker change
			checkinstatusChange(e) {
				const idx = e.detail.value !== undefined ? Number(e.detail.value) : Number(e.target.value);
				this.checkinstatusIndex = idx;
				this.ruleForm.checkinstatus = this.checkinstatusOptions[idx].value;
			},

			pictureTap() {
				if(this.ro.picture){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.picture = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			getUUID () {
				return new Date().getTime();
			},
			async onSubmitTap(subMitType=null) {
				let that = this
				if(this.ruleForm.reservationnumber){
					this.ruleForm.reservationnumber = String(this.ruleForm.reservationnumber)
				}
				// Cross-table rule
				var obj;
				if((!this.ruleForm.laboratoryname)){
					this.$utils.msg(`实验室Name is required`);
					return
				}
				if((!this.ruleForm.laboratorytype)){
					this.$utils.msg(`Laboratory type is required`);
					return
				}
				// 冲突判定
				let type = 0
				let otj = await this.$api.list('labreservation', {
					laboratoryname: this.ruleForm.laboratoryname,
					appointmentdatestart: this.ruleForm.appointmentdate,
					appointmentdateend: this.ruleForm.appointmentdate,
					timeperiod: this.ruleForm.timeperiod,
					sfsh: '是',
				})
				if(otj.data.list.length) {
					var obj = uni.getStorageSync('crossObj');
					if(obj.reduciblenum) {
						if(otj.data.list.length>=obj.reduciblenum) {
							type = 2
						}
					}else {
						type = 1
					}
				}
				if(type==1) {
					that.$utils.msg(`该时间已被预约`);
					return false
				}else if(type==2) {
					that.$utils.msg(`该时间可Reservation quota已达上限`);
					return false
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
						let res = await this.$api.list(`labreservation`, params);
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
					await this.$api.update(`labreservation`, this.ruleForm);
				}else{
					oet = await this.$api.add(`labreservation`, this.ruleForm);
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
			async chartClick1() {
				let params = {}
				let res = await this.$api.getPublic('labreservation/group/laboratoryname', params)
				res = res.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
					xAxis.push(res[i]['laboratoryname']);
					yAxis.push(parseFloat((res[i].total)));
					pArray.push({
						value: parseFloat((res[i].total)),
						name: res[i]['laboratoryname']
					})
				}
				this.opts1 = {
					color: ["#1890FF","#91CB74","#FAC858","#EE6666","#73C0DE","#3CA272","#FC8452","#9A60B4","#ea7ccc"],
					padding: [15,15,10,5],
					enableScroll: false,
					xAxis: {
						disableGrid: true,
						rotateLabel: true,
						rotateAngle: 30
					},
					legend: {
						show: false
					},
					yAxis: {},
					extra: {
						column: {
							type: "group",
							width: 30,
							activeBgColor: "#000000",
							activeBgOpacity: 0.08
						}
					}
				}
				this.chartData1 = {
					categories: xAxis,
					series: [
						{
							data: yAxis,
							name: ''
						}
					]
				};
				this.chartType1 = true
			},
			async chartClick2() {
				let params = {}
				let res = await this.$api.getPublic('labreservation/group/laboratorytype', params)
				res = res.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
					xAxis.push(res[i]['laboratorytype']);
					yAxis.push(parseFloat((res[i].total)));
					pArray.push({
						value: parseFloat((res[i].total)),
						name: res[i]['laboratorytype']
					})
				}
				this.opts2 = {
					rotate: false,
					rotateLock: false,
					color: ["#1890FF","#91CB74","#FAC858","#EE6666","#73C0DE","#3CA272","#FC8452","#9A60B4","#ea7ccc"],
					padding: [5,5,5,5],
					dataLabel: true,
					enableScroll: false,
					legend: {
						show: true,
						position: "right",
						lineHeight: 25
					},
					extra: {
						ring: {
							ringWidth: 60,
							activeOpacity: 0.5,
							activeRadius: 10,
							offsetAngle: 0,
							labelWidth: 15,
							border: false,
							borderWidth: 3,
							borderColor: "#FFFFFF"
						}
					}
				}
				this.chartData2 = {
					series: [
						{
							data: pArray
						}
					]
				};
				this.chartType2 = true
			},
			async chartClick3() {
				let params = {}
				let res = await this.$api.getPublic('labreservation/group/appointmentdate', params)
				res = res.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
					xAxis.push(res[i]['appointmentdate']);
					yAxis.push(parseFloat((res[i].total)));
					pArray.push({
						value: parseFloat((res[i].total)),
						name: res[i]['appointmentdate']
					})
				}
				this.opts3 = {
					color: ["#1890FF","#91CB74","#FAC858","#EE6666","#73C0DE","#3CA272","#FC8452","#9A60B4","#ea7ccc"],
					padding: [15,10,0,15],
					enableScroll: false,
					legend: {
						show: false
					},
					xAxis: {
						disableGrid: true
					},
					yAxis: {
						gridType: "dash",
						dashLength: 2,
						showTitle: false
					},
					extra: {
						line: {
							type: "straight",
							width: 2,
							activeType: "hollow"
						}
					}
				}
				this.chartData3 = {
					categories: xAxis,
					series: [
						{
							data: yAxis,
							name: ''
						}
					]
				};
				this.chartType3 = true
			},
			async chartClick4() {
				let params = {}
				let res = await this.$api.getPublic('labreservation/group/department', params)
				res = res.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
					xAxis.push(res[i]['department']);
					yAxis.push(parseFloat((res[i].total)));
					pArray.push({
						value: parseFloat((res[i].total)),
						name: res[i]['department']
					})
				}
				this.opts4 = {
					color: ["#1890FF","#91CB74","#FAC858","#EE6666","#73C0DE","#3CA272","#FC8452","#9A60B4","#ea7ccc"],
					padding: [15,15,10,5],
					enableScroll: false,
					xAxis: {
						disableGrid: true,
						rotateLabel: true,
						rotateAngle: 30
					},
					legend: {
						show: false
					},
					yAxis: {},
					extra: {
						column: {
							type: "group",
							width: 30,
							activeBgColor: "#000000",
							activeBgOpacity: 0.08
						}
					}
				}
				this.chartData4 = {
					categories: xAxis,
					series: [
						{
							data: yAxis,
							name: ''
						}
					]
				};
				this.chartType4 = true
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
