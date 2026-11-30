<template>
	<view class="page-wrap">
		<!-- 积分头部 -->
		<view class="points-header">
			<view class="header-bg">
				<view class="header-pattern"></view>
				<view class="header-pattern-2"></view>
			</view>
			<view class="header-content">
				<view class="points-info">
					<view class="points-label">
						<u-icon name="integral" size="14" color="#FFD700" style="margin-right: 8rpx;"></u-icon>
						<text>当前可用积分</text>
					</view>
					<view class="points-value">{{totalPoints||'0'}}</view>
				</view>
				<view class="detail-btn" @click="goNav('/subpackage/points/pointsDetails')">
					<u-icon name="order" size="14" color="#2D8FFE" style="margin-right: 6rpx;"></u-icon>
					<text>积分明细</text>
				</view>
			</view>
		</view>

		<!-- 兑换商品列表 -->
		<view class="goods-section">
			<view class="section-title">
				<view class="title-bar"></view>
				<text>积分兑换</text>
			</view>
			<view class="goods-grid">
				<view class="goods-card" v-for="item,index in pointsList" :key="index">
					<view class="goods-img-wrap">
						<image :src="item.pic?item.pic:'/subpackage/static/jfimage.png'" mode="aspectFill" class="goods-img"></image>
						<view class="goods-tag">积分兑换</view>
					</view>
					<view class="goods-body">
						<view class="goods-name">{{item.name||''}}</view>
						<view class="goods-footer">
							<view class="goods-price">
								<text class="price-num">{{item.requiredPoints||'0'}}</text>
								<text class="price-unit">积分</text>
							</view>
							<view class="exchange-btn" @click="exchangeCoupon(item)">
								<text>兑换</text>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>

		<!-- 加载更多 -->
		<u-loadmore v-if="pointsList.length>=4" :status="status" />
		<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="pointsList.length==0"
			text="暂无商品" mode="order">
		</u-empty>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				totalPages: 0,
				status: 'loadmore',
				pointsList: [],
				totalPoints: 0
			}
		},
		onLoad(e) {
			this.getUserInfo()
			this.getPointsStop()
		},
		methods: {
			// 兑换
			exchangeCoupon(item) {
				let that = this;
				uni.showModal({
					title: '提示',
					content: '确定兑换当前优惠券吗？',
					success: function(res) {
						if (res.confirm) {
							that.$Request.postJson('/app/userCoupon/integralExchange', {
								couponId: item.id
							}).then(red => {
								if (red.code == 0) {
									uni.showToast({
										title: '兑换成功',
										icon: 'none'
									})
									setTimeout(() => {
										uni.redirectTo({
											url: '/my/coupon/coupon'
										})
									}, 500)
								} else {
									uni.showToast({
										title: red.msg,
										icon: 'none'
									})
								}
							})
						}
					}
				})
			},
			getPointsStop() {
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId'),
					issueType: 2,
					status: 1
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/coupon/page', data).then(res => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					if (res.code == 0) {
						this.totalPages = res.data.pages
						if (this.page < this.totalPages) {
							this.status = 'loadmore'
						} else {
							this.status = 'nomore'
						}
						if (this.page == 1) {
							this.pointsList = res.data.records
						} else {
							this.pointsList = this.poinstList.concat(...res.data.records)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			getUserInfo() {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						this.totalPoints = res.data.points
					}
				});
			},
			goNav(url) {
				uni.navigateTo({
					url
				})
			}
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getPointsStop();
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getPointsStop();
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #F5F7FA;
	}

	.page-wrap {
		min-height: 100vh;
	}

	/* 积分头部 */
	.points-header {
		position: relative;
		width: 100%;
		height: 280rpx;
		overflow: hidden;
		margin-bottom: 24rpx;
	}

	.header-bg {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 50%, #0D5FBD 100%);
	}

	.header-pattern {
		position: absolute;
		top: -60rpx;
		right: -40rpx;
		width: 220rpx;
		height: 220rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.header-pattern-2 {
		position: absolute;
		bottom: -80rpx;
		left: -30rpx;
		width: 180rpx;
		height: 180rpx;
		background: rgba(255, 255, 255, 0.04);
		border-radius: 50%;
	}

	.header-content {
		position: relative;
		z-index: 2;
		padding: 40rpx 32rpx;
		height: 100%;
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.points-info {
		display: flex;
		flex-direction: column;
	}

	.points-label {
		display: flex;
		align-items: center;
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.8);
		margin-bottom: 16rpx;
	}

	.points-value {
		font-size: 72rpx;
		font-weight: 700;
		color: #FFFFFF;
		line-height: 1;
	}

	.detail-btn {
		display: flex;
		align-items: center;
		background: rgba(255, 255, 255, 0.15);
		backdrop-filter: blur(10rpx);
		border-radius: 30rpx;
		padding: 14rpx 24rpx;
		font-size: 24rpx;
		color: #FFFFFF;
		transition: all 0.2s ease;
	}

	.detail-btn:active {
		background: rgba(255, 255, 255, 0.25);
	}

	/* 兑换商品区 */
	.goods-section {
		padding: 0 24rpx;
	}

	.section-title {
		display: flex;
		align-items: center;
		margin-bottom: 20rpx;
		padding: 0 8rpx;
	}

	.title-bar {
		width: 6rpx;
		height: 28rpx;
		background: linear-gradient(180deg, #2D8FFE, #5BA8FF);
		border-radius: 3rpx;
		margin-right: 12rpx;
	}

	.section-title text {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
	}

	/* 商品网格 */
	.goods-grid {
		display: flex;
		flex-wrap: wrap;
		gap: 20rpx;
	}

	.goods-card {
		width: calc((100% - 20rpx) / 2);
		background: #FFFFFF;
		border-radius: 16rpx;
		overflow: hidden;
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.04);
		transition: transform 0.2s ease;
	}

	.goods-card:active {
		transform: scale(0.98);
	}

	.goods-img-wrap {
		position: relative;
		width: 100%;
		height: 240rpx;
		overflow: hidden;
	}

	.goods-img {
		width: 100%;
		height: 100%;
	}

	.goods-tag {
		position: absolute;
		top: 12rpx;
		left: 12rpx;
		font-size: 20rpx;
		color: #FFFFFF;
		background: linear-gradient(135deg, #FF6B6B, #FF8E53);
		padding: 4rpx 12rpx;
		border-radius: 8rpx;
		font-weight: 500;
	}

	.goods-body {
		padding: 20rpx;
	}

	.goods-name {
		font-size: 28rpx;
		font-weight: 600;
		color: #1A1A2E;
		line-height: 1.4;
		margin-bottom: 16rpx;
		overflow: hidden;
		text-overflow: ellipsis;
		display: -webkit-box;
		-webkit-line-clamp: 2;
		-webkit-box-orient: vertical;
		min-height: 78rpx;
	}

	.goods-footer {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.goods-price {
		display: flex;
		align-items: baseline;
	}

	.price-num {
		font-size: 36rpx;
		font-weight: 700;
		color: #FF4D4F;
		margin-right: 4rpx;
	}

	.price-unit {
		font-size: 22rpx;
		color: #8B95A5;
	}

	.exchange-btn {
		height: 52rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		border-radius: 26rpx;
		padding: 0 28rpx;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.exchange-btn text {
		font-size: 24rpx;
		color: #FFFFFF;
		font-weight: 600;
	}

	.exchange-btn:active {
		transform: scale(0.95);
	}
</style>