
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
				<view :style='{"margin":"0","borderColor":"#ccc","flexWrap":"wrap","borderWidth":"0","display":"flex","width":"100%","borderStyle":"solid","justifyContent":"space-between","height":"auto"}' class="detail-list-item price">
					<view :style='{"display":"flex"}' v-if="storeupFlag==1" @click="shoucang">
						<text class="icon iconfont icon-shoucang11" :style='{"margin":"0 4rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"#666"}'></text>
						<text :style='{"color":"#fff","lineHeight":"80rpx","fontSize":"28rpx"}'>Saved</text>
					</view>
					<view :style='{"padding":"0 20rpx 0 0","borderRadius":"0 10rpx 0 0","background":"rgb(41, 130, 132)","flex":"auto","justifyContent":"flex-end","display":"flex"}' v-if="storeupFlag==0" @click="shoucang">
						<text class="icon iconfont icon-shoucang11" :style='{"margin":"0 4rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","color":"#fff"}'></text>
						<text :style='{"color":"#fff","lineHeight":"80rpx","fontSize":"28rpx"}'>Favorite</text>
					</view>
				</view>

				<view :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="detail-list-item title">
					<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}' class="lable">Device name：</view>
					<view :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' class="text" >{{detail.devicename}}</view>
				</view>
				<view :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="detail-list-item title">
					<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}' class="lable">Model：</view>
					<view :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' class="text" >{{detail.model}}</view>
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
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Qty：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.quantity}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Storage location:</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.storagelocation}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Favorites: </view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}' >{{detail.storeupnum}}</view>
				</view>



				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Suitable experiments:</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}'>{{detail.suitableforexperimentation}}</view>
				</view>
				<view class="detail-list-item" :style='{"margin":"0","borderColor":"#ccc","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Summary：</view>
					<view class="text" :style='{"padding":"0px","margin":"0px","lineHeight":"48rpx","fontSize":"28rpx","color":"#333333"}'>{{detail.introduction}}</view>
				</view>


				<view class="detail-list-item rich" :style='{"margin":"0","borderColor":"#ccc","borderRadius":"10rpx","borderWidth":"0","background":"#fff","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}'>
					<view class="lable" :style='{"padding":"0 20rpx 0 10rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"48rpx","fontSize":"28rpx"}'>Instructions:</view>
					<view class="rich-text" :style='{"padding":"0px 24rpx 24rpx 0","margin":"0","lineHeight":"48rpx"}'>
						<rich-text :nodes="detail.instructionsforuse"></rich-text>
					</view>
				</view>



				<view class="bottom-content bg-white tabbar border shop" :style='{"padding":"10rpx 24rpx","flexWrap":"wrap","background":"#fff","display":"flex","gap":"20rpx","width":"100%","justifyContent":"center","height":"auto","order":"101"}'>

					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="userid&&isAuth('experimentalequipment','预约')" @tap="onAcrossTap('equipmentreservation','','','','')" class="cu-btn bg-brown round shadow-blur" >Reserve</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="!userid&&isAuthFront('experimentalequipment','预约')" @tap="onAcrossTap('equipmentreservation','','','','')" class="cu-btn bg-brown round shadow-blur" >Reserve</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="userid&&isAuth('experimentalequipment','报废')" @tap="onAcrossTap('scrapapplication','','','','')" class="cu-btn bg-brown round shadow-blur" >Scrap</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="!userid&&isAuthFront('experimentalequipment','报废')" @tap="onAcrossTap('scrapapplication','','','','')" class="cu-btn bg-brown round shadow-blur" >Scrap</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="userid&&isAuth('experimentalequipment','维护')" @tap="onAcrossTap('maintenancerecord','','','','')" class="cu-btn bg-brown round shadow-blur" >Maintain</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="!userid&&isAuthFront('experimentalequipment','维护')" @tap="onAcrossTap('maintenancerecord','','','','')" class="cu-btn bg-brown round shadow-blur" >Maintain</button>
					<button :style='{"border":"0","padding":"0 20rpx","margin":"0","alignItems":"center","color":"#298284","display":"flex","justifyContent":"center","outline":"none","borderRadius":"8rpx","background":"#29828430","width":"31%","fontSize":"28rpx","height":"80rpx"}' v-if="userid" @tap="onshelvesClick">
						{{detail.onshelves==1?'Delist':'List'}}
					</button>
				</view>
			</view>
		</view>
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
				storeupFlag: 0,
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
			this.getStoreup();
			let crossCleanType = uni.getStorageSync('crossCleanType')
			if(crossCleanType) {
				uni.removeStorageSync('crossCleanType')
				res = await this.$api.info('experimentalequipment', this.id);
				let reg=new RegExp('http://localhost:8080/shiyanshi88x6c3gh/upload','g')// global replace flag
				if(res.data.instructionsforuse){
					res.data.instructionsforuse = res.data.instructionsforuse.replace(reg, this.$base.url + 'upload').replace(/<img/g,'<img style="width: 100%;"');
				}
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
				uni.setStorageSync('paytable','experimentalequipment');
				uni.setStorageSync('payObject',this.detail);
				this.$utils.jump('../pay-confirm/pay-confirm?type=1')
			},
			onDetailTap(item) {
				uni.setStorageSync("useridTag",this.userid);
				this.$utils.jump(`./detail?id=${item.id}&userid=`+this.userid)
			},
			// Favorite toggle
			async getStoreup() {
				if(!this.user){
					return false
				}
				let params = {
					page: 1,
					limit: 1,
					refid : this.id,
					tablename : 'experimentalequipment',
					userid: this.user.id,
					type: '1',
				}
				let res = await this.$api.list(`storeup`, params);
				this.storeupFlag = res.data.list.length;
			},
			async shoucang(){
				let that = this
				if(!this.user){
					this.$utils.msg("Please sign in first")
					setTimeout(()=>{
						that.$utils.jump('../login/login')
					},1500)
					return false
				}
				let _this = this;
				let params = {
					page: 1,
					limit: 1,
					refid : _this.detail.id,
					tablename : 'experimentalequipment',
					userid: _this.user.id,
					type: '1',
				}
				let res = await _this.$api.list(`storeup`, params);
				if (res.data.list.length == 1) {
					let storeupId = res.data.list[0].id;
					uni.showModal({
						title: 'Notice',
						content: 'Remove from favorites?',
						cancelText: 'cancel',
						confirmText: 'ok',
						success: async function(res) {
							if (res.confirm) {
								_this.detail.storeupnum--
								await _this.$api.update('experimentalequipment',_this.detail)
								await _this.$api.del('storeup', JSON.stringify([storeupId]));
								_this.$utils.msg('Canceled');
								_this.getStoreup();
							}
						}
					});
					return;
				}
				uni.showModal({
					title: 'Notice',
					content: 'Add to favorites?',
					cancelText: 'cancel',
					confirmText: 'ok',
					success: async function(res) {
						if (res.confirm) {
							await _this.$api.add('storeup', {
								userid: _this.user.id,
								name: _this.detail.devicename,
								picture: _this.swiperList[0],
								refid: _this.detail.id,
								tablename: 'experimentalequipment',
								type: '1'
							});
							_this.detail.storeupnum++
							await _this.$api.update('experimentalequipment',_this.detail)
							_this.$utils.msg('Saved to favorites');
							_this.getStoreup();
						}
					}
				});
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
				uni.setStorageSync('crossTable','experimentalequipment');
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
				let res = await this.$api.info('experimentalequipment', this.id);
				let reg=new RegExp('http://localhost:8080/shiyanshi88x6c3gh/upload','g')// global replace flag
				if(res.data.instructionsforuse){
					res.data.instructionsforuse = res.data.instructionsforuse.replace(reg, this.$base.url + 'upload').replace(/<img/g,'<img style="width: 100%;"');
				}
				this.detail = res.data;

				this.title = this.detail.devicename




				// Carousel images
				this.swiperList = this.detail.cover ? this.detail.cover.split(",") : [];
				





				// Rich-text image styles
				if(this.detail.instructionsforuse) {
					this.detail.instructionsforuse = this.detail.instructionsforuse.replace(reg, this.$base.url + 'upload').replace(/<img/g,'<img style="width: 100%;"');
				}
				



				if(type==2){
					this.detail.discussnum++
					await this.$api.update('experimentalequipment',this.detail)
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

			onshelvesClick() {
				var that = this;
				uni.showModal({
					title: 'Notice',
					content: `Confirm ${that.detail.onshelves==1?'delisting':'listing'} this equipment?`,
					cancelText: 'cancel',
					confirmText: 'ok',
					success: async function(res) {
						if (res.confirm) {
							that.detail.onshelves = (that.detail.onshelves==1?0:1)
							await that.$api.update('experimentalequipment',that.detail)
							that.$utils.msg(that.detail.onshelves==1?'Listed successfully.':'Delisted successfully.');
						}
					}
				});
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
