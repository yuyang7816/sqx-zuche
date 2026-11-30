<template>
	<view class="page">
		<!-- 关联订单信息 -->
		<view class="order-card" v-if="orderInfo" @click="goOrderDetail">
			<image class="order-cover" :src="orderInfo.carCover || '/static/images/my/che.png'" mode="aspectFill"></image>
			<view class="order-body">
				<view class="order-row">
					<text class="order-no text-cut">订单号：{{ orderInfo.orderNo }}</text>
					<text class="order-status" :class="'st-' + orderInfo.orderStatus">{{ orderInfo.orderStatusText }}</text>
				</view>
				<view class="order-sub text-cut" v-if="orderInfo.carModel || orderInfo.carPlate">
					{{ orderInfo.carModel || '' }}{{ orderInfo.carPlate ? ' / ' + orderInfo.carPlate : '' }}
				</view>
				<view class="order-times">
					<view class="time-line">
						<text class="time-label">取车</text>
						<text class="time-value">{{ formatFullTime(orderInfo.takeTime) || '暂无' }}</text>
					</view>
					<view class="time-line">
						<text class="time-label">还车</text>
						<text class="time-value">{{ formatFullTime(orderInfo.backTime) || '暂无' }}</text>
						<text class="rent-days" v-if="orderInfo.rentDays">共{{ orderInfo.rentDays }}天</text>
					</view>
				</view>
				<view class="order-row order-foot">
					<text class="order-renter" v-if="orderInfo.renterName">租车人：{{ orderInfo.renterName }}</text>
					<text class="order-price" v-if="orderInfo.leasePrice">¥{{ orderInfo.leasePrice }}</text>
				</view>
			</view>
			<view class="order-arrow">›</view>
		</view>

		<scroll-view scroll-y class="chat-scroll" :scroll-into-view="scrollInto" scroll-with-animation>
			<view v-for="(item, index) in list" :key="item.id || index" :id="'msg-' + index" class="msg-row" :class="item.mine ? 'mine' : 'peer'">
				<view class="bubble">{{ item.content }}</view>
				<view class="time">{{ formatTime(item.createTime) }}</view>
			</view>
			<view v-if="list.length === 0" class="empty">暂无消息，发一句打个招呼吧</view>
		</scroll-view>

		<view class="composer">
			<input class="input" v-model="content" placeholder="输入消息..." confirm-type="send" @confirm="send" />
			<view class="send-btn" @click="send">发送</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				shopId: '',
				peerUserId: '',
				orderId: '',
				content: '',
				list: [],
				orderInfo: null,
				scrollInto: '',
				role: 'user'
			}
		},
		onLoad(e) {
			this.shopId = e.shopId || ''
			this.peerUserId = e.peerUserId || ''
			this.orderId = e.orderId || ''
			this.role = e.role || 'user'
			if (e.title) {
				uni.setNavigationBarTitle({ title: decodeURIComponent(e.title) })
			} else {
				uni.setNavigationBarTitle({ title: this.role === 'shop' ? '联系用户' : '联系商家' })
			}
			this.loadHistory()
		},
		onShow() {
			if (this.shopId && this.peerUserId) {
				this.loadHistory()
			}
		},
		methods: {
			formatTime(t) {
				if (!t) return ''
				return String(t).slice(0, 16)
			},
			formatFullTime(t) {
				if (!t) return ''
				return String(t).replace('T', ' ').slice(0, 16)
			},
			loadHistory() {
				const params = {
					shopId: this.shopId,
					peerUserId: this.peerUserId,
					page: 1,
					limit: 100
				}
				if (this.orderId) {
					params.orderId = this.orderId
				}
				this.$Request.postJson('/app/im/history', params).then(res => {
					if (res.code == 0) {
						this.list = (res.data && res.data.records) || []
						if (res.data && res.data.orderInfo) {
							this.orderInfo = res.data.orderInfo
							if (!this.orderId && this.orderInfo.orderId) {
								this.orderId = this.orderInfo.orderId
							}
						}
						this.$nextTick(() => {
							if (this.list.length) {
								this.scrollInto = 'msg-' + (this.list.length - 1)
							}
						})
					}
				})
			},
			goOrderDetail() {
				if (!this.orderInfo || !this.orderInfo.orderId) return
				uni.navigateTo({
					url: '/subpackage/order/details?id=' + this.orderInfo.orderId
				})
			},
			send() {
				const text = (this.content || '').trim()
				if (!text) {
					uni.showToast({ title: '请输入内容', icon: 'none' })
					return
				}
				if (!this.shopId || !this.peerUserId) {
					uni.showToast({ title: '会话参数缺失', icon: 'none' })
					return
				}
				this.$Request.postJson('/app/im/send', {
					shopId: this.shopId,
					toUserId: this.peerUserId,
					content: text
				}).then(res => {
					if (res.code == 0) {
						this.content = ''
						this.loadHistory()
					} else {
						uni.showToast({ title: res.msg || '发送失败', icon: 'none' })
					}
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.page {
		height: 100vh;
		display: flex;
		flex-direction: column;
		background: #F5F7FA;
	}

	.order-card {
		display: flex;
		margin: 20rpx 24rpx 0;
		padding: 20rpx;
		background: #fff;
		border-radius: 16rpx;
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.04);
		flex-shrink: 0;
	}

	.order-cover {
		width: 120rpx;
		height: 120rpx;
		border-radius: 12rpx;
		flex-shrink: 0;
		background: #f0f0f0;
	}

	.order-body {
		flex: 1;
		min-width: 0;
		margin-left: 20rpx;
	}

	.order-row {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.order-no {
		font-size: 24rpx;
		color: #333;
		font-weight: 600;
		flex: 1;
		min-width: 0;
	}

	.order-status {
		font-size: 20rpx;
		padding: 4rpx 16rpx;
		border-radius: 20rpx;
		flex-shrink: 0;
		margin-left: 12rpx;
	}

	.st-1 { background: rgba(255, 149, 0, 0.1); color: #FF9500; }
	.st-2 { background: rgba(45, 143, 254, 0.1); color: #2D8FFE; }
	.st-3 { background: rgba(25, 190, 107, 0.1); color: #19BE6B; }
	.st-4 { background: rgba(153, 153, 153, 0.12); color: #999; }
	.st-5 { background: rgba(255, 77, 79, 0.1); color: #FF4D4F; }
	.st-6 { background: rgba(255, 149, 0, 0.1); color: #FF9500; }
	.st-7 { background: rgba(153, 153, 153, 0.12); color: #999; }
	.st-8 { background: rgba(45, 143, 254, 0.1); color: #2D8FFE; }
	.st-9 { background: rgba(255, 77, 79, 0.1); color: #FF4D4F; }

	.order-sub {
		font-size: 24rpx;
		color: #666;
		margin-top: 8rpx;
	}

	.order-times {
		margin-top: 10rpx;
		padding: 12rpx 16rpx;
		background: #F7F9FC;
		border-radius: 10rpx;
	}

	.time-line {
		display: flex;
		align-items: center;
		font-size: 22rpx;
	}

	.time-line + .time-line {
		margin-top: 8rpx;
	}

	.time-label {
		color: #999;
		width: 70rpx;
		flex-shrink: 0;
	}

	.time-value {
		color: #333;
	}

	.rent-days {
		margin-left: 12rpx;
		color: #2D8FFE;
		font-weight: 500;
	}

	.order-foot {
		margin-top: 12rpx;
	}

	.order-renter {
		font-size: 22rpx;
		color: #999;
	}

	.order-price {
		font-size: 30rpx;
		color: #FF4D4F;
		font-weight: 600;
	}

	.order-arrow {
		font-size: 36rpx;
		color: #ccc;
		margin-left: 12rpx;
		align-self: center;
		flex-shrink: 0;
	}

	.text-cut {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}

	.chat-scroll {
		flex: 1;
		padding: 24rpx;
		box-sizing: border-box;
	}

	.msg-row {
		margin-bottom: 24rpx;
		display: flex;
		flex-direction: column;
	}

	.msg-row.mine {
		align-items: flex-end;
	}

	.msg-row.peer {
		align-items: flex-start;
	}

	.bubble {
		max-width: 70%;
		padding: 20rpx 24rpx;
		border-radius: 16rpx;
		font-size: 28rpx;
		line-height: 1.5;
		word-break: break-all;
	}

	.mine .bubble {
		background: #2D8FFE;
		color: #fff;
		border-bottom-right-radius: 4rpx;
	}

	.peer .bubble {
		background: #fff;
		color: #333;
		border-bottom-left-radius: 4rpx;
	}

	.time {
		font-size: 22rpx;
		color: #999;
		margin-top: 8rpx;
	}

	.empty {
		text-align: center;
		color: #999;
		padding: 80rpx 0;
		font-size: 26rpx;
	}

	.composer {
		display: flex;
		align-items: center;
		gap: 16rpx;
		padding: 16rpx 24rpx calc(16rpx + env(safe-area-inset-bottom));
		background: #fff;
		border-top: 1rpx solid #eee;
	}

	.input {
		flex: 1;
		height: 72rpx;
		background: #F5F7FA;
		border-radius: 36rpx;
		padding: 0 28rpx;
		font-size: 28rpx;
	}

	.send-btn {
		padding: 0 28rpx;
		height: 72rpx;
		line-height: 72rpx;
		background: #2D8FFE;
		color: #fff;
		border-radius: 36rpx;
		font-size: 28rpx;
	}
</style>
