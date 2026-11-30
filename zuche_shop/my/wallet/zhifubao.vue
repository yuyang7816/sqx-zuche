<template>
	<view class="page-wrap" v-if="XCXIsSelect != '否'">
		<!-- 顶部渐变区 -->
		<view class="header-section">
			<view class="header-bar">
				<view class="page-title">绑定支付宝</view>
			</view>
			<view class="header-desc">请绑定您的支付宝收款账户</view>
		</view>

		<!-- 表单卡片 -->
		<view class="form-card">
			<!-- 收款人姓名 -->
			<view class="form-item">
				<view class="item-icon blue">
					<u-icon name="account-fill" color="#2D8FFE" size="32rpx"></u-icon>
				</view>
				<view class="item-body">
					<view class="item-label">收款人姓名</view>
					<u-input 
						placeholder="请输入支付宝收款人真实姓名" 
						border="none" 
						type="text" 
						v-model="zhiFuBaoName"
						placeholder-class="input-placeholder"
						fontSize="30rpx"
						color="#333333">
					</u-input>
				</view>
			</view>

			<view class="form-divider"></view>

			<!-- 支付宝账号 -->
			<view class="form-item">
				<view class="item-icon green">
					<u-icon name="phone-fill" color="#52C41A" size="32rpx"></u-icon>
				</view>
				<view class="item-body">
					<view class="item-label">支付宝账号</view>
					<u-input 
						placeholder="请输入要绑定的支付宝手机号" 
						border="none" 
						type="number" 
						v-model="zhiFuBao" 
						maxlength="11"
						placeholder-class="input-placeholder"
						fontSize="30rpx"
						color="#333333">
					</u-input>
				</view>
			</view>
		</view>

		<!-- 提示信息 -->
		<view class="notice-box">
			<u-icon name="info-circle-fill" color="#FF9500" size="28rpx" style="margin-right: 10rpx; flex-shrink: 0; margin-top: 4rpx;"></u-icon>
			<view class="notice-content">
				<text class="notice-title">温馨提示</text>
				<text class="notice-text">请正确填写收款人的支付宝账户和真实的收款人姓名，否则将无法正常收款</text>
			</view>
		</view>

		<!-- 绑定按钮 -->
		<view class="submit-btn" @click="toLogin()">
			<text>{{ id ? '保存修改' : '绑定账户' }}</text>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				XCXIsSelect: '否',
				zhiFuBao: '',
				zhiFuBaoName: '',
				id: '',
			};
		},
		onLoad() {
			this.XCXIsSelect = uni.getStorageSync('XCXIsSelect');
			if (this.XCXIsSelect == '否') {
				uni.setNavigationBarTitle({
					title: '隐私协议'
				})
			}
			this.getUserInfo();
		},
		methods: {
			// 查支付宝绑定账号
			getUserInfo() {
				this.$Request.postJson("/app/withdrawalAccount/page", {
					page: 1,
					limit: 10,
					type: 1,
					userId: uni.getStorageSync('userId'),
				}).then(res => {
					if (res.code == 0 && res.data.records.length > 0) {
						res.data.records.map(item => {
							if (item.type == 1) {
								if (item.accountNumber) {
									this.zhiFuBao = item.accountNumber;
								}
								if (item.accountName) {
									this.zhiFuBaoName = item.accountName;
								}
								if (item.id) {
									this.cashOutId = item.id
								}
							}
						})
					}
				});
			},
			toLogin() {
				if (!this.zhiFuBaoName) {
					uni.showToast({
						title: '请输入收款人姓名',
						icon: 'none'
					})
					return
				}
				if (!this.zhiFuBao) {
					uni.showToast({
						title: '请输入支付宝账号',
						icon: 'none'
					})
					return
				}
				uni.showLoading({
					title: this.id ? '修改中...' : '提交中...'
				})
				let data = {
					accountNumber: this.zhiFuBao,
					accountName: this.zhiFuBaoName,
					type: 1
				}
				let url = '';
				if (this.id) {
					url = '/app/withdrawalAccount/update'
					data.id = this.id
					data.userId = uni.getStorageSync('userId')
				} else {
					url = '/app/withdrawalAccount/save'
				}
				this.$Request.postJson(url, data).then(res => {
					if (res.code === 0) {
						uni.hideLoading();
						uni.showToast({
							title: this.id ? '修改成功' : '已提交',
							icon: 'none',
							complete() {
								setTimeout(function() {
									uni.navigateBack();
								}, 1000)
							}
						})
					} else {
						uni.hideLoading();
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				});
			},
			goNav(url) {
				uni.navigateTo({
					url: url
				})
			},
		}
	}
