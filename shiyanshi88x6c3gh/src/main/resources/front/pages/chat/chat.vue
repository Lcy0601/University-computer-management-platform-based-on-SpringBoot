<template>
	<view>
		<view class="cu-chat" :style="{'padding-bottom': tabBarHeight + 'px'}">
			<view v-for="(item,index) in list" v-bind:key="index" v-if="item.type!=4">
				<view v-if="item.addtime" style="width: 100%;text-align: center;font-size: 10px;color: #666;">{{timeFormat(item.addtime)}}</view>
				<view v-if="item.ask" class="cu-item self">
					<view class="main">
						<view class="content bg-green shadow">
							<text v-if="item.type==1">{{item.ask}}</text>
							<image :src="baseUrl + item.ask" v-else-if="item.type==2" mode="aspectFill" style="width: 150px;" @click="imgView(item.ask)"></image>
							<video :src="baseUrl + item.ask" v-else-if="item.type==3" style="width: 150px;" controls></video>
						</view>
					</view>
					<img class="cu-avatar radius" :src="baseUrl+item.uimage" />
				</view>
				<view v-if="item.reply" class="cu-item">
					<img v-if="item.uimage" class="cu-avatar radius" :src="baseUrl+item.uimage" />
					<!-- #ifdef APP-PLUS -->
					<img v-else class="cu-avatar radius" src="static/service.png" />
					<!-- #endif -->
					<!-- #ifndef APP-PLUS -->
					<img v-else class="cu-avatar radius" src="@/static/service.png" />
					<!-- #endif -->
					<view class="main">
						<view class="content shadow">
							<text v-if="item.type==1">{{item.reply}}</text>
							<image :src="baseUrl + item.reply" v-else-if="item.type==2" mode="aspectFill" style="width: 150px;" @click="imgView(item.reply)"></image>
							<video :src="baseUrl + item.reply" v-else-if="item.type==3" style="width: 150px;" controls></video>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view style="width: 100%;height: 45px;"></view>
		<view class="cu-bar foot input" :style="{'bottom':showType?((45 + tabBarHeight) + 'px'):(tabBarHeight + 'px')}">
			<image class="jiahao" src="/static/jiahao.png" mode="widthFix" @click="showClick"></image>
			<input v-model="ask" class="solid-bottom" :adjust-position="false" :focus="false" maxlength="300"
				cursor-spacing="10"></input>
			<button @tap="onSendTap" class="cu-btn bg-green shadow">Send</button>
		</view>
		<view class="showView" v-if="showType" :style='{"bottom":tabBarHeight + "px"}'>
			<view class="showBox" @click="changeImg">
				Pick image
			</view>
			<view class="showBox" @click="changeVideo">
				Pick video
			</view>
			<view class="showBox" @click="changeClick">
				Switch: {{askType==1?'Human support':'AI assistant'}}
			</view>
		</view>
	</view>
</template>

