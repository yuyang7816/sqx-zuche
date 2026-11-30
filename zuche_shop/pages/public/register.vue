<template>
	<view class="register-page">
		<view class="page-bg">
			<view class="bg-glow-1"></view>
			<view class="bg-glow-2"></view>
			<view class="bg-grid"></view>
		</view>

		<view class="page-content">
			<view class="header-section">
				<view class="welcome-text">
					<text class="welcome-title">商户注册</text>
					<text class="welcome-sub">完成账号创建后即可进入工作台，快速开始门店服务管理</text>
				</view>
				<view class="step-indicator">
					<view class="step-line">
						<view class="step-progress"></view>
					</view>
					<view class="step-items">
						<view class="step-item active">
							<view class="step-dot">
								<text class="step-num">1</text>
							</view>
							<text class="step-label">注册账号</text>
						</view>
						<view class="step-item">
							<view class="step-dot">
								<text class="step-num">2</text>
							</view>
							<text class="step-label">信息完善</text>
						</view>
						<view class="step-item">
							<view class="step-dot">
								<text class="step-num">3</text>
							</view>
							<text class="step-label">开始使用</text>
						</view>
					</view>
				</view>
			</view>

			<view class="main-card">
				<view class="logo-area">
					<image class="logo-img" src="../../static/logo.png" mode="aspectFit"></image>
					<view class="logo-text">
						<text class="brand-name">商户工作台</text>
						<text class="brand-slogan">高效协同 · 稳定服务</text>
					</view>
				</view>

				<view class="card-header">
					<view class="card-title">
						<view class="title-accent"></view>
						<text>填写注册信息</text>
					</view>
					<text class="card-subtitle">手机号验证后即可完成注册</text>
				</view>

				<view class="form-area">
					<view class="form-row" :class="{ 'focused': focusKey === 'userName' }">
						<view class="input-icon">
							<view class="icon-user">
								<view class="icon-body"></view>
								<view class="icon-head"></view>
							</view>
						</view>
						<view class="input-wrap">
							<text class="input-label">用户名</text>
							<input class="input-field" :value="userName" placeholder="请输入用户名" placeholder-class="placeholder-style"
								data-key="userName" @input="inputChange" @focus="onFocus('userName')" @blur="onBlur" />
						</view>
					</view>

					<view class="form-row" :class="{ 'focused': focusKey === 'phone' }">
						<view class="input-icon">
							<view class="icon-phone">
								<view class="phone-body"></view>
								<view class="phone-screen"></view>
							</view>
						</view>
						<view class="input-wrap">
							<text class="input-label">手机号</text>
							<input class="input-field" type="number" :value="phone" placeholder="请输入手机号"
								placeholder-class="placeholder-style" maxlength="11" data-key="phone" @input="inputChange"
								@focus="onFocus('phone')" @blur="onBlur" />
						</view>
					</view>

					<view class="form-row dual-row" :class="{ 'focused': focusKey === 'code' }">
						<view class="code-section">
							<view class="input-icon">
								<view class="icon-shield">
									<view class="shield-body"></view>
									<view class="shield-check"></view>
								</view>
							</view>
							<view class="input-wrap">
								<text class="input-label">验证码</text>
								<input class="input-field code-input" type="number" :value="code" placeholder="6位验证码"
									placeholder-class="placeholder-style" maxlength="6" data-key="code" @input="inputChange"
									@confirm="toLogin" @focus="onFocus('code')" @blur="onBlur" />
							</view>
						</view>
						<view class="send-btn-wrap">
							<button class="send-btn" :class="{ 'sending': sending }" @click="sendMsg" :disabled="sending">
								<text v-if="!sending" class="btn-text">获取验证码</text>
								<text v-else class="btn-count">{{ sendTime }}</text>
							</button>
						</view>
					</view>

					<view class="form-row" :class="{ 'focused': focusKey === 'password' }">
						<view class="input-icon">
							<view class="icon-lock">
								<view class="lock-body"></view>
								<view class="lock-shackle"></view>
								<view class="lock-keyhole"></view>
							</view>
						</view>
						<view class="input-wrap">
							<text class="input-label">登录密码</text>
							<input class="input-field" type="password" :value="password" placeholder="请设置6-20位密码"
								placeholder-class="placeholder-style" maxlength="20" minlength="6" data-key="password"
								@input="inputChange" @confirm="toLogin" @focus="onFocus('password')" @blur="onBlur" />
						</view>
					</view>

					<view class="form-row" :class="{ 'focused': focusKey === 'invitation', 'required-row': required == '是' }"
						v-if="required == '是' || required == '否'">
						<view class="input-icon">
							<view class="icon-gift">
								<view class="gift-box"></view>
								<view class="gift-ribbon-v"></view>
								<view class="gift-ribbon-h"></view>
							</view>
						</view>
						<view class="input-wrap">
							<text class="input-label">邀请码
								<text class="required-tag" v-if="required == '是'">必填</text>
								<text class="optional-tag" v-else>选填</text>
							</text>
							<input class="input-field" maxlength="6" :value="invitation"
								:placeholder="required == '是' ? '请填写邀请码' : '有邀请码可填写'" placeholder-class="placeholder-style"
								data-key="invitation" @input="inputChange" @confirm="toLogin" @focus="onFocus('invitation')"
								@blur="onBlur" />
						</view>
					</view>
				</view>

				<view class="agree-section" @tap="isShowAgree">
					<view class="checkbox" :class="{ 'checked': showAgree }">
						<view v-if="showAgree" class="check-mark"></view>
					</view>
					<view class="agree-text">
						<text>已阅读并同意</text>
						<navigator class="link" url="/my/setting/xieyi?key=prot_privacy&title=隐私政策" open-type="navigate">《隐私政策》</navigator>
						<text>和</text>
						<navigator class="link" url="/my/setting/xieyi?key=prot_user&title=用户协议" open-type="navigate">《用户协议》</navigator>
					</view>
				</view>

				<view class="submit-area">
					<button class="submit-btn" @click="toLogin">
						<view class="btn-bg"></view>
						<text class="btn-text">立即注册</text>
						<view class="btn-arrow">
							<view class="arrow-line"></view>
							<view class="arrow-head"></view>
						</view>
					</button>
					<view class="login-hint">
						<text>已有账号？</text>
						<text class="login-link" @click="navBack">返回登录</text>
					</view>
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
	export default {
		data() {
			return {
				userName: '',
				showAgree: false,
				code: '',
				phone: '',
				password: '',
				required: '否',
				sending: false,
				sendTime: '获取验证码',
				count: 60,
				relation: "",
				state: '',
				invitation: '',
				platform: '',
				sysphone: '1',
				focusKey: ''
			};
		},
		onLoad() {
			this.invitation = this.$queue.getData('inviterCode') ? this.$queue.getData('inviterCode') : '';

			// #ifdef APP
			this.platform = 'APP'
			// #endif
			// #ifdef H5
			this.platform = 'H5'
			// #endif
			// #ifdef MP-WEIXIN
			this.platform = '小程序 '
			// #endif

			// #ifdef APP
			if (plus.os.name.toLowerCase() === 'android') {
				this.sysphone = 1;
			} else {
				this.sysphone = 2;
			}
			// #endif
		},
		methods: {
			onFocus(key) {
				this.focusKey = key;
			},
			onBlur() {
				this.focusKey = '';
			},
			showMa() {
				this.$Request.getT('/app/common/type/4').then(res => {
					if (res.code == 0) {
						this.invitationCode = res.data.value;
					}
				});
			},
			invitationMa() {
				this.$Request.getT('/app/common/type/3').then(res => {
					if (res.code == 0) {
						this.required = res.data.value;
					}
				});
			},
			newMa() {
				this.$Request.getT('/app/common/type/119').then(res => {
					if (res.code == 0) {
						this.amount = res.data.value;
					}
				});
			},
			isShowAgree() {
				this.showAgree = !this.showAgree;
			},
			sendMsg() {
				const {
					phone
				} = this;
				if (!phone) {
					this.$queue.showToast('请输入手机号');
				} else if (phone.length !== 11) {
					this.$queue.showToast('请输入正确的手机号');
				} else {
					this.$queue.showLoading('正在发送验证码...');
					this.$Request.postJson('/app/base/verifyCode/sendPhoneCode', {
						phone: phone,
						bizCode: "common"
					}).then(res => {
						if (res.code === 0) {
							this.sending = true;
							this.$queue.showToast('验证码发送成功请注意查收');
							this.countDown();
							uni.hideLoading();
						} else {
							uni.hideLoading();
							uni.showModal({
								showCancel: false,
								title: '短信发送失败',
								content: res.msg ? res.msg : '请一分钟后再获取验证码'
							});
						}
					});
				}
			},
			countDown() {
				const {
					count
				} = this;
				if (count === 1) {
					this.count = 60;
					this.sending = false;
					this.sendTime = '获取验证码';
				} else {
					this.count = count - 1;
					this.sending = true;
					this.sendTime = count - 1 + '秒后重新获取';
					setTimeout(this.countDown.bind(this), 1000);
				}
			},
			inputChange(e) {
				const key = e.currentTarget.dataset.key;
				this[key] = e.detail.value;
			},
			navBack() {
				uni.navigateBack();
			},

			navTo(url) {
				uni.navigateTo({
					url
				});
			},
			toLogin() {
				const {
					userName,
					phone,
					password,
					code,
					showAgree,
					invitation,
				} = this;
				if (!userName) {
					this.$queue.showToast('请输入用户名');
				} else if (!phone) {
					this.$queue.showToast('请输入手机号');
				} else if (!code) {
					this.$queue.showToast('请输入验证码');
				} else if (!password) {
					this.$queue.showToast('请设置密码');
				} else if (password.length < 6) {
					this.$queue.showToast('密码位数必须大于六位');
				} else if (!showAgree) {
					this.$queue.showToast('请先同意《协议》');
				} else if (!invitation && this.required == '是') {
					this.$queue.showToast('请填写邀请码');
				} else if (!invitation && this.required == '否') {
					this.invitation = '';
					this.logining = true;
					this.$queue.showLoading('注册中...');
					this.$Request.postJson(`/app/base/auth/phoneRegister`, {
						phoneNo: phone,
						code: code,
						username: userName,
						password: password,
						sysPhone: this.sysphone,
						platform: this.platform,
						superiorInvitationCode: this.invitation
					}).then(res => {
						if (res.code === 0) {
							this.$queue.showToast('注册成功');

							this.$queue.setData("token", res.data.token);
							this.$queue.setData('userId', res.data.user.userId);
							this.$queue.setData('userName', res.data.user.userName);
							this.$queue.setData('phone', res.data.user.phone);
							this.$queue.setData('avatar', res.data.user.avatar ? res.data.user.avatar : '../../static/logo.png');
							this.getUserInfo()
							setTimeout(function() {
								uni.switchTab({
									url: '/pages/index/index'
								})
							}, 1000)
						} else {
							uni.hideLoading();
							uni.showModal({
								showCancel: false,
								title: '注册失败',
								content: res.msg
							});
						}
					});
				} else {
					this.logining = true;
					this.$queue.showLoading('注册中...');
					this.$Request.post(`/app/Login/registApp?msg=${code}`, {
						userName: userName,
						password: password,
						phone: phone,
						openId: this.$queue.getData('openid') ? this.$queue.getData('openid') : '',
						invitation: this.invitation,
						platform: this.platform,

					}).then(res => {
						if (res.code === 0) {
							this.$queue.setData("token", res.data.token);
							this.$queue.setData('userId', res.data.user.userId);
							this.$queue.setData('userName', res.data.user.userName);
							this.$queue.setData('phone', res.data.user.phone);
							this.$queue.setData('avatar', res.data.user.avatar ? res.data.user.avatar : '../../static/logo.png');
							this.getUserInfo()
							setTimeout(function() {
								uni.switchTab({
									url: '/pages/index/index'
								})
							}, 1000)
						} else {
							uni.showModal({
								showCancel: false,
								title: '注册失败',
								content: res.msg
							});
						}
						uni.hideLoading();
					});
				}
			},
			getUserInfo() {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						uni.hideLoading()
						this.$queue.setData('avatar', res.data.avatar ? res.data.avatar : '../../static/logo.png');
						this.$queue.setData('userId', res.data.userId);
						this.$queue.setData('userName', res.data.userName);
						this.$queue.setData('phone', res.data.phone);
						this.$queue.setData("invitationCode", res.user.invitationCode);
						this.$queue.setData("inviterCode", res.user.inviterCode);

						this.userName = res.data.userName
						this.invitationCode = res.data.invitationCode
						uni.setStorageSync('invitationCode', res.data.invitationCode)
						setTimeout(function() {
							uni.switchTab({
								url: '/pages/index/index'
							})
						}, 1000)
					} else {
						uni.showModal({
							showCancel: false,
							title: '登录失败',
							content: res.msg
						});
						this.$queue.logout();
					}
				});
			}
		}
	};
