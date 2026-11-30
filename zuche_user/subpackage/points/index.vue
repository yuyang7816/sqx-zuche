<template>
	<view class="page-wrap">
		<!-- 积分总览卡片 -->
		<view class="points-header">
			<view class="header-bg">
				<view class="bg-pattern"></view>
				<view class="bg-pattern-2"></view>
			</view>
			<view class="header-content">
				<view class="points-info">
					<view class="points-label">
						<u-icon name="star-fill" size="14" color="#FFD700" style="margin-right: 8rpx;"></u-icon>
						<text>我的积分</text>
					</view>
					<view class="points-num">{{totalPoints||'0'}}</view>
					<view class="points-tip">积分可用于兑换商品或服务</view>
				</view>
				<view class="exchange-btn" @click="goNav('/subpackage/points/pointsStop')">
					<u-icon name="gift" size="16" color="#2D8FFE" style="margin-right: 8rpx;"></u-icon>
					<text>立即兑换</text>
				</view>
			</view>
		</view>

		<!-- 积分记录 -->
		<view class="record-section">
			<view class="section-header">
				<view class="header-title">
					<view class="title-bar"></view>
					<text>积分记录</text>
				</view>
			</view>
			
			<view class="record-list">
				<view class="record-item" v-for="item,index in pointsList" :key="index">
					<view class="record-left">
						<view class="record-icon" :class="item.pointsType == 2 ? 'icon-out' : 'icon-in'">
							<u-icon :name="item.pointsType == 2 ? 'arrow-downward' : 'arrow-upward'" 
								size="18" 
								:color="item.pointsType == 2 ? '#FF6B6B' : '#1FC657'"></u-icon>
						</view>
						<view class="record-info">
							<text class="record-title">{{item.pointDescription||''}}</text>
							<text class="record-time">{{item.createTime||''}}</text>
						</view>
					</view>
					<view class="record-right" :class="item.pointsType == 2 ? 'out' : 'in'">
						<text>{{item.pointsType == 2?'-':'+'}}{{item.pointsAmount||''}}</text>
					</view>
				</view>
			</view>
			
			<!-- 加载更多 -->
			<u-loadmore v-if="pointsList.length>=4" :status="status" />
			<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="pointsList.length==0"
				text="暂无明细" mode="order">
			</u-empty>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				totalPoints: '0',
				page: 1,
				limit: 10,
				status: 'loadmore',
				totalPages: 0,
				pointsList: []
			}
		},
		onLoad(e) {
			this.getUserInfo()
			this.getPointsDetailList()
		},
		methods: {
			// 获取总积分
			getUserInfo() {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						this.totalPoints = res.data.points
					}
				});
			},
			//获取积分记录列表
			getPointsDetailList() {
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId')
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/order/integralRecord', data).then(res => {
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
							this.pointsList = this.pointsList.concat(...res.data.records)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			goNav(url) {
				uni.navigateTo({
					url
				})
			}
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getPointsDetailList();
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getPointsDetailList();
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

	/* 积分总览卡片 */
	.points-header {
		position: relative;
		width: 100%;
		height: 320rpx;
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

	/* 装饰圆形 */
	.bg-pattern {
		position: absolute;
		top: -60rpx;
		right: -40rpx;
		width: 240rpx;
		height: 240rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.bg-pattern-2 {
		position: absolute;
		bottom: -80rpx;
		left: -20rpx;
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

	.points-num {
		font-size: 72rpx;
		font-weight: 700;
		color: #FFFFFF;
		line-height: 1;
		margin-bottom: 12rpx;
	}

	.points-tip {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.7);
	}

	.exchange-btn {
		display: flex;
		align-items: center;
		background: rgba(255, 255, 255, 0.95);
		border-radius: 32rpx;
		padding: 16rpx 28rpx;
		font-size: 26rpx;
		color: #2D8FFE;
		font-weight: 600;
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.1);
		transition: all 0.2s ease;
	}

	.exchange-btn:active {
		transform: scale(0.98);
		background: #FFFFFF;
	}

	/* 积分记录 */
	.record-section {
		background: #FFFFFF;
		border-radius: 20rpx 20rpx 0 0;
		margin: 0 24rpx;
		min-height: calc(100vh - 344rpx);
	}

	.section-header {
		padding: 28rpx 28rpx 16rpx;
	}

	.header-title {
		display: flex;
		align-items: center;
	}

	.title-bar {
		width: 6rpx;
		height: 28rpx;
		background: linear-gradient(180deg, #2D8FFE, #5BA8FF);
		border-radius: 3rpx;
		margin-right: 12rpx;
	}

	.header-title text {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
	}

	/* 记录列表 */
	.record-list {
		padding: 0 28rpx;
	}

	.record-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 24rpx 0;
		border-bottom: 1rpx solid #F0F2F5;
	}

	.record-item:last-child {
		border-bottom: none;
	}

	.record-left {
		display: flex;
		align-items: center;
		flex: 1;
		min-width: 0;
	}

	.record-icon {
		width: 64rpx;
		height: 64rpx;
		border-radius: 16rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 20rpx;
		flex-shrink: 0;
	}

	.icon-in {
		background: linear-gradient(135deg, #E8FFF0 0%, #D6FFE8 100%);
	}

	.icon-out {
		background: linear-gradient(135deg, #FFF0F0 0%, #FFE0E0 100%);
	}

	.record-info {
		display: flex;
		flex-direction: column;
		flex: 1;
		min-width: 0;
	}

	.record-title {
		font-size: 28rpx;
		font-weight: 600;
		color: #1A1A2E;
		margin-bottom: 8rpx;
		line-height: 1.3;
	}

	.record-time {
		font-size: 24rpx;
		color: #8B95A5;
	}

	.record-right {
		font-size: 32rpx;
		font-weight: 700;
		flex-shrink: 0;
		margin-left: 20rpx;
	}

	.record-right.in {
		color: #1FC657;
	}

	.record-right.out {
		color: #FF4D4F;
	}
</style>