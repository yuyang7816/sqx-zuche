<template>
	<view class="page-wrap">
		<!-- 顶部标签栏 -->
		<view class="tab-bar">
			<u-tabs :list="list" :activeStyle="activeStyle" :current="current" @click="click"></u-tabs>
		</view>
		<view class="tab-placeholder"></view>

		<!-- 订单列表 -->
		<view class="order-list">
			<view class="order-card" @click="goNav(item)" v-for="(item,index) in orderList" :key="index">
				<!-- 订单头部 -->
				<view class="card-header">
					<view class="header-left">
						<u-icon name="clock" size="14" color="#8B95A5" style="margin-right: 8rpx;"></u-icon>
						<text>预订于 {{item.createTime||'2021-06-11 11:39'}}</text>
					</view>
					<view class="header-right" :class="'status-' + item.orderStatus">
						{{orderStatusText(item.orderStatus)}}
					</view>
				</view>

				<!-- 订单信息 -->
				<view class="card-body">
					<view class="info-row">
						<view class="info-tag green">
							<text>取车</text>
						</view>
						<view class="info-content">
							<text class="info-date">{{item.takeTime.slice(0,10)||''}}</text>
							<text class="info-addr">{{item.takeAddress||''}}</text>
						</view>
					</view>
					<view class="info-row">
						<view class="info-tag blue">
							<text>还车</text>
						</view>
						<view class="info-content">
							<text class="info-date">{{item.backTime.slice(0,10)||''}}</text>
							<text class="info-addr">{{item.backAddress||''}}</text>
						</view>
					</view>
					<view class="info-row">
						<view class="info-tag gray">
							<text>车型</text>
						</view>
						<view class="info-content">
							<text class="info-car">{{item.modelName||''}}</text>
						</view>
					</view>
				</view>

				<!-- 订单底部 -->
				<view class="card-footer">
					<view class="footer-price">
						<text class="price-symbol">¥</text>
						<text class="price-num">{{item.actualPrice||'0.00'}}</text>
					</view>
					<view class="footer-btns">
						<view v-if="item.orderStatus == 1 || item.orderStatus == 2" @click.stop="goNav(item)"
							class="btn-outline">
							取消订单
						</view>
						<view v-if="item.orderStatus == 2&&item.contractUrl"
							class="btn-primary" @click.stop="goNav(item)">
							去取车
						</view>
						<view v-if="item.orderStatus == 5" class="btn-outline"
							@click.stop="goNav(item)">
							查看详情
						</view>
						<view v-if="item.orderStatus == 3||item.orderStatus == 5" class="btn-primary"
							@click.stop="goNav(item)">
							去还车
						</view>
						<view
							v-if="item.orderStatus==3&&(item.renewInfoList&&item.renewInfoList[0].renewPrice > 0&&item.renewInfoList[0].isPay != 1&&item.isApproval == 1)"
							class="btn-primary" @click.stop="goNav(item)">
							支付补费
						</view>
						<view v-if="item.orderStatus == 4 " @click.stop="goNav(item)"
							class="btn-primary">
							重新下单
						</view>
						<view v-if="item.orderStatus == 1" class="btn-primary">
							去支付
						</view>
					</view>
				</view>
			</view>
		</view>

		<!-- 加载更多 -->
		<u-loadmore v-if="orderList.length>=4" :status="status" />
		<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="orderList.length==0"
			mode="order">
		</u-empty>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				status: 'loadmore', //loading / nomore
				activeStyle: {
					color: '#2D8FFE'
				},
				list: [{ //	订单状态 1待支付 2待取车 3进行中 4已还车 5已逾期 6已延时 7已取消 8待审核 9审核未通过
					name: '全部',
					id: ''
				}, {
					name: '待付款',
					id: 1
				}, {
					name: '待取车',
					id: 2
				}, {
					name: '进行中',
					id: 3
				}, {
					name: '已还车',
					id: 4
				}, {
					name: '已取消',
					id: 7
				}, {
					name: '已逾期',
					id: 5
				}, {
					name: '待审核',
					id: 8
				}, {
					name: '审核拒绝',
					id: 9
				}],
				current: 0,
				orderList: [],
				page: 1,
				status: 'loadmore',
				totalPages: 1,
				limit: 10,
				// orderList: []
			}
		},
		onLoad(option) {
			if (option.index) {
				this.current = parseInt(option.index)
			} else {
				this.current = 0
			}
		},
		onShow() {
			this.getOrderList()
		},
		methods: {

			// 获取订单列表
			getOrderList() {
				let data = {
					page: this.page,
					limit: this.limit,
					// orderType: '', //	订单类型 1租车订单 2延时订单
					orderStatus: this.orderStatus,
					userId: uni.getStorageSync('userId'),
					// shopId: ''
				}
				uni.showLoading({
					title: "加载中..."
				})
				this.$Request.postJson('/app/order/page', data).then(res => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					if (res.code == 0) {
						this.totalPages = res.data.pages;
						if (this.page < this.totalPages) {
							this.status = 'loadmore';
						} else {
							this.status = 'nomore';
						}
						if (this.page === 1) {
							this.orderList = res.data.records
						} else {
							this.orderList = this.orderList.concat(res.data.records)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			//切换状态
			click(item) {
				console.log('item', item);
				this.current = item.index
				this.orderStatus = item.id
				this.page = 1
				this.getOrderList()
			},
			//去详情
			goNav(item) {
				uni.navigateTo({
					url: '/subpackage/order/details?status=' + item.type + '&id=' + item.id
				})
			},
			orderStatusText(val) {
				switch (val) { //	订单状态 1待支付 2待取车 3进行中 4已还车 5已逾期 6已延时 7已取消 8待审核 9审核未通过
					case 1:
						return '待支付';
					case 2:
						return '待取车';
					case 3:
						return '进行中';
					case 4:
						return '已还车';
					case 5:
						return '已逾期';
					case 6:
						return '已延时';
					case 7:
						return '已取消';
					case 8:
						return '待审核';
					case 9:
						return '审核拒绝';
				}
			},
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getOrderList();
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getOrderList();
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #F5F7FA;
	}

	.page-wrap {
		min-height: 100vh;
	}

	/* 顶部标签栏 */
	.tab-bar {
		position: fixed;
		top: 0;
		z-index: 99;
		background-color: #FFFFFF;
		width: 100%;
		padding-top: 10rpx;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.04);
	}

	.tab-placeholder {
		height: 110rpx;
	}

	/* 订单列表 */
	.order-list {
		padding: 24rpx;
	}

	.order-card {
		background: #FFFFFF;
		border-radius: 20rpx;
		margin-bottom: 20rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		overflow: hidden;
		transition: transform 0.15s ease;
	}

	.order-card:active {
		transform: scale(0.98);
	}

	/* 订单头部 */
	.card-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 24rpx 28rpx;
		border-bottom: 1rpx solid #F0F2F5;
	}

	.header-left {
		display: flex;
		align-items: center;
		font-size: 26rpx;
		color: #8B95A5;
	}

	.header-right {
		font-size: 26rpx;
		font-weight: 600;
		padding: 4rpx 14rpx;
		border-radius: 8rpx;
	}

	/* 状态颜色 */
	.status-1 { color: #FF4D4F; background: rgba(255, 77, 79, 0.08); }
	.status-2 { color: #2D8FFE; background: rgba(45, 143, 254, 0.08); }
	.status-3 { color: #1FC657; background: rgba(31, 198, 87, 0.08); }
	.status-4 { color: #8B95A5; background: rgba(139, 149, 165, 0.08); }
	.status-5 { color: #FF6411; background: rgba(255, 100, 17, 0.08); }
	.status-6 { color: #F093FB; background: rgba(240, 147, 251, 0.08); }
	.status-7 { color: #8B95A5; background: rgba(139, 149, 165, 0.08); }
	.status-8 { color: #FF8E53; background: rgba(255, 142, 83, 0.08); }
	.status-9 { color: #FF4D4F; background: rgba(255, 77, 79, 0.08); }

	/* 订单信息 */
	.card-body {
		padding: 24rpx 28rpx;
	}

	.info-row {
		display: flex;
		align-items: center;
		margin-bottom: 16rpx;
	}

	.info-row:last-child {
		margin-bottom: 0;
	}

	.info-tag {
		width: 64rpx;
		height: 36rpx;
		border-radius: 8rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 16rpx;
		flex-shrink: 0;
	}

	.info-tag text {
		font-size: 22rpx;
		font-weight: 600;
	}

	.info-tag.green {
		background: rgba(31, 198, 87, 0.1);
		color: #1FC657;
	}

	.info-tag.blue {
		background: rgba(45, 143, 254, 0.1);
		color: #2D8FFE;
	}

	.info-tag.gray {
		background: #F0F2F5;
		color: #8B95A5;
	}

	.info-content {
		flex: 1;
		min-width: 0;
		display: flex;
		align-items: center;
		flex-wrap: wrap;
		gap: 8rpx;
	}

	.info-date {
		font-size: 28rpx;
		font-weight: 600;
		color: #1A1A2E;
	}

	.info-addr {
		font-size: 26rpx;
		color: #5B6B8F;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
		max-width: 400rpx;
	}

	.info-car {
		font-size: 28rpx;
		font-weight: 600;
		color: #1A1A2E;
	}

	/* 订单底部 */
	.card-footer {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 20rpx 28rpx;
		border-top: 1rpx solid #F0F2F5;
	}

	.footer-price {
		display: flex;
		align-items: baseline;
	}

	.price-symbol {
		font-size: 26rpx;
		color: #FF4D4F;
		font-weight: 600;
		margin-right: 2rpx;
	}

	.price-num {
		font-size: 38rpx;
		color: #FF4D4F;
		font-weight: 700;
	}

	.footer-btns {
		display: flex;
		align-items: center;
		gap: 16rpx;
	}

	.btn-outline {
		height: 56rpx;
		padding: 0 24rpx;
		border: 2rpx solid #D0D5E0;
		border-radius: 28rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 24rpx;
		color: #5B6B8F;
		transition: all 0.2s ease;
	}

	.btn-outline:active {
		background: #F5F7FA;
	}

	.btn-primary {
		height: 56rpx;
		padding: 0 24rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		border-radius: 28rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 24rpx;
		color: #FFFFFF;
		font-weight: 600;
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.25);
		transition: all 0.2s ease;
	}

	.btn-primary:active {
		transform: scale(0.95);
		box-shadow: 0 2rpx 6rpx rgba(45, 143, 254, 0.15);
	}
</style>