<script>
	import timeMethod from '@/utils/timeMethod'
	export default {
		data() {
			return {
				list: [],
				ask: '',
				showType: false,
				tabBarHeight: 0,
				userid: 0,
				askType: 1 // 1: AI assistant, 2: human agent
			};
		},
		onLoad() {
		},
		async onShow(){
			let _this = this;
			uni.getSystemInfo({
				success: function(info) {
					_this.tabBarHeight = info.windowBottom
					_this.$forceUpdate()
					
				}
			});
			await this.init()
			if(this.list.length==0) {
				this.intelligenceSave("Hello, how can I help you?")
			}
		},
		onHide() {
			uni.closeSocket()
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
		},
		methods: {
			timeChange() {
				let commentList = JSON.parse(JSON.stringify(this.list)).reverse()
				if(!commentList.length) {
					return true
				}
				if(commentList[0].reply&&commentList[0].reply=="Hello, how can I help you?") {
					return false
				}
				let lastTime = new Date().getTime();
				const currentTime = new Date(commentList[0].addtime).getTime();
				const timeDiff = (currentTime - lastTime) / 1000 / 60; // convert to minutes
				if (timeDiff < 3) {
					return false
				}
				return true
			},
			formatMessages(messages) {
				let lastTime = null;
				messages.forEach((message, index) => {
					const currentTime = new Date(message.addtime).getTime();
					if (lastTime !== null) {
						const timeDiff = (currentTime - lastTime) / 1000 / 60; // convert to minutes
						if (timeDiff < 3) {
							message.addtime = ''; // hide timestamp within 3 minutes
						}
					}
					lastTime = currentTime;
				});
				return messages;
			},
			timeFormat(time) {
				const Time = timeMethod.getTime(time).split("T");
				// weekday helper
				const week = timeMethod.getDateToWeek(time);
				// midnight anchor
				const nti = timeMethod.setTimeZero(timeMethod.getNowTime());
				// message-day midnight
				const mnti = timeMethod.setTimeZero(timeMethod.getTime(time));
				// date delta
				const diffDate = timeMethod.calculateTime(nti, mnti);
				// Monday midnight anchor
				const fwnti = timeMethod.setTimeZero(timeMethod.countDateStr(-timeMethod.getDateToWeek(timeMethod
					.getNowTime()).weekID + 1));
				// week delta
				const diffWeek = timeMethod.calculateTime(mnti, fwnti);
			
				if (diffDate === 0) { // same calendar day
					return Time[1].slice(0, 5);
				} else if (diffDate < 172800000) { // within ~48h -> label as yesterday
					return "Yesterday " + Time[1].slice(0, 5);
				} else if (diffWeek >= 0) { // within current week
					return week.weekName;
				} else { // fallback: show date
					return Time[0].slice(5, 10);
				}
			},
			showClick() {
				this.showType = !this.showType
				this.scrollBottom()
			},
			changeImg(){
				let _this = this;
				this.$api.upload(function(res) {
					_this.save('upload/' + res.file,2)
				});
			},
			changeVideo(){
				let _this = this;
				this.$api.uploadMedia(function(res) {
					_this.save('upload/' + res.file,3)
				});
			},
			changeClick() {
				this.showType = !this.showType
				this.askType = this.askType == 1 ? 2 : 1
				if(this.askType==1) {
					this.intelligenceSave("Hello, how can I help you?")
					uni.closeSocket()
				}
				if(this.askType==2) {
					this.intelligenceSave('Hello, customer service is here to help.')
					uni.connectSocket({
						url: 'ws' + this.$base.url.split('http')[1] + '/ws?user_id=' + this.userid + '&to_id=1'
					})
					uni.onSocketMessage((res)=> {
						this.init()
					})
				}
			},
			imgView(img){
				uni.previewImage({
					urls: [this.baseUrl + img]
				});
			},
			async onSendTap() {
				await this.save()
			},
			async intelligenceGet(ask) {
				let res = await this.$api.page('chathelper', {
					limit: 100,
					ask: '%' + ask + '%'
				})
				if (res.code == 0) {
					if (res.data.list.length) {
						let arr = this.getRandomNumber(res.data.list)
						this.intelligenceSave(arr.reply)
					}else{
						this.intelligenceSave('Sorry, I did not understand that.')
					}
				}
			},
			getRandomNumber(arr) {
				var randomIndex = Math.floor(Math.random() * arr.length);
				return arr[randomIndex];
			},
			async intelligenceSave(ask) {
				await this.$api.save('chat', {
					reply: ask,
					userid: Number(this.userid),
					type: 1
				});
				this.ask = '';
				
				this.init();
			},
			async save(asks = null,type=1) {
				if(asks==null&&this.ask=='') {
					this.$utils.msg('Content cannot be empty')
					return false
				}
				await this.$api.add('chat', {
					ask: asks?asks:this.ask,
					uimage: uni.getStorageSync('frontHeadportrait'),
					uname: uni.getStorageSync('nickname'),
					type: type,
					userid: this.userid,
					isreply: 1
				});
				if(this.askType==2) {
					uni.sendSocketMessage({
						data: asks?asks:this.ask
					})
				}
				let ask = asks?asks:JSON.parse(JSON.stringify(this.ask))
				this.ask = '';
				if (this.askType == 1&&!asks) {
					this.$nextTick(function() {
						setTimeout(() => {
							this.intelligenceGet(ask)
						}, 1000) // short delay
					})
					
					return false
				}
				this.init();
			},
			async init() {
				this.userid = uni.getStorageSync("appUserid")
				let res = await this.$api.page('chat', {
					sort: 'addtime',
					order: 'asc',
					limit: 1000,
				});
				this.list = this.formatMessages(res.data.list);
				this.scrollBottom()
			},
			scrollBottom(){
				this.$nextTick(function() {
					setTimeout(() => {
						uni.pageScrollTo({
							scrollTop: 99999,
							duration: 0
						})
					}, 200) // short delay
				})
			},
		}
	}
</script>

<style lang="scss">
	page {
		padding-bottom: 100upx;
	}

	.jiahao {
		width: 50upx;
		margin: 0 10upx;
	}

	.showView {
		width: 100%;
		background: #fff;
		position: fixed;
		bottom: 0;
		left: 0;
		display: flex;
		align-items: center;

		.showBox {
			width: 100%;
			line-height: 80upx;
			color: #fff;
			background: #007AFF;
			text-align: center;
			font-size: 28upx;
			margin: 0 5upx 10upx;
		}
	}
</style>
