  

<template>
<view class="content">
	<view :style='{"minHeight":"100%","width":"100%","padding":"0","position":"relative","background":"#ECECEC","height":"auto"}' v-if="showType==1">
		<form :style='{"width":"100%","padding":"24rpx","background":"none","display":"block","height":"auto"}' class="app-update-pv">
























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
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Qty</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.quantity" v-model="ruleForm.quantity" placeholder="Qty" type="number" @input="(e)=>numberChange(e,'quantity')"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="" @tap="coverTap">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Cover</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.cover" :src="baseUrl+ruleForm.cover.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Storage location</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.storagelocation" v-model="ruleForm.storagelocation" placeholder="Storage location"  type="text"></input>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Model</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"80rpx"}' :disabled="ro.model" v-model="ruleForm.model" placeholder="Model"  type="text"></input>
			</view>
            
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Suitable experiments</view>
				<textarea :style='{"border":"0","padding":"24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"240rpx"}' v-model="ruleForm.suitableforexperimentation" placeholder="Suitable experiments" :maxlength="-1" :disabled="ro.suitableforexperimentation"></textarea>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","alignItems":"center","borderRadius":"50rpx","borderWidth":"2rpx","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"160rpx","padding":"0 20rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"rgb(114, 114, 114)","textAlign":"right"}' class="title">Summary</view>
				<textarea :style='{"border":"0","padding":"24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"28rpx","height":"240rpx"}' v-model="ruleForm.introduction" placeholder="Summary" :maxlength="-1" :disabled="ro.introduction"></textarea>
			</view>
			<view :style='{"padding":"12rpx 0","margin":"0 0 24rpx 0","borderColor":"#29828450","borderRadius":"60rpx","borderWidth":"2rpx","background":"#fff","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"100%","padding":"0 24rpx","lineHeight":"80rpx","fontSize":"28rpx","color":"#333","fontWeight":"500"}' class="title">Instructions</view>
				<xia-editor ref="instructionsforuse" :style='{"minHeight":"300rpx","border":"0px solid #efefef","padding":"12rpx 24rpx 24rpx 24rpx","borderRadius":"0 0 60rpx 60rpx","borderWidth":"2rpx 0 0 0","width":"100%","height":"auto"}' v-model="ruleForm.instructionsforuse" placeholder="Instructions" @editorChange="instructionsforuseChange"></xia-editor>
			</view>
			
			<view :style='{"width":"100%","padding":"0","flexDirection":"column","justifyContent":"center","display":"flex","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0px","margin":"0","color":"rgb(255, 255, 255)","borderRadius":"50rpx","background":"linear-gradient(117.51deg, rgb(55, 150, 153) 4.058%,rgb(119, 230, 232) 98.305%)","width":"100%","lineHeight":"80rpx","fontSize":"28rpx","height":"80rpx"}' @tap="onSubmitTap(null)" class="bg-red">Submit</button>
			</view>
		</form>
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
				equipmentnumber: '',
				devicename: '',
				equipmentclassification: '',
				quantity: '',
				cover: '',
				storagelocation: '',
				model: '',
				suitableforexperimentation: '',
				instructionsforuse: '',
				introduction: '',
				onshelves: Number('1') ,
				storeupnum: '',
				},
				equipmentclassificationOptions: [],
				equipmentclassificationIndex: 0,
				// Session user
				user: {},
				ro:{
				   equipmentnumber : false,
				   devicename : false,
				   equipmentclassification : false,
				   quantity : false,
				   cover : false,
				   storagelocation : false,
				   model : false,
				   suitableforexperimentation : false,
				   instructionsforuse : false,
				   introduction : false,
				   onshelves : false,
				   storeupnum : false,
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
			let table = uni.getStorageSync("nowTable");
			// Load user context
			let res = await this.$api.session(table);
			this.user = res.data;
			
			// Storage read

			// Cross-table
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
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
					if(o=='storagelocation'){
						this.ruleForm.storagelocation = obj[o];
						this.ro.storagelocation = true;
						continue;
					}
					if(o=='model'){
						this.ruleForm.model = obj[o];
						this.ro.model = true;
						continue;
					}
					if(o=='suitableforexperimentation'){
						this.ruleForm.suitableforexperimentation = obj[o];
						this.ro.suitableforexperimentation = true;
						continue;
					}
					if(o=='instructionsforuse'){
						this.ruleForm.instructionsforuse = obj[o];
						this.ro.instructionsforuse = true;
						continue;
					}
					if(o=='introduction'){
						this.ruleForm.introduction = obj[o];
						this.ro.introduction = true;
						continue;
					}
					if(o=='onshelves'){
						this.ruleForm.onshelves = obj[o];
						this.ro.onshelves = true;
						continue;
					}
					if(o=='storeupnum'){
						this.ruleForm.storeupnum = obj[o];
						this.ro.storeupnum = true;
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
				res = await this.$api.info(`experimentalequipment`, this.ruleForm.id);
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
			instructionsforuseChange(e) {
				this.ruleForm.instructionsforuse = e
			},

			// Cascading params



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
					this.$utils.msg(`Quantity must be an integer`);
					return
				}
				if(this.ruleForm.onshelves&&(!this.$validate.isIntNumer(this.ruleForm.onshelves))){
					this.$utils.msg(`Shelf status must be an integer`);
					return
				}
				if(this.ruleForm.storeupnum&&(!this.$validate.isIntNumer(this.ruleForm.storeupnum))){
					this.$utils.msg(`Favorite count must be an integer`);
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
						let res = await this.$api.list(`experimentalequipment`, params);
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
					await this.$api.update(`experimentalequipment`, this.ruleForm);
				}else{
					oet = await this.$api.add(`experimentalequipment`, this.ruleForm);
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
