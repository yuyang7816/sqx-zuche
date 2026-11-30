<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<!-- 余额卡片 -->
			<view class="balance-card">
				<view class="balance-label">
					<u-icon name="rmb-circle" color="rgba(255,255,255,0.6)" size="24rpx" style="margin-right: 8rpx;"></u-icon>
					<text>可用资金</text>
				</view>
				<view class="balance-amount">
					<text class="currency">¥</text>
					<text class="number">{{money || '0.00'}}</text>
				</view>
				<view class="balance-hint">可提现至绑定支付宝账户</view>
				
				<!-- 提现按钮 -->
				<view class="withdraw-btn" @click="goNav('/my/wallet/tixian')">
					<u-icon name="arrow-rightward" color="#2D8FFE" size="30rpx" style="margin-right: 8rpx;"></u-icon>
					<text>立即提现</text>
				</view>
			</view>

			<!-- 装饰元素 -->
			<view class="decor-circle decor-1"></view>
			<view class="decor-circle decor-2"></view>
		</view>

		<!-- 快捷操作区 -->
		<view class="quick-actions">
			<view class="action-item" @click="goNav('/my/wallet/tixian')">
				<view class="action-icon">
					<u-icon name="minus-circle-fill" color="#2D8FFE" size="52rpx"></u-icon>
				</view>
				<text class="action-name">提现</text>
			</view>
			<view class="action-divider"></view>
			<view class="action-item" @click="goNav('/my/wallet/moneydetail')">
				<view class="action-icon">
					<u-icon name="file-text" color="#52C41A" size="52rpx"></u-icon>
				</view>
				<text class="action-name">明细</text>
			</view>
			<view class="action-divider"></view>
			<view class="action-item" @click="goNav('/my/wallet/cashList')">
				<view class="action-icon">
					<u-icon name="clock" color="#FF9500" size="52rpx"></u-icon>
				</view>
				<text class="action-name">记录</text>
			</view>
		</view>

		<!-- 功能列表 -->
		<view class="menu-card">
			<view class="menu-item" @click="goNav('/my/wallet/moneydetail')">
				<view class="item-left">
					<view class="item-icon">
						<u-icon name="grid" color="#2D8FFE" size="30"></u-icon>
					</view>
					<view class="item-info">
						<text class="item-name">资金明细</text>
						<text class="item-desc">查看收入支出明细</text>
					</view>
				</view>
				<view class="item-right">
					<u-icon name="arrow-right" color="#C8CED8" size="32rpx"></u-icon>
				</view>
			</view>

			<view class="menu-divider"></view>

			<view class="menu-item" @click="goNav('/my/wallet/zhifubao')">
				<view class="item-left">
					<view class="item-icon">
						<u-icon name="setting" color="#52C41A" size="28"></u-icon>
					</view>
					<view class="item-info">
						<text class="item-name">提现账号</text>
						<text class="item-desc">管理支付宝提现账户</text>
					</view>
				</view>
				<view class="item-right">
					<u-icon name="arrow-right" color="#C8CED8" size="32rpx"></u-icon>
				</view>
			</view>

			<view class="menu-divider"></view>

			<view class="menu-item" @click="goNav('/my/wallet/cashList')">
				<view class="item-left">
					<view class="item-icon">
						<u-icon name="calendar" color="#FF9500" size="30"></u-icon>
					</view>
					<view class="item-info">
						<text class="item-name">提现记录</text>
						<text class="item-desc">查看历史提现记录</text>
					</view>
				</view>
				<view class="item-right">
					<u-icon name="arrow-right" color="#C8CED8" size="32rpx"></u-icon>
				</view>
			</view>
		</view>

		<!-- 安全提示 -->
		<view class="safety-tip">
			<u-icon name="info-circle" color="#999999" size="30rpx" style="margin-right: 8rpx;"></u-icon>
			<text>资金安全由平台保障，每日可提现一次</text>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				money: '0.00'
			};
		},
		onLoad() {
			this.getUserWallet()
		},
		methods: {
			getUserWallet() {
				this.$Request.getT('/app/shop/userShop').then(red => {
					if (red.code == 0) {
						this.money = red.data.shopMoney
					}
				})
			},
			goNav(url) {
				uni.navigateTo({
					url: url
				})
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
		height: 420rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 50%, #6BB3FF 100%);
		border-radius: 0 0 40rpx 40rpx;
		position: relative;
		overflow: hidden;
		display: flex;
		align-items: center;
		justify-content: center;
		padding: 0 30rpx;
	}

	.header-bg::before {
		content: '';
		position: absolute;
		top: -80rpx;
		right: -60rpx;
		width: 280rpx;
		height: 280rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	/* 装饰圆形 */
	.decor-circle {
		position: absolute;
		border-radius: 50%;
		background: rgba(255, 255, 255, 0.04);
	}

	.decor-1 {
		width: 200rpx;
		height: 200rpx;
		bottom: -40rpx;
		left: -40rpx;
	}

	.decor-2 {
		width: 120rpx;
		height: 120rpx;
		top: 60rpx;
		right: 40rpx;
	}

	/* 余额卡片 */
	.balance-card {
		position: relative;
		z-index: 1;
		text-align: center;
		width: 100%;
	}

	.balance-label {
		display: flex;
		align-items: center;
		justify-content: center;
		margin-bottom: 20rpx;
	}

	.balance-label text {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.8);
	}

	.balance-amount {
		display: flex;
		align-items: baseline;
		justify-content: center;
		gap: 8rpx;
		margin-bottom: 16rpx;
	}

	.currency {
		font-size: 40rpx;
		color: #ffffff;
		font-weight: 600;
	}

	.number {
		font-size: 80rpx;
		color: #ffffff;
		font-weight: 700;
		letter-spacing: -2rpx;
	}

	.balance-hint {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.6);
		margin-bottom: 40rpx;
	}

	.withdraw-btn {
		display: inline-flex;
		align-items: center;
		padding: 16rpx 48rpx;
		background: #ffffff;
		border-radius: 40rpx;
		box-shadow: 0 8rpx 24rpx rgba(0, 0, 0, 0.15);
		transition: transform 0.2s;
	}

	.withdraw-btn:active {
		transform: scale(0.98);
	}

	.withdraw-btn text {
		font-size: 28rpx;
		color: #2D8FFE;
		font-weight: 600;
	}

	/* 快捷操作区 */
	.quick-actions {
		margin: -50rpx 30rpx 0;
		position: relative;
		z-index: 2;
		background: #ffffff;
		border-radius: 24rpx;
		padding: 32rpx 0;
		display: flex;
		align-items: center;
		justify-content: space-around;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.08);
	}

	.action-item {
		display: flex;
		flex-direction: column;
		align-items: center;
		gap: 16rpx;
		flex: 1;
	}

	.action-icon {
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.action-name {
		font-size: 26rpx;
		color: #333333;
		font-weight: 500;
	}

	.action-divider {
		width: 1rpx;
		height: 60rpx;
		background: #F0F0F0;
	}

	/* 功能列表 */
	.menu-card {
		margin: 24rpx 30rpx 0;
		background: #ffffff;
		border-radius: 24rpx;
		padding: 16rpx 0;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.menu-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 28rpx 30rpx;
		transition: background 0.2s;
	}

	.menu-item:active {
		background: #F8F9FC;
	}

	.item-left {
		display: flex;
		align-items: center;
		gap: 20rpx;
	}

	.item-icon {
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.item-info {
		display: flex;
		flex-direction: column;
		gap: 6rpx;
	}

	.item-name {
		font-size: 30rpx;
		color: #1a1a2e;
		font-weight: 500;
	}

	.item-desc {
		font-size: 24rpx;
		color: #999999;
	}

	.item-right {
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.menu-divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F0F0 20%, #F0F0F0 80%, transparent 100%);
		margin: 0 30rpx;
	}

	/* 安全提示 */
	.safety-tip {
		display: flex;
		align-items: center;
		justify-content: center;
		padding: 40rpx 30rpx;
	}

	.safety-tip text {
		font-size: 24rpx;
		color: #999999;
	}
</style>