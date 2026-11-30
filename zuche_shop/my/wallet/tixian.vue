<template>
	<view class="page-container">
		<!-- 顶部沉浸式背景 -->
		<view class="header-section">
			<view class="header-bar">
				<view class="page-title">提现</view>
			</view>
			
			<!-- 余额展示 -->
			<view class="balance-section">
				<view class="balance-label">
					<u-icon name="rmb-circle-fill" color="rgba(255,255,255,0.6)" size="22" style="margin-right: 6rpx;"></u-icon>
					<text>可提现余额</text>
				</view>
				<view class="balance-value">
					<text class="currency">¥</text>
					<text class="number">{{teamMoney || '0.00'}}</text>
				</view>
			</view>
		</view>

		<!-- 主体内容 -->
		<view class="main-content">
			<!-- 提现金额 -->
			<view class="section-block">
				<view class="section-label">
					<view class="label-dot blue"></view>
					<text>提现金额</text>
				</view>
				<view class="amount-box">
					<text class="amount-symbol">¥</text>
					<input type="digit" placeholder="请输入提现金额" v-model="moneyNum" placeholder-class="amount-placeholder">
				</view>
				<view class="amount-divider"></view>
			</view>

			<!-- 提现方式 -->
			<view class="section-block">
				<view class="section-label">
					<view class="label-dot green"></view>
					<text>选择提现方式</text>
				</view>
				<view class="pay-options">
					<view class="pay-option" v-for="(item, index) in payList" :key="index" v-if="item.isShow == true"
						@click="type = item.id" :class="{'active': type == item.id}">
						<view class="option-left">
							<image :src="item.image" mode="aspectFill" class="option-icon"></image>
							<text class="option-name">{{item.name}}</text>
						</view>
						<view class="option-check">
							<u-radio-group v-model="type" iconPlacement="right">
								<u-radio :name="item.id" activeColor="#2D8FFE" @change="radioChange"></u-radio>
							</u-radio-group>
						</view>
					</view>
				</view>
			</view>

			<!-- 提示信息 -->
			<view class="notice-bar">
				<u-icon name="info-circle-fill" color="#FF9500" size="24rpx" style="margin-right: 8rpx; flex-shrink: 0;"></u-icon>
				<text>{{placeholder}}</text>
			</view>

			<!-- 提现按钮 -->
			<view class="btn-primary" @click="cashMoney">
				<text>立即提现</text>
			</view>
		</view>

		<!-- 底部功能入口 -->
		<view class="footer-grid">
			<view class="grid-item" @click="goNav('/my/wallet/zhifubao')">
				<view class="grid-icon blue-bg">
					<u-icon name="account-fill" color="#2D8FFE" size="30"></u-icon>
				</view>
				<text class="grid-text">提现账号</text>
			</view>
			<view class="grid-item" @click="show = true" v-if="isWxOpen == '是'">
				<view class="grid-icon green-bg">
					<u-icon name="weixin-fill" color="#52C41A" size="30"></u-icon>
				</view>
				<text class="grid-text">微信收款码</text>
			</view>
			<view class="grid-item" @click="goNav('/my/wallet/cashList')">
				<view class="grid-icon orange-bg">
					<u-icon name="file-text-fill" color="#FF9500" size="30"></u-icon>
				</view>
				<text class="grid-text">提现记录</text>
			</view>
			<view class="grid-item" @click="goNav('/my/wallet/moneydetail')">
				<view class="grid-icon purple-bg">
					<u-icon name="list-dot" color="#722ED1" size="30"></u-icon>
				</view>
				<text class="grid-text">资金明细</text>
			</view>
		</view>

		<!-- 添加微信收款码弹窗 -->
		<u-modal :show="show" title="添加微信收款码" :showConfirmButton="false" :closeOnClickOverlay="true" @close="closeEwm">
			<view class="qr-modal">
				<view class="qr-upload" @click.stop="upImg">
					<image :src="wxImg || erweima" mode="aspectFill" class="qr-image"></image>
					<view class="qr-overlay" v-if="!wxImg">
						<u-icon name="camera-fill" color="#2D8FFE" size="48rpx"></u-icon>
						<text>点击上传收款码</text>
					</view>
				</view>
				<text class="qr-hint">请上传您的微信收款二维码</text>
			</view>
		</u-modal>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				type: 1,
				payList: [{
						name: '微信',
						id: 2,
						image: '/my/static/icon_weixin.png',
						isShow: true
					},
					{
						name: '支付宝',
						id: 1,
						image: '/my/static/zhifubao.png',
						isShow: true
					}
				],
				money: 0,
				moneyNum: null,
				placeholder: '',
				tipText: '',
				charge: '',
				minMoney: 0,
				maxMoney: 0,
				ratio: 0,
				zhiFuBao: '',
				zhiFuBaoName: '',
				isWxOpen: '是',
				wxImg: '',
				show: false,
				erweima: 'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/f537b096d4357ccb68437ee8b8b56cae.png',
				sp: '',
				isShowWxWithdraw: false,
				isShowAliWithdraw: false,
				cashOutId: '',
				teamMoney: '',
				userWalletInfo: {}
			};
		},
		onLoad() {
			this.getCharge();
			this.getMinMoney();
			this.getMaxMoney();
			this.$Request.postJson("/app/config/info", {
				key: 'sys_wx_withdraw'
			}).then(res => {
				if (res.code == 0) {
					this.payList[0].isShow = res.data.value == '是' ? true : false
				}
			});
			this.$Request.postJson("/app/config/info", {
				key: 'sys_ali_withdraw'
			}).then(res => {
				if (res.code == 0) {
					this.payList[1].isShow = res.data.value == '是' ? true : false
				}
			});
		},
		onShow() {
			this.getUserInfo();
			this.getTeamMoney()
		},
		methods: {
			radioChange(n) {
				console.log('radioChange', n);
				this.type = n
			},
			getUserInfo() {
				this.$Request.postJson("/app/withdrawalAccount/page", {
					userId: uni.getStorageSync('userId')
				}).then(res => {
					if (res.code == 0 && res.data.records.length > 0) {
						res.data.records.map(item => {
							if (item.type == 1) {
								if (item.accountNumber) this.zhiFuBao = item.accountNumber;
								if (item.accountName) this.zhiFuBaoName = item.accountName;
							}
							if (item.type == 2) {
								if (item.accountNumber) {
									this.wxImg = item.accountNumber;
									this.cashOutId = item.id
								}
							}
						})
					}
				});
			},
			goNav(url) {
				uni.navigateTo({
					url: url
				})
			},
			getCharge() {
				this.$Request.postJson("/app/config/info", {
					key: 'withdrawal_fee'
				}).then(res => {
					if (res.code == 0) {
						this.charge = res.data.value
						this.placeholder = '服务费:' + this.charge * 100 + '%,最低提现:' + this.minMoney * 1 + ',最高提现:' + this
							.maxMoney * 1
					}
				});
			},
			getMinMoney() {
				this.$Request.postJson("/app/config/info", {
					key: 'minimum_withdrawal'
				}).then(res => {
					if (res.code == 0) {
						this.minMoney = res.data.value
						this.placeholder = '服务费:' + this.charge * 100 + '%,最低提现:' + this.minMoney * 1 + ',最高提现:' + this
							.maxMoney * 1
					}
				});
			},
			getMaxMoney() {
				this.$Request.postJson("/app/config/info", {
					key: 'maximum_withdrawal'
				}).then(res => {
					if (res.code == 0) {
						this.maxMoney = res.data.value
						this.placeholder = '服务费:' + this.charge * 100 + '%,最低提现:' + this.minMoney * 1 + ',最高提现:' + this
							.maxMoney * 1
					}
				});
			},
			cashMoney() {
				if (this.userWalletInfo.walletMoney <= 0) {
					uni.showToast({
						icon: 'none',
						title: '您的余额不足'
					})
					return
				}
				if (!this.moneyNum) {
					uni.showToast({
						icon: 'none',
						title: '请输入提现金额'
					})
					return
				}
				if (this.moneyNum > this.userWalletInfo.walletMoney * 1) {
					uni.showToast({
						icon: 'none',
						title: '您的余额不足'
					})
					return
				}
				if ((!this.zhiFuBao || !this.zhiFuBaoName) && this.type == 1) {
					uni.navigateTo({
						url: '/my/wallet/zhifubao'
					})
					return
				}
				if (this.type == 2 && !this.wxImg) {
					uni.showModal({
						title: '提示',
						content: '请上传微信收款码！',
						success: function(res) {}
					});
					return
				}

				this.sp = (this.moneyNum * this.charge).toFixed(2)
				let that = this;
				uni.showModal({
					title: '确认提现',
					content: '本次提现' + this.moneyNum + '元，服务费' + this.sp + '元，是否确认提现？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								money: that.moneyNum,
								type: 2,
								userId: uni.getStorageSync('userId')
							}
							if (that.type == 2) {
								data.classify = 3
								// #ifdef MP-WEIXIN
								data.classify = 2
								// #endif
							}
							data.classify = 1
							that.$Request.postT("/app/cash/cashMoney", data).then(res => {
								if (res.code == 0) {
									uni.showToast({
										icon: 'none',
										title: '提现成功'
									})
									setTimeout(() => {
										that.getTeamMoney()
									}, 500)
									that.moneyNum = ''
								} else {
									uni.showToast({
										icon: 'none',
										title: res.msg
									})
								}
							});
						}
					}
				});
			},
			closeEwm() {
				this.show = false
			},
			upImg(type, detailImg) {
				let that = this;
				uni.chooseImage({
					count: 1,
					success(ret) {
						uni.showLoading({
							title: '上传中...'
						});
						uni.uploadFile({
							url: that.config.APIHOST + '/file/upload',
							filePath: ret.tempFilePaths[0],
							header: {
								token: uni.getStorageSync('token')
							},
							name: 'file',
							success: uploadFileRes => {
								let url = JSON.parse(uploadFileRes.data);
								if (url.code == 0) {
									if (!that.wxImg) {
										let data = {
											accountNumber: url.data.path,
											accountName: '微信',
											type: 2
										}
										$Request.postJson('/app/withdrawalAccount/save', data).then(res => {
											if (res.code === 0) {
												uni.hideLoading();
												uni.showToast({
													title: '添加成功',
													icon: 'none',
													duration: 2000
												})
												setTimeout(function() {
													that.show = false
													that.wxImg = url.data.path
													that.getUserInfo()
												}, 1000)
											} else {
												uni.hideLoading();
												uni.showToast({
													title: res.msg,
													icon: 'none',
													duration: 2000
												})
											}
										});
									} else {
										let data = {
											accountNumber: url.data.path,
											id: that.cashOutId,
											userId: uni.getStorageSync('userId')
										}
										that.$Request.postJson('/app/withdrawalAccount/update', data).then(res => {
											if (res.code === 0) {
												uni.hideLoading();
												uni.showToast({
													title: '修改成功',
													icon: 'none',
													duration: 2000
												})
												setTimeout(function() {
													that.show = false
													that.wxImg = url.data
													that.getUserInfo()
												}, 1000)
											} else {
												uni.hideLoading();
												uni.showToast({
													title: res.msg,
													icon: 'none',
													duration: 2000
												})
											}
										});
									}
								} else {
									uni.showToast({
										title: url.msg,
										icon: 'none'
									})
								}
								uni.hideLoading();
							},
							fail() {
								uni.hideLoading()
								uni.showToast({
									title: '上传失败，请重试',
									icon: 'none'
								})
							}
						});
					},
					fail() {
						uni.showToast({
							title: '上传失败，请重试',
							icon: 'none'
						})
					}
				})
			},
			getTeamMoney() {
				this.$Request.getT('/app/shop/userShop').then(red => {
					if (red.code == 0) {
						this.teamMoney = red.data.shopMoney
					}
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
		display: flex;
		flex-direction: column;
	}

	/* ===== 顶部沉浸式背景 ===== */
	.header-section {
		background: linear-gradient(160deg, #1a6fd8 0%, #2D8FFE 40%, #5aa3ff 100%);
		padding: 0 30rpx 60rpx;
		position: relative;
		overflow: hidden;
	}

	.header-section::after {
		content: '';
		position: absolute;
		bottom: -40rpx;
		left: 0;
		right: 0;
		height: 80rpx;
		background: #F5F7FA;
		border-radius: 40rpx 40rpx 0 0;
	}

	.header-bar {
		padding-top: var(--status-bar-height, 0);
		padding-bottom: 30rpx;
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

	/* 余额区域 */
	.balance-section {
		position: relative;
		z-index: 1;
		padding: 20rpx 0 10rpx;
	}

	.balance-label {
		display: flex;
		align-items: center;
		margin-bottom: 12rpx;
	}

	.balance-label text {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.7);
	}

	.balance-value {
		display: flex;
		align-items: baseline;
	}

	.currency {
		font-size: 32rpx;
		color: rgba(255, 255, 255, 0.9);
		font-weight: 500;
		margin-right: 8rpx;
	}

	.number {
		font-size: 72rpx;
		color: #ffffff;
		font-weight: 700;
		letter-spacing: -1rpx;
	}

	/* ===== 主体内容区 ===== */
	.main-content {
		padding: 0 30rpx;
		margin-top: -30rpx;
		position: relative;
		z-index: 2;
	}

	/* 区块卡片 */
	.section-block {
		background: #ffffff;
		border-radius: 20rpx;
		padding: 30rpx;
		margin-bottom: 20rpx;
	}

	.section-label {
		display: flex;
		align-items: center;
		margin-bottom: 24rpx;
	}

	.label-dot {
		width: 8rpx;
		height: 28rpx;
		border-radius: 4rpx;
		margin-right: 12rpx;
	}

	.label-dot.blue {
		background: linear-gradient(180deg, #2D8FFE, #6BB3FF);
	}

	.label-dot.green {
		background: linear-gradient(180deg, #52C41A, #95DE64);
	}

	.section-label text {
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	/* 金额输入 */
	.amount-box {
		display: flex;
		align-items: center;
		padding: 10rpx 0;
	}

	.amount-symbol {
		font-size: 56rpx;
		color: #1a1a2e;
		font-weight: 700;
		margin-right: 16rpx;
	}

	.amount-box input {
		flex: 1;
		font-size: 56rpx;
		color: #1a1a2e;
		font-weight: 700;
		height: 90rpx;
	}

	.amount-placeholder {
		font-size: 30rpx;
		color: #C0C4CC;
		font-weight: 400;
	}

	.amount-divider {
		height: 2rpx;
		background: linear-gradient(90deg, #2D8FFE, #E8F4FF);
		margin-top: 10rpx;
	}

	/* 支付方式 */
	.pay-options {
		display: flex;
		flex-direction: column;
		gap: 16rpx;
	}

	.pay-option {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 24rpx;
		background: #F8FAFD;
		border-radius: 16rpx;
		border: 2rpx solid transparent;
		transition: all 0.2s;
	}

	.pay-option.active {
		background: #F0F7FF;
		border-color: #2D8FFE;
	}

	.option-left {
		display: flex;
		align-items: center;
		gap: 16rpx;
	}

	.option-icon {
		width: 52rpx;
		height: 52rpx;
		border-radius: 50%;
	}

	.option-name {
		font-size: 28rpx;
		color: #333333;
		font-weight: 500;
	}

	.option-check {
		flex-shrink: 0;
	}

	/* 提示条 */
	.notice-bar {
		display: flex;
		align-items: center;
		background: #FFF7E6;
		border-radius: 12rpx;
		padding: 20rpx 24rpx;
		margin-bottom: 20rpx;
	}

	.notice-bar text {
		font-size: 24rpx;
		color: #8C6B1A;
		line-height: 1.5;
	}

	/* 主按钮 */
	.btn-primary {
		width: 100%;
		height: 96rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		border-radius: 48rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 12rpx 32rpx rgba(45, 143, 254, 0.25);
		position: relative;
		overflow: hidden;
		margin-bottom: 15rpx;
	}

	.btn-primary:active {
		transform: scale(0.98);
		opacity: 0.95;
	}

	.btn-primary text {
		font-size: 32rpx;
		font-weight: 600;
		color: #ffffff;
		letter-spacing: 2rpx;
	}

	/* ===== 底部宫格入口 ===== */
	.footer-grid {
		display: flex;
		justify-content: space-around;
		padding: 0 30rpx 30rpx;
		background: #ffffff;
		margin-top: 0;
	}

	.grid-item {
		display: flex;
		flex-direction: column;
		align-items: center;
		gap: 12rpx;
		padding: 16rpx 0;
	}

	.grid-icon {
		width: 80rpx;
		height: 80rpx;
		border-radius: 20rpx;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.blue-bg {
		background: rgba(45, 143, 254, 0.1);
	}

	.green-bg {
		background: rgba(82, 196, 26, 0.1);
	}

	.orange-bg {
		background: rgba(255, 149, 0, 0.1);
	}

	.purple-bg {
		background: rgba(114, 46, 209, 0.1);
	}

	.grid-text {
		font-size: 24rpx;
		color: #666666;
	}

	/* ===== 弹窗样式 ===== */
	.qr-modal {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 20rpx;
	}

	.qr-upload {
		width: 400rpx;
		height: 400rpx;
		border-radius: 20rpx;
		overflow: hidden;
		position: relative;
		margin-bottom: 24rpx;
		border: 2rpx dashed #2D8FFE;
		background: #FAFBFC;
	}

	.qr-image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.qr-overlay {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: rgba(240, 247, 255, 0.95);
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		gap: 16rpx;
	}

	.qr-overlay text {
		font-size: 26rpx;
		color: #2D8FFE;
		font-weight: 500;
	}

	.qr-hint {
		font-size: 26rpx;
		color: #666666;
	}

	/* 覆盖uView单选框样式 */
	::v-deep .u-radio {
		width: auto;
	}

	::v-deep .u-radio__label {
		display: none !important;
	}

	::v-deep .u-radio__icon-wrap {
		border-color: #D9D9D9 !important;
	}

	::v-deep .u-radio__icon-wrap--checked {
		border-color: #2D8FFE !important;
		background-color: #2D8FFE !important;
	}
</style>