</script>

<style lang='scss' scoped>
	page {
		background-color: #F5F7FA;
	}

	.page-wrap {
		min-height: 100vh;
		position: relative;
	}

	/* ===== 顶部渐变区 ===== */
	.header-section {
		background: linear-gradient(160deg, #1a6fd8 0%, #2D8FFE 50%, #5aa3ff 100%);
		padding: 0 30rpx 80rpx;
		position: relative;
		overflow: hidden;
	}

	.header-section::before {
		content: '';
		position: absolute;
		top: -60rpx;
		right: -40rpx;
		width: 200rpx;
		height: 200rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.header-bar {
		padding-top: var(--status-bar-height, 0);
		padding-bottom: 20rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		position: relative;
	}

	.page-title {
		font-size: 34rpx;
		font-weight: 600;
		color: #ffffff;
		letter-spacing: 2rpx;
	}

	.header-desc {
		text-align: center;
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.75);
		margin-top: 8rpx;
	}

	/* ===== 表单卡片 ===== */
	.form-card {
		background: #ffffff;
		border-radius: 24rpx;
		margin: -50rpx 30rpx 0;
		padding: 20rpx 30rpx;
		position: relative;
		z-index: 2;
		box-shadow: 0 8rpx 32rpx rgba(45, 143, 254, 0.08);
	}

	.form-item {
		display: flex;
		align-items: center;
		padding: 24rpx 0;
	}

	.item-icon {
		width: 72rpx;
		height: 72rpx;
		border-radius: 18rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 24rpx;
		flex-shrink: 0;
	}

	.item-icon.blue {
		background: rgba(45, 143, 254, 0.1);
	}

	.item-icon.green {
		background: rgba(82, 196, 26, 0.1);
	}

	.item-body {
		flex: 1;
	}

	.item-label {
		font-size: 24rpx;
		color: #999999;
		margin-bottom: 8rpx;
	}

	.input-placeholder {
		font-size: 28rpx;
		color: #C0C4CC;
	}

	.form-divider {
		height: 1rpx;
		background: #F0F0F0;
		margin-left: 96rpx;
	}

	/* ===== 提示区域 ===== */
	.notice-box {
		display: flex;
		align-items: flex-start;
		background: #FFF7E6;
		border-radius: 16rpx;
		margin: 30rpx;
		padding: 24rpx;
	}

	.notice-content {
		display: flex;
		flex-direction: column;
	}

	.notice-title {
		font-size: 26rpx;
		color: #8C6B1A;
		font-weight: 600;
		margin-bottom: 6rpx;
	}

	.notice-text {
		font-size: 24rpx;
		color: #B8954A;
		line-height: 1.6;
	}

	/* ===== 提交按钮 ===== */
	.submit-btn {
		width: calc(100% - 60rpx);
		height: 96rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		border-radius: 48rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin: 40rpx 30rpx 0;
		box-shadow: 0 12rpx 32rpx rgba(45, 143, 254, 0.25);
		transition: all 0.2s;
	}

	.submit-btn:active {
		transform: scale(0.98);
		opacity: 0.95;
	}

	.submit-btn text {
		font-size: 32rpx;
		font-weight: 600;
		color: #ffffff;
		letter-spacing: 2rpx;
	}
</style>