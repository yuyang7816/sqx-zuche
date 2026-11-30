<template>
	<view class="page-container">
		<!-- 汇总 -->
		<view class="summary-card">
			<view class="summary-title">收益汇总</view>
			<view class="summary-grid">
				<view class="summary-item">
					<text class="summary-label">累计收益</text>
					<text class="summary-value">¥{{shopData.totalRevenue || '0.00'}}</text>
				</view>
				<view class="summary-item">
					<text class="summary-label">今日预估</text>
					<text class="summary-value">¥{{shopData.todayRevenue || '0.00'}}</text>
				</view>
				<view class="summary-item">
					<text class="summary-label">本月预估</text>
					<text class="summary-value">¥{{shopData.monthRevenue || '0.00'}}</text>
				</view>
				<view class="summary-item">
					<text class="summary-label">本月提现</text>
					<text class="summary-value">¥{{shopData.monthWithdraw || '0.00'}}</text>
				</view>
			</view>
		</view>

		<!-- 明细列表 -->
		<view class="list-title">对账明细</view>
		<view class="item" v-for="(item, index) in list" :key="index">
			<view class="item-row">
				<text class="item-title">{{item.title || '收益明细'}}</text>
				<text class="item-amount" :class="item.opt == 2 ? 'decr' : 'incr'">
					{{item.opt == 2 ? '-' : '+'}}{{item.amount}}元
				</text>
			</view>
			<view class="item-meta" v-if="item.orderNo">订单号：{{item.orderNo}}</view>
			<view class="item-meta">操作：{{item.opt == 2 ? '减少' : '增加'}}</view>
			<view class="item-meta">时间：{{item.createTime}}</view>
		</view>
		<empty v-if="list.length == 0" contont="暂无对账明细"></empty>
	</view>
</template>

<script>
	import empty from '@/components/empty/empty.vue';
	export default {
		components: {
			empty
		},
		data() {
			return {
				list: [],
				page: 1,
				pages: 1,
				limit: 10,
				shopData: {
					totalRevenue: '0.00',
					todayRevenue: '0.00',
					monthRevenue: '0.00',
					monthWithdraw: '0.00'
				}
			};
		},
		onLoad() {
			this.getShopData()
			this.getList()
		},
		methods: {
			getShopData() {
				this.$Request.postJson('/app/order/shopRevenueData', {
					shopId: uni.getStorageSync('shopId')
				}).then(res => {
					if (res.code == 0) {
						this.shopData.totalRevenue = res.data.totalMoney
						this.shopData.todayRevenue = res.data.todayMoney
						this.shopData.monthRevenue = res.data.monthMoney
						this.shopData.monthWithdraw = res.data.monthCash
					}
				})
			},
			getList() {
				this.$Request.postJson('/app/shop/incomePage', {
					page: this.page,
					limit: this.limit,
					shopId: uni.getStorageSync('shopId')
				}).then(res => {
					if (res.code === 0) {
						this.pages = res.data.totalPage || res.data.pages || 1
						if (this.page == 1) {
							this.list = res.data.records || []
						} else {
							this.list = [...this.list, ...(res.data.records || [])]
						}
					} else {
						uni.showToast({ title: res.msg || '加载失败', icon: 'none' })
					}
					uni.stopPullDownRefresh();
					uni.hideLoading();
				});
			}
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getShopData();
			this.getList();
		},
		onReachBottom() {
			if (this.page < this.pages) {
				this.page += 1;
				this.getList();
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
		padding: 24rpx 30rpx 40rpx;
		box-sizing: border-box;
	}

	.summary-card {
		background: linear-gradient(135deg, #2D8FFE 0%, #1a6fd9 100%);
		border-radius: 20rpx;
		padding: 30rpx;
		margin-bottom: 30rpx;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.25);
	}

	.summary-title {
		font-size: 30rpx;
		font-weight: 600;
		color: #ffffff;
		margin-bottom: 24rpx;
	}

	.summary-grid {
		display: flex;
		flex-wrap: wrap;
	}

	.summary-item {
		width: 50%;
		margin-bottom: 20rpx;
	}

	.summary-label {
		display: block;
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.75);
		margin-bottom: 8rpx;
	}

	.summary-value {
		font-size: 32rpx;
		font-weight: 700;
		color: #ffffff;
	}

	.list-title {
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
		margin-bottom: 16rpx;
	}

	.item {
		background: #ffffff;
		padding: 28rpx;
		margin-bottom: 20rpx;
		border-radius: 16rpx;
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.04);
	}

	.item-row {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 12rpx;
	}

	.item-title {
		font-size: 28rpx;
		font-weight: 600;
		color: #333333;
		flex: 1;
		padding-right: 16rpx;
	}

	.item-amount {
		font-size: 30rpx;
		font-weight: 700;
		flex-shrink: 0;
	}

	.item-amount.incr {
		color: #70c541;
	}

	.item-amount.decr {
		color: #ff4d4f;
	}

	.item-meta {
		font-size: 24rpx;
		color: #999999;
		line-height: 1.8;
	}
</style>
