<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<view class="header-content">
				<view class="violation-badge">
					<u-icon name="error-circle-fill" color="#FF4D4F" size="28rpx"></u-icon>
					<text>违章处罚</text>
				</view>
				<view class="amount-section">
					<text class="amount-label">处罚金额</text>
					<view class="amount-value">
						<text class="currency">¥</text>
						<text class="number">{{orderInfo.fineAmount || '0.00'}}</text>
					</view>
				</view>
			</view>
		</view>

		<!-- 内容区域 -->
		<view class="content-wrapper">
			<!-- 违章信息卡片 -->
			<view class="section-card">
				<view class="section-header">
					<view class="section-icon warning">
						<u-icon name="info-circle" color="#FF9500" size="32rpx"></u-icon>
					</view>
					<text class="section-title">违章信息</text>
					<view class="section-tag" :class="settleTagClass">{{settleTagText}}</view>
				</view>

				<!-- 违章图片画廊 -->
				<view class="violation-gallery" v-if="orderInfo.fineUrl">
					<view 
						class="violation-item" 
						v-for="(img, index) in orderInfo.fineUrl.split(',')" 
						:key="index"
						@click="checkContract(index)"
					>
						<image :src="img" mode="aspectFill" class="violation-image"></image>
						<view class="image-overlay">
							<u-icon name="eye-fill" color="#ffffff" size="32rpx"></u-icon>
						</view>
						<view class="image-index">{{index + 1}}</view>
					</view>
				</view>

				<!-- 无图片提示 -->
				<view class="empty-gallery" v-else>
					<u-icon name="photo" color="#CCCCCC" size="64rpx"></u-icon>
					<text>暂无违章图片</text>
				</view>
			</view>

			<!-- 押金抵扣说明 -->
			<view class="section-card">
				<view class="section-header">
					<view class="section-icon info">
						<u-icon name="rmb-circle" color="#2D8FFE" size="32rpx"></u-icon>
					</view>
					<text class="section-title">押金抵扣</text>
				</view>
				<view class="deposit-rows">
					<view class="deposit-row">
						<text class="label">违章押金</text>
						<text class="value">¥{{violationDeposit}}</text>
					</view>
					<view class="deposit-row">
						<text class="label">处罚金额</text>
						<text class="value danger">¥{{fineAmount}}</text>
					</view>
					<view class="deposit-row" v-if="depositEnough">
						<text class="label">押金内抵扣</text>
						<text class="value">¥{{fineAmount}}</text>
					</view>
					<view class="deposit-row" v-else>
						<text class="label">押金可抵扣</text>
						<text class="value">¥{{violationDeposit}}</text>
					</view>
					<view class="deposit-row" v-if="!depositEnough">
						<text class="label">需线下补缴</text>
						<text class="value danger">¥{{offlinePayAmount}}</text>
					</view>
				</view>
			</view>

			<!-- 处理说明 -->
			<view class="section-card tips-card">
				<view class="section-header">
					<view class="section-icon info">
						<u-icon name="bell" color="#2D8FFE" size="32rpx"></u-icon>
					</view>
					<text class="section-title">处理说明</text>
				</view>
				<view class="tips-list">
					<view class="tip-item">
						<view class="tip-dot"></view>
						<text>请仔细核对违章信息及处罚金额</text>
					</view>
					<view class="tip-item">
						<view class="tip-dot"></view>
						<text>违章费用优先从违章押金中扣除，还车时统一结算</text>
					</view>
					<view class="tip-item" v-if="depositEnough">
						<view class="tip-dot"></view>
						<text>当前处罚金额未超过违章押金，将从押金中扣除，无需额外线上支付</text>
					</view>
					<view class="tip-item" v-else>
						<view class="tip-dot"></view>
						<text>处罚金额超出违章押金，差额请线下向商家补缴</text>
					</view>
					<view class="tip-item">
						<view class="tip-dot"></view>
						<text>如有异议请及时联系商家或客服处理</text>
					</view>
				</view>
			</view>

			<view class="bottom-safe"></view>
		</view>

		<!-- 底部操作 -->
		<view class="fixed-footer" v-if="orderInfo.fineAmount > 0">
			<view class="footer-info">
				<text class="footer-label">{{depositEnough ? '押金内处理' : '需线下补缴'}}</text>
				<text class="footer-amount">¥{{depositEnough ? fineAmount : offlinePayAmount}}</text>
			</view>
			<view class="submit-btn" @click="handleAction">
				<text>{{depositEnough ? '我知道了' : '联系商家线下缴费'}}</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				orderId: '',
				orderInfo: {},
				shopPhone: ''
			};
		},
		computed: {
			fineAmount() {
				return Number(this.orderInfo.fineAmount || 0)
			},
			violationDeposit() {
				return Number(this.orderInfo.violationRuleDepositPrice || 0)
			},
			depositEnough() {
				return this.fineAmount <= this.violationDeposit
			},
			offlinePayAmount() {
				const diff = this.fineAmount - this.violationDeposit
				return diff > 0 ? diff.toFixed(2) : '0.00'
			},
			settleTagText() {
				if (!this.fineAmount) return '暂无'
				return this.depositEnough ? '押金抵扣' : '需线下补缴'
			},
			settleTagClass() {
				return this.depositEnough ? 'tag-ok' : 'tag-warn'
			}
		},
		onLoad(e) {
			this.orderId = e.orderId
			this.getOrderDetail()
		},
		methods: {
			getOrderDetail() {
				this.$Request.postJson('/app/order/info', {
					orderId: this.orderId,
					userId: uni.getStorageSync('userId')
				}).then(res => {
					if (res.code == 0) {
						this.orderInfo = res.data
						if (res.data.shopId) {
							this.getShopPhone(res.data.shopId)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			getShopPhone(shopId) {
				this.$Request.postJson('/app/shop/info', {
					shopId: shopId
				}).then(red => {
					if (red.code == 0 && red.data) {
						this.shopPhone = red.data.phone || ''
					}
				})
			},
			checkContract(index) {
				let urls = this.orderInfo.fineUrl.split(',');
				uni.previewImage({
					current: index,
					urls: urls
				});
			},
			handleAction() {
				if (this.depositEnough) {
					uni.navigateBack()
					return
				}
				if (!this.shopPhone) {
					uni.showToast({
						title: '暂无商家电话，请通过客服联系',
						icon: 'none'
					})
					return
				}
				uni.makePhoneCall({
					phoneNumber: String(this.shopPhone)
				})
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
		position: relative;
	}

	.header-bg {
		height: 320rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 50%, #6BB3FF 100%);
		border-radius: 0 0 40rpx 40rpx;
		position: relative;
		overflow: hidden;
	}

	.header-content {
		padding: 60rpx 40rpx 40rpx;
		position: relative;
		z-index: 1;
	}

	.violation-badge {
		display: inline-flex;
		align-items: center;
		gap: 8rpx;
		padding: 8rpx 24rpx;
		background: rgba(255, 77, 79, 0.15);
		border-radius: 24rpx;
		margin-bottom: 24rpx;
	}

	.violation-badge text {
		font-size: 24rpx;
		color: #FF4D4F;
		font-weight: 600;
	}

	.amount-label {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.8);
		margin-bottom: 8rpx;
		display: block;
	}

	.amount-value {
		display: flex;
		align-items: baseline;
		gap: 4rpx;
	}

	.currency {
		font-size: 36rpx;
		color: #ffffff;
		font-weight: 600;
	}

	.number {
		font-size: 72rpx;
		color: #ffffff;
		font-weight: 700;
	}

	.content-wrapper {
		padding: 0 30rpx;
		margin-top: -60rpx;
		position: relative;
		z-index: 2;
	}

	.section-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 24rpx;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.section-header {
		display: flex;
		align-items: center;
		margin-bottom: 24rpx;
	}

	.section-icon {
		width: 56rpx;
		height: 56rpx;
		border-radius: 14rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 16rpx;
	}

	.section-icon.warning {
		background: rgba(255, 149, 0, 0.1);
	}

	.section-icon.info {
		background: rgba(45, 143, 254, 0.1);
	}

	.section-title {
		flex: 1;
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	.section-tag {
		padding: 6rpx 20rpx;
		border-radius: 20rpx;
		font-size: 22rpx;
		font-weight: 500;
		background: rgba(255, 77, 79, 0.1);
		color: #FF4D4F;
	}

	.section-tag.tag-ok {
		background: rgba(82, 196, 26, 0.1);
		color: #52C41A;
	}

	.section-tag.tag-warn {
		background: rgba(255, 149, 0, 0.12);
		color: #FF9500;
	}

	.deposit-rows {
		display: flex;
		flex-direction: column;
		gap: 18rpx;
	}

	.deposit-row {
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.deposit-row .label {
		font-size: 26rpx;
		color: #666;
	}

	.deposit-row .value {
		font-size: 28rpx;
		color: #1a1a2e;
		font-weight: 600;
	}

	.deposit-row .value.danger {
		color: #FF4D4F;
	}

	.violation-gallery {
		display: flex;
		flex-wrap: wrap;
		gap: 20rpx;
	}

	.violation-item {
		width: calc(50% - 10rpx);
		height: 280rpx;
		border-radius: 16rpx;
		overflow: hidden;
		position: relative;
	}

	.violation-image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.image-overlay {
		position: absolute;
		inset: 0;
		background: rgba(0, 0, 0, 0.35);
		display: flex;
		align-items: center;
		justify-content: center;
		opacity: 0;
	}

	.violation-item:active .image-overlay {
		opacity: 1;
	}

	.image-index {
		position: absolute;
		top: 12rpx;
		left: 12rpx;
		width: 40rpx;
		height: 40rpx;
		background: rgba(0, 0, 0, 0.5);
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 22rpx;
		color: #ffffff;
	}

	.empty-gallery {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		padding: 80rpx 0;
		gap: 16rpx;
	}

	.empty-gallery text {
		font-size: 26rpx;
		color: #999999;
	}

	.tips-list {
		display: flex;
		flex-direction: column;
		gap: 16rpx;
	}

	.tip-item {
		display: flex;
		align-items: flex-start;
		gap: 12rpx;
	}

	.tip-dot {
		width: 8rpx;
		height: 8rpx;
		background: #2D8FFE;
		border-radius: 50%;
		margin-top: 14rpx;
		flex-shrink: 0;
	}

	.tip-item text {
		font-size: 26rpx;
		color: #666666;
		line-height: 1.6;
	}

	.bottom-safe {
		height: 180rpx;
	}

	.fixed-footer {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		padding: 20rpx 30rpx;
		padding-bottom: calc(20rpx + env(safe-area-inset-bottom));
		background: rgba(255, 255, 255, 0.98);
		border-top: 1rpx solid rgba(0, 0, 0, 0.04);
		display: flex;
		align-items: center;
		justify-content: space-between;
		gap: 24rpx;
		z-index: 100;
	}

	.footer-label {
		font-size: 24rpx;
		color: #999999;
		display: block;
		margin-bottom: 4rpx;
	}

	.footer-amount {
		font-size: 40rpx;
		color: #FF4D4F;
		font-weight: 700;
	}

	.submit-btn {
		flex: 1;
		max-width: 360rpx;
		height: 88rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		border-radius: 44rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.3);
	}

	.submit-btn text {
		font-size: 28rpx;
		font-weight: 600;
		color: #ffffff;
	}
</style>
