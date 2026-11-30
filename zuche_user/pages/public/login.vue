<template>
	<view class="login-entry-page">
		<view class="page-bg">
			<view class="bg-glow-1"></view>
			<view class="bg-glow-2"></view>
			<view class="bg-grid"></view>
		</view>

		<view class="page-content">
			<view class="header-section">
				<view class="welcome-text">
					<text class="welcome-title">欢迎登录</text>
					<text class="welcome-sub">选择适合您的登录方式，完成授权后继续用车服务</text>
				</view>
			</view>

			<view class="main-card">
				<view class="logo-area">
					<image class="logo-img" src="../../static/logo.png" mode="aspectFit"></image>
					<view class="logo-text dark-logo-text">
						<text class="brand-name dark-brand-name">码兄租车</text>
						<text class="brand-slogan dark-brand-slogan">安全出行 · 品质服务</text>
					</view>
				</view>

				<!-- #ifdef MP-WEIXIN -->
				<!-- 小程序：极简居中布局 -->
				<view class="mp-login-box" v-show="weixinPhone">
					<!-- <view class="mp-wx-icon">
						<view class="wx-icon-inner">
							<view class="wx-bubble b1"></view>
							<view class="wx-bubble b2"></view>
						</view>
					</view> -->
					<image src="/my/static/icon_weixin.png" mode="" style="width: 80rpx;height: 80rpx;margin-bottom: 20rpx;"></image>
					<text class="mp-wx-title">微信快捷登录</text>
					<text class="mp-wx-desc">授权手机号，一键登录</text>
					<button class="mp-wx-btn" open-type="getPhoneNumber" @getphonenumber="getPhoneNumber">
						授权手机号
					</button>
				</view>

				<view class="mp-login-box" v-show="!weixinPhone">
					<image src="/my/static/icon_weixin.png" mode="" style="width: 80rpx;height: 80rpx;margin-bottom: 20rpx;"></image>
					<text class="mp-wx-title">微信快捷登录</text>
					<text class="mp-wx-desc">授权微信信息，快速登录</text>
					<button class="mp-wx-btn" bindtap="getUserProfile" @tap="wxGetUserInfo">
						授权登录
					</button>
				</view>
				<!-- #endif -->

				<!-- #ifndef MP-WEIXIN -->
				<view class="card-header">
					<view class="card-title">
						<view class="title-accent"></view>
						<text>选择登录方式</text>
					</view>
					<text class="card-subtitle">请选择适合您的登录方式</text>
				</view>

				<view class="login-options">
					<view class="option-card wechat-card" v-if="weixinLogin" @click="weixinLo">
						<view class="option-icon wechat-icon">
							<view class="wx-bubble b1"></view>
							<view class="wx-bubble b2"></view>
							<view class="wx-bubble b3"></view>
						</view>
						<view class="option-info">
							<text class="option-title">微信登录</text>
							<text class="option-desc">快速授权登录</text>
						</view>
						<view class="option-arrow">
							<view class="arrow-line"></view>
							<view class="arrow-head"></view>
						</view>
					</view>

					<view class="option-card phone-card" @click="register">
						<view class="option-icon phone-icon">
							<view class="ph-body"></view>
							<view class="ph-screen"></view>
							<view class="ph-btn"></view>
						</view>
						<view class="option-info">
							<text class="option-title">手机号登录</text>
							<text class="option-desc">使用手机号和密码登录</text>
						</view>
						<view class="option-arrow">
							<view class="arrow-line"></view>
							<view class="arrow-head"></view>
						</view>
					</view>

					<button v-if="!weixinLogin" class="submit-btn" @click="register">
						<view class="btn-bg"></view>
						<text class="btn-text">手机号登录</text>
						<view class="btn-arrow">
							<view class="arrow-line"></view>
							<view class="arrow-head"></view>
						</view>
					</button>
				</view>
				<!-- #endif -->
			</view>

			<view class="agree-section" @tap="isShowAgree">
				<view class="checkbox" :class="{ 'checked': showAgree }">
					<view v-if="showAgree" class="check-mark"></view>
				</view>
				<view class="agree-text">
					<text>已阅读并同意</text>
					<navigator class="link" url="/my/setting/xieyi?key=prot_privacy&title=隐私政策" open-type="navigate">《隐私政策》
					</navigator>
					<text>和</text>
					<navigator class="link" url="/my/setting/xieyi?key=prot_user&title=用户协议" open-type="navigate">《用户协议》
					</navigator>
				</view>
			</view>

			<view class="footer-deco">
				<view class="road-line">
					<view class="dash"></view>
					<view class="dash"></view>
					<view class="dash"></view>
					<view class="dash"></view>
					<view class="dash"></view>
				</view>
				<text class="footer-text">安全出行 · 品质服务 · 极速响应</text>
			</view>
		</view>
	</view>
