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
					<text class="welcome-sub">选择适合您的登录方式，完成授权后继续管理订单与账户服务</text>
				</view>
			</view>

			<view class="main-card">
				<view class="logo-area">
					<image class="logo-img" src="../../static/logo.png" mode="aspectFit"></image>
					<view class="logo-text dark-logo-text">
						<text class="brand-name dark-brand-name">商户工作台</text>
						<text class="brand-slogan dark-brand-slogan">高效协同 · 稳定服务</text>
					</view>
				</view>

				<!-- #ifdef MP-WEIXIN -->
				<!-- 小程序：极简居中布局 -->
				<view class="mp-login-box" v-show="weixinPhone">
					<image class="mp-wx-img" src="/my/static/icon_weixin.png" mode="aspectFill"></image>
					<text class="mp-wx-title">微信快捷登录</text>
					<text class="mp-wx-desc">授权手机号，一键登录</text>
					<button class="mp-wx-btn" open-type="getPhoneNumber" @getphonenumber="getPhoneNumber">
						授权手机号
					</button>
				</view>

				<view class="mp-login-box" v-show="!weixinPhone">
					<image class="mp-wx-img" src="/my/static/icon_weixin.png" mode="aspectFill"></image>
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
				<text class="footer-text">高效协同 · 稳定服务 · 快速响应</text>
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
			};
		},
		onLoad(e) {
			if (e.inviterCode) {
				this.$queue.setData('inviterCode', e.inviterCode);
			}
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
						let nickName = infoRes.userInfo.nickName;
						let avatarUrl = infoRes.userInfo.avatarUrl;
						let sex = infoRes.userInfo.gender;
						try {
							uni.showLoading({
								title: '正在登录中...'
							})
							this.login(nickName, avatarUrl, sex);
						} catch (e) {}
					}
				})

			},
			login(nickName, avatarUrl, sex) {
				let that = this;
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
								if (uni.getStorageSync('inviterCode')) {
									inviterCode = uni.getStorageSync('inviterCode')
								}
								that.sendDataList = {
									openId: uni.getStorageSync('openId'),
									unionId: uni.getStorageSync('unionId'),
									userName: nickName,
									avatar: avatarUrl,
									sex: sex,
									inviterCode: inviterCode,
								};
								that.flag = res.data.bindPhone;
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
			getPhoneNumber: function(e) {
				if (e.detail.errMsg == 'getPhoneNumber:fail user deny') {
					console.log('用户拒绝提供手机号');
				} else {
					console.log('用户同意提供手机号');
					console.log(e)
					this.setPhoneByInsert(e.detail.encryptedData, e.detail.code, e.detail.iv);;
				}
			},
			setPhoneByInsert(decryptData, code, iv) {
				let data = {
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
			getWeixinInfo(sendData) {
				let that = this;
				uni.showLoading({
					title: '登录中...'
				});
				let postData = {
					openId: uni.getStorageSync('openId'),
					userName: that.sendDataList.userName,
					avatar: that.sendDataList.avatar,
					phone: this.phone,
					superiorInvitationCode: that.sendDataList.inviterCode,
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

	/* ================= 背景层 ================= */
	.page-bg {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(180deg, #1565C0 0%, #2D8FFE 30%, #4A9FFF 60%, #E3F2FD 100%);
		z-index: 0;
	}

	.bg-glow-1 {
		position: absolute;
		width: 900rpx;
		height: 900rpx;
		border-radius: 50%;
		background: radial-gradient(circle, rgba(255, 255, 255, 0.22) 0%, transparent 65%);
		top: -280rpx;
		right: -280rpx;
	}

	.bg-glow-2 {
		position: absolute;
		width: 700rpx;
		height: 700rpx;
		border-radius: 50%;
		background: radial-gradient(circle, rgba(255, 255, 255, 0.12) 0%, transparent 65%);
		bottom: 300rpx;
		left: -200rpx;
	}

	.bg-grid {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background-image: linear-gradient(rgba(255, 255, 255, 0.05) 1px, transparent 1px), linear-gradient(90deg, rgba(255, 255, 255, 0.05) 1px, transparent 1px);
		background-size: 60rpx 60rpx;
	}

	/* ================= 内容层 ================= */
	.page-content {
		position: relative;
		z-index: 1;
		min-height: 100vh;
		padding-bottom: 80rpx;
	}

	/* ================= 顶部标题区 ================= */
	.header-section {
		padding: 100rpx 48rpx 60rpx;
	}

	.welcome-text {
		display: flex;
		flex-direction: column;
		margin-bottom: 56rpx;
	}

	.welcome-title {
		font-size: 56rpx;
		font-weight: 800;
		color: #FFFFFF;
		margin-bottom: 20rpx;
		letter-spacing: 6rpx;
		text-shadow: 0 6rpx 24rpx rgba(0, 0, 0, 0.15);
		line-height: 1.2;
	}

	.welcome-sub {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.88);
		letter-spacing: 2rpx;
		line-height: 1.6;
		max-width: 80%;
	}

	/* ================= 主卡片 ================= */
	.main-card {
		margin: 0 36rpx;
		background: rgba(255, 255, 255, 0.96);
		backdrop-filter: blur(40rpx);
		-webkit-backdrop-filter: blur(40rpx);
		border-radius: 44rpx;
		padding: 48rpx 40rpx 44rpx;
		box-shadow: 0 28rpx 80rpx rgba(21, 101, 192, 0.22),
			0 6rpx 20rpx rgba(0, 0, 0, 0.06),
			inset 0 2rpx 0 rgba(255, 255, 255, 0.9);
		border: 2rpx solid rgba(255, 255, 255, 0.65);
		position: relative;
		z-index: 2;
	}

	/* ================= Logo区域 ================= */
	.logo-area {
		display: flex;
		align-items: center;
		margin-bottom: 40rpx;
		padding-bottom: 32rpx;
		border-bottom: 1rpx solid rgba(45, 143, 254, 0.08);
	}

	.logo-img {
		width: 88rpx;
		height: 88rpx;
		margin-right: 24rpx;
		border-radius: 50%;
		flex-shrink: 0;
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.08);
	}

	.logo-text {
		display: flex;
		flex-direction: column;
	}

	.dark-brand-name {
		font-size: 36rpx;
		font-weight: 700;
		color: #1a1a2e;
		letter-spacing: 3rpx;
		line-height: 1.3;
	}

	.dark-brand-slogan {
		font-size: 22rpx;
		color: #9AA5B1;
		margin-top: 8rpx;
		letter-spacing: 3rpx;
		font-weight: 500;
	}

	/* ========== 小程序登录：极简居中样式 ========== */
	.mp-login-box {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 30rpx 0 10rpx;
	}

	.mp-wx-img {
		width: 90rpx;
		height: 90rpx;
		border-radius: 50%;
		margin-bottom: 36rpx;
		box-shadow: 0 12rpx 40rpx rgba(7, 193, 96, 0.3);
		flex-shrink: 0;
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

	/* ================= 卡片标题（非小程序） ================= */
	.card-header {
		margin-bottom: 40rpx;
	}

	.card-title {
		display: flex;
		align-items: center;
		margin-bottom: 14rpx;
	}

	.title-accent {
		width: 8rpx;
		height: 36rpx;
		background: linear-gradient(180deg, #2D8FFE 0%, #5BA3FF 100%);
		border-radius: 4rpx;
		margin-right: 18rpx;
	}

	.card-title text {
		font-size: 38rpx;
		font-weight: 700;
		color: #1a1a2e;
	}

	.card-subtitle {
		font-size: 26rpx;
		color: #A0AAB5;
		margin-left: 26rpx;
		font-weight: 400;
		letter-spacing: 1rpx;
	}

	/* ================= 登录选项（非小程序） ================= */
	.login-options {
		display: flex;
		flex-direction: column;
		gap: 24rpx;
	}

	.option-card {
		display: flex;
		align-items: center;
		padding: 32rpx 28rpx;
		border-radius: 24rpx;
		background: #F8FAFC;
		border: 2rpx solid transparent;
		transition: all 0.25s ease;
	}

	.option-card:active {
		transform: scale(0.98);
	}

	.wechat-card {
		background: linear-gradient(135deg, #F0FDF4 0%, #E8F5E9 100%);
		border-color: rgba(7, 193, 96, 0.12);
		position: relative;
		overflow: hidden;
	}

	.wechat-card::before {
		content: '';
		position: absolute;
		top: -40rpx;
		right: -40rpx;
		width: 140rpx;
		height: 140rpx;
		background: radial-gradient(circle, rgba(7, 193, 96, 0.06) 0%, transparent 70%);
		border-radius: 50%;
	}

	.option-icon {
		width: 84rpx;
		height: 84rpx;
		border-radius: 22rpx;
		margin-right: 24rpx;
		flex-shrink: 0;
		display: flex;
		align-items: center;
		justify-content: center;
		position: relative;
	}

	.wechat-icon {
		background: #07C160;
		box-shadow: 0 6rpx 20rpx rgba(7, 193, 96, 0.3);
	}

	.wx-bubble {
		position: absolute;
		background: #FFFFFF;
		border-radius: 50%;
	}

	.wx-bubble.b1 {
		width: 38rpx;
		height: 38rpx;
		top: 14rpx;
		left: 12rpx;
		opacity: 0.95;
	}

	.wx-bubble.b2 {
		width: 28rpx;
		height: 28rpx;
		top: 28rpx;
		right: 12rpx;
		opacity: 0.9;
	}

	.wx-bubble.b3 {
		width: 10rpx;
		height: 10rpx;
		background: #07C160;
		top: 22rpx;
		left: 26rpx;
		z-index: 2;
		box-shadow: 0 0 0 2rpx rgba(255, 255, 255, 0.3);
	}

	.phone-icon {
		background: linear-gradient(135deg, #2D8FFE 0%, #1E88E5 100%);
		box-shadow: 0 6rpx 20rpx rgba(45, 143, 254, 0.25);
	}

	.ph-body {
		width: 32rpx;
		height: 46rpx;
		border: 2rpx solid rgba(255, 255, 255, 0.95);
		border-radius: 6rpx;
		position: relative;
	}

	.ph-screen {
		position: absolute;
		top: 8rpx;
		left: 4rpx;
		right: 4rpx;
		height: 24rpx;
		background: rgba(255, 255, 255, 0.25);
		border-radius: 2rpx;
	}

	.ph-btn {
		position: absolute;
		bottom: 4rpx;
		left: 50%;
		transform: translateX(-50%);
		width: 12rpx;
		height: 3rpx;
		background: rgba(255, 255, 255, 0.7);
		border-radius: 2rpx;
	}

	.option-info {
		flex: 1;
		display: flex;
		flex-direction: column;
		min-width: 0;
	}

	.option-title {
		font-size: 32rpx;
		font-weight: 700;
		color: #1a1a2e;
		margin-bottom: 10rpx;
		letter-spacing: 1rpx;
	}

	.option-desc {
		font-size: 24rpx;
		color: #8B95A5;
		font-weight: 400;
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
		min-width: 196rpx;
		height: 72rpx;
		line-height: 72rpx;
		background: linear-gradient(135deg, #06AD56 0%, #07C160 50%, #10B981 100%);
		color: #FFFFFF;
		font-size: 26rpx;
		font-weight: 600;
		border-radius: 36rpx;
		padding: 0 32rpx;
		border: none;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 8rpx 28rpx rgba(7, 193, 96, 0.35);
		position: relative;
		overflow: hidden;
	}

	.option-btn::after {
		border: none;
	}

	.option-btn:active {
		transform: scale(0.96);
		box-shadow: 0 4rpx 16rpx rgba(7, 193, 96, 0.25);
	}

	.option-btn .btn-text {
		position: relative;
		z-index: 2;
	}

	.small-arrow {
		margin-left: 12rpx;
		position: relative;
		z-index: 2;
	}

	.small-arrow .arrow-line {
		width: 14rpx;
		height: 2rpx;
		background: rgba(255, 255, 255, 0.9);
	}

	.small-arrow .arrow-head {
		width: 0;
		height: 0;
		border-top: 5rpx solid transparent;
		border-bottom: 5rpx solid transparent;
		border-left: 8rpx solid rgba(255, 255, 255, 0.9);
		margin-left: -2rpx;
	}

	.submit-btn {
		position: relative;
		width: 100%;
		height: 96rpx;
		line-height: 96rpx;
		background: linear-gradient(135deg, #1565C0 0%, #2D8FFE 50%, #42A5F5 100%);
		border-radius: 48rpx;
		border: none;
		display: flex;
		align-items: center;
		justify-content: center;
		overflow: hidden;
		box-shadow: 0 14rpx 44rpx rgba(21, 101, 192, 0.35), 0 4rpx 12rpx rgba(0, 0, 0, 0.08);
		margin-top: 16rpx;
	}

	.submit-btn::after {
		border: none;
	}

	.submit-btn:active {
		transform: scale(0.98);
	}

	.btn-bg {
		position: absolute;
		top: 0;
		left: -100%;
		width: 200%;
		height: 100%;
		background: linear-gradient(90deg, transparent 0%, rgba(255, 255, 255, 0.18) 50%, transparent 100%);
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

	.submit-btn .btn-text {
		position: relative;
		z-index: 2;
		font-size: 32rpx;
		font-weight: 700;
		color: #FFFFFF;
		letter-spacing: 4rpx;
	}

	.submit-btn .btn-arrow {
		position: relative;
		z-index: 2;
		margin-left: 16rpx;
		display: flex;
		align-items: center;
	}

	.submit-btn .arrow-line {
		width: 20rpx;
		height: 2rpx;
		background: rgba(255, 255, 255, 0.9);
	}

	.submit-btn .arrow-head {
		width: 0;
		height: 0;
		border-top: 6rpx solid transparent;
		border-bottom: 6rpx solid transparent;
		border-left: 10rpx solid rgba(255, 255, 255, 0.9);
		margin-left: -2rpx;
	}

	/* ================= 协议区域 ================= */
	.agree-section {
		display: flex;
		align-items: flex-start;
		margin: 32rpx 36rpx 0;
		padding: 28rpx 32rpx;
		background: rgba(255, 255, 255, 0.9);
		backdrop-filter: blur(20rpx);
		-webkit-backdrop-filter: blur(20rpx);
		border-radius: 24rpx;
		box-shadow: 0 4rpx 24rpx rgba(0, 0, 0, 0.05);
		border: 2rpx solid rgba(255, 255, 255, 0.6);
	}

	.checkbox {
		width: 40rpx;
		height: 40rpx;
		border-radius: 10rpx;
		border: 2rpx solid #D0D8E0;
		margin-right: 18rpx;
		margin-top: 2rpx;
		flex-shrink: 0;
		display: flex;
		align-items: center;
		justify-content: center;
		transition: all 0.2s ease;
	}

	.checkbox.checked {
		background: #2D8FFE;
		border-color: #2D8FFE;
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.3);
	}

	.check-mark {
		width: 18rpx;
		height: 10rpx;
		border-left: 3rpx solid #FFFFFF;
		border-bottom: 3rpx solid #FFFFFF;
		transform: rotate(-45deg);
		margin-top: -4rpx;
	}

	.agree-text {
		font-size: 24rpx;
		color: #8B95A5;
		line-height: 1.7;
		flex-wrap: wrap;
	}

	.agree-text .link {
		display: inline;
		color: #2D8FFE;
		font-weight: 600;
	}

	/* ================= 底部装饰 ================= */
	.footer-deco {
		margin-top: 72rpx;
		padding: 0 80rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
	}

	.road-line {
		display: flex;
		align-items: center;
		margin-bottom: 24rpx;
	}

	.dash {
		width: 36rpx;
		height: 4rpx;
		background: rgba(255, 255, 255, 0.35);
		border-radius: 2rpx;
		margin: 0 10rpx;
	}

	.footer-text {
		font-size: 22rpx;
		color: rgba(255, 255, 255, 0.55);
		letter-spacing: 6rpx;
		font-weight: 400;
	}
</style>