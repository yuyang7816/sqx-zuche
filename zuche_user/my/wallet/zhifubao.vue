<template>
	<view class="page-wrap" v-if="XCXIsSelect != '否'">
		<!-- 页面标题 -->
		<view class="page-header">
			<view class="header-icon">
				<u-icon name="zhifubao" size="46" color="#FFFFFF"></u-icon>
			</view>
			<text class="header-title">绑定支付宝账号</text>
			<text class="header-sub">用于提现收款，请确保信息准确</text>
		</view>

		<!-- 表单卡片 -->
		<view class="form-card">
			<!-- 收款人姓名 -->
			<view class="form-item">
				<view class="item-label">
					<view class="label-icon name-icon">
						<u-icon name="account" size="16" color="#FFFFFF"></u-icon>
					</view>
					<text>收款人姓名</text>
				</view>
				<view class="item-input">
					<u-input placeholder="请输入真实姓名" border="none" type="text" v-model="zhiFuBaoName"
						placeholder-style="color:#C5C9D6;font-size:28rpx;"></u-input>
				</view>
			</view>
			
			<view class="form-divider"></view>
			
			<!-- 支付宝账号 -->
			<view class="form-item">
				<view class="item-label">
					<view class="label-icon account-icon">
						<u-icon name="order" size="16" color="#FFFFFF"></u-icon>
					</view>
					<text>支付宝账号</text>
				</view>
				<view class="item-input">
					<u-input placeholder="请输入支付宝手机号" border="none" type="text" v-model="zhiFuBao"
						placeholder-style="color:#C5C9D6;font-size:28rpx;"></u-input>
				</view>
			</view>
		</view>

		<!-- 提示信息 -->
		<view class="tips-box">
			<view class="tips-icon">
				<u-icon name="info-circle" size="14" color="#FF8E53"></u-icon>
			</view>
			<text>请正确填写收款人的支付宝账户和真实姓名，否则将无法正常收款</text>
		</view>

		<!-- 提交按钮 -->
		<view class="submit-bar">
			<view class="submit-btn" @click="toLogin()" v-if="!cashOutId">
				<u-icon name="checkmark" size="16" color="#FFFFFF" style="margin-right: 8rpx;"></u-icon>
				<text>绑定账户</text>
			</view>
			<view class="submit-btn" @click="updateMag()" v-if="cashOutId">
				<u-icon name="reload" size="16" color="#FFFFFF" style="margin-right: 8rpx;"></u-icon>
				<text>修改绑定账户</text>
			</view>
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
				cashOutId: ''
			}
		},
		onLoad(e) {
			this.XCXIsSelect = uni.getStorageSync('XCXIsSelect');
			if (this.XCXIsSelect == '否') {
				uni.setNavigationBarTitle({
					title: '隐私协议'
				})
			}
			this.getUserInfo();
		},
		methods: {
			// 获取提现账号详情
			getUserInfo() {
				this.$Request.postJson("/app/withdrawalAccount/page", {
					userId: uni.getStorageSync('userId')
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
			// 修改账户信息
			updateMag() {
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
					title: '提交中...'
				})
				let data = {
					accountNumber: this.zhiFuBao,
					accountName: this.zhiFuBaoName,
					id: this.cashOutId,
					type: 1
				}
				this.$Request.postJson('/app/withdrawalAccount/update', data).then(res => {
					if (res.code === 200) {
						uni.hideLoading();
						uni.showToast({
							title: '已提交',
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
					title: '提交中...'
				})
				let data = {
					accountNumber: this.zhiFuBao,
					accountName: this.zhiFuBaoName,
					type: 1 // 1支付宝 2微信
				}
				this.$Request.postJson('/app/withdrawalAccount/save', data).then(res => {
					if (res.code === 0) {
						uni.hideLoading();
						uni.showToast({
							title: '已提交',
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
			}
		}
	}
</script>

<style lang='scss' scoped>
	page {
		background-color: #EAF3FF;
	}

	.page-wrap {
		min-height: 100vh;
		padding: 40rpx 30rpx;
		background: linear-gradient(180deg, #EAF3FF 0%, #DCEBFF 34%, #F2F7FF 100%);
	}

	/* 页面头部 */
	.page-header {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 40rpx 0 50rpx;
	}

	.header-icon {
		width: 100rpx;
		height: 100rpx;
		background: linear-gradient(135deg, #1677FF 0%, #4096FF 100%);
		border-radius: 28rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-bottom: 24rpx;
		box-shadow: 0 8rpx 24rpx rgba(22, 119, 255, 0.25);
	}

	.header-title {
		font-size: 36rpx;
		font-weight: 700;
		color: #1A1A2E;
		margin-bottom: 12rpx;
	}

	.header-sub {
		font-size: 26rpx;
		color: #8B95A5;
	}

	/* 表单卡片 */
	.form-card {
		background: #FFFFFF;
		border-radius: 20rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		overflow: hidden;
		margin-bottom: 24rpx;
	}

	.form-item {
		display: flex;
		align-items: center;
		padding: 28rpx 32rpx;
	}

	.item-label {
		display: flex;
		align-items: center;
		flex-shrink: 0;
		margin-right: 20rpx;
		font-size: 30rpx;
		font-weight: 600;
		color: #1A1A2E;
	}

	.label-icon {
		width: 48rpx;
		height: 48rpx;
		border-radius: 12rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 16rpx;
		flex-shrink: 0;
	}

	.name-icon {
		background: linear-gradient(135deg, #2D8FFE 0%, #5BA8FF 100%);
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.25);
	}

	.account-icon {
		background: linear-gradient(135deg, #00C9A7 0%, #00D4AA 100%);
		box-shadow: 0 4rpx 12rpx rgba(0, 201, 167, 0.25);
	}

	.item-input {
		flex: 1;
		min-width: 0;
	}

	::v-deep .item-input .u-input {
		width: 100%;
	}

	::v-deep .item-input .u-input__content {
		justify-content: flex-end;
	}

	::v-deep .item-input .u-input__content__field-wrapper {
		width: 100%;
	}

	::v-deep .item-input .u-input__content__field-wrapper__field {
		text-align: right;
		color: #1A1A2E !important;
	}

	/* 分隔线 */
	.form-divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F2F5 8%, #F0F2F5 92%, transparent 100%);
		margin: 0 32rpx;
	}

	/* 提示信息 */
	.tips-box {
		display: flex;
		align-items: flex-start;
		background: #FFF8F0;
		border-radius: 12rpx;
		padding: 20rpx 24rpx;
		margin-bottom: 40rpx;
	}

	.tips-icon {
		flex-shrink: 0;
		margin-right: 12rpx;
		margin-top: 4rpx;
	}

	.tips-box text {
		font-size: 24rpx;
		color: #8B6E5D;
		line-height: 1.6;
	}

	/* 提交按钮 */
	.submit-bar {
		padding: 0 10rpx;
	}

	.submit-btn {
		width: 100%;
		height: 88rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		border-radius: 44rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		color: #FFFFFF;
		font-size: 30rpx;
		font-weight: 700;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.35);
		transition: all 0.2s ease;
	}

	.submit-btn:active {
		transform: scale(0.98);
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.25);
	}
</style>
