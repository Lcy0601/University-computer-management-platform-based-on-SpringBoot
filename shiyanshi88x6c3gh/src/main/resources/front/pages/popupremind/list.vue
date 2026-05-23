  <template>
	<mescroll-uni @init="mescrollInit" :up="upOption" :down="downOption" @down="downCallback" @up="upCallback" @scroll="scrollChange">
		<view class="content">
			<view :style='{"minHeight":"100vh","width":"100%","padding":"20rpx 20rpx 200rpx 20rpx","position":"relative","background":"#fff","height":"auto"}'>
				<view class="cu-bar bg-white search" :style='{"width":"100%","padding":"20rpx 24rpx","background":"none","display":"flex","height":"auto"}'>
				</view>
			

				<view :style='{"width":"100%","background":"#fff","height":"auto"}'>
					<zb-table :show-header="true" :columns="column" :stripe="true"
						@rowClick="onUpdateOrDel" :data="list"></zb-table>

			
			
			
			
				</view>
				<button :style='{"border":"0","margin":"20rpx 0 0 10rpx","whiteSpace":"nowrap","color":"#fff","alignItems":"center","display":"flex","justifyContent":"center","outline":"none","borderRadius":"80rpx","top":"160rpx","left":"10rpx","background":"#F49843","width":"80rpx","lineHeight":"80rpx","fontSize":"28rpx","position":"absolute","height":"80rpx","zIndex":"99"}' v-if="userid && isAuth('popupremind','新增')" class="add-btn" @click="onAddTap()">Add</button>
				<button :style='{"border":"0","margin":"20rpx 0 0 10rpx","whiteSpace":"nowrap","color":"#fff","alignItems":"center","display":"flex","justifyContent":"center","outline":"none","borderRadius":"80rpx","top":"160rpx","left":"10rpx","background":"#F49843","width":"80rpx","lineHeight":"80rpx","fontSize":"28rpx","position":"absolute","height":"80rpx","zIndex":"99"}' v-if="!userid && isAuthFront('popupremind','新增')" class="add-btn" @click="onAddTap()">Add</button>
			</view>
		</view>
		<!-- <view v-if="scrollTop>200" @tap="scrollTopClick" :style='{"boxShadow":"0 8rpx 16rpx rgba(0,0,0,.3)","borderRadius":"50%","textAlign":"center","bottom":"20%","background":"#ff000030","width":"60rpx","lineHeight":"60rpx","position":"fixed","right":"20rpx","height":"60rpx"}'>
			<span class="icon iconfont icon-jiantou07" :style='{"color":"#fff"}'></span>
		</view> -->
	</mescroll-uni>
</template>

<script>
	import zbTable from '@/components/zb-table/zb-table.vue'
	export default {
		data() {
			return {
				btnColor: ['#409eff','#67c23a','#909399','#e6a23c','#f56c6c','#356c6c','#351c6c','#f093a9','#a7c23a','#104eff','#10441f','#a21233','#503319'],
				clicknumColor: ['#409eff','#67c23a','#909399','#e6a23c','#f56c6c','#356c6c','#351c6c','#f093a9','#a7c23a','#104eff','#10441f','#a21233','#503319'],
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
				},
				CustomBar: '0',
				listSort: 'id',
				listOrder: 'desc',
				column: [
					{
						name: 'title',
						label: 'Title',
						fixed: false,
						width: 80,
					},
					{
						name: 'type',
						label: 'Type',
						sorter: false,
						align: 'right',
					},
					{
						name: 'remindtime',
						label: 'Remind at',
						sorter: false,
						align: 'right',
					},
				],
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
			this.clicknumColor = this.clicknumColor.sort(()=> {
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
			zbTable,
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

				let user = uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
                let res = {}
				res = await this.$api.list(`popupremind/message`, params);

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
			onUpdateOrDel(row){
				// #ifdef MP-WEIXIN
				row = row.$orig || row
				// #endif
				let that = this
				let arr = []
				if((this.userid && this.isAuth('popupremind','修改')) || (!this.userid && this.isAuthFront('popupremind','修改'))){
					arr.push('Edit')
				}
				if((this.userid && this.isAuth('popupremind','删除')) || (!this.userid && this.isAuthFront('popupremind','删除'))){
					arr.push('Delete')
				}
				if(!arr.length){
					return false
				}
				uni.showActionSheet({
					itemList: arr,
					success(res) {
						if(arr[res.tapIndex]=='修改'){
							that.onUpdateTap(row)
						}else if(arr[res.tapIndex]=='删除'){
							that.onDeleteTap(row.id)
						}
					}
				})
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
							await that.$api.del('popupremind', JSON.stringify([id]));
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

				let user = uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
				let res = {};
				if(this.userid) {
					res = await this.$api.page(`popupremind`, searchForm);
				} else {
					res = await this.$api.list(`popupremind`, searchForm);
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
</style>
