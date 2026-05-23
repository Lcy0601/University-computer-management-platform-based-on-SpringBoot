
<template>
<view>
<mescroll-uni @init="mescrollInit" :up="upOption" :down="downOption" @down="downCallback" @up="upCallback" @scroll="scrollChange">
	<view class="content">
		<view class="container" :style='{"width":"100%","padding":"0","position":"relative","background":"#fff","height":"100%"}'>
			<swiper :style='{"width":"100%","background":"#fff","height":"360rpx"}' class="swiper" :indicator-dots='false' :autoplay='false' :circular='false' indicator-active-color='#000000' indicator-color='rgba(0, 0, 0, .3)' :duration='500' :interval='5000' :vertical='false'>
				<swiper-item :style='{"width":"100%","background":"#fff","height":"360rpx"}' v-for="(swiper,index) in swiperList" :key="index">
					<img :style='{"width":"100%","objectFit":"cover","display":"block","height":"360rpx"}' v-if="swiper.substring(0,4)=='http'" :src="swiper" @tap="imgView(swiper)">
					<img :style='{"width":"100%","objectFit":"cover","display":"block","height":"360rpx"}' v-else :src="baseUrl+swiper" @tap="imgView(baseUrl+swiper)">
				</swiper-item>
			</swiper>
			<view :style='{"width":"100%","padding":"20rpx","flexWrap":"wrap","background":"#fff","display":"flex","height":"auto"}' class="detail-content">

				<view :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="detail-list-item title">
					<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}' class="lable">Device name：</view>
					<view :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' class="text" >{{detail.devicename}}</view>
				</view>
				<view :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="detail-list-item title">
					<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}' class="lable">Model：</view>
					<view :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' class="text" >{{detail.model}}</view>
				</view>

				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Reservation No.：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.reservationnumber}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Equipment No.：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.equipmentnumber}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Equipment category：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.equipmentclassification}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Borrow quantity：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.quantity}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Borrow time：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.borrowtime}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Student ID：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.studentid}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Student name：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.studentname}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Department：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.department}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Mobile: </view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.mobilephonenumber}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Return status：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{ returnstatusDisplayLabel }}</view>
				</view>



				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Purpose：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}'>{{detail.purpose}}</view>
				</view>

				<view v-if="userid" class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Review status：</view>
					<view v-if="detail.sfsh=='是'" class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}'>Approved</view>
					<view v-if="detail.sfsh=='否'" class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}'>Rejected</view>
					<view v-if="detail.sfsh=='待审核'" class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}'>Pending</view>
				</view>
				<view v-if="userid" class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Review reply</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}'>{{detail.shhf}}</view>
				</view>




				<view class="bottom-content bg-white tabbar border shop" :style='{"padding":"10rpx 24rpx","flexWrap":"wrap","background":"#fff","display":"flex","gap":"20rpx","width":"100%","justifyContent":"center","height":"auto","order":"101"}'>

					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="userid&&isAuth('equipmentreservation','归还')" @tap="onAcrossTap('equipmentreturn','是','','returnstatus','已归还',returnstatusReturnedCn)" class="cu-btn bg-brown round shadow-blur" >Return</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="!userid&&isAuthFront('equipmentreservation','归还')" @tap="onAcrossTap('equipmentreturn','是','','returnstatus','已归还',returnstatusReturnedCn)" class="cu-btn bg-brown round shadow-blur" >Return</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="userid&&isAuth('equipmentreservation','取消')" @tap="onAcrossTap('canceldevicereservation','是','','returnstatus','已归还不能取消',returnstatusReturnedCn)" class="cu-btn bg-brown round shadow-blur" >Cancel</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="!userid&&isAuthFront('equipmentreservation','取消')" @tap="onAcrossTap('canceldevicereservation','是','','returnstatus','已归还不能取消',returnstatusReturnedCn)" class="cu-btn bg-brown round shadow-blur" >Cancel</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="userid&&isAuth('equipmentreservation','审核')" @tap="onSHTap">Review</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="!userid&&isAuthFront('equipmentreservation','审核')" @tap="onSHTap">Review</button>
				</view>
			</view>
		</view>
		<!-- Confirm dialog -->
		<uni-popup class="popup-content" ref="popup" type="center">
			<form class="popup-form" style="background: #fff;width: 300px;display: block;border-radius: 10px;padding: 20px;text-align: center;">
				<view class=" margin-top" style="border: 1px solid #666;line-height: 30px;border-radius: 5px;margin-bottom: 10px">
					<picker @change="sfshChange" :value="sfshIndex" :range="sfshOptions">
						<view class="uni-input">{{detail.sfsh?detail.sfsh:'Select review outcome'}}</view>
					</picker>
				</view>
				<view class="" style="border: 1px solid #666;border-radius: 5px;margin-bottom: 10px;text-align: left;padding: 10px">
					<!-- <view class="title">Review reply</view> -->
					<textarea style="width: 200px;" v-model="detail.shhf" placeholder="Review reply"></textarea>
					<!-- <input v-model="douyinId" placeholder="Review reply" name="input"></input> -->
				</view>
				<view class="btn-content">
					<button style="margin: 0 10px" @tap="onCloseWinTap" class="cu-btn bg-cyan">Cancel</button>
					<button style="margin: 0 10px" @tap="onFinishTap" class="cu-btn bg-red">Confirm</button>
				</view>
			</form>
		</uni-popup>
	</view>
