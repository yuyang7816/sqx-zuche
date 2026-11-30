<template>
	<view class="still-container">
		<view class="info-card" v-if="Object.keys(dataInfo).length > 0">
			<view class="card-header">
				<view class="header-icon purple">
					<u-icon name="car-fill" color="#722ED1" size="32rpx"></u-icon>
				</view>
				<text class="header-title">还车信息</text>
			</view>

			<view class="info-list">
				<view class="info-row">
					<view class="info-label">
						<view class="label-dot purple"></view>
						<text>还车里程</text>
					</view>
					<view class="info-value">
						<text class="value-number">{{dataInfo.mileage || '0'}}</text>
						<text class="value-unit">km</text>
					</view>
				</view>

				<view class="info-divider"></view>

				<view class="info-row">
					<view class="info-label">
						<view class="label-dot purple"></view>
						<text>还车油（电）量</text>
					</view>
					<view class="info-value">
						<text class="value-number">{{dataInfo.oilNum || '0'}}</text>
						<text class="value-unit">%</text>
					</view>
				</view>

				<view class="info-divider"></view>

				<view class="info-row">
					<view class="info-label">
						<view class="label-dot purple"></view>
						<text>预订还车时间</text>
					</view>
					<view class="info-value time-value">
						{{dataInfo.backTime || '—'}}
					</view>
				</view>

				<view class="info-divider"></view>

				<view class="info-row">
					<view class="info-label">
						<view class="label-dot purple"></view>
						<text>实际还车时间</text>
					</view>
					<view class="info-value time-value">
						{{dataInfo.actualTime || '—'}}
					</view>
				</view>
			</view>
		</view>

		<view class="image-card" v-if="Object.keys(dataInfo).length > 0 && dataInfo.carInfoImg">
			<view class="card-header">
				<view class="header-icon orange">
					<u-icon name="photo" color="#FF9500" size="32rpx"></u-icon>
				</view>
				<text class="header-title">车辆油(电)表正面图</text>
				<text class="image-count">{{dataInfo.carInfoImg.split(',').length}}张</text>
			</view>
			<view class="image-grid">
				<view
					class="image-item"
					v-for="(img, index) in dataInfo.carInfoImg.split(',')"
					:key="index"
					@click="checkContract(dataInfo.carInfoImg.split(','), index)"
				>
					<image :src="img" mode="aspectFill" class="grid-image"></image>
					<view class="image-overlay">
						<u-icon name="eye-fill" color="#ffffff" size="28rpx"></u-icon>
					</view>
				</view>
			</view>
		</view>

		<view class="image-card" v-if="Object.keys(dataInfo).length > 0 && dataInfo.verifyImg">
			<view class="card-header">
				<view class="header-icon green">
					<u-icon name="camera-fill" color="#52C41A" size="32rpx"></u-icon>
				</view>
				<text class="header-title">验车图</text>
				<text class="image-count">{{dataInfo.verifyImg.split(',').length}}张</text>
			</view>
			<view class="image-grid">
				<view
					class="image-item"
					v-for="(img, index) in dataInfo.verifyImg.split(',')"
					:key="index"
					@click="checkContract(dataInfo.verifyImg.split(','), index)"
				>
					<image :src="img" mode="aspectFill" class="grid-image"></image>
					<view class="image-overlay">
						<u-icon name="eye-fill" color="#ffffff" size="28rpx"></u-icon>
					</view>
				</view>
			</view>
		</view>

		<view class="empty-state" v-if="Object.keys(dataInfo).length === 0">
			<u-empty mode="news" text="暂未上传" iconColor="#CCCCCC" iconSize="120"></u-empty>
		</view>
	</view>
</template>

<script>
	export default {
		props: {
			dataInfo: {
				type: Object,
				default: {}
			}
		},
		methods: {
			checkContract(urls, index) {
				uni.previewImage({
					current: index,
					urls: urls
				});
			}
		}
	}
</script>

<style lang="scss" scoped>
	.still-container {
		padding: 0;
	}

	.info-card,
	.image-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 24rpx;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.card-header {
		display: flex;
		align-items: center;
		margin-bottom: 24rpx;
	}

	.header-icon {
		width: 56rpx;
		height: 56rpx;
		border-radius: 14rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 16rpx;
	}

	.header-icon.purple {
		background: rgba(114, 46, 209, 0.1);
	}

	.header-icon.orange {
		background: rgba(255, 149, 0, 0.1);
	}

	.header-icon.green {
		background: rgba(82, 196, 26, 0.1);
	}

	.header-title {
		flex: 1;
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	.image-count {
		font-size: 24rpx;
		color: #999999;
		font-weight: 400;
	}

	.info-list {
		display: flex;
		flex-direction: column;
	}

	.info-row {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 28rpx 0;
	}

	.info-divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F0F0 20%, #F0F0F0 80%, transparent 100%);
	}

	.info-label {
		display: flex;
		align-items: center;
		gap: 12rpx;
	}

	.label-dot {
		width: 8rpx;
		height: 8rpx;
		border-radius: 50%;
	}

	.label-dot.purple {
		background: #722ED1;
	}

	.info-label text {
		font-size: 28rpx;
		color: #666666;
	}

	.info-value {
		display: flex;
		align-items: baseline;
		gap: 4rpx;
	}

	.value-number {
		font-size: 32rpx;
		font-weight: 700;
		color: #722ED1;
	}

	.value-unit {
		font-size: 24rpx;
		color: #999999;
		font-weight: 400;
	}

	.time-value {
		font-size: 26rpx;
		color: #333333;
		font-weight: 500;
	}

	.image-grid {
		display: flex;
		flex-wrap: wrap;
		gap: 16rpx;
	}

	.image-item {
		width: calc(33.333% - 11rpx);
		height: 200rpx;
		border-radius: 16rpx;
		overflow: hidden;
		position: relative;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.06);
	}

	.grid-image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.image-overlay {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: rgba(0, 0, 0, 0.35);
		display: flex;
		align-items: center;
		justify-content: center;
		opacity: 0;
		transition: opacity 0.3s ease;
	}

	.image-item:active .image-overlay {
		opacity: 1;
	}

	.empty-state {
		padding: 120rpx 0;
	}
</style>
