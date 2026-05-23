  <template>
	<mescroll-uni @init="mescrollInit" :up="upOption" :down="downOption" @down="downCallback" @up="upCallback" @scroll="scrollChange">
		<view class="content">
			<view :style='{"minHeight":"100vh","width":"100%","padding":"20rpx 20rpx 200rpx 20rpx","position":"relative","background":"#fff","height":"auto"}'>
				<view class="cu-bar bg-white search" :style='{"width":"100%","padding":"20rpx 24rpx","background":"none","display":"flex","height":"auto"}'>
					<view  :style='{"margin":"0 12rpx","flex":"1","position":"relative"}' class="search-form round">
						<text class="icon iconfont icon-fangdajing07" :style='{"color":"rgb(153, 153, 153)","left":"0px","textAlign":"center","width":"80rpx","fontSize":"40rpx","lineHeight":"80rpx","position":"absolute","right":"0px"}'></text>
						<input placeholder-style="color: #999" :style='{"border":"2rpx solid #29828450","padding":"12rpx 20rpx 12rpx 80rpx","color":"#333","borderRadius":"40rpx","background":"#fff","width":"100%","lineHeight":"56rpx","fontSize":"28rpx","height":"80rpx"}' v-model="searchForm.laboratoryname" type="text" placeholder="Laboratory name" ></input>
					</view>
					<button :style='{"border":"0","padding":"0px","margin":"0","color":"#fff","borderRadius":"40rpx","background":"linear-gradient(45deg, #37969b 0%,#77e6e6 100%)","width":"136rpx","lineHeight":"80rpx","fontSize":"28rpx","height":"80rpx"}' @tap="search" class="cu-btn shadow-blur round">Search</button>
				</view>
			

				<view :style='{"padding":"30rpx 40rpx 20rpx 40rpx","margin":"0px 0 0 0","borderRadius":"40rpx 40rpx 0 0","flexWrap":"wrap","background":"linear-gradient(180deg, #298284,#99cccd 100%)","display":"flex","gap":"20rpx","justifyContent":"center"}'>
					<view @click="sortClick('addtime')" :style='{"border":"0","padding":"0 12rpx","margin":"0 8rpx 0 0","outline":"0","borderRadius":"8rpx","display":"flex"}'>
						<text :style='{"color":"#333","lineHeight":"48rpx","fontSize":"24rpx"}'>By date</text>
						<text v-if="listSort!='addtime'" class="icon iconfont icon-shijian18" :style='{"margin":"0 4rpx 0 0","lineHeight":"48rpx","fontSize":"24rpx","color":"#333"}'></text>
						<text v-else-if="listSort=='addtime'&&listOrder=='asc'" class="icon iconfont icon-shijian18" :style='{"margin":"0 4rpx 0 0","lineHeight":"48rpx","fontSize":"24rpx","color":"#333"}'></text>
						<text v-else-if="listSort=='addtime'&&listOrder=='desc'" class="icon iconfont icon-shijian18" :style='{"margin":"0 4rpx 0 0","lineHeight":"48rpx","fontSize":"24rpx","color":"#333"}'></text>
					</view>
				</view>
				<view :style='{"width":"100%","background":"#fff","height":"auto"}'>
					<!-- Style 1 -->
					<view class="uni-product-list" :style='{"padding":"0","margin":"40rpx 0 0","flexWrap":"wrap","display":"flex","width":"100%","justifyContent":"space-between","height":"auto"}'>
						<view @tap="onDetailTap(product)" class="uni-product" :style='{"boxShadow":"none","margin":"0 0 20rpx","backgroundColor":"#fff","flexWrap":"wrap","display":"flex","width":"48%","height":"auto"}' v-for="(product,index) in list" :key="index">
							<view class="uni-product-title" :style='{"padding":"4rpx 20rpx 4rpx 20rpx","overflow":"hidden","whiteSpace":"nowrap","color":"#333","width":"100%","lineHeight":"1.4","fontSize":"28rpx","textOverflow":"ellipsis"}'>{{product.laboratoryname}}</view>
							<image :style='{"padding":"0","margin":"0","objectFit":"cover","display":"block","width":"100%","height":"300rpx","order":"-1"}' mode="aspectFill" class="uni-product-image" v-if="preHttp(product.picture)" :src="product.picture.split(',')[0]"></image>
							<image :style='{"padding":"0","margin":"0","objectFit":"cover","display":"block","width":"100%","height":"300rpx","order":"-1"}' mode="aspectFill" class="uni-product-image" v-else :src="product.picture?baseUrl+product.picture.split(',')[0]:''"></image>

							<view :style='{"padding":"0 20rpx"}'>
								<text class="icon iconfont icon-shijian21" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"24rpx","color":"#666"}'></text>
								<text :style='{"color":"#666","lineHeight":"1.5","fontSize":"24rpx"}'>{{product.addtime.split(' ')[0].replace(/\-/g,'-')}}</text>
							</view>
							<view :style='{"padding":"0 20rpx"}'>
								<text class="icon iconfont icon-geren16" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"24rpx","color":"#666"}'></text>
								<text :style='{"color":"#666","lineHeight":"1.5","fontSize":"24rpx"}'>{{product.studentid}}</text>
							</view>
							<!-- #ifdef MP-WEIXIN -->
							<view :style='{"width":"100%","padding":"8rpx 20rpx","justifyContent":"space-between","display":"flex","height":"auto"}'>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('labreservation','修改')) || (!userid && isAuthFront('labreservation','修改'))" @tap.stop.proevent="onUpdate" :data-row="product">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}' class="cuIcon-edit"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}'>Edit</text>
								</view>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('labreservation','删除')) || (!userid && isAuthFront('labreservation','删除'))" @tap.stop.proevent="onDelete" :data-row="product">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}' class="cuIcon-delete"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}'>Delete</text>
								</view>
							</view>
							<!-- #endif -->
							<!-- #ifndef MP-WEIXIN -->
							<view :style='{"width":"100%","padding":"8rpx 20rpx","justifyContent":"space-between","display":"flex","height":"auto"}'>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('labreservation','修改')) || (!userid && isAuthFront('labreservation','修改'))" @tap.stop.proevent="onUpdateTap(product)">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}' class="cuIcon-edit"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}'>Edit</text>
								</view>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('labreservation','删除')) || (!userid && isAuthFront('labreservation','删除'))" @tap.stop.proevent="onDeleteTap(product.id)">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}' class="cuIcon-delete"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}'>Delete</text>
								</view>
							</view>
							<!-- #endif -->
						</view>
					</view>
			
			
			


			
			
			
			
				</view>
				<button :style='{"border":"0","margin":"20rpx 0 0 10rpx","color":"#fff","alignItems":"center","display":"flex","right":"20rpx","justifyContent":"center","outline":"none","borderRadius":"80rpx","top":"160rpx","background":"#F49843","width":"80rpx","lineHeight":"80rpx","fontSize":"28rpx","position":"absolute","height":"80rpx","zIndex":"999"}' class="add-btn" @click="screenBoxShow=true">Filter</button>
				<button :style='{"border":"0","margin":"20rpx 0 0 10rpx","whiteSpace":"nowrap","color":"#fff","alignItems":"center","display":"flex","justifyContent":"center","outline":"none","borderRadius":"80rpx","top":"160rpx","left":"10rpx","background":"#F49843","width":"80rpx","lineHeight":"80rpx","fontSize":"28rpx","position":"absolute","height":"80rpx","zIndex":"99"}' v-if="userid && isAuth('labreservation','新增')" class="add-btn" @click="onAddTap()">Add</button>
				<button :style='{"border":"0","margin":"20rpx 0 0 10rpx","whiteSpace":"nowrap","color":"#fff","alignItems":"center","display":"flex","justifyContent":"center","outline":"none","borderRadius":"80rpx","top":"160rpx","left":"10rpx","background":"#F49843","width":"80rpx","lineHeight":"80rpx","fontSize":"28rpx","position":"absolute","height":"80rpx","zIndex":"99"}' v-if="!userid && isAuthFront('labreservation','新增')" class="add-btn" @click="onAddTap()">Add</button>
				<button :style='{"border":"0","margin":"20rpx 0 0 10rpx","color":"#ffffff","alignItems":"center","bottom":"120rpx","display":"flex","justifyContent":"center","outline":"none","borderRadius":"80rpx","left":"20rpx","background":"#ffaa33","width":"80rpx","lineHeight":"80rpx","fontSize":"28rpx","position":"absolute","height":"80rpx","zIndex":"99"}' v-if="staticType" class="statics-btn" @click="staticClick()">
					统
				</button>
				<view :style='{"top":"0","left":"0","background":"#00000010","width":"100%","position":"absolute","height":"100%","zIndex":"665"}' v-if="screenBoxShow" @click="screenBoxShow=false"></view>
				<view class="screenBox" :class="screenBoxShow?'screenBoxActive':''">
					<view  :style='{"width":"100%","padding":"0","flexDirection":"column","display":"flex"}'>
						<view :style='{"width":"auto","padding":"0 0 20rpx 0","fontSize":"24rpx","color":"#666"}'>Laboratory type</view>
						<input :style='{"border":"2rpx solid #dddddd","padding":"0 20rpx 0 20rpx","borderRadius":"4rpx","background":"#fff","display":"block","width":"100%","height":"80rpx"}' placeholder="Enter Laboratory type" v-model="searchForm.laboratorytype">
					</view>
					<view v-if="queryChange(['管理员'])" :style='{"width":"100%","padding":"0","flexDirection":"column","display":"flex"}'>
						<view :style='{"width":"auto","padding":"0 0 20rpx 0","fontSize":"24rpx","color":"#666"}'>Student name</view>
						<input :style='{"border":"2rpx solid #dddddd","padding":"0 20rpx 0 20rpx","borderRadius":"4rpx","background":"#fff","display":"block","width":"100%","height":"80rpx"}' placeholder="Enter student name" v-model="searchForm.studentname">
					</view>
					<view  :style='{"width":"100%","padding":"20rpx 0 20rpx 0","margin":"20rpx 0 0"}'>
						<view :style='{"width":"auto","padding":"0 0 20rpx 0","fontSize":"24rpx","color":"#666"}'>Appointment time</view>
						<view :style='{"width":"100%","alignItems":"center","flexWrap":"wrap","justifyContent":"center","display":"flex"}'>
							<input :style='{"border":"2rpx solid #dddddd","borderRadius":"4rpx","textAlign":"center","background":"#fff","width":"45%","lineHeight":"60rpx","height":"60rpx"}' v-model="searchForm.appointmentdatestart" placeholder="Appointment time开始时间" @tap="toggleTab('appointmentdatestart')"></input>
							<view :style='{"padding":"0 10rpx 0 10rpx","fontSize":"20rpx"}'>-</view>
							<input :style='{"border":"2rpx solid #dddddd","borderRadius":"4rpx","textAlign":"center","background":"#fff","width":"45%","lineHeight":"60rpx","height":"60rpx"}' v-model="searchForm.appointmentdateend" placeholder="Appointment time结束时间" @tap="toggleTab('appointmentdateend')"></input>
						</view>
					</view>
					<view  :style='{"width":"100%","padding":"80rpx 0 20rpx 0"}'>
						<view :style='{"width":"100%","padding":"0","fontSize":"24rpx","color":"#666"}'>Time slot</view>
						<view :style='{"width":"100%","flexWrap":"wrap","justifyContent":"space-around","display":"flex"}'>
							<view @click="timeperiodChange(item)" v-for="(item,index) in timeperiodOptions" :key="index" class="screenTab" :class="searchForm.timeperiod==item?'screenTabActive':''">{{item}}</view>
						</view>
					</view>
					<view :style='{"width":"100%","padding":"40rpx 0 0 0","alignItems":"center","justifyContent":"space-around","display":"flex"}'>
						<div :style='{"border":"2rpx solid #dddddd","color":"#888","textAlign":"center","background":"#EDEDED","width":"30%","lineHeight":"60rpx","height":"60rpx"}' @click="screenReset">Reset</div>
						<div :style='{"width":"30%","lineHeight":"60rpx","color":"#fff","textAlign":"center","background":"#298284","height":"60rpx"}' @click="search">Search</div>
					</view>
				</view>
			</view>
			<w-picker mode="date" step="1" :current="false" :hasSecond="false" @confirm="appointmentdatestartConfirm" ref="appointmentdatestart" themeColor="#333333"></w-picker>
			<w-picker mode="date" step="1" :current="false" :hasSecond="false" @confirm="appointmentdateendConfirm" ref="appointmentdateend" themeColor="#333333"></w-picker>
		</view>
		<!-- <view v-if="scrollTop>200" @tap="scrollTopClick" :style='{"boxShadow":"0 8rpx 16rpx rgba(0,0,0,.3)","borderRadius":"50%","textAlign":"center","bottom":"20%","background":"#ff000030","width":"60rpx","lineHeight":"60rpx","position":"fixed","right":"20rpx","height":"60rpx"}'>
			<span class="icon iconfont icon-jiantou07" :style='{"color":"#fff"}'></span>
		</view> -->
	</mescroll-uni>
