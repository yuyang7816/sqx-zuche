<template>
	<view class="page">
		<view class="section-card">
			<view class="setting-item" @click="goNav('/my/setting/logOff')">
				<text class="setting-label">账号注销</text>
				<image class="setting-arrow" src="../../static/images/my/right.png" mode="aspectFit"></image>
			</view>
			<view class="setting-divider"></view>
			<view class="setting-item" @click="goNav('/my/setting/xieyi?key=prot_user&title=用户协议')">
				<text class="setting-label">用户协议</text>
				<image class="setting-arrow" src="../../static/images/my/right.png" mode="aspectFit"></image>
			</view>
			<view class="setting-divider"></view>
			<view class="setting-item" @click="goNav('/my/setting/xieyi?key=prot_privacy&title=隐私政策')">
				<text class="setting-label">隐私政策</text>
				<image class="setting-arrow" src="../../static/images/my/right.png" mode="aspectFit"></image>
			</view>
			<view class="setting-divider"></view>
			<view class="setting-item" @click="goNav('/my/setting/xieyi?key=sys_about_me&title=关于我们')">
				<text class="setting-label">关于我们</text>
				<image class="setting-arrow" src="../../static/images/my/right.png" mode="aspectFit"></image>
			</view>
			<view class="setting-divider"></view>
			<view class="setting-item" @click="goNav('/my/setting/xieyi?key=prot_user_cancel&title=注销协议')">
				<text class="setting-label">注销协议</text>
				<image class="setting-arrow" src="../../static/images/my/right.png" mode="aspectFit"></image>
			</view>
		</view>

		<view class="logout-btn" v-if="userId" @click="goOut">退出登录</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				userId: ''
			}
		},
		onLoad() {
			this.userId = uni.getStorageSync('userId')
		},
		methods: {
			goNav(e) {
				if (e == '/my/setting/logOff') {
					if (uni.getStorageSync('token')) {
						uni.navigateTo({
							url: e
						})
					} else {
						uni.showModal({
							title: '提示',
							content: '您还未登录,请先登录',
							success: function(res) {
								if (res.confirm) {
									uni.navigateTo({
										url: '/pages/public/login'
									})
								}
							}
						})
					}
				} else {
					uni.navigateTo({
						url: e
					})
				}
			},
			goOut() {
				uni.showModal({
					title: '提示',
					content: '确定退出登录吗？',
					success: function(res) {
						if (res.confirm) {
							uni.clearStorageSync()
							uni.showToast({
								title: '退出成功！',
								icon: 'none'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 500)
						}
					}
				})
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #E4EDF8;
	}

	.page {
		position: relative;
		min-height: 100vh;
		padding: 24rpx 32rpx 48rpx;
		box-sizing: border-box;
		background: linear-gradient(180deg, #c8dcfb 0%, #dce8f7 28%, #E8EFF8 55%, #F0F4F8 100%);
		overflow: hidden;

		&::before {
			content: '';
			position: absolute;
			top: -120rpx;
			right: -80rpx;
			width: 360rpx;
			height: 360rpx;
			border-radius: 50%;
			background: radial-gradient(circle, rgba(255, 255, 255, 0.55) 0%, rgba(255, 255, 255, 0) 72%);
			pointer-events: none;
		}
	}

	.section-card {
		position: relative;
		z-index: 1;
		background: rgba(255, 255, 255, 0.96);
		border-radius: 24rpx;
		box-shadow: 0 8rpx 28rpx rgba(45, 143, 254, 0.08);
		border: 1rpx solid rgba(255, 255, 255, 0.85);
		overflow: hidden;
	}

	.setting-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 32rpx 28rpx;
		transition: background 0.2s ease;

		&:active {
			background: rgba(45, 143, 254, 0.04);
		}
	}

	.setting-label {
		font-size: 30rpx;
		font-weight: 500;
		color: #1A1A2E;
		line-height: 1.4;
	}

	.setting-arrow {
		width: 14rpx;
		height: 26rpx;
		flex-shrink: 0;
		opacity: 0.45;
	}

	.setting-divider {
		height: 1rpx;
		margin: 0 28rpx;
		background: linear-gradient(to right, transparent, #E8ECF2, transparent);
	}

	.logout-btn {
		position: relative;
		z-index: 1;
		margin-top: 48rpx;
		height: 92rpx;
		line-height: 92rpx;
		text-align: center;
		font-size: 32rpx;
		font-weight: 600;
		color: #FFFFFF;
		background: linear-gradient(135deg, #2D8FFE 0%, #1a6fd9 100%);
		border-radius: 46rpx;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.3);
		transition: all 0.2s ease;

		&:active {
			transform: scale(0.98);
			box-shadow: 0 4rpx 16rpx rgba(45, 143, 254, 0.2);
		}
	}
</style>
