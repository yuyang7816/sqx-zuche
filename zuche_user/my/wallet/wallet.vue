<template>
	<view class="page-wrap">
		<!-- 资产总览卡片 -->
		<view class="asset-card">
			<view class="asset-bg">
				<view class="asset-pattern"></view>
				<view class="asset-pattern-2"></view>
			</view>
			<view class="asset-content">
				<view class="asset-header">
					<text class="asset-label">可用资金</text>
					<view class="asset-tag">
						<u-icon name="rmb-circle" size="14" color="#FFD700"></u-icon>
						<text>元</text>
					</view>
				</view>
				<view class="asset-amount">
					<text class="amount-symbol">¥</text>
					<text class="amount-num">{{userWalletInfo.walletMoney||'0.00'}}</text>
				</view>
				<view class="asset-divider"></view>
				<view class="asset-sub">
					<view class="sub-item">
						<text class="sub-label">总资金</text>
						<text class="sub-value">{{userWalletInfo.totalMoney||'0.00'}}</text>
					</view>
					<view class="sub-divider"></view>
					<view class="sub-item">
						<text class="sub-label">冻结资金</text>
						<text class="sub-value">{{userWalletInfo.freezeMoney||'0.00'}}</text>
					</view>
				</view>
			</view>
		</view>

		<!-- 快捷操作区 -->
		<view class="quick-actions">
			<view class="action-card">
				<view class="action-info">
					<text class="action-label">当前可用</text>
					<text class="action-amount">¥{{userWalletInfo.walletMoney||'0.00'}}</text>
				</view>
				<view class="action-btns">
					<view class="btn-outline" @click="routerGo('/my/wallet/withdraw')">
						<u-icon name="arrow-downward" size="16" color="#2D8FFE" style="margin-right: 8rpx;"></u-icon>
						<text>提现</text>
					</view>
					<view class="btn-primary" @click="routerGo('/my/wallet/recharge')">
						<u-icon name="arrow-upward" size="16" color="#FFFFFF" style="margin-right: 8rpx;"></u-icon>
						<text>充值</text>
					</view>
				</view>
			</view>
		</view>

		<!-- 功能列表 -->
		<view class="menu-section">
			<view class="menu-card">
				<view class="menu-item" @click="routerGo('/my/wallet/mymoneydetail')">
					<view class="menu-left">
						<view class="menu-icon detail-bg">
							<image src="./imgs/zj.png" mode="aspectFit" class="menu-img"></image>
						</view>
						<view class="menu-info">
							<text class="menu-title">资金明细</text>
							<text class="menu-desc">查看收支记录</text>
						</view>
					</view>
					<view class="menu-right">
						<u-icon name="arrow-right" color="#C5C9D6" size="18"></u-icon>
					</view>
				</view>
				
				<view class="menu-divider"></view>
				
				<view class="menu-item" @click="routerGo('/my/wallet/zhifubao')">
					<view class="menu-left">
						<view class="menu-icon account-bg">
							<image src="./imgs/zh.png" mode="aspectFit" class="menu-img"></image>
						</view>
						<view class="menu-info">
							<text class="menu-title">提现账号</text>
							<text class="menu-desc">管理收款方式</text>
						</view>
					</view>
					<view class="menu-right">
						<u-icon name="arrow-right" color="#C5C9D6" size="18"></u-icon>
					</view>
				</view>
				
				<view class="menu-divider"></view>
				
				<view class="menu-item" @click="routerGo('/my/wallet/cashList')">
					<view class="menu-left">
						<view class="menu-icon record-bg">
							<image src="./imgs/tx.png" mode="aspectFit" class="menu-img"></image>
						</view>
						<view class="menu-info">
							<text class="menu-title">提现记录</text>
							<text class="menu-desc">历史提现查询</text>
						</view>
					</view>
					<view class="menu-right">
						<u-icon name="arrow-right" color="#C5C9D6" size="18"></u-icon>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				userWalletInfo: {}
			};
		},
		onLoad() {
			this.getUserWallet()
		},
		methods: {
			getUserWallet() {
				this.$Request.postJson('/app/order/getPersonalFunds').then(res => {
					if (res.code == 0) {
						this.userWalletInfo = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			routerGo(url) {
				uni.navigateTo({
					url
				})
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #F5F7FA;
	}

	.page-wrap {
		min-height: 100vh;
		padding: 24rpx;
	}

	/* 资产总览卡片 */
	.asset-card {
		position: relative;
		width: 100%;
		height: 340rpx;
		border-radius: 24rpx;
		overflow: hidden;
		margin-bottom: 24rpx;
	}

	.asset-bg {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 50%, #0D5FBD 100%);
	}

	/* 装饰圆形 */
	.asset-pattern {
		position: absolute;
		top: -80rpx;
		right: -60rpx;
		width: 280rpx;
		height: 280rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.asset-pattern-2 {
		position: absolute;
		bottom: -100rpx;
		left: -40rpx;
		width: 200rpx;
		height: 200rpx;
		background: rgba(255, 255, 255, 0.04);
		border-radius: 50%;
	}

	.asset-content {
		position: relative;
		z-index: 2;
		padding: 36rpx 40rpx;
		height: 100%;
		display: flex;
		flex-direction: column;
		justify-content: space-between;
	}

	.asset-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.asset-label {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.8);
	}

	.asset-tag {
		display: flex;
		align-items: center;
		background: rgba(255, 255, 255, 0.15);
		backdrop-filter: blur(10rpx);
		border-radius: 20rpx;
		padding: 6rpx 16rpx;
		font-size: 22rpx;
		color: rgba(255, 255, 255, 0.9);
	}

	.asset-tag text {
		margin-left: 4rpx;
	}

	.asset-amount {
		display: flex;
		align-items: baseline;
		margin-top: 8rpx;
	}

	.amount-symbol {
		font-size: 40rpx;
		color: rgba(255, 255, 255, 0.9);
		font-weight: 600;
		margin-right: 8rpx;
	}

	.amount-num {
		font-size: 72rpx;
		color: #FFFFFF;
		font-weight: 700;
		line-height: 1;
	}

	.asset-divider {
		width: 100%;
		height: 1rpx;
		background: rgba(255, 255, 255, 0.15);
		margin: 16rpx 0;
	}

	.asset-sub {
		display: flex;
		align-items: center;
	}

	.sub-item {
		flex: 1;
		display: flex;
		flex-direction: column;
	}

	.sub-label {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.7);
		margin-bottom: 8rpx;
	}

	.sub-value {
		font-size: 32rpx;
		color: #FFFFFF;
		font-weight: 600;
	}

	.sub-divider {
		width: 1rpx;
		height: 48rpx;
		background: rgba(255, 255, 255, 0.15);
		margin: 0 40rpx;
	}

	/* 快捷操作区 */
	.quick-actions {
		margin-bottom: 24rpx;
	}

	.action-card {
		background: #FFFFFF;
		border-radius: 20rpx;
		padding: 28rpx 32rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.action-info {
		display: flex;
		flex-direction: column;
	}

	.action-label {
		font-size: 24rpx;
		color: #8B95A5;
		margin-bottom: 6rpx;
	}

	.action-amount {
		font-size: 40rpx;
		color: #1A1A2E;
		font-weight: 700;
	}

	.action-btns {
		display: flex;
		align-items: center;
		gap: 20rpx;
	}

	.btn-outline {
		display: flex;
		align-items: center;
		justify-content: center;
		width: 140rpx;
		height: 64rpx;
		border: 2rpx solid #2D8FFE;
		border-radius: 32rpx;
		font-size: 26rpx;
		color: #2D8FFE;
		font-weight: 600;
		transition: all 0.2s ease;
	}

	.btn-outline:active {
		background: rgba(45, 143, 254, 0.08);
	}

	.btn-primary {
		display: flex;
		align-items: center;
		justify-content: center;
		width: 140rpx;
		height: 64rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		border-radius: 32rpx;
		font-size: 26rpx;
		color: #FFFFFF;
		font-weight: 600;
		box-shadow: 0 4rpx 16rpx rgba(45, 143, 254, 0.3);
		transition: all 0.2s ease;
	}

	.btn-primary:active {
		transform: scale(0.98);
		box-shadow: 0 2rpx 8rpx rgba(45, 143, 254, 0.2);
	}

	/* 功能列表 */
	.menu-section {
		margin-bottom: 24rpx;
	}

	.menu-card {
		background: #FFFFFF;
		border-radius: 20rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		overflow: hidden;
	}

	.menu-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 28rpx 32rpx;
		transition: background 0.2s ease;
	}

	.menu-item:active {
		background: #FAFBFD;
	}

	.menu-left {
		display: flex;
		align-items: center;
		flex: 1;
		min-width: 0;
	}

	.menu-icon {
		width: 72rpx;
		height: 72rpx;
		border-radius: 18rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 24rpx;
		flex-shrink: 0;
		background: transparent;
	}

	.detail-bg,
	.account-bg,
	.record-bg {
		background: transparent;
	}

	.menu-img {
		width: 52rpx;
		height: 52rpx;
	}

	.menu-info {
		display: flex;
		flex-direction: column;
	}

	.menu-title {
		font-size: 30rpx;
		font-weight: 600;
		color: #1A1A2E;
		margin-bottom: 4rpx;
	}

	.menu-desc {
		font-size: 24rpx;
		color: #8B95A5;
	}

	.menu-right {
		flex-shrink: 0;
	}

	.menu-divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F2F5 8%, #F0F2F5 92%, transparent 100%);
		margin: 0 32rpx;
	}
</style>