</template>

<script>
	import {
		fetchMpLoginEnabled,
		isWeixinBrowser
	} from '@/utils/wechatOAuth.js'
	export default {
		data() {
			return {
				mobile: '',
				code: '',
				weixinLogin: false,
				sending: false,
				sendTime: '获取验证码',
				count: 60,
				weixinPhone: false,
				sendDataList: {},
				sessionkey: '',
				phoneNum: false,
				showAgree: false,
				invitation: ''
			};
		},
		onLoad(e) {
			if (uni.getStorageSync('otherInviterCode')) { //邀请人的邀请码
				this.invitation = uni.getStorageSync('otherInviterCode')
			} else {
				this.$Request.postJson('/app/config/info', {
					key: 'sys_invite_code'
				}).then(res => {
					if (res.code == 0) {
						this.invitation = res.data.value;
					}
				});
			}
			//微信登录开启（H5 微信内置浏览器还需 sys_wechat_mp_login_open=是）
			this.$Request.getT('/app/common/type/53').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value && res.data.value == '是') {
						// #ifdef H5
						if (isWeixinBrowser()) {
							fetchMpLoginEnabled(this.$Request).then(enabled => {
								this.weixinLogin = enabled
							})
							return
						}
						// #endif
						this.weixinLogin = true;
					}
				}
			});
			this.$Request.getT('/app/common/type/188').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value && res.data.value == '是') {
						this.phoneNum = true;
					}
				}
			});
		},
		methods: {
			isShowAgree() {
				//是否选择协议
				this.showAgree = !this.showAgree;
			},
			wxGetUserInfo(e) {
				if (this.showAgree == false) {
					uni.showToast({
						title: '请阅读并同意《用户协议》与《隐私政策》',
						icon: 'none'
					})
					return
				}
				wx.getUserProfile({
					desc: '业务需要',
					success: infoRes => {
						console.log("infoRes.encryptedData__________:" + JSON.stringify(infoRes.userInfo))
						let nickName = infoRes.userInfo.nickName; //昵称
						let avatarUrl = infoRes.userInfo.avatarUrl; //头像
						let sex = infoRes.userInfo.gender; //头像
						try {
							uni.showLoading({
								title: '正在登录中...'
							})
							this.login(nickName, avatarUrl, sex);
						} catch (e) {}
					}
				})

			},
			//登录
			login(nickName, avatarUrl, sex) {
				let that = this;
				// 1.wx获取登录用户code
				uni.login({
					provider: 'weixin',
					success: function(loginRes) {
						console.log(loginRes, '************')
						let data = {
							code: loginRes.code,
						}
						that.$Request.get('/app/base/auth/wxLogin', data).then(res => {
							if (res.code == 0) {
								uni.hideLoading()
								uni.setStorageSync('openId', res.data.openid)
								uni.setStorageSync('unionId', res.data.unionid)
								that.sessionkey = res.data.sessionKey;

								let inviterCode = '';
								if (that.invitation) {
									inviterCode = that.invitation
								}
								that.sendDataList = {
									openId: uni.getStorageSync('openId'),
									unionId: uni.getStorageSync('unionId'),
									userName: nickName,
									avatar: avatarUrl,
									sex: sex, //性别
									inviterCode: inviterCode, //别人登录进来携带你的邀请码
								};
								that.flag = res.data.bindPhone;
								// 第一次登录获取手机号
								if (that.flag == false) {
									that.weixinPhone = true;
								} else {
									that.getWeixinInfo(that.sendDataList);
								}
							} else {
								uni.showToast({
									icon: 'none',
									title: res.msg,
									duration: 2000
								});
								console.log(res, '失败')
							}
						})
					}
				});
			},
			//小程序微信登录后获取手机号
			getPhoneNumber: function(e) {
				if (e.detail.errMsg == 'getPhoneNumber:fail user deny') {
					console.log('用户拒绝提供手机号');
				} else {
					console.log('用户同意提供手机号');
					console.log(e)
					this.setPhoneByInsert(e.detail.encryptedData, e.detail.code, e.detail.iv);;
				}
			},
			//小程序微信登录后获取手机号
			setPhoneByInsert(decryptData, code, iv) {
				let data = {
					// decryptData: decryptData,
					// key: this.sessionkey,
					// iv: iv
					code: code,
					openId: uni.getStorageSync('openId')
				};
				this.$Request.get('/app/base/auth/getWxUserPhoneNumber', data).then(res => {
					if (res.code == 0) {
						this.phone = res.data.phoneNumber;
						this.getWeixinInfo(this.sendDataList);
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						});
					}
				})

			},
			//获取个人信息
			getWeixinInfo(sendData) {
				let that = this;
				uni.showLoading({
					title: '登录中...'
				});
				let postData = {
					openId: uni.getStorageSync('openId'), //小程序openId
					// unionId: sendData.unionId, //unionId
					userName: that.sendDataList.userName, //微信名称
					avatar: that.sendDataList.avatar, //头像 
					phone: this.phone,
					superiorInvitationCode: that.sendDataList.inviterCode, //邀请人邀请码
				};
				that.$Request.postJson('/app/base/auth/wxJsRegister', postData).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						uni.setStorageSync('token', res.data.token);
						uni.setStorageSync('userId', res.data.user.userId);
						uni.setStorageSync('phone', res.data.user.phone);
						uni.setStorageSync('userName', res.data.user.userName);
						uni.setStorageSync('myInvitationCode', res.data.user.invitationCode);
						uni.setStorageSync('avatar', res.data.user.avatar ? res.data.user.avatar : '/static/logo.png');
						uni.showToast({
							title: '登录成功'
						})
						// getUserInfo()
						setTimeout(() => {
							uni.switchTab({
								url: '/pages/my/index'
							})
						}, 1000)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})

			},

			weixinLo() {
				let that = this;
				uni.login({
					provider: 'weixin',
					success: function(loginRes) {
						that.$queue.showLoading('正在登录中...');
						console.error(loginRes.authResult);
						that.$queue.setData('weixinToken', loginRes.authResult.access_token);
						that.$queue.setData('unionid', loginRes.authResult.unionid);
						that.$queue.setData('weixinOpenid', loginRes.authResult.openid);
						that.$Request.postJson('/app/login/loginApp', {
							token: loginRes.authResult.access_token,
							unionid: loginRes.authResult.unionid,
							openid: loginRes.authResult.openid
						}).then(res => {
							console.log(JSON.stringify(res))
							if (res.code === 0) {
								if (uni.getSystemInfoSync().platform == "android") {
									let clientid = plus.push.getClientInfo().clientid;
									that.$Request.postT('/app/login/updateClientId?clientId=' +
										clientid + '&userId=' + res.userId).then(res => {

									});
								}
								that.$queue.setData("token", res.uuid);
								that.$queue.setData("userId", res.userId);
								that.getUserInfo(res.userId, res.token);
							} else {
								uni.hideLoading();
								uni.showToast({
									title: '请使用手机号登录',
									icon: 'none'
								});
								setTimeout(() => {
									uni.navigateTo({
										url: '/pages/public/loginphone'
									});
								}, 800);
							}
						});


					}
				});
			},

			forget() {
				uni.navigateTo({
					url: '/pages/public/pwd'
				});
			},
			register() {
				if (this.showAgree == false) {
					uni.showToast({
						icon: 'none',
						position: 'bottom',
						title: '请先同意《用户协议》和《隐私政策》'
					});
					return false;
				}
				uni.navigateTo({
					url: '/pages/public/loginphone'
				});
			},
			inputChange(e) {
				const key = e.currentTarget.dataset.key;
				this[key] = e.detail.value;
			},
			navBack() {
				uni.navigateBack();
			},

			getUserInfo(userId, token) {
				this.$Request.postJson('/app/selectUserById?userId=' + userId).then(res => {
					if (res.code === 0) {
						this.$queue.setData('token', res.data.uuid);
						this.$queue.setData('image_url', res.data.imageUrl ? res.data.imageUrl :
							'/static/img/common/logo.jpg');
						this.$queue.setData('inviterCode', res.data.inviterCode);
						this.$queue.setData('invitationCode', res.data.invitationCode);
						this.$queue.setData('grade', res.data.grade);
						this.$queue.setData('mobile', res.data.mobile);
						this.$queue.setData('isInvitation', res.data.isInvitation);
						this.$queue.setData('nickName', res.data.nickName ? res.data.nickName : res.data.phone);
						this.$queue.setData('gender', parseInt(res.data.gender));
						uni.switchTab({
							url: '/pages/index/index'
						});
					} else {
						uni.showModal({
							showCancel: false,
							title: '登录失败',
							content: res.msg
						});
						this.$queue.logout();
					}
					uni.hideLoading();
				});
			}
		}
	};
