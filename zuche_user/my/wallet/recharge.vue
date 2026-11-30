<template>
	<view class="page-wrap">
		<!-- 余额卡片 -->
		<view class="balance-card">
			<view class="balance-bg">
				<view class="balance-pattern"></view>
				<view class="balance-pattern-2"></view>
			</view>
			<view class="balance-content">
				<view class="balance-label">
					<u-icon name="wallet" size="14" color="rgba(255,255,255,0.8)" style="margin-right: 8rpx;"></u-icon>
					<text>当前余额</text>
				</view>
				<view class="balance-amount">
					<text class="amount-symbol">¥</text>
					<text class="amount-num">{{money || '0.00'}}</text>
				</view>
			</view>
		</view>

		<!-- 充值金额 -->
		<view class="section-card">
			<view class="section-header">
				<view class="section-icon amount-icon">
					<u-icon name="rmb-circle" size="18" color="#FFFFFF"></u-icon>
				</view>
				<text class="section-title">充值金额</text>
			</view>
			<view class="amount-input-wrap">
				<text class="input-symbol">¥</text>
				<input type="digit" placeholder="请输入充值金额" class="amount-input" v-model="moneyNum"
					placeholder-style="font-size:32rpx;color:#C5C9D6;" />
			</view>
			<!-- 快捷金额 -->
			<view class="quick-amount">
				<view class="quick-item" :class="moneyNum == '50' ? 'quick-active' : ''" @click="moneyNum = '50'">
					<text>¥50</text>
				</view>
				<view class="quick-item" :class="moneyNum == '100' ? 'quick-active' : ''" @click="moneyNum = '100'">
					<text>¥100</text>
				</view>
				<view class="quick-item" :class="moneyNum == '200' ? 'quick-active' : ''" @click="moneyNum = '200'">
					<text>¥200</text>
				</view>
				<view class="quick-item" :class="moneyNum == '500' ? 'quick-active' : ''" @click="moneyNum = '500'">
					<text>¥500</text>
				</view>
			</view>
		</view>

		<!-- 支付方式 -->
		<view class="section-card">
			<view class="section-header">
				<view class="section-icon pay-icon">
					<u-icon name="grid" size="18" color="#FFFFFF"></u-icon>
				</view>
				<text class="section-title">选择支付方式</text>
			</view>
			<view class="pay-list">
				<view class="pay-item" v-for="(item, index) in payList" :key="index" @tap='selectWay(item.id)'>
					<view class="pay-left">
						<image :src="item.image" class="pay-icon-img"></image>
						<view class="pay-info">
							<text class="pay-name">{{item.name}}</text>
							<text class="pay-desc">{{item.id == 1 ? '推荐使用' : '安全快捷'}}</text>
						</view>
					</view>
					<view class="pay-right">
						<radio-group name="payWay">
							<label class="tui-radio">
								<radio color="#2D8FFE" :checked="payWay === item.id ? true : false" />
							</label>
						</radio-group>
					</view>
				</view>
			</view>
		</view>

		<!-- 提示 -->
		<view class="tips-box">
			<u-icon name="info-circle" size="14" color="#8B95A5" style="margin-right: 8rpx;"></u-icon>
			<text>{{placeholder || '充值后可用于平台消费支付'}}</text>
		</view>

		<!-- 充值按钮 -->
		<view class="bottom-bar">
			<view class="recharge-btn" @click="cashMoney">
				<text>立即充值</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				// 提现方式
				type: 1,
				payList: [],
				payWay: '微信支付',
				//充值金额
				moneyNum: '',
				//提现说明
				placeholder: '',
				charge: '',
				minMoney: 0,
				maxMoney: 0,
				money: 0,

			}
		},
		onLoad(e) {
			// #ifdef MP-WEIXIN
			let data = [{
				id: 1,
				image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
				name: '微信'
			}]
			this.payWay = 1;
			this.payList = data
			// #endif
			// #ifdef H5
			let target = navigator.userAgent.toLowerCase();
			let isWeixin = (/micromessenger/.test(target)) ? true : false;
			if (isWeixin) {
				let data = [{
					id: 1,
					image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
					name: '微信'
				}]
				this.payWay = 1;
				this.payList = data
			} else {
				let data = [{
					id: 2,
					image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
					name: '支付宝'
				}]
				this.payWay = 2;
				this.payList = data
			}
			// #endif
			// #ifdef APP-PLUS
			this.payWay = 1;
			let data1 = [{
				id: 1,
				image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
				name: '微信'
			}, {
				id: 2,
				image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
				name: '支付宝'
			}]
			this.payList = data1
			// #endif
			this.getUserWallet()
		},
		methods: {
			selectWay: function(id) {
				this.payWay = id;
			},
			getUserWallet() {
				this.$Request.postJson('/app/order/getPersonalFunds').then(res => {
					if (res.code == 0) {
						this.money = res.data.walletMoney
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			//充值
			cashMoney() {
				if (!this.moneyNum) {
					uni.showToast({
						icon: 'none',
						title: '请输入充值金额'
					})
					return
				}
				if (this.moneyNum <= 0) {
					uni.showToast({
						icon: 'none',
						title: '请输入充值金额'
					})
					return
				}
				let that = this;
				uni.showModal({
					title: '提示',
					content: '确定充值' + this.moneyNum + '元吗？',
					success: function(res) {
						if (res.confirm) {
							if (that.payWay == 2) { //支付宝
								let url = '';
								let data = {
									money: that.moneyNum,
									classify: ' ' //1微信 1app微信 2微信公众号 3微信小程序 classify
								};
								// #ifdef H5
								data.classify = '5'
								// #endif
								// #ifdef APP
								data.classify = '4'
								// #endif
								uni.showLoading({
									title: '充值中...'
								})
								that.$Request.postT('/app/aliPay/payMoney', data).then(rep => {
									if (rep.code == 0) {
										// #ifdef APP
										that.setPayment('alipay', rep.data);
										// #endif
										// #ifdef H5
										uni.hideLoading()
										that.payShow = false
										that.isTrue = true
										const div = document.createElement('div')
										div.innerHTML = rep.data //此处form就是后台返回接收到的数据
										document.body.appendChild(div)
										document.forms[0].submit()
										// #endif} else {
										uni.hideLoading()
										uni.showToast({
											title: rep.msg,
											icon: 'none'
										})
										that.isTrue = true
									}
								})
							} else { //微信
								let data = {
									money: that.moneyNum,
									classify: ' ' //1微信 1app微信 2微信公众号 3微信小程序 classify
								};
								// #ifdef MP-WEIXIN
								data.classify = '3'
								data.openId = uni.getStorageSync('openId')
								// #endif
								// #ifdef H5
								data.classify = '2'
								// #endif
								// #ifdef APP
								data.classify = '1'
								// #endif
								that.$Request.postT('/app/wxPay/payMoney', data).then(rep => {
									if (rep.code == 0) {
										// #ifdef APP-PLUS
										that.setPayment('wxpay', JSON.stringify(rep.data));
										// #endif
										// #ifdef MP-WEIXIN
										// 微信小程序支付
										uni.requestPayment({
											provider: 'wxpay',
											timeStamp: rep.data.timestamp,
											nonceStr: rep.data.noncestr,
											package: rep.data.package,
											signType: rep.data.signType,
											paySign: rep.data.sign,
											success: function(suc) {
												uni.hideLoading()
												console.log('success:' + JSON.stringify(suc));
												uni.showToast({
													title: '充值成功',
													icon: 'success'
												})
												that.payShow = false
												that.isTrue = true
												setTimeout(function() {
													that.getUserWallet()
												}, 1000);
											},
											fail: function(err) {
												uni.hideLoading()
												console.log('fail:' + JSON.stringify(err));
												that.isTrue = true
												uni.showToast({
													title: '支付失败',
													icon: 'none'
												})
											}
										});
										// #endif
										// #ifdef H5
										let ua = navigator.userAgent.toLowerCase();
										if (ua.indexOf('micromessenger') !== -1) {
											that.callPay(rep.data);
										}
										// #endif
									} else {
										uni.hideLoading()
										uni.showToast({
											title: rep.msg,
											icon: 'none'
										})
										that.isTrue = true
									}
								})
							}
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});
			},
			setPayment(name, order) {
				let that = this;
				console.log('*-*-*')
				uni.requestPayment({
					provider: name,
					orderInfo: order, //微信、支付宝订单数据
					success: function(res) {
						console.log(res)
						uni.hideLoading();
						uni.showToast({
							title: "充值成功",
							icon: 'none',
							duration: 2000
						})
						that.getUserWallet()
						that.payShow = false
					},
					fail: function(err) {
						console.log(err)
						uni.hideLoading();
					},
					complete() {
						uni.hideLoading();
					}
				});
			},
			callPay(response) {
				if (typeof WeixinJSBridge === "undefined") {
					if (document.addEventListener) {
						document.addEventListener('WeixinJSBridgeReady', this.onBridgeReady(response), false);
					} else if (document.attachEvent) {
						document.attachEvent('WeixinJSBridgeReady', this.onBridgeReady(response));
						document.attachEvent('onWeixinJSBridgeReady', this.onBridgeReady(response));
					}
				} else {
					this.onBridgeReady(response);
				}
			},
			onBridgeReady(response) {
				let that = this;
				if (!response.package) {
					return;
				}
				console.log(response, '++++++++')
				WeixinJSBridge.invoke(
					'getBrandWCPayRequest', {
						"appId": response.appid, //公众号名称，由商户传入
						"timeStamp": response.timestamp, //时间戳，自1970年以来的秒数
						"nonceStr": response.noncestr, //随机串
						"package": response.package,
						"signType": response.signType, //微信签名方式：
						"paySign": response.sign //微信签名
					},
					function(res) {
						console.log(res, '/*-/*-/*-')
						if (res.err_msg === "get_brand_wcpay_request:ok") {
							// 使用以上方式判断前端返回,微信团队郑重提示：
							//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
							uni.hideLoading();
							uni.showToast({
								title: "充值成功",
								icon: 'none',
								duration: 2000
							})
							that.payShow = false
							that.getUserWallet()
						} else {
							uni.hideLoading();
						}
						WeixinJSBridge.log(response.err_msg);
					}
				);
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
		padding-bottom: 160rpx;
	}

	/* 余额卡片 */
	.balance-card {
		position: relative;
		width: 100%;
		height: 200rpx;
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
		width: 200rpx;
		height: 200rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.balance-pattern-2 {
		position: absolute;
		bottom: -80rpx;
		left: -30rpx;
		width: 160rpx;
		height: 160rpx;
		background: rgba(255, 255, 255, 0.04);
		border-radius: 50%;
	}

	.balance-content {
		position: relative;
		z-index: 2;
		padding: 32rpx 36rpx;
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
		margin-bottom: 12rpx;
	}

	.balance-amount {
		display: flex;
		align-items: baseline;
	}

	.amount-symbol {
		font-size: 36rpx;
		color: rgba(255, 255, 255, 0.9);
		font-weight: 600;
		margin-right: 8rpx;
	}

	.amount-num {
		font-size: 56rpx;
		color: #FFFFFF;
		font-weight: 700;
		line-height: 1;
	}

	/* 通用卡片 */
	.section-card {
		background: #FFFFFF;
		border-radius: 20rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		padding: 28rpx;
		margin-bottom: 20rpx;
	}

	/* 区块头部 */
	.section-header {
		display: flex;
		align-items: center;
		margin-bottom: 24rpx;
	}

	.section-icon {
		width: 44rpx;
		height: 44rpx;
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

	.pay-icon {
		background: linear-gradient(135deg, #00C9A7 0%, #00D4AA 100%);
		box-shadow: 0 4rpx 12rpx rgba(0, 201, 167, 0.25);
	}

	.section-title {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
	}

	/* 金额输入 */
	.amount-input-wrap {
		display: flex;
		align-items: center;
		padding: 20rpx 0;
		border-bottom: 2rpx solid #F0F2F5;
		margin-bottom: 24rpx;
	}

	.input-symbol {
		font-size: 48rpx;
		color: #1A1A2E;
		font-weight: 700;
		margin-right: 16rpx;
	}

	.amount-input {
		flex: 1;
		font-size: 40rpx;
		color: #1A1A2E;
		font-weight: 600;
		height: 60rpx;
		line-height: 60rpx;
	}

	/* 快捷金额 */
	.quick-amount {
		display: flex;
		gap: 16rpx;
	}

	.quick-item {
		flex: 1;
		height: 72rpx;
		background: #F5F7FA;
		border-radius: 12rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		transition: all 0.2s ease;
	}

	.quick-item text {
		font-size: 28rpx;
		color: #5B6B8F;
		font-weight: 500;
	}

	.quick-item:active {
		transform: scale(0.96);
	}

	.quick-active {
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		box-shadow: 0 4rpx 16rpx rgba(45, 143, 254, 0.3);
	}

	.quick-active text {
		color: #FFFFFF;
		font-weight: 600;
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
		background: #FAFBFD;
		border-radius: 16rpx;
		padding: 24rpx;
		transition: all 0.2s ease;
	}

	.pay-item:active {
		background: #F0F4FA;
	}

	.pay-left {
		display: flex;
		align-items: center;
		flex: 1;
		min-width: 0;
	}

	.pay-icon-img {
		width: 52rpx;
		height: 52rpx;
		border-radius: 50%;
		margin-right: 20rpx;
		flex-shrink: 0;
	}

	.pay-info {
		display: flex;
		flex-direction: column;
	}

	.pay-name {
		font-size: 30rpx;
		font-weight: 600;
		color: #1A1A2E;
		margin-bottom: 4rpx;
	}

	.pay-desc {
		font-size: 22rpx;
		color: #8B95A5;
	}

	.pay-right {
		flex-shrink: 0;
	}

	/* 提示 */
	.tips-box {
		display: flex;
		align-items: center;
		justify-content: center;
		margin-top: 24rpx;
		padding: 0 8rpx;
	}

	.tips-box text {
		font-size: 24rpx;
		color: #8B95A5;
	}

	/* 底部充值按钮 */
	.bottom-bar {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		background: #FFFFFF;
		padding: 20rpx 30rpx;
		padding-bottom: calc(20rpx + env(safe-area-inset-bottom));
		box-shadow: 0 -4rpx 20rpx rgba(0, 0, 0, 0.06);
		z-index: 99;
	}

	.recharge-btn {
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

	.recharge-btn:active {
		transform: scale(0.98);
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.25);
	}

	/* deep选择器保持原有 */
	::v-deep .u-navbar__content {
		background-color: transparent !important;
	}

	::v-deep .u-navbar__content__title {
		color: #FFFFFF !important;
	}

	::v-deep .u-radio {
		width: 100%;
	}

	::v-deep .u-radio__icon-wrap {
		border: solid #CCCCCC 1rpx !important;
		border-color: #CCCCCC !important;
	}
</style>