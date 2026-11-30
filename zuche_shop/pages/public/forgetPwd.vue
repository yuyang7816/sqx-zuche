<template>
	<view class="forget-page">
		<view class="page-bg">
			<view class="bg-glow-1"></view>
			<view class="bg-glow-2"></view>
			<view class="bg-grid"></view>
		</view>

		<view class="page-content">
			<view class="header-section">
				<view class="welcome-text">
					<text class="welcome-title">密码找回</text>
					<text class="welcome-sub">重置登录密码，完成身份校验后设置新密码</text>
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
							<text class="step-label">验证手机号</text>
						</view>
						<view class="step-item">
							<view class="step-dot">
								<text class="step-num">2</text>
							</view>
							<text class="step-label">重置密码</text>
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
						<text>填写校验信息</text>
					</view>
				</view>

				<view class="form-area">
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
							<text class="input-label">新密码</text>
							<input class="input-field" type="password" :value="password" placeholder="请设置6-20位新密码"
								placeholder-class="placeholder-style" maxlength="20" minlength="6" data-key="password"
								@input="inputChange" @confirm="toLogin" @focus="onFocus('password')" @blur="onBlur" />
						</view>
					</view>
				</view>

				<view class="submit-area">
					<button class="submit-btn" @click="toLogin">
						<view class="btn-bg"></view>
						<text class="btn-text">立即找回</text>
						<view class="btn-arrow">
							<view class="arrow-line"></view>
							<view class="arrow-head"></view>
						</view>
					</button>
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
				code: '',
				phone: '',
				password: '',
				sending: false,
				sendTime: '获取验证码',
				count: 60,
				logining: false,
				focusKey: ''
			}
		},

		methods: {
			onFocus(key) {
				this.focusKey = key;
			},
			onBlur() {
				this.focusKey = '';
			},
			sendMsg() {
				const {
					phone
				} = this;
				if (!phone) {
					this.$queue.showToast("请输入手机号");
				} else if (phone.length !== 11) {
					this.$queue.showToast("请输入正确的手机号");
				} else {
					this.$queue.showLoading("正在发送验证码...");
					this.$Request.getT("/app/Login/sendMsg/" + phone + "/forget").then(res => {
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
					this.sendTime = '获取验证码'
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
				})
			},
			toLogin() {
				const {
					phone,
					password,
					code
				} = this;
				if (!phone) {
					this.$queue.showToast("请输入手机号");
				} else if (!password) {
					this.$queue.showToast("请设置密码");
				} else if (password.length < 6) {
					this.$queue.showToast("密码位数必须大于六位");
				} else {
					this.logining = true;
					this.$queue.showLoading("正在修改密码中...");
					this.$Request.post("/app/Login/forgetPwd", {
						pwd: password,
						phone: phone,
						msg: code
					}).then(res => {
						uni.hideLoading();
						if (res.code === 0) {
							uni.navigateTo({
								url: '/pages/public/loginphone'
							});
						} else {

							uni.showModal({
								showCancel: false,
								title: '密码找回失败',
								content: res.msg,
							});
						}
					});
				}
			},
		},

	}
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
		background: linear-gradient(180deg,
				#1a6fd6 0%,
				#2D8FFE 25%,
				#4A9FFF 50%,
				#6BB3FF 75%,
				#E8F4FD 100%);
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
		background-image:
			linear-gradient(rgba(255, 255, 255, 0.04) 1px, transparent 1px),
			linear-gradient(90deg, rgba(255, 255, 255, 0.04) 1px, transparent 1px);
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

	.step-indicator {
		position: relative;
		padding: 0 40rpx;
	}

	.step-line {
		position: absolute;
		top: 24rpx;
		left: 100rpx;
		right: 100rpx;
		height: 3rpx;
		background: rgba(255, 255, 255, 0.25);
	}

	.step-progress {
		width: 50%;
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
		width: 52rpx;
		height: 52rpx;
		border-radius: 50%;
		background: rgba(255, 255, 255, 0.2);
		border: 3rpx solid rgba(255, 255, 255, 0.5);
		display: flex;
		align-items: center;
		justify-content: center;
		margin-bottom: 16rpx;
		backdrop-filter: blur(8rpx);
	}

	.step-item.active .step-dot {
		background: #FFFFFF;
		border-color: #FFFFFF;
		box-shadow: 0 6rpx 24rpx rgba(45, 143, 254, 0.4);
	}

	.step-num {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.9);
		font-weight: 700;
	}

	.step-item.active .step-num {
		color: #2D8FFE;
	}

	.step-label {
		font-size: 24rpx;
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
		padding: 44rpx 36rpx;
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

	.brand-name {
		font-size: 34rpx;
		font-weight: 700;
		color: #1a1a2e;
		letter-spacing: 2rpx;
	}

	.brand-slogan {
		font-size: 22rpx;
		color: #8B95A5;
		margin-top: 6rpx;
		letter-spacing: 2rpx;
	}

	.card-header {
		margin-bottom: 28rpx;
	}

	.card-title {
		display: flex;
		align-items: center;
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

	.form-area {
		margin-bottom: 36rpx;
	}

	.form-row {
		display: flex;
		align-items: center;
		background: rgba(248, 250, 252, 0.8);
		border-radius: 20rpx;
		padding: 24rpx;
		margin-bottom: 20rpx;
		border: 2rpx solid transparent;
		transition: all 0.3s ease;
	}

	.form-row.focused {
		background: #FFFFFF;
		border-color: #2D8FFE;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.15);
	}

	.form-row.dual-row {
		padding: 18rpx 18rpx 18rpx 24rpx;
	}

	.input-icon {
		width: 56rpx;
		height: 56rpx;
		margin-right: 20rpx;
		flex-shrink: 0;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.icon-phone {
		position: relative;
		width: 36rpx;
		height: 48rpx;
	}

	.phone-body {
		width: 100%;
		height: 100%;
		border: 3rpx solid #2D8FFE;
		border-radius: 8rpx;
	}

	.phone-screen {
		position: absolute;
		top: 6rpx;
		left: 4rpx;
		right: 4rpx;
		height: 32rpx;
		background: #2D8FFE;
		border-radius: 2rpx;
		opacity: 0.2;
	}

	.icon-shield {
		position: relative;
		width: 40rpx;
		height: 44rpx;
	}

	.shield-body {
		width: 100%;
		height: 100%;
		border: 3rpx solid #2D8FFE;
		border-radius: 0 0 20rpx 20rpx;
		border-top: none;
	}

	.shield-check {
		position: absolute;
		top: 50%;
		left: 50%;
		width: 16rpx;
		height: 10rpx;
		border-left: 3rpx solid #2D8FFE;
		border-bottom: 3rpx solid #2D8FFE;
		transform: translate(-50%, -30%) rotate(-45deg);
	}

	.icon-lock {
		position: relative;
		width: 34rpx;
		height: 40rpx;
	}

	.lock-shackle {
		position: absolute;
		top: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 22rpx;
		height: 16rpx;
		border: 3rpx solid #2D8FFE;
		border-bottom: none;
		border-radius: 10rpx 10rpx 0 0;
	}

	.lock-body {
		position: absolute;
		bottom: 0;
		width: 100%;
		height: 26rpx;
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
		height: 8rpx;
		background: #2D8FFE;
	}

	.input-wrap {
		flex: 1;
		display: flex;
		flex-direction: column;
		min-width: 0;
	}

	.input-label {
		font-size: 24rpx;
		color: #8B95A5;
		margin-bottom: 8rpx;
		font-weight: 500;
	}

	.input-field {
		font-size: 30rpx;
		color: #1a1a2e;
		height: 44rpx;
		line-height: 44rpx;
	}

	.placeholder-style {
		color: #C5CCD6;
		font-size: 28rpx;
	}

	.code-section {
		flex: 1;
		display: flex;
		align-items: center;
		min-width: 0;
	}

	.code-input {
		width: 180rpx;
	}

	.send-btn-wrap {
		margin-left: 16rpx;
		flex-shrink: 0;
	}

	.send-btn {
		min-width: 170rpx;
		height: 68rpx;
		line-height: 68rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		color: #FFFFFF;
		font-size: 24rpx;
		font-weight: 600;
		border-radius: 16rpx;
		padding: 0 20rpx;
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
		font-size: 24rpx;
		font-weight: 600;
	}

	.submit-area {
		margin-bottom: 28rpx;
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
