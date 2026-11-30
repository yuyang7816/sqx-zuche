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
						<text>积分明细</text>
					</view>
					<view class="points-desc">记录您的每一笔积分变动</view>
				</view>
			</view>
		</view>

		<!-- 明细列表 -->
		<view class="list-section" v-if="list.length > 0">
			<view class="list-card">
				<view class="record-item" v-for="item,index in list" :key="index">
					<view class="record-left">
						<view class="record-icon" :class="item.pointsType == 2 ? 'icon-out' : 'icon-in'">
							<u-icon :name="item.pointsType == 2 ? 'minus' : 'plus'" size="16" color="#FFFFFF"></u-icon>
						</view>
						<view class="record-info">
							<text class="record-title">{{item.pointDescription||''}}</text>
							<text class="record-time">{{item.createTime||''}}</text>
						</view>
					</view>
					<view class="record-right" :class="item.pointsType == 2 ? 'amount-out' : 'amount-in'">
						<text>{{item.pointsType == 2?'-':'+'}}{{item.pointsAmount||''}}</text>
					</view>
				</view>
			</view>
		</view>

		<!-- 加载更多 -->
		<u-loadmore v-if="list.length>=4" :status="status" />
		<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="list.length==0"
			text="暂无明细" mode="order">
		</u-empty>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				status: 'loadmore',
				totalPages: 0,
				list: []
			}
		},
		onLoad(e) {
			this.getlist()
		},
		methods: {
			getlist() {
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
							this.list = res.data.records
						} else {
							this.list = this.list.concat(...res.data.records)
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
			this.getlist();
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getlist();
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
		height: 220rpx;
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
		top: -50rpx;
		right: -30rpx;
		width: 180rpx;
		height: 180rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.header-pattern-2 {
		position: absolute;
		bottom: -60rpx;
		left: -20rpx;
		width: 160rpx;
		height: 160rpx;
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
	}

	.points-info {
		display: flex;
		flex-direction: column;
	}

	.points-label {
		display: flex;
		align-items: center;
		font-size: 32rpx;
		font-weight: 700;
		color: #FFFFFF;
		margin-bottom: 12rpx;
	}

	.points-desc {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.7);
	}

	/* 明细列表 */
	.list-section {
		padding: 0 24rpx;
	}

	.list-card {
		background: #FFFFFF;
		border-radius: 20rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		overflow: hidden;
	}

	.record-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 28rpx 32rpx;
		transition: background 0.2s ease;
	}

	.record-item:active {
		background: #FAFBFD;
	}

	.record-item:not(:last-child) {
		border-bottom: 1rpx solid #F0F2F5;
	}

	.record-left {
		display: flex;
		align-items: center;
		flex: 1;
		min-width: 0;
		margin-right: 20rpx;
	}

	.record-icon {
		width: 56rpx;
		height: 56rpx;
		border-radius: 16rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 20rpx;
		flex-shrink: 0;
	}

	.icon-in {
		background: linear-gradient(135deg, #1FC657 0%, #2DD36F 100%);
		box-shadow: 0 4rpx 12rpx rgba(31, 198, 87, 0.25);
	}

	.icon-out {
		background: linear-gradient(135deg, #FF6B6B 0%, #FF8E53 100%);
		box-shadow: 0 4rpx 12rpx rgba(255, 107, 107, 0.25);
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
		line-height: 1.4;
	}

	.record-time {
		font-size: 24rpx;
		color: #8B95A5;
	}

	.record-right {
		flex-shrink: 0;
		font-size: 32rpx;
		font-weight: 700;
	}

	.amount-in {
		color: #1FC657;
	}

	.amount-out {
		color: #FF4D4F;
	}
</style>