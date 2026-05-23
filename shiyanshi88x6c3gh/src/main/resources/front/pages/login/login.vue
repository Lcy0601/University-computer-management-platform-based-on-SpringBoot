<template>
	<view class="content">
		<view class="login-box" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
			<view :style='{"border":"2rpx solid #ffffff","padding":"40rpx 40rpx 0 40rpx","borderRadius":"20rpx","background":"url(http://codegen.caihongy.cn/20251217/9976d1c4a87244068dec1fd4f984c227.png)","display":"block","width":"600rpx","position":"relative","height":"auto"}'>
				<image :style='{"border":"2rpx solid rgba(255, 255, 255, 0.5)","margin":"0 auto","transform":"translate(0 , -70rpx)","borderRadius":"50%","objectFit":"cover","display":"none","width":"140rpx","position":"relative","height":"140rpx"}' :src="indexLogoUrl?($base.url + indexLogoUrl):'http://codegen.caihongy.cn/20241217/2fe3df7beba64832a3c08f60db296516.png'" mode="aspectFill"></image>
				<view v-if="loginType==1" :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' class="uni-form-item uni-column">
					<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Account: </view>
					<input v-model="username" :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' type="text" class="uni-input" name="" placeholder="Enter account" />
				</view>
				<view v-if="loginType==1" :style='{"width":"100%","margin":"0 0 40rpx 0","flexDirection":"column","display":"flex","height":"auto"}' class="uni-form-item uni-column">
					<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Password:</view>
					<input v-model="password" password :style='{"padding":"0 24rpx 0 24rpx","margin":"0","borderColor":"#37969950","color":"#333","borderRadius":"40rpx","flex":"none","background":"none","borderWidth":"2rpx","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' type="password" class="uni-input" name="" placeholder="Enter password" />
				</view>
				<view v-if="roleNum>1&&loginType<=2" :style='{"width":"100%","margin":"0 0 24rpx 0","flexDirection":"column","display":"flex","height":"auto"}'>
					<view :style='{"padding":"0 0 12rpx 0px","whiteSpace":"nowrap","color":"#333","textAlign":"left","width":"100%","lineHeight":"40rpx","fontSize":"28rpx"}' class="label">Role: </view>
					<picker @change="optionsChange" :value="index" :range="options" :style='{"lineHeight":"40rpx","fontSize":"28rpx","color":"#379699","flex":"none"}'>
						<view class="uni-picker-type">{{options[index]}}</view>
					</picker>
				</view>
				

				
				<button v-if="loginType==1||loginType==3||loginType==4" class="btn-submit" @tap="onLoginTap" type="primary" :style='{"border":"0","padding":"0px","margin":"0 0 24rpx 0","color":"#fff","borderRadius":"40rpx","background":"#379699","width":"100%","lineHeight":"80rpx","fontSize":"32rpx","fontWeight":"600","height":"80rpx"}'>Sign in</button>
				<button v-if="loginType==2" class="btn-submit" @tap="onFaceLoginTap" type="primary" :style='{"border":"0","padding":"0px","margin":"0 0 24rpx 0","color":"#fff","borderRadius":"40rpx","background":"#379699","width":"100%","lineHeight":"80rpx","fontSize":"32rpx","fontWeight":"600","height":"80rpx"}'>Face recognition sign-in</button>
				<view class="links" :style='{"width":"100%","margin":"0 0 24rpx 0","flexWrap":"wrap","display":"flex","height":"auto"}'>
					<view class="link-highlight" @tap="onRegisterTap('student')" :style='{"color":"#379699","padding":"0 8rpx","fontSize":"28rpx"}'>Student registration</view>
				</view>
				
				<view class="idea1" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea1</view>
				<view class="idea2" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea2</view>
				<view class="idea3" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea3</view>
			</view>
		</view>
	</view>
</template>

<script>
	import menu from '@/utils/menu'
	export default {
		data() {
			return {
				username: '',
				password: '',
				loginType:1,
				codes: [{
					num: 1,
					color: '#000',
					rotate: '10deg',
					size: '16px'
				}, {
					num: 2,
					color: '#000',
					rotate: '10deg',
					size: '16px'
				}, {
					num: 3,
					color: '#000',
					rotate: '10deg',
					size: '16px'
				}, {
					num: 4,
					color: '#000',
					rotate: '10deg',
					size: '16px'
				}],
				options: [
					'Please select login role',
				],
				optionsValues: [
					'',
					'student',
				],
				index: 0,
				roleNum:0,

				indexBgUrl: '',
				indexLogoUrl: '',
			}
		},
		onLoad() {
			let options = ['Please select login role'];
			let menus = menu.list();
			this.menuList = menus;
			for(let i=0;i<this.menuList.length;i++){
				if(this.menuList[i].hasFrontLogin=='是'){
					options.push(this.menuList[i].roleName);
					this.roleNum++;
				}
			}
			if(this.roleNum==1) {
				this.index = 1;
			}	
			this.options = options;
			this.styleChange()
			
		},
		onShow() {
		},
		mounted() {
		},
		methods: {
			async styleChange() {
				let rs = await this.$api.getPublic('config/info?name=appLoginBackgroundImg')
				this.indexBgUrl = rs.data?rs.data.value:''
				rs = await this.$api.getPublic('config/info?name=appLoginLogo')
				this.indexLogoUrl = rs.data?rs.data.value:''
			},
			onRegisterTap(tableName) {
				uni.setStorageSync("loginTable", tableName);
				this.$utils.jump('../register/register')
			},
			async onLoginTap() {
				if(this.loginType==1) {
					if (!this.username) {
						this.$utils.msg('Enter username')
						return
					}
					if (!this.password) {
						this.$utils.msg('Please enter password')
						return
					}
					if (!this.optionsValues[this.index]) {
						this.$utils.msg('Please select login role')
						return
					}
				}

				this.loginPost()

			},
			async loginPost() {
				let that = this
				let res = await this.$api.login(`${this.optionsValues[this.index]}`, {
					username: this.username,
					password: this.password
				});
				uni.removeStorageSync("useridTag");
				uni.setStorageSync("appToken", res.token);
				uni.setStorageSync("nickname",this.username);
				uni.setStorageSync("nowTable", `${this.optionsValues[this.index]}`);
				res = await this.$api.session(`${this.optionsValues[this.index]}`);
				if(res.data.touxiang) {
					uni.setStorageSync('frontHeadportrait', res.data.touxiang);
				} else if(res.data.headportrait) {
					uni.setStorageSync('frontHeadportrait', res.data.headportrait);
				}
				uni.setStorageSync('userSession',JSON.stringify(res.data))
				// Persist userid
				uni.setStorageSync("appUserid", res.data.id);
				if(res.data.vip) {
					uni.setStorageSync("vip", res.data.vip);
				}
				uni.setStorageSync("appRole", `${this.options[this.index]}`);
				this.$utils.tab('../index/index');
			},
			optionsChange(e) {
				this.index = e.target.value
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		height: 100%;
	}
	
	.content {
		height: 100%;
		box-sizing: border-box;
	}
	.login-box {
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
