<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<!-- 用户信息 -->
			<view class="user-section">
				<view class="user-info" @click="handleUserInfoClick">
					<view class="avatar-wrap">
						<image :src="avatar || '/static/logo.png'" mode="aspectFill" class="avatar"></image>
						<view class="avatar-badge" v-if="userId"></view>
					</view>
					<view class="user-meta">
						<text class="user-name">{{userName || '点击登录'}}</text>
						<text class="user-role" v-if="userId">商户端</text>
					</view>
				</view>
				<view class="setting-btn" v-if="userId" @click="goNav('/my/setting/index')">
					<u-icon name="setting-fill" color="#ffffff" size="36rpx"></u-icon>
				</view>
			</view>

			<!-- 核心数据卡片 -->
			<view class="stats-card">
				<view class="stats-header">
					<text class="stats-title">经营概览</text>
					<text class="stats-date">今日</text>
				</view>
				<view class="stats-grid">
					<view class="stats-item">
						<view class="stats-value">
							<text class="currency">¥</text>
							<text class="number">{{shopIndexData.totalMoney > 0 ? shopIndexData.totalMoney : '0.00'}}</text>
						</view>
						<text class="stats-label">总收益</text>
					</view>
					<view class="stats-divider"></view>
					<view class="stats-item">
						<text class="stats-value number">{{shopIndexData.totalCar || '0'}}</text>
						<text class="stats-label">总车辆</text>
					</view>
					<view class="stats-divider"></view>
					<view class="stats-item">
						<text class="stats-value number">{{shopIndexData.totalorder || '0'}}</text>
						<text class="stats-label">订单量</text>
					</view>
				</view>
			</view>
		</view>

		<!-- 内容区域 -->
		<view class="content-wrapper">
			<!-- 租车订单 -->
			<view class="section-card">
				<view class="section-header" @click="goOrder()">
					<view class="header-left">
						<view class="section-icon blue">
							<u-icon name="order" color="#2D8FFE" size="28rpx"></u-icon>
						</view>
						<text class="section-title">租车订单</text>
					</view>
					<view class="header-right">
						<text>查看全部</text>
						<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
					</view>
				</view>
				<view class="order-grid">
					<view class="order-item" @click="goOrder(2)">
						<view class="order-badge" v-if="shopIndexData.waitPickupCarNum > 0">{{shopIndexData.waitPickupCarNum}}</view>
						<text class="order-num">{{shopIndexData.waitPickupCarNum || '0'}}</text>
						<text class="order-label">待取车</text>
					</view>
					<view class="order-item" @click="goOrder(3)">
						<view class="order-badge" v-if="shopIndexData.towardNum > 0">{{shopIndexData.towardNum}}</view>
						<text class="order-num">{{shopIndexData.towardNum || '0'}}</text>
						<text class="order-label">进行中</text>
					</view>
					<view class="order-item" @click="goOrder(4)">
						<text class="order-num">{{shopIndexData.returnedCarNum || '0'}}</text>
						<text class="order-label">已还车</text>
					</view>
					<view class="order-item" @click="goOrder(7)">
						<text class="order-num gray">{{shopIndexData.canceledNum || '0'}}</text>
						<text class="order-label">已取消</text>
					</view>
				</view>
			</view>

			<!-- 车辆管理 -->
			<view class="section-card">
				<view class="section-header" @click="goNav('/my/car/car')">
					<view class="header-left">
						<view class="section-icon green">
							<u-icon name="car-fill" color="#52C41A" size="28rpx"></u-icon>
						</view>
						<text class="section-title">车辆管理</text>
					</view>
					<view class="header-right">
						<text>查看全部</text>
						<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
					</view>
				</view>
				<view class="car-grid">
					<view class="car-item">
						<text class="car-num">{{shopIndexData.totalCar || '0'}}</text>
						<text class="car-label">全部车辆</text>
					</view>
					<view class="car-divider"></view>
					<view class="car-item">
						<text class="car-num">{{shopIndexData.totalFreeCar || '0'}}</text>
						<text class="car-label">剩余车辆</text>
					</view>
					<view class="car-divider"></view>
					<view class="car-item add-car" @click="goNav('/my/car/addCar')">
						<view class="add-icon">
							<u-icon name="plus" color="#2D8FFE" size="36rpx"></u-icon>
						</view>
						<text class="car-label">添加新车型</text>
					</view>
				</view>
			</view>

			<!-- 待审核 -->
			<view class="section-card">
				<view class="section-header" @click="goAudit()">
					<view class="header-left">
						<view class="section-icon orange">
							<u-icon name="clock-fill" color="#FF9500" size="28rpx"></u-icon>
						</view>
						<text class="section-title">租车修改待审核</text>
					</view>
					<view class="header-right">
						<text>查看全部</text>
						<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
					</view>
				</view>
				<view class="audit-grid">
					<view class="audit-item" @click="goAudit('renew')">
						<text class="audit-num">{{shopIndexData.renewalNum || '0'}}</text>
						<text class="audit-label">续时订单</text>
					</view>
					<view class="audit-item" @click="goAudit('updateReturnedCar')">
						<text class="audit-num">{{shopIndexData.updateReturnedCarNum || '0'}}</text>
						<text class="audit-label">还车地点</text>
					</view>
					<view class="audit-item" @click="goAudit('updateTakeCar')">
						<text class="audit-num">{{shopIndexData.updateTakeCarNum || '0'}}</text>
						<text class="audit-label">取还时间</text>
					</view>
					<view class="audit-item" @click="goAudit('updateTakeAndReturn')">
						<text class="audit-num">{{shopIndexData.updateTakeAndReturnTimeNum || '0'}}</text>
						<text class="audit-label">取还地点</text>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import { isLoggedIn, requireLogin, checkShopReady as verifyShopReady, guardNav } from '@/utils/authGuard.js'
	import { syncTabBarBadgeFromStorage } from '@/utils/tabBarBadge.js'

	export default {
		data() {
			return {
				userName: '',
				avatar: '',
				shopIndexData: {
					totalRevenue: 0,
					totalCar: 0,
					totalorder: 0,
					userNum: 0,
					waitPickupCarNum: 0,
					towardNum: 0,
					returnedCarNum: 0,
					canceledNum: 0,
					allNum: 0,
					surplusNum: 0,
					renewalNum: 0,
					updateReturnedCarNum: 0,
					updateTakeCarNum: 0,
					updateTakeAndReturnTimeNum: 0,
					totalMoney: 0,
					totalFreeCar: 0
				},
				shopStatus: "",
				userId: ''
			}
		},
		onTabItemTap() {
			if (isLoggedIn()) {
				this.refreshHomeData()
			}
		},
		onShow() {
			syncTabBarBadgeFromStorage()
			this.userId = isLoggedIn() ? uni.getStorageSync('userId') : ''
			if (isLoggedIn()) {
				this.refreshHomeData()
			} else {
				this.userName = '登录'
				this.avatar = ''
				this.shopIndexData = {}
				this.shopStatus = ''
			}
		},
		methods: {
			refreshHomeData() {
				const needRefresh = uni.getStorageSync('shopIndexNeedRefresh')
				if (needRefresh) {
					uni.removeStorageSync('shopIndexNeedRefresh')
				}
				this.getUserInfo()
			},
			handleUserInfoClick() {
				if (!isLoggedIn()) {
					this.goLogin()
					return
				}
				this.goNav('/my/zhaomu/zhaomu')
			},
			goLogin() {
				uni.navigateTo({
					url: '/pages/public/login'
				})
			},
			checkShopReady() {
				if (!requireLogin()) {
					return false
				}
				return verifyShopReady(this.shopStatus)
			},
			goOrder(status) {
				if (!this.checkShopReady()) {
					return
				}
				if (status !== undefined && status !== null && status !== '') {
					uni.setStorageSync('shopOrderTabStatus', status)
				} else {
					uni.setStorageSync('shopOrderTabStatus', 'all')
				}
				uni.switchTab({
					url: '/pages/order/index'
				})
			},
			goAudit(type) {
				if (!this.checkShopReady()) {
					return
				}
				let url = '/my/order/order'
				if (type) {
					url += '?type=' + type
				}
				uni.navigateTo({
					url: url
				})
			},
			getUserInfo() {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						this.avatar = res.data.avatar
						this.userName = res.data.userName
						uni.setStorageSync('userId', res.data.userId)
						this.$Request.getT('/app/shop/userShop').then(red => {
							if (red.code == 0) {
								if (red.data) {
									this.userName = red.data.shopName ? red.data.shopName : res.data.userName
									this.phone = red.data.phone ? red.data.phone : '暂无'
									this.shopStatus = red.data.status
									uni.setStorageSync('shopId', red.data.id)

									this.$Request.postJson("/app/order/shopOrderData", {
										shopId: red.data.id
									}).then(rep => {
										if (rep.code == 0) {
											this.shopIndexData.waitPickupCarNum = rep.data.waitPickupCarNum
											this.shopIndexData.towardNum = rep.data.towardNum
											this.shopIndexData.returnedCarNum = rep.data.returnedCarNum
											this.shopIndexData.canceledNum = rep.data.canceledNum
											this.shopIndexData.renewalNum = rep.data.renewalNum
											this.shopIndexData.updateReturnedCarNum = rep.data.updateReturnedCarNum
											this.shopIndexData.updateTakeCarNum = rep.data.updateTakeCarNum
											this.shopIndexData.updateTakeAndReturnTimeNum = rep.data.updateTakeAndReturnTimeNum
										} else {
											uni.showToast({
												title: rep.msg,
												icon: 'none'
											})
										}
									});
									this.$Request.postJson("/app/order/shopHomeData", {
										shopId: red.data.id
									}).then(ress => {
										if (ress.code == 0) {
											this.shopIndexData.totalMoney = ress.data.totalMoney
											this.shopIndexData.totalCar = ress.data.totalCar
											this.shopIndexData.totalorder = ress.data.totalOrder
											this.shopIndexData.totalFreeCar = ress.data.totalFreeCar
										} else {
											uni.showToast({
												title: ress.msg,
												icon: 'none'
											})
										}
									});
								} else {
									this.shopStatus = ''
									uni.removeStorageSync('shopId')
								}
							}
						})
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				});
			},
			goNav(url) {
				if (!guardNav(url, this.shopStatus)) {
					return
				}
				uni.navigateTo({ url: url })
			},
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
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 50%, #6BB3FF 100%);
		border-radius: 0 0 40rpx 40rpx;
		padding: 40rpx 30rpx 60rpx;
		position: relative;
		overflow: hidden;
	}

	.header-bg::before {
		content: '';
		position: absolute;
		top: -80rpx;
		right: -60rpx;
		width: 280rpx;
		height: 280rpx;
		background: rgba(255, 255, 255, 0.05);
		border-radius: 50%;
	}

	.header-bg::after {
		content: '';
		position: absolute;
		bottom: 20rpx;
		left: -60rpx;
		width: 200rpx;
		height: 200rpx;
		background: rgba(255, 255, 255, 0.03);
		border-radius: 50%;
	}

	/* 用户信息 */
	.user-section {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 40rpx;
		position: relative;
		z-index: 1;
	}

	.user-info {
		display: flex;
		align-items: center;
		gap: 20rpx;
	}

	.avatar-wrap {
		position: relative;
	}

	.avatar {
		width: 88rpx;
		height: 88rpx;
		border-radius: 50%;
		border: 4rpx solid rgba(255, 255, 255, 0.3);
	}

	.avatar-badge {
		position: absolute;
		bottom: 4rpx;
		right: 4rpx;
		width: 20rpx;
		height: 20rpx;
		background: #52C41A;
		border-radius: 50%;
		border: 3rpx solid #2D8FFE;
	}

	.user-meta {
		display: flex;
		flex-direction: column;
		gap: 6rpx;
	}

	.user-name {
		font-size: 36rpx;
		font-weight: 700;
		color: #ffffff;
	}

	.user-role {
		font-size: 22rpx;
		color: rgba(255, 255, 255, 0.7);
		background: rgba(255, 255, 255, 0.15);
		padding: 4rpx 16rpx;
		border-radius: 12rpx;
		align-self: flex-start;
	}

	.setting-btn {
		width: 64rpx;
		height: 64rpx;
		background: rgba(255, 255, 255, 0.15);
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	/* 核心数据卡片 */
	.stats-card {
		background: rgba(255, 255, 255, 0.15);
		backdrop-filter: blur(10rpx);
		border-radius: 24rpx;
		padding: 28rpx;
		border: 1rpx solid rgba(255, 255, 255, 0.1);
		position: relative;
		z-index: 1;
	}

	.stats-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 24rpx;
	}

	.stats-title {
		font-size: 28rpx;
		font-weight: 600;
		color: #ffffff;
	}

	.stats-date {
		font-size: 22rpx;
		color: rgba(255, 255, 255, 0.7);
		background: rgba(255, 255, 255, 0.15);
		padding: 4rpx 16rpx;
		border-radius: 12rpx;
	}

	.stats-grid {
		display: flex;
		align-items: center;
	}

	.stats-item {
		flex: 1;
		display: flex;
		flex-direction: column;
		align-items: center;
		gap: 10rpx;
	}

	.stats-divider {
		width: 1rpx;
		height: 60rpx;
		background: rgba(255, 255, 255, 0.2);
	}

	.stats-value {
		display: flex;
		align-items: baseline;
		gap: 4rpx;
	}

	.currency {
		font-size: 28rpx;
		color: #ffffff;
		font-weight: 600;
	}

	.number {
		font-size: 44rpx;
		font-weight: 700;
		color: #ffffff;
	}

	.stats-label {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.8);
	}

	/* 内容区域 */
	.content-wrapper {
		padding: 0 30rpx;
		margin-top: -30rpx;
		position: relative;
		z-index: 2;
	}

	/* 卡片通用样式 */
	.section-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 28rpx;
		margin-bottom: 24rpx;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.section-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 24rpx;
	}

	.header-left {
		display: flex;
		align-items: center;
		gap: 12rpx;
	}

	.section-icon {
		width: 48rpx;
		height: 48rpx;
		border-radius: 12rpx;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.section-icon.blue {
		background: rgba(45, 143, 254, 0.1);
	}

	.section-icon.green {
		background: rgba(82, 196, 26, 0.1);
	}

	.section-icon.orange {
		background: rgba(255, 149, 0, 0.1);
	}

	.section-title {
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	.header-right {
		display: flex;
		align-items: center;
		gap: 8rpx;
	}

	.header-right text {
		font-size: 24rpx;
		color: #999999;
	}

	/* 订单网格 */
	.order-grid {
		display: flex;
		align-items: center;
	}

	.order-item {
		flex: 1;
		display: flex;
		flex-direction: column;
		align-items: center;
		gap: 12rpx;
		position: relative;
		padding: 16rpx 0;
	}

	.order-badge {
		position: absolute;
		top: 0;
		right: 20rpx;
		min-width: 32rpx;
		height: 32rpx;
		background: #FF4D4F;
		border-radius: 16rpx;
		font-size: 20rpx;
		color: #ffffff;
		font-weight: 600;
		display: flex;
		align-items: center;
		justify-content: center;
		padding: 0 8rpx;
	}

	.order-num {
		font-size: 40rpx;
		font-weight: 700;
		color: #2D8FFE;
	}

	.order-num.gray {
		color: #999999;
	}

	.order-label {
		font-size: 24rpx;
		color: #666666;
	}

	/* 车辆管理网格 */
	.car-grid {
		display: flex;
		align-items: center;
		background: #F8F9FC;
		border-radius: 20rpx;
		padding: 24rpx 0;
	}

	.car-item {
		flex: 1;
		display: flex;
		flex-direction: column;
		align-items: center;
		gap: 12rpx;
	}

	.car-divider {
		width: 1rpx;
		height: 60rpx;
		background: #E8E8E8;
	}

	.car-num {
		font-size: 40rpx;
		font-weight: 700;
		color: #1a1a2e;
	}

	.car-label {
		font-size: 24rpx;
		color: #666666;
	}

	.add-car {
		cursor: pointer;
	}

	.add-icon {
		width: 64rpx;
		height: 64rpx;
		background: rgba(45, 143, 254, 0.1);
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	/* 待审核网格 */
	.audit-grid {
		display: flex;
		flex-wrap: wrap;
		gap: 16rpx;
	}

	.audit-item {
		width: calc(50% - 8rpx);
		background: #F8F9FC;
		border-radius: 16rpx;
		padding: 24rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
		gap: 10rpx;
	}

	.audit-num {
		font-size: 36rpx;
		font-weight: 700;
		color: #FF9500;
	}

	.audit-label {
		font-size: 24rpx;
		color: #666666;
	}
</style>