</template>

<script>
	export default {
		data() {
			return {
				timeperiodOptions:[],
				btnColor: ['#409eff','#67c23a','#909399','#e6a23c','#f56c6c','#356c6c','#351c6c','#f093a9','#a7c23a','#104eff','#10441f','#a21233','#503319'],
				list: [],
				lists: [],
                userid: '',
				mescroll: null, // mescroll instance
				downOption: {
					auto: false // auto-run pull-down callback after init (default true)
				},
				upOption: {
					noMoreSize: 5, //When the list is empty, total items should exceed half a page before showing end-of-list (default 5).
					textNoMore: '~ No more ~',
					onScroll: true,
					toTop: true
				},
				hasNext: true,
				searchForm:{
					laboratoryname: '',
					laboratorytype: '',
					studentname: '',
					appointmentdatestart: '',
					appointmentdateend: '',
					timeperiod: '',
				},
				CustomBar: '0',
				listSort: 'id',
				listOrder: 'desc',
				screenBoxShow: false,
				scrollTop: 0,
				staticType: false,
				chartData1: {},
				opts1: {},
				chartData2: {},
				opts2: {},
				chartData3: {},
				opts3: {},
				chartData4: {},
				opts4: {},
			};
		},
		watch: {
		},
		mounted() {
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
			username() {
				return uni.getStorageSync("nickname")
			},
			role() {
				return uni.getStorageSync("appRole")
			},
		},
		onUnload() {
			uni.removeStorageSync("useridTag");
		},
		async onShow() {
			if(uni.getStorageSync("useridTag")==1){
				this.userid=uni.getStorageSync("useridTag");
				if(
					this.isAuth('labreservation','实验室预约次数')
					||this.isAuth('labreservation','实验室类型预约次数')
					||this.isAuth('labreservation','日实验室预约次数')
					||this.isAuth('labreservation','院系预约实验室次数')
				) {
					this.staticType = true
				}else {
					this.staticType = false
				}
				let remindRes = null
			} else {
				this.userid = "";
				if(
					this.isAuthFront('labreservation','实验室预约次数')
					||this.isAuthFront('labreservation','实验室类型预约次数')
					||this.isAuthFront('labreservation','日实验室预约次数')
					||this.isAuthFront('labreservation','院系预约实验室次数')
				) {
					this.staticType = true
				}else {
					this.staticType = false
				}
			}
			this.btnColor = this.btnColor.sort(()=> {
				return (0.5-Math.random());
			});
			this.hasNext = true
			// Reload data
			if (this.mescroll) this.mescroll.resetUpScroll()
			this.$forceUpdate()
		},
		async onLoad(options) {
			this.hasNext = true
			// Reload data
			// if (this.mescroll) this.mescroll.resetUpScroll()
			let res = {};
			this.timeperiodOptions = '8:00-10:00,10:01-12:00,12:01-14:00,14:01-16:00,16:01-18:00,18:01-20:00,20:01-22:00'.split(',')
		},
		components: {
		},
		methods: {
			queryChange(arr){
				for(let x in arr) {
					if(arr[x] == this.role) {
						return true
					}
				}
				return false
			},
			scrollChange(e){
				this.scrollTop = e.scrollTop
			},
			scrollTopClick(){
				uni.pageScrollTo({
					scrollTop: 0
				})
			},
			appointmentdatestartConfirm(e){
				this.searchForm.appointmentdatestart = e.result
				this.$forceUpdate()
			},
			appointmentdateendConfirm(e){
				this.searchForm.appointmentdateend = e.result
				this.$forceUpdate()
			},
			timeperiodChange(e){
				this.searchForm.timeperiod = e
				this.$forceUpdate()
			},
			screenReset(){
				this.searchForm = {}
				this.search()
				this.$forceUpdate()
			},
			toggleTab(e){
				this.$refs[e].show()
			},
			uGetRect(selector, all) {
				return new Promise(resolve => {
					uni.createSelectorQuery()
					.in(this)
					[all ? 'selectAll' : 'select'](selector)
					.boundingClientRect(rect => {
						if (all && Array.isArray(rect) && rect.length) {
							resolve(rect);
						}
						if (!all && rect) {
							resolve(rect);
						}
					})
					.exec();
				});
			},
			cloneData(data) {
				return JSON.parse(JSON.stringify(data));
			},
			sortClick(type){
				if(this.listSort==type){
					if(this.listOrder == 'desc'){
						this.listOrder = 'asc'
					}else{
						this.listOrder = 'desc'
					}
				}else{
					this.listSort = type
					this.listOrder = 'desc'
				}
				this.search()
			},
            priceChange(price) {
                return Number(price).toFixed(2);
            },
            preHttp(str) {
                return str && str.substr(0,4)=='http';
            },
			// Category filter
			// mescroll init callback
			mescrollInit(mescroll) {
				this.mescroll = mescroll;
			},
			/* Pull-down refresh */
			downCallback(mescroll) {
				this.hasNext = true
				// Reset page number to 1
				mescroll.resetUpScroll()
			},
			/* Pull-up load: page num starts at 1, size rows per page */
			async upCallback(mescroll) {
				let params = {
					page: mescroll.num,
					limit: mescroll.size,
				}
				params['sort'] = this.listSort;
				params['order'] = this.listOrder;

				if(this.searchForm.laboratoryname){
					params['laboratoryname'] = '%' + this.searchForm.laboratoryname + '%'
				}
				if(this.searchForm.laboratorytype){
					params['laboratorytype'] = '%' + this.searchForm.laboratorytype + '%'
				}
				if(this.searchForm.studentname){
					params['studentname'] = '%' + this.searchForm.studentname + '%'
				}
				if(this.searchForm.appointmentdate){
					params['appointmentdate'] = '%' + this.searchForm.appointmentdate + '%'
				}
				if(this.searchForm.timeperiod){
					params['timeperiod'] = '%' + this.searchForm.timeperiod + '%'
				}
				let user = uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
                let res = {}
                if(this.userid) {
                    res = await this.$api.page(`labreservation`, params);
                } else {
                    params['sfsh'] = '是';
                    res = await this.$api.list(`labreservation`, params);
                }

				// Clear list on first page
				if (mescroll.num == 1) this.list = [];
				this.list = this.list.concat(res.data.list);
				this.$forceUpdate()
				
				let length = Math.ceil(this.list.length/6)
				let arr = [];
				for (let i = 0; i<length; i++){
					arr[i] = this.list.slice(i*6, (i+1)*6)
				}
				this.lists = arr
				if (res.data.list.length == 0) this.hasNext = false;
				mescroll.endSuccess(mescroll.size, this.hasNext);
			},
			// Details
			onDetailTap(item) {
                uni.setStorageSync("useridTag",this.userid);
				this.$utils.jump(`./detail?id=${item.id}&userid=`+this.userid)
			},
			onUpdate(e){
				this.onUpdateTap(e.currentTarget.dataset.row)
			},
			// Edit
			onUpdateTap(row){
				if(row.sfsh=='是'||row.sfsh=='否'){
					this.$utils.msg('Review is finalized; editing is disabled.');
					return false
				}
				uni.setStorageSync("useridTag",this.userid);
				this.$utils.jump(`./add-or-update?id=${row.id}`)
			},
			// Add
			onAddTap(){
                uni.setStorageSync("useridTag",this.userid);
				this.$utils.jump(`./add-or-update`)
			},
			onDelete(e){
				this.onDeleteTap(e.currentTarget.dataset.row.id)
			},
			onDeleteTap(id){
				var that = this;
				uni.showModal({
					title: 'Notice',
					content: 'Delete this record?',
					cancelText: 'cancel',
					confirmText: 'ok',
					success: async function(res) {
						if (res.confirm) {
							await that.$api.del('labreservation', JSON.stringify([id]));
							that.$utils.msg('Deleted successfully');
							that.hasNext = true
							// Reset page number to 1
							that.search()
						}
					}
				});
			},
			// Search
			async search(){
				this.mescroll.num = 1
				let searchForm = {
					page: this.mescroll.num,
					limit: this.mescroll.size,
				}
				searchForm['sort'] = this.listSort;
				searchForm['order'] = this.listOrder;

				if(this.searchForm.laboratoryname){
					searchForm['laboratoryname'] = '%' + this.searchForm.laboratoryname + '%'
				}
				if(this.searchForm.laboratorytype){
					searchForm['laboratorytype'] = '%' + this.searchForm.laboratorytype + '%'
				}
				if(this.searchForm.studentname){
					searchForm['studentname'] = '%' + this.searchForm.studentname + '%'
				}
				if(this.searchForm.appointmentdatestart){
					searchForm['appointmentdatestart'] = this.searchForm.appointmentdatestart
				}
				if(this.searchForm.appointmentdateend){
					searchForm['appointmentdateend'] = this.searchForm.appointmentdateend
				}
				if(this.searchForm.timeperiod){
					searchForm['timeperiod'] = '%' + this.searchForm.timeperiod + '%'
				}
				let user = uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
				let res = {};
				if(this.userid) {
					res = await this.$api.page(`labreservation`, searchForm);
				} else {
					searchForm['sfsh'] = '是';
					res = await this.$api.list(`labreservation`, searchForm);
				}
				// Clear list on first page
				if (this.mescroll.num == 1) this.list = [];
				this.list = this.list.concat(res.data.list);
				
				let length = Math.ceil(this.list.length/6)
				let arr = [];
				for (let i = 0; i<length; i++){
					arr[i] = this.list.slice(i*6, (i+1)*6)
				}
				this.lists = arr
				if (res.data.list.length == 0) this.hasNext = false;
				this.mescroll.endSuccess(this.mescroll.size, this.hasNext);
				this.screenBoxShow = false
			},
			staticClick() {
				this.$utils.jump(`./add-or-update?showType=2&userid=` + this.userid)
			},
		}
	};
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
	.category-one .tab {
		cursor: pointer;
		border: 0px solid #dddddd;
		padding: 0 20rpx 0 20rpx;
		color: #333;
		background: #fff;
		display: inline-block;
		width: auto;
		font-size: 28rpx;
		line-height: 60rpx;
		height: 60rpx;
	}
	
	.category-one .tab.active {
		cursor: pointer;
		border: 0px solid #dddddd;
		padding: 0 20rpx 0 20rpx;
		color: #fff;
		background: #59b4b1;
		display: inline-block;
		width: auto;
		font-size: 28rpx;
		line-height: 60rpx;
		height: 60rpx;
	}
	.screenBox {
		padding: 20rpx;
		transform: translate3d(100%, 0, 0);
		z-index: 666;
		top: 0;
		background: #fff;
		width: 80%;
		position: absolute;
		right: 0;
		transition: transform .3s;
		height: 100%;
		.screenTab {
			border: 2rpx solid #dddddd;
			border-radius: 4rpx;
			margin: 10rpx 0 10rpx 0;
			background: #fff;
			width: 32%;
			line-height: 72rpx;
			text-align: center;
		}
		.screenTabActive {
			border-radius: 4rpx;
			margin: 10rpx 0 10rpx 0;
			color: #fff;
			background: #298284;
			width: 32%;
			line-height: 72rpx;
			text-align: center;
		}
	}
	.screenBoxActive {
		transform: translate3d(0, 0, 0);
	}
</style>
