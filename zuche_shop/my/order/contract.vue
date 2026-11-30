<template>
	<view class="page-container">
		<view class="header-bg">
			<view class="header-content">
				<view class="header-title">租赁合同</view>
				<view class="header-subtitle">查看已上传的租车合同</view>
			</view>
		</view>

		<view class="content-wrapper">
			<view class="section-card">
				<view class="section-header">
					<view class="section-icon">
						<u-icon name="file-text" color="#2D8FFE" size="36rpx"></u-icon>
					</view>
					<text class="section-title">合同预览</text>
					<view class="view-all-btn" @click="checkContract(0)" v-if="contractUrl.length">
						<text>查看全部</text>
						<u-icon name="arrow-right" color="#2D8FFE" size="22rpx"></u-icon>
					</view>
				</view>

				<view class="contract-gallery" v-if="contractUrl.length">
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

				<view class="empty-gallery" v-else>
					<u-icon name="photo" color="#CCCCCC" size="64rpx"></u-icon>
					<text>暂无合同图片</text>
				</view>
			</view>

			<view class="section-card email-card" v-if="email">
				<view class="section-header">
					<view class="section-icon">
						<u-icon name="email" color="#2D8FFE" size="36rpx"></u-icon>
					</view>
					<text class="section-title">用户邮箱</text>
				</view>
				<view class="email-display">
					<view class="email-icon">
						<u-icon name="email-fill" color="#2D8FFE" size="40rpx"></u-icon>
					</view>
					<view class="email-info">
						<text class="email-address">{{email}}</text>
						<text class="email-status">用户填写的合同接收邮箱</text>
					</view>
				</view>
			</view>

			<view class="bottom-safe"></view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				email: '',
				contractUrl: [],
				orderId: ''
			};
		},
		onLoad(e) {
			this.orderId = e.orderId
			this.getOrderDetail()
		},
		methods: {
			getOrderDetail() {
				this.$Request.postJson('/app/order/info', {
					orderId: this.orderId,
					userId: uni.getStorageSync('userId')
				}).then(res => {
					if (res.code == 0) {
						this.contractUrl = res.data.contractUrl ? res.data.contractUrl.split(',') : []
						this.email = res.data.userEmail || ''
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			checkContract(index) {
				if (!this.contractUrl.length) return
				uni.previewImage({
					current: index,
					urls: this.contractUrl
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

	.header-bg {
		height: 280rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 50%, #6BB3FF 100%);
		border-radius: 0 0 40rpx 40rpx;
		position: relative;
		overflow: hidden;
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

	.content-wrapper {
		padding: 0 30rpx;
		margin-top: -40rpx;
		position: relative;
		z-index: 2;
	}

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

	.empty-gallery {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		padding: 80rpx 0;
		gap: 16rpx;
	}

	.empty-gallery text {
		font-size: 26rpx;
		color: #999999;
	}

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

	.bottom-safe {
		height: 40rpx;
	}
</style>
