<template>
	<view class="page">
		<view class="status-card">
			<view class="status-icon" :class="statusClass">
				<u-icon :name="statusIcon" color="#ffffff" size="48rpx"></u-icon>
			</view>
			<view class="status-title">{{statusTitle}}</view>
			<view class="status-desc">{{statusDesc}}</view>
		</view>

		<view class="section">
			<view class="section-title">退款信息</view>
			<view class="row">
				<text class="label">订单号</text>
				<text class="value">{{orderInfo.orderNo || '--'}}</text>
			</view>
			<view class="row">
				<text class="label">订单实付</text>
				<text class="value">¥{{orderInfo.actualPrice || '0.00'}}</text>
			</view>
			<view class="row">
				<text class="label">退款金额</text>
				<text class="value danger">¥{{refundAmount}}</text>
			</view>
			<view class="row">
				<text class="label">退款方式</text>
				<text class="value">{{payTypeText}}</text>
			</view>
			<view class="row" v-if="refundInfo.createTime">
				<text class="label">处理时间</text>
				<text class="value">{{refundInfo.createTime}}</text>
			</view>
			<view class="row" v-if="refundInfo.title">
				<text class="label">说明</text>
				<text class="value">{{refundInfo.description || refundInfo.title}}</text>
			</view>
		</view>

		<view class="tips">
			<text>· 退款成功后将原路返回支付账户，到账时间以支付渠道为准（一般1-3个工作日）</text>
			<text>· 若超时未到账，请联系客服并提供订单号查询</text>
		</view>

		<view class="footer">
			<view class="btn plain" @click="refresh">刷新进度</view>
			<view class="btn" @click="goOrders">返回订单</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				orderId: '',
				orderInfo: {},
				refundInfo: {}
			}
		},
		computed: {
			refundAmount() {
				if (this.refundInfo && this.refundInfo.amount != null) {
					return this.refundInfo.amount
				}
				return this.orderInfo.actualPrice || '0.00'
			},
			hasRefund() {
				return !!(this.refundInfo && (this.refundInfo.id || this.refundInfo.amount != null))
			},
			statusTitle() {
				if (this.orderInfo.orderStatus != 7) return '退款查询'
				return this.hasRefund ? '退款已完成' : '退款处理中'
			},
			statusDesc() {
				if (this.orderInfo.orderStatus != 7) return '当前订单未取消，暂无退款记录'
				return this.hasRefund ? '款项已原路退回，请留意到账通知' : '系统正在处理退款，请稍后刷新'
			},
			statusClass() {
				return this.hasRefund ? 'ok' : 'pending'
			},
			statusIcon() {
				return this.hasRefund ? 'checkmark' : 'clock'
			},
			payTypeText() {
				const t = this.orderInfo.payType
				if (t == 1 || t == 2 || t == 3) return '原路退回微信'
				if (t == 4 || t == 5) return '原路退回支付宝'
				if (t == 6) return '退回账户余额'
				return '原路退回'
			}
		},
		onLoad(e) {
			this.orderId = e.orderId
			this.refresh()
		},
		methods: {
			refresh() {
				this.getOrderDetail()
				this.getRefundInfo()
			},
			getOrderDetail() {
				this.$Request.postJson('/app/order/info', {
					orderId: this.orderId,
					userId: uni.getStorageSync('userId')
				}).then(res => {
					if (res.code == 0) {
						this.orderInfo = res.data || {}
					}
				})
			},
			getRefundInfo() {
				this.$Request.postJson('/app/order/refundInfo', {
					orderId: this.orderId
				}).then(res => {
					if (res.code == 0) {
						this.refundInfo = res.data || {}
					}
				}).catch(() => {
					this.refundInfo = {}
				})
			},
			goOrders() {
				uni.redirectTo({
					url: '/subpackage/order/index?index=5'
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.page {
		min-height: 100vh;
		background: #F5F7FA;
		padding: 30rpx;
		padding-bottom: 180rpx;
		box-sizing: border-box;
	}

	.status-card {
		background: #fff;
		border-radius: 24rpx;
		padding: 48rpx 30rpx;
		text-align: center;
		margin-bottom: 24rpx;
	}

	.status-icon {
		width: 96rpx;
		height: 96rpx;
		border-radius: 50%;
		margin: 0 auto 24rpx;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.status-icon.ok {
		background: #52C41A;
	}

	.status-icon.pending {
		background: #FF9500;
	}

	.status-title {
		font-size: 36rpx;
		font-weight: 700;
		color: #1a1a2e;
		margin-bottom: 12rpx;
	}

	.status-desc {
		font-size: 26rpx;
		color: #999;
	}

	.section {
		background: #fff;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 24rpx;
	}

	.section-title {
		font-size: 30rpx;
		font-weight: 700;
		margin-bottom: 20rpx;
		color: #1a1a2e;
	}

	.row {
		display: flex;
		justify-content: space-between;
		padding: 16rpx 0;
		border-bottom: 1rpx solid #F5F5F5;
	}

	.row:last-child {
		border-bottom: none;
	}

	.label {
		font-size: 26rpx;
		color: #999;
	}

	.value {
		font-size: 26rpx;
		color: #333;
		max-width: 65%;
		text-align: right;
	}

	.value.danger {
		color: #FF4D4F;
		font-weight: 700;
	}

	.tips {
		display: flex;
		flex-direction: column;
		gap: 12rpx;
		padding: 0 8rpx;
	}

	.tips text {
		font-size: 24rpx;
		color: #999;
		line-height: 1.6;
	}

	.footer {
		position: fixed;
		left: 0;
		right: 0;
		bottom: 0;
		padding: 20rpx 30rpx calc(20rpx + env(safe-area-inset-bottom));
		background: #fff;
		display: flex;
		gap: 20rpx;
	}

	.btn {
		flex: 1;
		height: 88rpx;
		border-radius: 44rpx;
		background: #2D8FFE;
		color: #fff;
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 28rpx;
		font-weight: 600;
	}

	.btn.plain {
		background: #F5F5F5;
		color: #666;
	}
</style>