</script>

<style>
	page {
		font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', sans-serif;
	}

	.page-bg {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(180deg, #1a6fd6 0%, #2D8FFE 25%, #4A9FFF 50%, #6BB3FF 75%, #E8F4FD 100%);
		z-index: 0;
	}

	.bg-glow-1 {
		position: absolute;
		width: 800rpx;
		height: 800rpx;
		border-radius: 50%;
		background: radial-gradient(circle, rgba(255, 255, 255, 0.2) 0%, transparent 60%);
		top: -200rpx;
		right: -200rpx;
	}

	.bg-glow-2 {
		position: absolute;
		width: 600rpx;
		height: 600rpx;
		border-radius: 50%;
		background: radial-gradient(circle, rgba(255, 255, 255, 0.12) 0%, transparent 60%);
		bottom: 200rpx;
		left: -150rpx;
	}

	.bg-grid {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background-image: linear-gradient(rgba(255, 255, 255, 0.04) 1px, transparent 1px), linear-gradient(90deg, rgba(255, 255, 255, 0.04) 1px, transparent 1px);
		background-size: 50rpx 50rpx;
	}

	.page-content {
		position: relative;
		z-index: 1;
		min-height: 100vh;
		padding-bottom: 60rpx;
	}

	.header-section {
		padding: 80rpx 40rpx 50rpx;
	}

	.welcome-text {
		display: flex;
		flex-direction: column;
		margin-bottom: 50rpx;
	}

	.welcome-title {
		font-size: 52rpx;
		font-weight: 800;
		color: #FFFFFF;
		margin-bottom: 16rpx;
		letter-spacing: 4rpx;
		text-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.15);
	}

	.welcome-sub {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.85);
		letter-spacing: 2rpx;
		line-height: 1.5;
	}

	.main-card {
		margin: 0 30rpx;
		background: rgba(255, 255, 255, 0.92);
		backdrop-filter: blur(20rpx);
		-webkit-backdrop-filter: blur(20rpx);
		border-radius: 36rpx;
		padding: 44rpx 36rpx 40rpx;
		box-shadow: 0 20rpx 60rpx rgba(26, 111, 214, 0.2), 0 4rpx 16rpx rgba(0, 0, 0, 0.06), inset 0 1rpx 0 rgba(255, 255, 255, 0.8);
		border: 1rpx solid rgba(255, 255, 255, 0.5);
		position: relative;
		z-index: 2;
	}

	.logo-area {
		display: flex;
		align-items: center;
		margin-bottom: 36rpx;
		padding-bottom: 28rpx;
		border-bottom: 1rpx solid rgba(45, 143, 254, 0.1);
	}

	.logo-img {
		width: 85rpx;
		height: 85rpx;
		margin-right: 20rpx;
		border-radius: 50%;
		flex-shrink: 0;
	}

	.logo-text {
		display: flex;
		flex-direction: column;
	}

	.dark-brand-name {
		font-size: 34rpx;
		font-weight: 700;
		color: #1a1a2e;
		letter-spacing: 2rpx;
	}

	.dark-brand-slogan {
		font-size: 22rpx;
		color: #8B95A5;
		margin-top: 6rpx;
		letter-spacing: 2rpx;
	}

	/* ========== 小程序登录：极简居中样式 ========== */
	.mp-login-box {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 40rpx 0 20rpx;
	}

	.mp-wx-icon {
		width: 160rpx;
		height: 160rpx;
		border-radius: 50%;
		background: #07C160;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 12rpx 40rpx rgba(7, 193, 96, 0.35);
		margin-bottom: 36rpx;
		position: relative;
	}

	.wx-icon-inner {
		position: relative;
		width: 80rpx;
		height: 60rpx;
	}

	.wx-icon-inner .wx-bubble {
		position: absolute;
		border-radius: 50%;
		background: #FFFFFF;
	}

	.wx-icon-inner .wx-bubble.b1 {
		width: 44rpx;
		height: 44rpx;
		top: 8rpx;
		left: 0;
	}

	.wx-icon-inner .wx-bubble.b2 {
		width: 32rpx;
		height: 32rpx;
		top: 0;
		right: 0;
	}

	.mp-wx-title {
		font-size: 36rpx;
		font-weight: 700;
		color: #1a1a2e;
		margin-bottom: 12rpx;
		letter-spacing: 2rpx;
	}

	.mp-wx-desc {
		font-size: 26rpx;
		color: #8B95A5;
		margin-bottom: 48rpx;
	}

	.mp-wx-btn {
		width: 80%;
		height: 96rpx;
		line-height: 96rpx;
		background: #07C160;
		color: #FFFFFF;
		font-size: 32rpx;
		font-weight: 700;
		border-radius: 48rpx;
		border: none;
		text-align: center;
		letter-spacing: 4rpx;
		box-shadow: 0 8rpx 32rpx rgba(7, 193, 96, 0.35);
	}

	.mp-wx-btn::after {
		border: none;
	}

	/* ========== 非小程序样式（保持原样） ========== */
	.card-header {
		margin-bottom: 36rpx;
	}

	.card-title {
		display: flex;
		align-items: center;
		margin-bottom: 12rpx;
	}

	.title-accent {
		width: 6rpx;
		height: 32rpx;
		background: linear-gradient(180deg, #2D8FFE 0%, #5BA3FF 100%);
		border-radius: 3rpx;
		margin-right: 16rpx;
	}

	.card-title text {
		font-size: 36rpx;
		font-weight: 700;
		color: #1a1a2e;
	}

	.card-subtitle {
		font-size: 26rpx;
		color: #8B95A5;
		margin-left: 22rpx;
	}

	.login-options {
		display: flex;
		flex-direction: column;
		gap: 20rpx;
	}

	.option-card {
		display: flex;
		align-items: center;
		padding: 28rpx 24rpx;
		border-radius: 20rpx;
		background: rgba(248, 250, 252, 0.8);
		border: 2rpx solid transparent;
	}

	.wechat-card {
		background: linear-gradient(135deg, rgba(240, 255, 244, 0.9) 0%, rgba(232, 245, 233, 0.9) 100%);
		border-color: rgba(200, 230, 201, 0.6);
	}

	.phone-card {
		background: linear-gradient(135deg, rgba(240, 247, 255, 0.9) 0%, rgba(227, 242, 253, 0.9) 100%);
		border-color: rgba(187, 222, 251, 0.6);
	}

	.option-icon {
		width: 76rpx;
		height: 76rpx;
		border-radius: 18rpx;
		margin-right: 24rpx;
		flex-shrink: 0;
		display: flex;
		align-items: center;
		justify-content: center;
		position: relative;
	}

	.wechat-icon {
		background: #07C160;
	}

	.wx-bubble {
		position: absolute;
		border-radius: 50%;
		background: rgba(255, 255, 255, 0.9);
	}

	.wx-bubble.b1 {
		width: 30rpx;
		height: 30rpx;
		top: 14rpx;
		left: 14rpx;
	}

	.wx-bubble.b2 {
		width: 22rpx;
		height: 22rpx;
		top: 26rpx;
		right: 14rpx;
	}

	.wx-bubble.b3 {
		width: 14rpx;
		height: 14rpx;
		bottom: 14rpx;
		left: 28rpx;
	}

	.phone-icon {
		background: #2D8FFE;
	}

	.ph-body {
		width: 30rpx;
		height: 42rpx;
		border: 2rpx solid rgba(255, 255, 255, 0.9);
		border-radius: 6rpx;
		position: relative;
	}

	.ph-screen {
		position: absolute;
		top: 6rpx;
		left: 4rpx;
		right: 4rpx;
		height: 22rpx;
		background: rgba(255, 255, 255, 0.3);
		border-radius: 2rpx;
	}

	.ph-btn {
		position: absolute;
		bottom: 4rpx;
		left: 50%;
		transform: translateX(-50%);
		width: 10rpx;
		height: 2rpx;
		background: rgba(255, 255, 255, 0.6);
		border-radius: 1rpx;
	}

	.option-info {
		flex: 1;
		display: flex;
		flex-direction: column;
		min-width: 0;
	}

	.option-title {
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
		margin-bottom: 8rpx;
	}

	.option-desc {
		font-size: 24rpx;
		color: #8B95A5;
	}

	.option-arrow {
		display: flex;
		align-items: center;
		margin-left: 16rpx;
	}

	.option-arrow .arrow-line {
		width: 20rpx;
		height: 2rpx;
		background: #C5CCD6;
	}

	.option-arrow .arrow-head {
		width: 0;
		height: 0;
		border-top: 6rpx solid transparent;
		border-bottom: 6rpx solid transparent;
		border-left: 10rpx solid #C5CCD6;
		margin-left: -2rpx;
	}

	.option-btn {
		margin-left: 16rpx;
		min-width: 180rpx;
		height: 68rpx;
		line-height: 68rpx;
		background: #07C160;
		color: #FFFFFF;
		font-size: 26rpx;
		font-weight: 600;
		border-radius: 34rpx;
		padding: 0 28rpx;
		border: none;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 4rpx 20rpx rgba(7, 193, 96, 0.3);
	}

	.option-btn::after {
		border: none;
	}

	.small-arrow {
		margin-left: 10rpx;
	}

	.small-arrow .arrow-line {
		width: 14rpx;
		height: 2rpx;
		background: rgba(255, 255, 255, 0.8);
	}

	.small-arrow .arrow-head {
		width: 0;
		height: 0;
		border-top: 5rpx solid transparent;
		border-bottom: 5rpx solid transparent;
		border-left: 8rpx solid rgba(255, 255, 255, 0.8);
		margin-left: -2rpx;
	}

	.submit-btn {
		position: relative;
		width: 100%;
		height: 96rpx;
		line-height: 96rpx;
		background: linear-gradient(135deg, #1a6fd6 0%, #2D8FFE 50%, #4A9FFF 100%);
		border-radius: 48rpx;
		border: none;
		display: flex;
		align-items: center;
		justify-content: center;
		overflow: hidden;
		box-shadow: 0 12rpx 40rpx rgba(26, 111, 214, 0.4), 0 4rpx 12rpx rgba(0, 0, 0, 0.1);
		margin-top: 16rpx;
	}

	.submit-btn::after {
		border: none;
	}

	.btn-bg {
		position: absolute;
		top: 0;
		left: -100%;
		width: 200%;
		height: 100%;
		background: linear-gradient(90deg, transparent 0%, rgba(255, 255, 255, 0.2) 50%, transparent 100%);
		animation: shimmer 3s infinite;
	}

	@keyframes shimmer {
		0% {
			transform: translateX(0);
		}

		100% {
			transform: translateX(50%);
		}
	}

	.btn-text {
		position: relative;
		z-index: 2;
		font-size: 32rpx;
		font-weight: 700;
		color: #FFFFFF;
		letter-spacing: 4rpx;
	}

	.btn-arrow {
		position: relative;
		z-index: 2;
		margin-left: 16rpx;
		display: flex;
		align-items: center;
	}

	.btn-arrow .arrow-line {
		width: 20rpx;
		height: 2rpx;
		background: rgba(255, 255, 255, 0.9);
	}

	.btn-arrow .arrow-head {
		width: 0;
		height: 0;
		border-top: 6rpx solid transparent;
		border-bottom: 6rpx solid transparent;
		border-left: 10rpx solid rgba(255, 255, 255, 0.9);
		margin-left: -2rpx;
	}

	.agree-section {
		display: flex;
		align-items: flex-start;
		margin: 24rpx 30rpx 0;
		padding: 24rpx;
		background: rgba(255, 255, 255, 0.85);
		backdrop-filter: blur(16rpx);
		-webkit-backdrop-filter: blur(16rpx);
		border-radius: 20rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.06);
		border: 1rpx solid rgba(255, 255, 255, 0.5);
	}

	.checkbox {
		width: 36rpx;
		height: 36rpx;
		border-radius: 8rpx;
		border: 2rpx solid #C5CCD6;
		margin-right: 16rpx;
		margin-top: 2rpx;
		flex-shrink: 0;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.checkbox.checked {
		background: #2D8FFE;
		border-color: #2D8FFE;
	}

	.check-mark {
		width: 16rpx;
		height: 8rpx;
		border-left: 3rpx solid #FFFFFF;
		border-bottom: 3rpx solid #FFFFFF;
		transform: rotate(-45deg);
		margin-top: -4rpx;
	}

	.agree-text {
		font-size: 24rpx;
		color: #8B95A5;
		line-height: 1.6;
		flex-wrap: wrap;
	}

	.agree-text .link {
		display: inline;
		color: #2D8FFE;
		font-weight: 600;
	}

	.footer-deco {
		margin-top: 60rpx;
		padding: 0 60rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
	}

	.road-line {
		display: flex;
		align-items: center;
		margin-bottom: 20rpx;
	}

	.dash {
		width: 40rpx;
		height: 4rpx;
		background: rgba(255, 255, 255, 0.4);
		border-radius: 2rpx;
		margin: 0 8rpx;
	}

	.footer-text {
		font-size: 22rpx;
		color: rgba(255, 255, 255, 0.6);
		letter-spacing: 4rpx;
	}
</style>