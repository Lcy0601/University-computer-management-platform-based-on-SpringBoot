  <template>
	<mescroll-uni @init="mescrollInit" :up="upOption" :down="downOption" @down="downCallback" @up="upCallback" @scroll="scrollChange">
		<view class="content">
			<view :style='{"minHeight":"100vh","width":"100%","padding":"20rpx 20rpx 200rpx 20rpx","position":"relative","background":"#fff","height":"auto"}'>
				<view class="cu-bar bg-white search" :style='{"width":"100%","padding":"20rpx 24rpx","background":"none","display":"flex","height":"auto"}'>
					<view  :style='{"margin":"0 12rpx","flex":"1","position":"relative"}' class="search-form round">
						<text class="icon iconfont icon-fangdajing07" :style='{"color":"rgb(153, 153, 153)","left":"0px","textAlign":"center","width":"80rpx","fontSize":"40rpx","lineHeight":"80rpx","position":"absolute","right":"0px"}'></text>
						<input placeholder-style="color: #999" :style='{"border":"2rpx solid #29828450","padding":"12rpx 20rpx 12rpx 80rpx","color":"#333","borderRadius":"40rpx","background":"#fff","width":"100%","lineHeight":"56rpx","fontSize":"28rpx","height":"80rpx"}' v-model="searchForm.num" type="text" placeholder="No." ></input>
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
					<view @click="sortClick('totalscore')" :style='{"border":"0","padding":"0 12rpx","margin":"0 8rpx 0 0","outline":"0","borderRadius":"8rpx","display":"flex"}'>
						<text :style='{"color":"#333333","lineHeight":"48rpx","fontSize":"24rpx"}'>Rating</text>
						<text v-if="listSort!='totalscore'" class="icon iconfont icon-shijian18" :style='{"margin":"0 0 0 4rpx","lineHeight":"48rpx","fontSize":"24rpx","color":"#333333"}'></text>
						<text v-else-if="listSort=='totalscore'&&listOrder=='asc'" class="icon iconfont icon-shijian18" :style='{"margin":"0 0 0 4rpx","lineHeight":"48rpx","fontSize":"24rpx","color":"#333333"}'></text>
						<text v-else-if="listSort=='totalscore'&&listOrder=='desc'" class="icon iconfont icon-shijian18" :style='{"margin":"0 0 0 4rpx","lineHeight":"48rpx","fontSize":"24rpx","color":"#333333"}'></text>
					</view>
				</view>
				<view :style='{"width":"100%","background":"#fff","height":"auto"}'>
					<!-- Style 1 -->
					<view class="uni-product-list" :style='{"padding":"0","margin":"40rpx 0 0","flexWrap":"wrap","display":"flex","width":"100%","justifyContent":"space-between","height":"auto"}'>
						<view @tap="onDetailTap(product)" class="uni-product" :style='{"boxShadow":"none","margin":"0 0 20rpx","backgroundColor":"#fff","flexWrap":"wrap","display":"flex","width":"48%","height":"auto"}' v-for="(product,index) in list" :key="index">
							<view class="uni-product-title" :style='{"padding":"4rpx 20rpx 4rpx 20rpx","overflow":"hidden","whiteSpace":"nowrap","color":"#333","width":"100%","lineHeight":"1.4","fontSize":"28rpx","textOverflow":"ellipsis"}'>{{product.num}}</view>
							<view class="uni-product-title" :style='{"padding":"4rpx 20rpx 4rpx 20rpx","overflow":"hidden","whiteSpace":"nowrap","color":"#333","width":"100%","lineHeight":"1.4","fontSize":"28rpx","textOverflow":"ellipsis"}'>{{product.laboratorytype}}</view>
							<image :style='{"padding":"0","margin":"0","objectFit":"cover","display":"block","width":"100%","height":"300rpx","order":"-1"}' mode="aspectFill" class="uni-product-image" v-if="preHttp(product.picture)" :src="product.picture.split(',')[0]"></image>
							<image :style='{"padding":"0","margin":"0","objectFit":"cover","display":"block","width":"100%","height":"300rpx","order":"-1"}' mode="aspectFill" class="uni-product-image" v-else :src="product.picture?baseUrl+product.picture.split(',')[0]:''"></image>

							<view :style='{"padding":"0 20rpx"}'>
								<text class="icon iconfont icon-shijian21" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"24rpx","color":"#666"}'></text>
								<text :style='{"color":"#666","lineHeight":"1.5","fontSize":"24rpx"}'>{{product.addtime.split(' ')[0].replace(/\-/g,'-')}}</text>
							</view>
							<view :style='{"padding":"0 20rpx"}'>
								<text class="icon iconfont icon-shoucang10" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"24rpx","color":"#666"}'></text>
								<text :style='{"color":"#666","lineHeight":"1.5","fontSize":"24rpx"}'>{{product.storeupnum}}</text>
							</view>
							<!-- #ifdef MP-WEIXIN -->
							<view :style='{"width":"100%","padding":"8rpx 20rpx","justifyContent":"space-between","display":"flex","height":"auto"}'>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('laboratory','修改')) || (!userid && isAuthFront('laboratory','修改'))" @tap.stop.proevent="onUpdate" :data-row="product">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}' class="cuIcon-edit"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}'>Edit</text>
								</view>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('laboratory','删除')) || (!userid && isAuthFront('laboratory','删除'))" @tap.stop.proevent="onDelete" :data-row="product">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}' class="cuIcon-delete"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}'>Delete</text>
								</view>
							</view>
							<!-- #endif -->
							<!-- #ifndef MP-WEIXIN -->
							<view :style='{"width":"100%","padding":"8rpx 20rpx","justifyContent":"space-between","display":"flex","height":"auto"}'>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('laboratory','修改')) || (!userid && isAuthFront('laboratory','修改'))" @tap.stop.proevent="onUpdateTap(product)">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}' class="cuIcon-edit"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}'>Edit</text>
								</view>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('laboratory','删除')) || (!userid && isAuthFront('laboratory','删除'))" @tap.stop.proevent="onDeleteTap(product.id)">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}' class="cuIcon-delete"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666","display":"inline-block"}'>Delete</text>
								</view>
							</view>
							<!-- #endif -->
						</view>
					</view>
			
			
			


			
			
			
			
				</view>
				<button :style='{"border":"0","margin":"20rpx 0 0 10rpx","color":"#fff","alignItems":"center","display":"flex","right":"20rpx","justifyContent":"center","outline":"none","borderRadius":"80rpx","top":"160rpx","background":"#F49843","width":"80rpx","lineHeight":"80rpx","fontSize":"28rpx","position":"absolute","height":"80rpx","zIndex":"999"}' class="add-btn" @click="screenBoxShow=true">Filter</button>
				<button :style='{"border":"0","margin":"20rpx 0 0 10rpx","whiteSpace":"nowrap","color":"#fff","alignItems":"center","display":"flex","justifyContent":"center","outline":"none","borderRadius":"80rpx","top":"160rpx","left":"10rpx","background":"#F49843","width":"80rpx","lineHeight":"80rpx","fontSize":"28rpx","position":"absolute","height":"80rpx","zIndex":"99"}' v-if="userid && isAuth('laboratory','新增')" class="add-btn" @click="onAddTap()">Add</button>
				<button :style='{"border":"0","margin":"20rpx 0 0 10rpx","whiteSpace":"nowrap","color":"#fff","alignItems":"center","display":"flex","justifyContent":"center","outline":"none","borderRadius":"80rpx","top":"160rpx","left":"10rpx","background":"#F49843","width":"80rpx","lineHeight":"80rpx","fontSize":"28rpx","position":"absolute","height":"80rpx","zIndex":"99"}' v-if="!userid && isAuthFront('laboratory','新增')" class="add-btn" @click="onAddTap()">Add</button>
				<view :style='{"top":"0","left":"0","background":"#00000010","width":"100%","position":"absolute","height":"100%","zIndex":"665"}' v-if="screenBoxShow" @click="screenBoxShow=false"></view>
				<view class="screenBox" :class="screenBoxShow?'screenBoxActive':''">
					<view  :style='{"width":"100%","padding":"0","flexDirection":"column","display":"flex"}'>
						<view :style='{"width":"auto","padding":"0 0 20rpx 0","fontSize":"24rpx","color":"#666"}'>Laboratory name</view>
						<input :style='{"border":"2rpx solid #dddddd","padding":"0 20rpx 0 20rpx","borderRadius":"4rpx","background":"#fff","display":"block","width":"100%","height":"80rpx"}' placeholder="Enter laboratory name" v-model="searchForm.laboratoryname">
					</view>
					<view  :style='{"width":"100%","padding":"0","flexDirection":"column","display":"flex"}'>
						<view :style='{"width":"auto","padding":"0 0 20rpx 0","fontSize":"24rpx","color":"#666"}'>Laboratory type</view>
						<input :style='{"border":"2rpx solid #dddddd","padding":"0 20rpx 0 20rpx","borderRadius":"4rpx","background":"#fff","display":"block","width":"100%","height":"80rpx"}' placeholder="Enter Laboratory type" v-model="searchForm.laboratorytype">
					</view>
					<view  :style='{"margin":"20rpx 0 0 0"}'>
						<view :style='{"width":"100%","padding":"0","fontSize":"24rpx","color":"#666"}'>Reservable quota range</view>
						<view :style='{"width":"100%","alignItems":"center","flexWrap":"wrap","justifyContent":"center","display":"flex"}'>
							<input :style='{"border":"2rpx solid #dddddd","borderRadius":"4rpx","textAlign":"center","background":"#fff","width":"45%","lineHeight":"60rpx","height":"60rpx"}' v-model="searchForm.reduciblenumstart" placeholder="Min reservable quota">
							<view :style='{"padding":"0 10rpx 0 10rpx","fontSize":"20rpx"}'>-</view>
							<input :style='{"border":"2rpx solid #dddddd","borderRadius":"4rpx","textAlign":"center","background":"#fff","width":"45%","lineHeight":"60rpx","height":"60rpx"}' v-model="searchForm.reduciblenumend" placeholder="Max reservable quota">
						</view>
					</view>
					<view :style='{"width":"100%","padding":"40rpx 0 0 0","alignItems":"center","justifyContent":"space-around","display":"flex"}'>
						<div :style='{"border":"2rpx solid #dddddd","color":"#888","textAlign":"center","background":"#EDEDED","width":"30%","lineHeight":"60rpx","height":"60rpx"}' @click="screenReset">Reset</div>
						<div :style='{"width":"30%","lineHeight":"60rpx","color":"#fff","textAlign":"center","background":"#298284","height":"60rpx"}' @click="search">Search</div>
					</view>
				</view>
			</view>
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
					num: '',
					laboratoryname: '',
					laboratorytype: '',
					reduciblenumstart: '',
					reduciblenumend: '',
				},
				CustomBar: '0',
				listSort: 'id',
				listOrder: 'desc',
				screenBoxShow: false,
				scrollTop: 0,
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
				let remindRes = null
			} else {
				this.userid = "";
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
			screenReset(){
				this.searchForm = {}
				this.search()
				this.$forceUpdate()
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

				if(this.searchForm.num){
					params['num'] = '%' + this.searchForm.num + '%'
				}
				if(this.searchForm.laboratoryname){
					params['laboratoryname'] = '%' + this.searchForm.laboratoryname + '%'
				}
				if(this.searchForm.laboratorytype){
					params['laboratorytype'] = '%' + this.searchForm.laboratorytype + '%'
				}
				if(this.searchForm.reduciblenum){
					params['reduciblenum'] = '%' + this.searchForm.reduciblenum + '%'
				}
				let user = uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
                let res = {}
                if(this.userid) {
                    res = await this.$api.page(`laboratory`, params);
                } else {
                    res = await this.$api.list(`laboratory`, params);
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
							await that.$api.del('laboratory', JSON.stringify([id]));
							let obj = await that.$api.list('storeup',{
								page: 1,
								limit: 100,
								tablename: 'laboratory',
								refid: id,
							})
							if(obj.data.list.length){
								let arr = []
								for(let x in obj.data.list){
									arr.push(obj.data.list[x].id)
								}
								await that.$api.del('storeup',JSON.stringify(arr))
							}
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

				if(this.searchForm.num){
					searchForm['num'] = '%' + this.searchForm.num + '%'
				}
				if(this.searchForm.laboratoryname){
					searchForm['laboratoryname'] = '%' + this.searchForm.laboratoryname + '%'
				}
				if(this.searchForm.laboratorytype){
					searchForm['laboratorytype'] = '%' + this.searchForm.laboratorytype + '%'
				}
				if(this.searchForm.reduciblenumstart){
					searchForm['reduciblenumstart'] = this.searchForm.reduciblenumstart
				}
				if(this.searchForm.reduciblenumend){
					searchForm['reduciblenumend'] = this.searchForm.reduciblenumend
				}
				let user = uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
				let res = {};
				if(this.userid) {
					res = await this.$api.page(`laboratory`, searchForm);
				} else {
					res = await this.$api.list(`laboratory`, searchForm);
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