</script>

<style>
	page {
		font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', sans-serif;
	}

	.register-page {
		min-height: 100vh;
		position: relative;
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
		padding-bottom: 24rpx;
	}

	.header-section {
		padding: 48rpx 32rpx 28rpx;
	}

	.welcome-text {
		display: flex;
		flex-direction: column;
		margin-bottom: 28rpx;
	}

	.welcome-title {
		font-size: 44rpx;
		font-weight: 800;
		color: #FFFFFF;
		margin-bottom: 10rpx;
		letter-spacing: 4rpx;
		text-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.15);
	}

	.welcome-sub {
		font-size: 22rpx;
		color: rgba(255, 255, 255, 0.85);
		letter-spacing: 2rpx;
		line-height: 1.5;
	}

	.step-indicator {
		position: relative;
		padding: 0 14rpx;
	}

	.step-line {
		position: absolute;
		top: 20rpx;
		left: 70rpx;
		right: 70rpx;
		height: 3rpx;
		background: rgba(255, 255, 255, 0.25);
	}

	.step-progress {
		width: 18%;
		height: 100%;
		background: rgba(255, 255, 255, 0.9);
		border-radius: 2rpx;
		transition: width 0.5s ease;
	}

	.step-items {
		display: flex;
		justify-content: space-between;
		position: relative;
	}

	.step-item {
		display: flex;
		flex-direction: column;
		align-items: center;
	}

	.step-dot {
		width: 44rpx;
		height: 44rpx;
		border-radius: 50%;
		background: rgba(255, 255, 255, 0.2);
		border: 3rpx solid rgba(255, 255, 255, 0.5);
		display: flex;
		align-items: center;
		justify-content: center;
		margin-bottom: 10rpx;
		backdrop-filter: blur(8rpx);
	}

	.step-item.active .step-dot {
		background: #FFFFFF;
		border-color: #FFFFFF;
		box-shadow: 0 6rpx 24rpx rgba(45, 143, 254, 0.4);
	}

	.step-num {
		font-size: 20rpx;
		color: rgba(255, 255, 255, 0.9);
		font-weight: 700;
	}

	.step-item.active .step-num {
		color: #2D8FFE;
	}

	.step-label {
		font-size: 20rpx;
		color: rgba(255, 255, 255, 0.7);
		font-weight: 500;
	}

	.step-item.active .step-label {
		color: #FFFFFF;
		font-weight: 600;
	}

	.main-card {
		margin: 0 30rpx;
		background: rgba(255, 255, 255, 0.92);
		backdrop-filter: blur(20rpx);
		-webkit-backdrop-filter: blur(20rpx);
		border-radius: 36rpx;
		padding: 28rpx 28rpx 24rpx;
		box-shadow: 0 20rpx 60rpx rgba(26, 111, 214, 0.2), 0 4rpx 16rpx rgba(0, 0, 0, 0.06), inset 0 1rpx 0 rgba(255, 255, 255, 0.8);
		border: 1rpx solid rgba(255, 255, 255, 0.5);
		position: relative;
		z-index: 2;
	}

	.logo-area {
		display: flex;
		align-items: center;
		margin-bottom: 20rpx;
		padding-bottom: 18rpx;
		border-bottom: 1rpx solid rgba(45, 143, 254, 0.1);
	}

	.logo-img {
		width: 68rpx;
		height: 68rpx;
		margin-right: 16rpx;
		border-radius: 50%;
		flex-shrink: 0;
	}

	.logo-text {
		display: flex;
		flex-direction: column;
	}

	.brand-name {
		font-size: 30rpx;
		font-weight: 700;
		color: #1a1a2e;
		letter-spacing: 2rpx;
	}

	.brand-slogan {
		font-size: 20rpx;
		color: #8B95A5;
		margin-top: 4rpx;
		letter-spacing: 2rpx;
	}

	.card-header {
		margin-bottom: 18rpx;
	}

	.card-title {
		display: flex;
		align-items: center;
		margin-bottom: 6rpx;
	}

	.title-accent {
		width: 6rpx;
		height: 32rpx;
		background: linear-gradient(180deg, #2D8FFE 0%, #5BA3FF 100%);
		border-radius: 3rpx;
		margin-right: 16rpx;
	}

	.card-title text {
		font-size: 28rpx;
		font-weight: 700;
		color: #1a1a2e;
	}

	.card-subtitle {
		font-size: 20rpx;
		color: #8B95A5;
		margin-left: 22rpx;
	}

	.form-area {
		margin-bottom: 16rpx;
	}

	.form-row {
		display: flex;
		align-items: center;
		background: rgba(248, 250, 252, 0.8);
		border-radius: 16rpx;
		padding: 14rpx 18rpx;
		margin-bottom: 14rpx;
		border: 2rpx solid transparent;
		transition: all 0.3s ease;
	}

	.form-row.focused {
		background: #FFFFFF;
		border-color: #2D8FFE;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.15);
	}

	.form-row.dual-row {
		padding: 12rpx 14rpx 12rpx 18rpx;
	}

	.input-icon {
		width: 48rpx;
		height: 48rpx;
		margin-right: 14rpx;
		flex-shrink: 0;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.icon-user {
		position: relative;
		width: 40rpx;
		height: 40rpx;
	}

	.icon-head {
		position: absolute;
		top: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 18rpx;
		height: 18rpx;
		border-radius: 50%;
		border: 3rpx solid #2D8FFE;
	}

	.icon-body {
		position: absolute;
		bottom: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 32rpx;
		height: 18rpx;
		border-radius: 16rpx 16rpx 0 0;
		border: 3rpx solid #2D8FFE;
		border-bottom: none;
	}

	.icon-phone {
		position: relative;
		width: 32rpx;
		height: 44rpx;
	}

	.phone-body {
		width: 100%;
		height: 100%;
		border: 3rpx solid #2D8FFE;
		border-radius: 6rpx;
	}

	.phone-screen {
		position: absolute;
		top: 6rpx;
		left: 4rpx;
		right: 4rpx;
		height: 28rpx;
		background: #2D8FFE;
		border-radius: 2rpx;
		opacity: 0.2;
	}

	.icon-shield {
		position: relative;
		width: 36rpx;
		height: 40rpx;
	}

	.shield-body {
		width: 100%;
		height: 100%;
		border: 3rpx solid #2D8FFE;
		border-radius: 0 0 18rpx 18rpx;
		border-top: none;
	}

	.shield-check {
		position: absolute;
		top: 50%;
		left: 50%;
		width: 14rpx;
		height: 8rpx;
		border-left: 3rpx solid #2D8FFE;
		border-bottom: 3rpx solid #2D8FFE;
		transform: translate(-50%, -30%) rotate(-45deg);
	}

	.icon-lock {
		position: relative;
		width: 32rpx;
		height: 38rpx;
	}

	.lock-shackle {
		position: absolute;
		top: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 20rpx;
		height: 14rpx;
		border: 3rpx solid #2D8FFE;
		border-bottom: none;
		border-radius: 10rpx 10rpx 0 0;
	}

	.lock-body {
		position: absolute;
		bottom: 0;
		width: 100%;
		height: 24rpx;
		background: #2D8FFE;
		border-radius: 4rpx;
		opacity: 0.15;
	}

	.lock-keyhole {
		position: absolute;
		top: 20rpx;
		left: 50%;
		transform: translateX(-50%);
		width: 6rpx;
		height: 6rpx;
		border-radius: 50%;
		background: #2D8FFE;
	}

	.lock-keyhole::after {
		content: '';
		position: absolute;
		top: 4rpx;
		left: 50%;
		transform: translateX(-50%);
		width: 2rpx;
		height: 6rpx;
		background: #2D8FFE;
	}

	.icon-gift {
		position: relative;
		width: 36rpx;
		height: 36rpx;
	}

	.gift-box {
		width: 100%;
		height: 26rpx;
		border: 3rpx solid #2D8FFE;
		border-radius: 2rpx;
		position: absolute;
		bottom: 0;
	}

	.gift-ribbon-v {
		position: absolute;
		top: -6rpx;
		left: 50%;
		transform: translateX(-50%);
		width: 3rpx;
		height: 16rpx;
		background: #2D8FFE;
	}

	.gift-ribbon-h {
		position: absolute;
		top: 8rpx;
		left: 0;
		right: 0;
		height: 3rpx;
		background: #2D8FFE;
	}

	.input-wrap {
		flex: 1;
		display: flex;
		flex-direction: column;
		min-width: 0;
	}

	.input-label {
		font-size: 20rpx;
		color: #8B95A5;
		margin-bottom: 4rpx;
		font-weight: 500;
	}

	.required-tag,
	.optional-tag {
		display: inline-block;
		font-size: 18rpx;
		padding: 2rpx 10rpx;
		border-radius: 8rpx;
		margin-left: 8rpx;
	}

	.required-tag {
		background: #FFE4E4;
		color: #FF6B6B;
	}

	.optional-tag {
		background: #E8F4FF;
		color: #2D8FFE;
	}

	.input-field {
		font-size: 26rpx;
		color: #1a1a2e;
		height: 40rpx;
		line-height: 40rpx;
	}

	.placeholder-style {
		color: #C5CCD6;
		font-size: 24rpx;
	}

	.code-section {
		flex: 1;
		display: flex;
		align-items: center;
		min-width: 0;
	}

	.code-input {
		width: 150rpx;
	}

	.send-btn-wrap {
		margin-left: 10rpx;
		flex-shrink: 0;
	}

	.send-btn {
		min-width: 154rpx;
		height: 60rpx;
		line-height: 60rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		color: #FFFFFF;
		font-size: 22rpx;
		font-weight: 600;
		border-radius: 12rpx;
		padding: 0 18rpx;
		border: none;
		box-shadow: 0 4rpx 20rpx rgba(45, 143, 254, 0.35);
	}

	.send-btn::after {
		border: none;
	}

	.send-btn.sending {
		background: #E8ECF2;
		color: #8B95A5;
		box-shadow: none;
	}

	.btn-text,
	.btn-count {
		font-size: 22rpx;
		font-weight: 600;
	}

	.agree-section {
		display: flex;
		align-items: flex-start;
		margin-bottom: 18rpx;
		padding: 16rpx 18rpx;
		background: rgba(248, 250, 252, 0.72);
		border-radius: 16rpx;
	}

	.checkbox {
		width: 30rpx;
		height: 30rpx;
		border-radius: 8rpx;
		border: 2rpx solid #C5CCD6;
		margin-right: 12rpx;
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
		font-size: 20rpx;
		color: #8B95A5;
		line-height: 1.5;
		flex-wrap: wrap;
	}

	.agree-text .link {
		display: inline;
		color: #2D8FFE;
		font-weight: 600;
	}

	.submit-area {
		padding: 0 8rpx;
	}

	.submit-btn {
		position: relative;
		width: 100%;
		height: 82rpx;
		line-height: 82rpx;
		background: linear-gradient(135deg, #1a6fd6 0%, #2D8FFE 50%, #4A9FFF 100%);
		border-radius: 41rpx;
		border: none;
		display: flex;
		align-items: center;
		justify-content: center;
		overflow: hidden;
		box-shadow: 0 12rpx 40rpx rgba(26, 111, 214, 0.4), 0 4rpx 12rpx rgba(0, 0, 0, 0.1);
		margin-bottom: 16rpx;
	}

	.submit-btn:active {
		transform: scale(0.98);
		box-shadow: 0 6rpx 20rpx rgba(26, 111, 214, 0.3);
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

	.submit-btn .btn-text {
		position: relative;
		z-index: 2;
		font-size: 28rpx;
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

	.arrow-line {
		width: 20rpx;
		height: 2rpx;
		background: rgba(255, 255, 255, 0.9);
	}

	.arrow-head {
		width: 0;
		height: 0;
		border-top: 6rpx solid transparent;
		border-bottom: 6rpx solid transparent;
		border-left: 10rpx solid rgba(255, 255, 255, 0.9);
		margin-left: -2rpx;
	}

	.login-hint {
		text-align: center;
		font-size: 22rpx;
		color: #8B95A5;
	}

	.login-link {
		color: #2D8FFE;
		font-weight: 600;
		margin-left: 8rpx;
	}

	.footer-deco {
		margin-top: 22rpx;
		padding: 0 60rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
	}

	.road-line {
		display: flex;
		align-items: center;
		margin-bottom: 12rpx;
	}

	.dash {
		width: 40rpx;
		height: 4rpx;
		background: rgba(255, 255, 255, 0.4);
		border-radius: 2rpx;
		margin: 0 8rpx;
	}

	.footer-text {
		font-size: 18rpx;
		color: rgba(255, 255, 255, 0.6);
		letter-spacing: 4rpx;
	}

	.required-row {
		background: rgba(255, 248, 240, 0.9);
	}

	.required-row.focused {
		background: #FFFFFF;
	}
</style>
