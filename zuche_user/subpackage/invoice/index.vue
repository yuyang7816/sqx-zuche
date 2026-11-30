<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<view class="header-content">
				<view class="page-title">发票中心</view>
				<view class="page-subtitle">管理您的发票申请与记录</view>
			</view>
		</view>

		<!-- 内容区域 -->
		<view class="content-wrapper">
			<!-- 发票功能卡片 -->
			<view class="feature-card">
				<!-- 申请开票 -->
				<view class="feature-item" @click="goNav('./Invoicing')">
					<view class="item-left">
						<view class="item-icon blue">
							<u-icon name="file-text-fill" color="#2D8FFE" size="36rpx"></u-icon>
						</view>
						<view class="item-info">
							<text class="item-title">申请开票</text>
							<text class="item-desc">在线提交发票申请</text>
						</view>
					</view>
					<view class="item-right">
						<u-icon name="arrow-right" color="#C8CED8" size="28rpx"></u-icon>
					</view>
				</view>

				<view class="item-divider"></view>

				<!-- 开票记录 -->
				<view class="feature-item" @click="goNav('./kpjl')">
					<view class="item-left">
						<view class="item-icon green">
							<u-icon name="order" color="#52C41A" size="36rpx"></u-icon>
						</view>
						<view class="item-info">
							<text class="item-title">开票记录</text>
							<text class="item-desc">查看历史开票记录</text>
						</view>
					</view>
					<view class="item-right">
						<u-icon name="arrow-right" color="#C8CED8" size="28rpx"></u-icon>
					</view>
				</view>

				<view class="item-divider"></view>

				<!-- 开票说明 -->
				<view class="feature-item" @click="goNav('/subpackage/invoice/kpsm')">
					<view class="item-left">
						<view class="item-icon orange">
							<u-icon name="question-circle-fill" color="#FF9500" size="36rpx"></u-icon>
						</view>
						<view class="item-info">
							<text class="item-title">开票说明</text>
							<text class="item-desc">了解开票规则与流程</text>
						</view>
					</view>
					<view class="item-right">
						<u-icon name="arrow-right" color="#C8CED8" size="28rpx"></u-icon>
					</view>
				</view>
			</view>

			<!-- 发票提示 -->
			<view class="tips-card">
				<view class="tips-icon">
					<u-icon name="info-circle" color="#2D8FFE" size="28rpx"></u-icon>
				</view>
				<text class="tips-text">发票将在申请后3-5个工作日内开具，请耐心等待</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {}
		},
		onLoad(e) {},
		methods: {
			goNav(url) {
				uni.navigateTo({
					url
				})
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
		height: 260rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 50%, #6BB3FF 100%);
		border-radius: 0 0 40rpx 40rpx;
		position: relative;
		overflow: hidden;
	}

	.header-bg::before {
		content: '';
		position: absolute;
		top: -60rpx;
		right: -40rpx;
		width: 220rpx;
		height: 220rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.header-bg::after {
		content: '';
		position: absolute;
		bottom: 30rpx;
		left: -40rpx;
		width: 160rpx;
		height: 160rpx;
		background: rgba(255, 255, 255, 0.04);
		border-radius: 50%;
	}

	.header-content {
		padding: 60rpx 40rpx 40rpx;
		position: relative;
		z-index: 1;
	}

	.page-title {
		font-size: 44rpx;
		font-weight: 700;
		color: #ffffff;
		margin-bottom: 10rpx;
		letter-spacing: 2rpx;
	}

	.page-subtitle {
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

	/* 功能卡片 */
	.feature-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 16rpx 30rpx;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.feature-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 28rpx 0;
		transition: transform 0.2s;
	}

	.feature-item:active {
		transform: scale(0.98);
	}

	.item-left {
		display: flex;
		align-items: center;
		flex: 1;
		min-width: 0;
	}

	.item-icon {
		width: 80rpx;
		height: 80rpx;
		border-radius: 20rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 24rpx;
		flex-shrink: 0;
	}

	.item-icon.blue {
		background: linear-gradient(135deg, rgba(45, 143, 254, 0.12) 0%, rgba(45, 143, 254, 0.06) 100%);
	}

	.item-icon.green {
		background: linear-gradient(135deg, rgba(82, 196, 26, 0.12) 0%, rgba(82, 196, 26, 0.06) 100%);
	}

	.item-icon.orange {
		background: linear-gradient(135deg, rgba(255, 149, 0, 0.12) 0%, rgba(255, 149, 0, 0.06) 100%);
	}

	.item-info {
		display: flex;
		flex-direction: column;
		gap: 8rpx;
	}

	.item-title {
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	.item-desc {
		font-size: 24rpx;
		color: #999999;
	}

	.item-right {
		width: 56rpx;
		height: 56rpx;
		background: #F5F7FA;
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-shrink: 0;
	}

	.item-divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F0F0 20%, #F0F0F0 80%, transparent 100%);
	}

	/* 提示卡片 */
	.tips-card {
		margin-top: 24rpx;
		background: linear-gradient(135deg, #F0F7FF 0%, #E8F1FF 100%);
		border-radius: 20rpx;
		padding: 24rpx 30rpx;
		display: flex;
		align-items: flex-start;
		gap: 16rpx;
	}

	.tips-icon {
		flex-shrink: 0;
		margin-top: 2rpx;
	}

	.tips-text {
		font-size: 26rpx;
		color: #2D8FFE;
		line-height: 1.6;
		font-weight: 500;
	}
</style>