</mescroll-uni>
</view>
</template>

<script>
	export default {
		data() {
			return {
				btnColor: ['#409eff','#67c23a','#909399','#e6a23c','#f56c6c','#356c6c','#351c6c','#f093a9','#a7c23a','#104eff','#10441f','#a21233','#503319'],
				id: '',
				userid: '',
				detail: {},
				swiperList: [],
				commentList: [],
				mescroll: null, // mescroll instance
				downOption: {
					auto: false // auto-run pull-down callback after init (default true)
				},
				upOption: {
					noMoreSize: 3, //When the list is empty, total items should exceed half a page before showing end-of-list (default 5).
					textNoMore: '~ No more ~',
					onScroll: true,
					toTop: true
				},
				hasNext: true,
				user: {},
				sfshIndex: -1,
				sfshOptions: ['待审核','通过','不通过'],
				returnstatusReturnedCn: '已归还',
				count: 0,
				timer: null,
				title:'',
				scrollTop: 0,
			}
		},
		components: {
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
			returnstatusDisplayLabel() {
				const map = { '已归还': 'Returned', '待归还': 'Pending return' };
				const v = this.detail.returnstatus;
				return v ? (map[v] || v) : '';
			},
			username() {
				return uni.getStorageSync("nickname")
			},
		},
		async onLoad(options) {
			// #ifdef APP-PLUS
			let page = getCurrentPages()
			this.href = this.baseUrl + 'front/h5/#/' + page[page.length - 1].route
			// #endif
			let table = uni.getStorageSync("nowTable");
			// Load user context
			let res = await this.$api.session(table);
			this.user = res.data;
			this.id = options.id;
			if(options.userid) {
				this.userid = options.userid;
			}
			// Render data
			this.init();
		},
		// #ifdef MP-WEIXIN
		onShareAppMessage(){
			var obj = {
				title: this.title,
				imageUrl: this.swiperList[0]?this.baseUrl + this.swiperList[0]: ''
			}
			return obj
		},
		// #endif
		onUnload() {
			if(this.timer) {
				clearInterval(this.timer);
			}
		},
		async onShow(options) {
			let table = uni.getStorageSync("nowTable");
			// Load user context
			let res = await this.$api.session(table);
			this.user = res.data;
			this.btnColor = this.btnColor.sort(()=> {
				return (0.5-Math.random());
			});
			let crossCleanType = uni.getStorageSync('crossCleanType')
			if(crossCleanType) {
				uni.removeStorageSync('crossCleanType')
				res = await this.$api.info('equipmentreservation', this.id);
				let reg=new RegExp('http://localhost:8080/shiyanshi88x6c3gh/upload','g')// global replace flag
				this.detail = res.data;
				this.title = this.detail.devicename
			}
		},
		destroyed: function() {
			//window.clearInterval(this.inter);
		},
		methods: {
			scrollChange(e){
				this.scrollTop = e.scrollTop
			},
			scrollTopClick(){
				uni.pageScrollTo({
					scrollTop: 0
				})
			},
			imgView(url){
				let arr = []
				for(let x in this.swiperList){
					arr.push(this.swiperList[x].substr(0,4)=='http'?this.swiperList[x]:this.baseUrl + this.swiperList[x])
				}
				uni.previewImage({
					current: url,
					urls: arr
				})
			},
			// Call phone
			callClick(row){
				uni.makePhoneCall({
					phoneNumber: row
				})
			},
			// Pay
			onPayTap(){
				let that = this
				if(!this.user){
					this.$utils.msg("Please sign in first")
					setTimeout(()=>{
						that.$utils.jump('../login/login')
					},1500)
					return false
				}
				if(this.detail.sfsh!='是') {
					this.$utils.msg("Please proceed after approval.");
					return
				}
				uni.setStorageSync('paytable','equipmentreservation');
				uni.setStorageSync('payObject',this.detail);
				this.$utils.jump('../pay-confirm/pay-confirm?type=1')
			},
			onDetailTap(item) {
				uni.setStorageSync("useridTag",this.userid);
				this.$utils.jump(`./detail?id=${item.id}&userid=`+this.userid)
			},
			// Cross-table
			async onAcrossTap(tableName,crossOptAudit,crossOptPay,statusColumnName,tips,statusColumnValue,type=1){
				let that = this
				if(!this.user){
					this.$utils.msg("Please sign in first")
					setTimeout(()=>{
						that.$utils.jump('../login/login')
					},1500)
					return false
				}
				if(crossOptAudit=='是'&&this.detail.sfsh!='是') {
					this.$utils.msg("Please proceed after approval.");
					return
				}
				uni.setStorageSync('crossTable','equipmentreservation');
				uni.setStorageSync(`crossObj`, this.detail);
				uni.setStorageSync(`statusColumnName`, statusColumnName);
				uni.setStorageSync(`statusColumnValue`, statusColumnValue);
				uni.setStorageSync(`tips`, tips);
				if(statusColumnName!=''&&!statusColumnName.startsWith("[")) {
					var obj = uni.getStorageSync('crossObj');
					for (var o in obj){
						if(o==statusColumnName && obj[o]==statusColumnValue){
							this.$utils.msg(tips);
							return
						}
					}
				}
				this.$utils.jump(`../${tableName}/add-or-update?cross=true`);
			},
			// Load detail
			async init(type=1){
				if(this.timer) {
					clearInterval(this.timer);
				}
				let res = await this.$api.info('equipmentreservation', this.id);
				let reg=new RegExp('http://localhost:8080/shiyanshi88x6c3gh/upload','g')// global replace flag
				this.detail = res.data;

				this.title = this.detail.devicename





				// Carousel images
				this.swiperList = this.detail.cover ? this.detail.cover.split(",") : [];
				











				if(type==2){
					this.detail.discussnum++
					await this.$api.update('equipmentreservation',this.detail)
				}
			},
			// mescroll init callback
			mescrollInit(mescroll) {
				this.mescroll = mescroll;
			},

			/* Pull-down refresh */
			downCallback(mescroll) {
				this.hasNext = true
				mescroll.resetUpScroll()
			},

			/* Pull-up load: page num starts at 1, size rows per page */
			async upCallback(mescroll) {
				mescroll.endSuccess(mescroll.size, this.hasNext);

			},



			onChatTap() {
				this.$utils.jump('../chat/chat')
			},
			// Download
			download(url ){
				if(!url){
					return false
				}
				let _this = this;
				url=_this.$base.url +  url;
				uni.downloadFile({
					url: url,
					success: (res) => {
						if (res.statusCode === 200) {
							_this.$utils.msg('Download completed');
							// #ifdef H5
							 window.open(url);
							// #endif
							// #ifndef H5
							uni.saveFile({
								tempFilePath: res.tempFilePath, // temp path
								success: function(obj) {
									uni.showToast({
										icon: 'success',
										mask: true,
										title: 'Download completed' , 
										duration: 2000,
									});
									setTimeout(() => {
										console.log('obj.savedFilePath',obj.savedFilePath);
										var filePath = obj.savedFilePath;
										uni.openDocument({ // Open document in new page
											filePath: filePath,
											showMenu: true,
											success: function(res) {
												console.log('Document opened');
											}
										});
									}, 2000)
								}
							});
							// #endif
						}
					}
				});
			},
			//
			onCartTabTap() {
				this.$utils.tab('../shop-cart/shop-cart')
			},
			onSHTap() {
				if(this.detail.sfsh=='是'||this.detail.sfsh=='否') {
					this.$utils.msg('Review is finalized.');
					return;
				}
				this.$refs.popup.open()
			},
			// Complete review
			async onFinishTap() {
				if(!this.detail.sfsh){
					this.$utils.msg('Select review status');
					return
				}
				if(!this.detail.shhf){
					this.$utils.msg('Please enter the review reply.');
					return
				}
				if(this.detail.sfsh=="Approved"){
					this.detail.sfsh = '是'
				}
				if(this.detail.sfsh=="Rejected"){
					this.detail.sfsh = '否'
				}
				if(this.detail.sfsh=="待审核"){
					this.detail.sfsh = '待审核'
				}
				if(this.detail.sfsh=='是') {
					let ott = await this.$api.postPublic('updateColumn/experimentalequipment/2',{
						csuUpdateColumn: 'quantity',
						csuUpdateColumnValue: '-' + this.detail.quantity,
						csuConditionColumn: 'equipmentnumber',
						csuConditionColumnValue: this.detail.equipmentnumber
					})
					if(ott.code!=0) {
						that.$utils.msg('Stock不足');
						return false
					}
				}
				await this.$api.update('equipmentreservation', this.detail);
				if(this.detail.sfsh!="待审核"){
					let rs = await this.$api.query('student',{
						studentid: this.detail.studentid
					})
					if(rs.data.email) {
						await this.$api.getPublic('student/sendemail/content',{
							email: rs.data.email,
							title: 'Equipment reservation',
							content: `Your equipment reservation request ${this.detail.sfsh=='是'?'was approved':'was rejected'}`,
						})
					}
					await this.$api.add('popupremind',{
						userid: rs.data.id,
						title: 'Equipment reservation',
						type: '个人',
						brief: this.detail.sfsh=='是'?'was approved':'was rejected',
						content: `Your equipment reservation request ${this.detail.sfsh=='是'?'was approved':'was rejected'}`,
						remindtime: this.$utils.getCurDateTime(),
					})
				}
				this.$utils.msg('Review submitted.');
				this.$refs.popup.close();
			},
			// Close
			onCloseWinTap() {
				this.$refs.popup.close()
			},
			sfshChange(e){
				this.sfshIndex = e.target.value
				this.detail.sfsh = this.sfshOptions[this.sfshIndex]
				this.$forceUpdate()
			},

		}
	}
</script>

<style lang="scss">
	page {
	  --animate-duration: 1s;
	  --animate-delay: 1s;
	  --animate-repeat: 1;
	}
	
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
	
	.seat-list {
		display: flex;
		align-items: center;
		flex-wrap: wrap;
		background: #FFFFFF;
		margin: 20upx;
		border-radius: 20upx;
		padding: 20upx;
		font-size: 30upx;
		.seat-item {
			width: 33.33%;
			display: flex;
			align-items: center;
			flex-direction: column;
			margin-bottom: 20upx;
	
			.seat-icon {
				width: 50upx;
				height: 50upx;
				margin-bottom: 10upx;
			}
		}
	}
	
	audio {
		display: flex;
		flex-direction: column;
	}
	
	.audio .uni-audio-default {
		width: inherit !important;
	}
	

</style>
