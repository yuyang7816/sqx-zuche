<template>
	<view class="page-wrap">
		<!-- 可提现金额卡片 -->
		<view class="balance-card">
			<view class="balance-bg">
				<view class="balance-pattern"></view>
				<view class="balance-pattern-2"></view>
			</view>
			<view class="balance-content">
				<view class="balance-label">
					<u-icon name="rmb-circle" size="14" color="#FFD700" style="margin-right: 8rpx;"></u-icon>
					<text>可提现金额</text>
				</view>
				<view class="balance-amount">
					<text class="amount-symbol">¥</text>
					<text class="amount-num">{{teamMoney || '0'}}</text>
				</view>
				<view class="balance-tip">到账时间为1-3个工作日</view>
			</view>
		</view>

		<!-- 提现表单 -->
		<view class="form-card">
			<!-- 提现金额 -->
			<view class="form-item">
				<view class="form-label">
					<view class="label-icon amount-icon">
						<u-icon name="edit-pen" size="16" color="#FFFFFF"></u-icon>
					</view>
					<text>提现金额</text>
				</view>
				<view class="amount-input-wrap">
					<text class="input-symbol">¥</text>
					<input type="digit" placeholder="请输入提现金额" v-model="moneyNum" class="amount-input" placeholder-class="input-placeholder">
				</view>
				<view class="amount-actions">
					<text class="all-btn" @click="moneyNum = teamMoney">全部提现</text>
				</view>
			</view>

			<view class="form-divider"></view>

			<!-- 提现方式 -->
			<view class="form-item">
				<view class="form-label">
					<view class="label-icon way-icon">
						<u-icon name="rmb-circle-fill" size="16" color="#FFFFFF"></u-icon>
					</view>
					<text>提现方式</text>
				</view>
				<view class="pay-list">
					<view class="pay-item" v-for="(item, index) in payList" :key="index" v-if="item.isShow == true" @click="type = item.id">
						<view class="pay-left">
							<view class="pay-icon" :class="item.id == 2 ? 'wx-pay-icon' : 'ali-pay-icon'">
								<u-icon v-if="item.id == 2" name="weixin-fill" size="28" color="#07C160"></u-icon>
								<u-icon v-else name="zhifubao" size="28" color="#1677FF"></u-icon>
							</view>
							<text class="pay-name">{{item.name}}</text>
						</view>
						<view class="pay-right">
							<view class="radio-circle" :class="type == item.id ? 'radio-active' : ''">
								<view class="radio-inner" v-if="type == item.id"></view>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>

		<!-- 提现提示 -->
		<view class="tips-box">
			<u-icon name="info-circle" size="14" color="#8B95A5" style="margin-right: 8rpx;"></u-icon>
			<text>{{placeholder}}</text>
		</view>

		<!-- 提现按钮 -->
		<view class="submit-wrap">
			<view class="submit-btn" @click="cashMoney">
				<text>立即提现</text>
			</view>
		</view>

		<!-- 底部快捷入口 -->
		<view class="quick-links">
			<view class="link-item" @click="goNav('/my/wallet/zhifubao')">
				<view class="link-icon account-bg">
					<u-icon name="account" size="20" color="#2D8FFE"></u-icon>
				</view>
				<text class="link-label">提现账号</text>
			</view>
			<view class="link-item" @click="show = true" v-if="isWxOpen == '是'">
				<view class="link-icon wx-bg">
					<u-icon name="weixin-fill" size="20" color="#07C160"></u-icon>
				</view>
				<text class="link-label">微信收款码</text>
			</view>
			<view class="link-item" @click="goNav('/my/wallet/cashList')">
				<view class="link-icon record-bg">
					<u-icon name="file-text" size="20" color="#FF8E53"></u-icon>
				</view>
				<text class="link-label">提现记录</text>
			</view>
			<view class="link-item" @click="goNav('/my/wallet/mymoneydetail')">
				<view class="link-icon detail-bg">
					<u-icon name="list" size="20" color="#00C9A7"></u-icon>
				</view>
				<text class="link-label">资金明细</text>
			</view>
		</view>

		<!-- 添加微信收款码弹窗 -->
		<u-modal :show="show" title="添加微信收款码" :showConfirmButton="false" :closeOnClickOverlay="true" @close="closeEwm">
			<view class="slot-content">
				<image :src="wxImg?wxImg:erweima" mode="aspectFit" @click.stop="upImg"
					style="border: 4rpx solid #E8ECF2;border-radius: 16rpx;overflow: hidden;width: 500rpx;height: 500rpx;">
				</image>
				<view class="upload-tip">点击上传微信收款码</view>
			</view>
		</u-modal>
	</view>
