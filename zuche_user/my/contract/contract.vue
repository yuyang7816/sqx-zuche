<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<view class="header-content">
				<view class="header-title">租赁合同</view>
				<view class="header-subtitle">请确认合同内容并填写接收邮箱</view>
			</view>
		</view>

		<!-- 内容区域 -->
		<view class="content-wrapper">
			<!-- 合同预览卡片 -->
			<view class="section-card">
				<view class="section-header">
					<view class="section-icon">
						<u-icon name="file-text" color="#2D8FFE" size="36rpx"></u-icon>
					</view>
					<text class="section-title">合同预览</text>
					<view class="view-all-btn" @click="checkContract(0)">
						<text>查看全部</text>
						<u-icon name="arrow-right" color="#2D8FFE" size="22rpx"></u-icon>
					</view>
				</view>

				<!-- 合同图片列表 -->
				<view class="contract-gallery">
					<view 
						class="contract-item" 
						v-for="(img, index) in contractUrl" 
						:key="index"
						@click="checkContract(index)"
					>
						<image :src="img" mode="aspectFill" class="contract-image"></image>
						<view class="contract-overlay">
							<u-icon name="eye-fill" color="#ffffff" size="32rpx"></u-icon>
						</view>
						<view class="page-tag">第{{index + 1}}页</view>
					</view>
				</view>
			</view>

			<!-- 邮箱信息卡片 -->
			<view class="section-card email-card">
				<view class="section-header">
					<view class="section-icon">
						<u-icon name="email" color="#2D8FFE" size="36rpx"></u-icon>
					</view>
					<text class="section-title">接收邮箱</text>
				</view>

				<!-- 已填写邮箱 -->
				<view class="email-display" v-if="orderInfo.userEmail">
					<view class="email-icon">
						<u-icon name="email-fill" color="#2D8FFE" size="40rpx"></u-icon>
					</view>
					<view class="email-info">
						<text class="email-address">{{email}}</text>
						<text class="email-status">合同将发送至该邮箱</text>
					</view>
					<view class="email-badge">已绑定</view>
				</view>

				<!-- 未填写邮箱 -->
				<view class="email-form" v-if="!orderInfo.userEmail">
					<view class="email-input-wrapper">
						<u-input 
							border="none" 
							v-model="email" 
							placeholder="请输入您的邮箱地址"
							fontSize="28rpx"
							clearable
						>
							<template slot="prefix">
								<u-icon name="email" color="#999999" size="32rpx" style="margin-right: 16rpx;"></u-icon>
							</template>
						</u-input>
					</view>
					<view class="email-tip">
						<u-icon name="info-circle" color="#FF9500" size="24rpx" style="margin-right: 8rpx;"></u-icon>
						<text>合同签署后将发送至该邮箱，请确保邮箱地址正确</text>
					</view>
				</view>
			</view>

			<!-- 底部安全区域 -->
			<view class="bottom-safe"></view>
		</view>

		<!-- 底部固定操作栏 -->
		<view class="fixed-footer" v-if="!orderInfo.userEmail">
			<view class="submit-btn" @click="sendRentalContract">
				<text>确认并发送合同</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				email: '',
				contractUrl: '',
				orderId: '',
				orderInfo: {}
			};
		},
		onLoad(e) {
			this.contractUrl = e.contractUrl
			this.orderId = e.orderId
			this.getOrderDetail()
		},
		methods: {
			sendRentalContract() {
				if (!this.email) {
					uni.showToast({
						title: '请填写您的邮箱',
						icon: 'none'
					})
					return
				}
				let data = {
					userEmail: this.email,
					orderId: this.orderId
				}
				this.$Request.postJson('/app/order/sendRentalContract', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '提交成功'
						})
						setTimeout(() => {
							uni.navigateBack()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			getOrderDetail() {
				this.$Request.postJson('/app/order/info', {
					orderId: this.orderId,
					userId: uni.getStorageSync('userId')
				}).then(res => {
					if (res.code == 0) {
						this.contractUrl = res.data.contractUrl.split(',')
						this.email = res.data.userEmail ? res.data.userEmail : ''
						this.orderInfo = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			checkContract(index) {
				let that = this;
				let urls = this.contractUrl;
				uni.previewImage({
					current: index,
					urls: urls
				});
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #F5F7FA;
	}

	.page-container {
		min-height: 100vh;
		position: relative;
	}

	/* 顶部渐变背景 */
	.header-bg {
		height: 280rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 50%, #6BB3FF 100%);
		border-radius: 0 0 40rpx 40rpx;
		position: relative;
		overflow: hidden;
	}

	.header-bg::before {
		content: '';
		position: absolute;
		top: -60rpx;
		right: -60rpx;
		width: 240rpx;
		height: 240rpx;
		background: rgba(255, 255, 255, 0.08);
		border-radius: 50%;
	}

	.header-bg::after {
		content: '';
		position: absolute;
		bottom: 40rpx;
		left: -40rpx;
		width: 160rpx;
		height: 160rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.header-content {
		padding: 60rpx 40rpx 40rpx;
		position: relative;
		z-index: 1;
	}

	.header-title {
		font-size: 44rpx;
		font-weight: 700;
		color: #ffffff;
		margin-bottom: 12rpx;
		letter-spacing: 2rpx;
	}

	.header-subtitle {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.85);
		font-weight: 400;
	}

	/* 内容区域 */
	.content-wrapper {
		padding: 0 30rpx;
		margin-top: -40rpx;
		position: relative;
		z-index: 2;
	}

	/* 卡片通用样式 */
	.section-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 24rpx;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.section-header {
		display: flex;
		align-items: center;
		margin-bottom: 24rpx;
	}

	.section-icon {
		width: 56rpx;
		height: 56rpx;
		background: rgba(45, 143, 254, 0.08);
		border-radius: 14rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 16rpx;
	}

	.section-title {
		flex: 1;
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	.view-all-btn {
		display: flex;
		align-items: center;
		gap: 6rpx;
		padding: 8rpx 20rpx;
		background: rgba(45, 143, 254, 0.08);
		border-radius: 24rpx;
	}

	.view-all-btn text {
		font-size: 24rpx;
		color: #2D8FFE;
		font-weight: 500;
	}

	/* 合同图片画廊 */
	.contract-gallery {
		display: flex;
		flex-wrap: wrap;
		gap: 20rpx;
	}

	.contract-item {
		width: calc(50% - 10rpx);
		height: 280rpx;
		border-radius: 16rpx;
		overflow: hidden;
		position: relative;
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.08);
	}

	.contract-image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.contract-overlay {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: rgba(0, 0, 0, 0.3);
		display: flex;
		align-items: center;
		justify-content: center;
		opacity: 0;
		transition: opacity 0.3s;
	}

	.contract-item:active .contract-overlay {
		opacity: 1;
	}

	.page-tag {
		position: absolute;
		bottom: 12rpx;
		right: 12rpx;
		padding: 4rpx 16rpx;
		background: rgba(0, 0, 0, 0.5);
		border-radius: 8rpx;
		font-size: 22rpx;
		color: #ffffff;
	}

	/* 邮箱展示 */
	.email-display {
		display: flex;
		align-items: center;
		padding: 24rpx;
		background: linear-gradient(135deg, rgba(45, 143, 254, 0.05) 0%, rgba(45, 143, 254, 0.02) 100%);
		border-radius: 16rpx;
		border: 1rpx solid rgba(45, 143, 254, 0.1);
	}

	.email-icon {
		width: 72rpx;
		height: 72rpx;
		background: rgba(45, 143, 254, 0.1);
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 20rpx;
		flex-shrink: 0;
	}

	.email-info {
		flex: 1;
		display: flex;
		flex-direction: column;
	}

	.email-address {
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
		margin-bottom: 6rpx;
	}

	.email-status {
		font-size: 24rpx;
		color: #999999;
	}

	.email-badge {
		padding: 6rpx 20rpx;
		background: rgba(45, 143, 254, 0.1);
		border-radius: 20rpx;
		font-size: 22rpx;
		color: #2D8FFE;
		font-weight: 500;
	}

	/* 邮箱表单 */
	.email-form {
		margin-top: 8rpx;
	}

	.email-input-wrapper {
		width: 100%;
		height: 96rpx;
		background: #F5F7FA;
		border-radius: 16rpx;
		padding: 0 24rpx;
		display: flex;
		align-items: center;
	}

	::v-deep .u-input {
		background: transparent !important;
	}

	.email-tip {
		display: flex;
		align-items: flex-start;
		margin-top: 16rpx;
		padding: 0 8rpx;
	}

	.email-tip text {
		font-size: 24rpx;
		color: #FF9500;
		line-height: 1.5;
	}

	/* 底部安全区域 */
	.bottom-safe {
		height: 160rpx;
	}

	/* 固定底部 */
	.fixed-footer {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		padding: 20rpx 30rpx;
		padding-bottom: calc(20rpx + env(safe-area-inset-bottom));
		background: rgba(255, 255, 255, 0.95);
		backdrop-filter: blur(10rpx);
		border-top: 1rpx solid rgba(0, 0, 0, 0.04);
		z-index: 100;
	}

	.submit-btn {
		width: 100%;
		height: 92rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		border-radius: 46rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.3);
		transition: transform 0.2s;
	}

	.submit-btn:active {
		transform: scale(0.98);
	}

	.submit-btn text {
		font-size: 32rpx;
		font-weight: 600;
		color: #ffffff;
		letter-spacing: 2rpx;
	}
</style>