</template>

<script>
	import config from '@/common/config.js';
	export default {
		data() {
			return {
				type: 1,
				payList: [{
					name: '微信',
					id: 2,
					image: '/my/static/icon_weixin.png',
					isShow: true
				}, {
					name: '支付宝',
					id: 1,
					image: '/my/static/zhifubao.png',
					isShow: true
				}],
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
				// 用户收款码
				wxImg: '',
				// 添加二维码弹框
				show: false,
				// 示例二维码
				erweima: 'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/f537b096d4357ccb68437ee8b8b56cae.png',
				//提现提示
				sp: '',
				isShowWxWithdraw: false,
				isShowAliWithdraw: false,
				cashOutId: '',
				teamMoney: ''
			};
		},
		onLoad() {
			this.getMoney();
			this.getCharge();
			this.getMinMoney();
			this.getMaxMoney();
			this.getTeamMoney();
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
						if (res.data.records.length > 0) {
							res.data.records.map(item => {
								if (item.type == 1) {
									if (item.accountNumber) {
										this.zhiFuBao = item.accountNumber;
									}
									if (item.accountName) {
										this.zhiFuBaoName = item.accountName;
									}
								}
								if (item.type == 2) {
									if (item.accountNumber) {
										this.wxImg = item.accountNumber;
										this.cashOutId = item.id
									}
								}
							})
						}
					}
				});
			},
			goNav(url) {
				uni.navigateTo({
					url: url
				})
			},
			//获取可提现余额
			getMoney() {
				let userId = uni.getStorageSync('userId');
				this.$Request.get('/app/userWallet/my').then(res => {
					if (res.code == 0) {
						this.money = res.data.shopAmount
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			// 提现手续费
			getCharge() {
				this.$Request.postJson("/app/config/info", {
					key: 'withdrawal_fee'
				}).then(res => {
					if (res.code == 0) {
						this.charge = res.data.value
						this.placeholder = '服务费:' + this.charge * 100 + '%' + ',最低提现:' +
							this.minMoney * 1 + ',最高提现:' + this.maxMoney * 1
					}
				});
			},
			// 最低提现额度
			getMinMoney() {
				this.$Request.postJson("/app/config/info", {
					key: 'minimum_withdrawal'
				}).then(res => {
					if (res.code == 0) {
						this.minMoney = res.data.value
						this.placeholder = '服务费:' + this.charge * 100 + '%' + ',最低提现:' +
							this.minMoney * 1 + ',最高提现:' + this.maxMoney * 1
					}
				});
			},
			// 最高提现额度
			getMaxMoney() {
				this.$Request.postJson("/app/config/info", {
					key: 'maximum_withdrawal'
				}).then(res => {
					if (res.code == 0) {
						this.maxMoney = res.data.value
						this.placeholder = '服务费:' + this.charge * 100 + '%' + ',最低提现:' +
							this.minMoney * 1 + ',最高提现:' + this.maxMoney * 1
						console.log(this.placeholder, "	placeholder.value")
					}
				});
			},
			//提现
			cashMoney() {
				let that = this;
				if (this.teamMoney <= 0) {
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
				if (this.moneyNum > this.teamMoney * 1) {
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
						success: function(res) {
							if (res.confirm) {

							} else if (res.cancel) {}
						}
					});
					return
				}

				this.sp = (this.moneyNum * this.charge).toFixed(2)

				uni.showModal({
					title: '提示',
					content: '本次提现' + this.moneyNum + '元，服务费' + this.sp + '元，是否确认提现？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								money: that.moneyNum,
								type: 1,
								userId: uni.getStorageSync('userId')
							}
							if (that.type == 2) {
								// data.accountNumber = zhiFuBao.value
								data.classify = 1
								// #ifdef H5
								data.classify = 3
								// #endif
							}
							// #ifdef MP-WEIXIN
							data.classify = 2
							// #endif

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
								getMoney();
							});
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});
			},
			// 关闭二维码弹框
			closeEwm() {
				this.show = false
			},
			// 上传收款码
			upImg(type, detailImg) {
				let that = this;
				uni.chooseImage({
					count: 1,
					success(ret) {
						uni.showLoading({
							title: '上传中...'
						});
						uni.uploadFile({
							// url: 'https://peizhen.xianmaxiong.com/sqx_fast/alioss/upload', //真实的接口地址
							url: config.UPLOADHOST + '/file/upload',
							filePath: ret.tempFilePaths[0],
							header: {
								token: uni.getStorageSync('token')
							},
							name: 'file',
							success: uploadFileRes => {
								let url = JSON.parse(uploadFileRes.data);
								console.log(url)
								if (url.code == 0) {
									if (!that.wxImg) {
										let data = {
											accountNumber: url.data.path,
											accountName: '微信',
											type: 2
										}
										that.$Request.postJson('/app/withdrawalAccount/save', data).then(res => {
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
			//获取可提现金额
			getTeamMoney() {
				this.$Request.getT('/app/userWallet/my').then(res => {
					if (res.code == 0) {
						this.teamMoney = res.data.amount
					}
				});
			},
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #F5F7FA;
	}

	.page-wrap {
		min-height: 100vh;
		padding: 24rpx;
		padding-bottom: 40rpx;
	}

	/* 可提现金额卡片 */
	.balance-card {
		position: relative;
		width: 100%;
		height: 280rpx;
		border-radius: 24rpx;
		overflow: hidden;
		margin-bottom: 24rpx;
	}

	.balance-bg {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 50%, #0D5FBD 100%);
	}

	.balance-pattern {
		position: absolute;
		top: -60rpx;
		right: -40rpx;
		width: 240rpx;
		height: 240rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.balance-pattern-2 {
		position: absolute;
		bottom: -80rpx;
		left: -30rpx;
		width: 180rpx;
		height: 180rpx;
		background: rgba(255, 255, 255, 0.04);
		border-radius: 50%;
	}

	.balance-content {
		position: relative;
		z-index: 2;
		padding: 36rpx 40rpx;
		height: 100%;
		display: flex;
		flex-direction: column;
		justify-content: center;
	}

	.balance-label {
		display: flex;
		align-items: center;
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.8);
		margin-bottom: 16rpx;
	}

	.balance-amount {
		display: flex;
		align-items: baseline;
		margin-bottom: 12rpx;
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

	.balance-tip {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.6);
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
		padding: 28rpx 32rpx;
	}

	.form-label {
		display: flex;
		align-items: center;
		margin-bottom: 24rpx;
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

	.amount-icon {
		background: linear-gradient(135deg, #2D8FFE 0%, #5BA8FF 100%);
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.25);
	}

	.way-icon {
		background: linear-gradient(135deg, #00C9A7 0%, #00D4AA 100%);
		box-shadow: 0 4rpx 12rpx rgba(0, 201, 167, 0.25);
	}

	.form-label text {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
	}

	/* 金额输入 */
	.amount-input-wrap {
		display: flex;
		align-items: center;
		background: #F8FAFD;
		border-radius: 16rpx;
		padding: 24rpx 28rpx;
		margin-bottom: 16rpx;
	}

	.input-symbol {
		font-size: 40rpx;
		color: #1A1A2E;
		font-weight: 700;
		margin-right: 16rpx;
	}

	.amount-input {
		flex: 1;
		font-size: 40rpx;
		color: #1A1A2E;
		font-weight: 700;
		height: 60rpx;
		line-height: 60rpx;
	}

	.input-placeholder {
		font-size: 30rpx;
		color: #C5C9D6;
		font-weight: 400;
	}

	.amount-actions {
		display: flex;
		justify-content: flex-end;
	}

	.all-btn {
		font-size: 26rpx;
		color: #2D8FFE;
		font-weight: 600;
		padding: 8rpx 16rpx;
		background: rgba(45, 143, 254, 0.08);
		border-radius: 8rpx;
	}

	/* 分隔线 */
	.form-divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F2F5 8%, #F0F2F5 92%, transparent 100%);
		margin: 0 32rpx;
	}

	/* 支付方式列表 */
	.pay-list {
		display: flex;
		flex-direction: column;
		gap: 16rpx;
	}

	.pay-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		background: #F8FAFD;
		border-radius: 16rpx;
		padding: 24rpx 28rpx;
		transition: all 0.2s ease;
	}

	.pay-item:active {
		background: #F0F4FA;
	}

	.pay-left {
		display: flex;
		align-items: center;
	}

	.pay-icon {
		width: 52rpx;
		height: 52rpx;
		border-radius: 50%;
		margin-right: 20rpx;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.wx-pay-icon {
		background: rgba(7, 193, 96, 0.10);
	}

	.ali-pay-icon {
		background: rgba(22, 119, 255, 0.10);
	}

	.pay-name {
		font-size: 30rpx;
		color: #1A1A2E;
		font-weight: 500;
	}

	.pay-right {
		display: flex;
		align-items: center;
	}

	.radio-circle {
		width: 40rpx;
		height: 40rpx;
		border-radius: 50%;
		border: 2rpx solid #D0D5E0;
		display: flex;
		align-items: center;
		justify-content: center;
		transition: all 0.2s ease;
	}

	.radio-active {
		border-color: #2D8FFE;
		background: #2D8FFE;
	}

	.radio-inner {
		width: 16rpx;
		height: 16rpx;
		background: #FFFFFF;
		border-radius: 50%;
	}

	/* 提示信息 */
	.tips-box {
		display: flex;
		align-items: flex-start;
		margin-bottom: 32rpx;
		padding: 0 8rpx;
	}

	.tips-box text {
		font-size: 24rpx;
		color: #8B95A5;
		line-height: 1.6;
		flex: 1;
	}

	/* 提交按钮 */
	.submit-wrap {
		margin-bottom: 40rpx;
	}

	.submit-btn {
		width: 100%;
		height: 88rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		border-radius: 44rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.35);
		transition: all 0.2s ease;
	}

	.submit-btn:active {
		transform: scale(0.98);
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.25);
	}

	.submit-btn text {
		font-size: 30rpx;
		font-weight: 700;
		color: #FFFFFF;
	}

	/* 底部快捷入口 */
	.quick-links {
		display: flex;
		align-items: center;
		justify-content: space-around;
		background: #FFFFFF;
		border-radius: 20rpx;
		padding: 28rpx 16rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
	}

	.link-item {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 8rpx 0;
		flex: 1;
	}

	.link-icon {
		width: 72rpx;
		height: 72rpx;
		border-radius: 20rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-bottom: 12rpx;
	}

	.account-bg {
		background: linear-gradient(135deg, #E8F4FD 0%, #D6EBFF 100%);
	}

	.wx-bg {
		background: linear-gradient(135deg, #E8FFF0 0%, #D6FFE8 100%);
	}

	.record-bg {
		background: linear-gradient(135deg, #FFF3E8 0%, #FFE8D6 100%);
	}

	.detail-bg {
		background: linear-gradient(135deg, #F0FFF8 0%, #E0FFE8 100%);
	}

	.link-label {
		font-size: 24rpx;
		color: #5B6B8F;
	}

	/* 弹窗 */
	.slot-content {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 20rpx 0;
	}

	.upload-tip {
		font-size: 26rpx;
		color: #8B95A5;
		margin-top: 20rpx;
	}

	/* deep选择器 */
	::v-deep .u-navbar__content {
		background-color: transparent !important;
	}

	::v-deep .u-navbar__content__title {
		color: #FFFFFF !important;
	}
</style>
