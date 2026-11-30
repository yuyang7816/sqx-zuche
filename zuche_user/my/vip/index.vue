<template>
	<view class="container_page">
		<view class="backColor">
			<view class="vipBox">
				<view class="f28 text-center" style="color: #A9651E;font-weight: 500;">享优质会员专属特权</view>
			</view>
			<view class="quanyiBox">
				<view class="text-center quanyi_" v-for="item in vipQyList">
					<image :src="item.img" mode="" style="width: 76rpx;height: 76rpx;border-radius: 50%;"></image>
					<view class="f24">{{item.name}}</view>
				</view>
			</view>
		</view>

		<view class="margin-lr" style="margin-top: 50rpx;">
			<scroll-view class="scroll-view_H" scroll-x="true">
				<view class=" text-center" :class="selectIndex == index?'vipPrice_a':'vipPrice'"
					v-for="(item,index) in vipFlList" :key="index" @click="selectMoney(item,index)">
					<view class="text-bold margin-top-xl">{{item.name}}</view>
					<view class="f64 text-bold"><text class="f30">￥</text>{{item.amount}}</view>
					<view class="f26" style="text-decoration-line: line-through;" v-if="item.originalAmount">
						￥{{item.originalAmount}}</view>
				</view>
			</scroll-view>
		</view>

		<view class="fixedBox">
			<view class="f32 text-bold text-center kaitongBtn" @click="showPayWay">
				{{userInfo.isVip == 1?'立即续费':'立即开通'}}
			</view>
			<view class="agreementRow">
				<u-icon name="checkmark-circle" size="16" v-if="aloneChecked == false" @click="checkboxChange"></u-icon>
				<u-icon name="checkmark-circle-fill" color="#2979ff" size="16" v-if="aloneChecked == true"
					@click="checkboxChange"></u-icon>
				<view class="f24 agreementText">我已阅读并同意遵守</view>
				<view class="f24 agreementLinks"><text
						@click="routerGO('/my/setting/xieyi?key=prot_user&title=用户协议')">《用户协议》</text>和<text
						@click="routerGO('/my/setting/xieyi?key=prot_privacy&title=隐私政策')">《隐私政策》</text></view>
			</view>
		</view>
		<u-popup :show="payShow" @close="payShow = false" :closeOnClickOverlay="true" round="12" :closeable="true">
			<view class="activity_bm  padding">
				<view class="f30 text-bold margin-bottom-lg">支付方式</view>
				<view class="flex align-center" style="margin: auto;margin-top: 20rpx;" v-for="(item, index) in payList"
					:key="index">
					<view class="">
						<image :src="item.image" mode=""
							style="width: 55rpx;height: 55rpx;margin-right: 20rpx;border-radius: 50rpx;">
						</image>
					</view>
					<u-radio-group v-model="payWay" iconPlacement="right" @change='selectWay(item.id)'>
						<u-radio :customStyle="{marginBottom: '8px'}" :label="item.name" :name="item.id" activeColor="#0087FC"
							inactiveColor="#272833">
						</u-radio>
					</u-radio-group>
				</view>
				<!-- <view style="display: flex;height: 100rpx;align-items: center;" class="justify-between">
					<view style="display: flex;width:80%;align-items: center;">
						<image src="/my/static/lingqian.png" style="width: 55rpx;height: 55rpx;border-radius: 50rpx;"></image>
						<view style="font-size: 30rpx;margin-left: 20rpx;width: 70%;color: #333333;">余额
						</view>
					</view>
					<view class="" @click='selectWay(5)'>
						<image src="/my/static/weixuanzhongyuanquan (2).png" mode=""
							style="width: 38rpx;height: 38rpx;border-radius: 50%;" v-if="!isBalance"></image>
						<up-icon name="checkmark-circle-fill" color="#0087FC" size="20" v-if="isBalance"></up-icon>
					</view>
				</view> -->
				<view class="payBtn" @click="buyCard">立即支付</view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				payShow: false,
				userInfo: {},
				vipQyList: [{
					img: '/my/static/vip/yh.png',
					name: '价格优惠'
				}, {
					img: '/my/static/vip/bj.png',
					name: '会员标识'
				}, {
					img: '/my/static/vip/sr.png',
					name: '生日福利'
				}, {
					img: '/my/static/vip/yhq.png',
					name: '优惠券'
				}],
				vipFlList: [],
				payWay: '',
				isBalance: false,
				payList: [],
				aloneChecked: false, //协议
				selectIndex: 0, //所选vip类型
				viMoney: 0,
				vipInfoId: '',
			}
		},
		onLoad(e) {
			this.getVipQy()
			this.getVipFlList()
			this.getUserInfo()
			// #ifdef MP-WEIXIN
			this.payWay = 1;
			let data = [];
			let data1 = [{
				id: 1,
				image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
				name: '微信'
			}, {
				id: 5,
				image: '/my/static/lingqian.png',
				name: '余额'
			}]
			this.payList = data1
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
			}, {
				id: 5,
				image: '/my/static/lingqian.png',
				name: '余额'
			}]
			this.payList = data1
			// #endif

			// #ifdef H5
			let target = navigator.userAgent.toLowerCase();
			let isWeixin = (/micromessenger/.test(target)) ? true : false;
			if (isWeixin) {
				this.payWay = 1;
				let data1 = [{
					id: 1,
					image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
					name: '微信'
				}, {
					id: 5,
					image: '/my/static/lingqian.png',
					name: '余额'
				}]
				this.payList = data1
			} else {
				this.payWay = 2;
				let data1 = [{
					id: 2,
					image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
					name: '支付宝'
				}, {
					id: 5,
					image: '/my/static/lingqian.png',
					name: '余额'
				}]
				this.payList = data1
			}
			// #endif
		},
		methods: {
			showPayWay() {
				// this.payShow = true
				// return
				if (this.aloneChecked == false) {
					uni.showToast({
						title: "请阅读并同意《用户协议》和《隐私政策》",
						icon: 'none'
					})
					return
				}
				this.payShow = true
			},
			// 购买U礼卡
			buyCard() {
				let that = this;
				if (this.payWay == 5) { //余额支付
					let data = {
						vipId: this.vipInfoId
					}
					this.$Request.postT('/app/base/user/balanceOpenMember', data).then(red => {
						if (red.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '开通成功',
								icon: 'success'
							})
							that.payShow = false
							that.isTrue = true
							setTimeout(function() {
								that.getUserInfo()
							}, 1000);
						} else {
							uni.showToast({
								title: red.msg,
								icon: 'none'
							})
						}
					})
				} else if (this.payWay == 2) { //支付宝
					let url = '';
					let data = {
						vipId: this.vipInfoId,
						classify: ' ' //1微信 1app微信 2微信公众号 3微信小程序 classify
					};
					// #ifdef H5
					data.classify = '5'
					// #endif
					// #ifdef APP
					data.classify = '4'
					// #endif
					this.$Request.postT('/app/aliPay/payVipOrder', data).then(rep => {
						if (rep.code == 0) {
							// #ifdef APP
							this.setPayment('alipay', rep.data);
							// #endif
							// #ifdef H5
							uni.hideLoading()
							this.payShow = false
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
						vipId: this.vipInfoId,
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
					this.$Request.postT('/app/wxPay/payVipOrder', data).then(rep => {
						if (rep.code == 0) {
							// #ifdef APP-PLUS
							this.setPayment('wxpay', JSON.stringify(rep.data));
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
										title: '开通成功',
										icon: 'success'
									})
									that.payShow = false
									that.isTrue = true
									setTimeout(function() {
										that.getUserInfo()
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
								this.callPay(rep.data);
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
							title: "开通成功",
							icon: 'none',
							duration: 2000
						})
						that.getUserInfo()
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
								title: "开通成功",
								icon: 'none',
								duration: 2000
							})
							that.payShow = false
							that.getUserInfo()
						} else {
							uni.hideLoading();
						}
						WeixinJSBridge.log(response.err_msg);
					}
				);
			},
			routerGO(url) {
				uni.navigateTo({
					url
				})
			},
			// 获取用户信息
			getUserInfo() {
				this.$Request.getT('/app/base/user/info').then(res => {
					if (res.code == 0) {
						this.userInfo = res.data
						uni.setStorageSync("isVip", res.data.isVip)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			// 获取会员权益
			getVipQy() {
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.post('/app/vipRights/list').then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						// this.vipQyList = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			// 获取会员分类
			getVipFlList() {
				this.$Request.post('/app/vipPlan/list').then(res => {
					if (res.code == 0) {
						this.vipFlList = res.data
						this.viMoney = this.vipFlList[0].amount
						this.vipInfoId = this.vipFlList[0].id
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			selectWay(id) {
				this.payWay = id;
				if (id == 5) {
					this.isBalance = true
				} else {
					this.isBalance = false
				}
			},
			selectMoney(item, index) { //所选vip类型
				this.selectIndex = index
				this.viMoney = item.price
				this.vipInfoId = item.id
			},
			checkboxChange() { //协议
				this.aloneChecked = !this.aloneChecked
				console.log(this.aloneChecked, "this.aloneChecked")
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #111111;
	}

	.container_page {
		background-color: #111111;
		min-height: 100vh;
		padding-bottom: calc(240rpx + env(safe-area-inset-bottom));
		box-sizing: border-box;
	}

	.fixedBox {
		position: fixed;
		left: 0;
		right: 0;
		bottom: 200rpx;
		width: 100%;
		padding: 20rpx 30rpx calc(env(safe-area-inset-bottom));
		box-sizing: border-box;
		background: linear-gradient(180deg, rgba(17, 17, 17, 0) 0%, rgba(17, 17, 17, 0.92) 22%, #111111 100%);
		z-index: 200;
	}

	.agreementRow {
		display: flex;
		align-items: center;
		justify-content: center;
		flex-wrap: wrap;
		gap: 8rpx;
		margin-top: 20rpx;
		padding: 0 12rpx;
	}

	.agreementText {
		color: #999999;
		line-height: 1.5;
	}

	.agreementLinks {
		color: #448CFF;
		line-height: 1.5;
	}

	.payBtn {
		background-color: #0087FC;
		border-radius: 44rpx;
		height: 88rpx;
		color: #FFFFFF;
		text-align: center;
		line-height: 88rpx;
		width: 100%;
		margin-top: 50rpx;
	}

	::v-deep .u-checkbox {
		margin: 0rpx !important;
	}

	::v-deep .u-radio__text {
		font-size: 28rpx !important;
		color: #333333 !important;
	}

	::v-deep .u-radio {
		// justify-content: space-between;
		width: 100%;
	}

	::v-deep .u-radio__icon-wrap {
		// background-color: #272833 !important;
		// border: solid #CCCCCC 1rpx !important;
		border-color: #CCCCCC !important;
	}

	::v-deep .u-checkbox__icon-wrap--circle {
		width: 32rpx !important;
		height: 32rpx !important;
		margin-top: 6rpx;
		margin-left: 10rpx;
	}

	.kaitongBtn {
		background: linear-gradient(90deg, #F2E0C4 0%, #EABE7B 100%);
		width: 100%;
		height: 100rpx;
		line-height: 100rpx;
		border-radius: 50rpx;
		color: #56260A;
	}

	.vipPrice {
		width: 220rpx;
		height: 260rpx;
		margin-right: 10rpx;
		border-radius: 16rpx;
		background: #FFFFFF;
		display: inline-block;
		color: #242424;
	}

	.vipPrice_a {
		width: 220rpx;
		height: 260rpx;
		margin-right: 10rpx;
		border-radius: 16rpx;
		background: linear-gradient(118deg, #FFEBD0 0%, #ECCCA3 100%);
		display: inline-block;
		color: #242424;
	}

	.scroll-view_H {
		white-space: nowrap;
		width: 100%;
	}

	.quanyi_ {
		width: calc(100%/4);
		margin-bottom: 60rpx;
	}

	.quanyiBox {
		background-color: #443B34;
		border-radius: 32rpx;
		display: flex;
		flex-wrap: wrap;
		width: calc(100% - 60rpx);
		padding: 60rpx 10rpx;
		padding-bottom: 0;
		color: #FFFFFF;
		position: absolute;
		top: 58%;
		margin: auto;
		left: 0;
		right: 0;
		z-index: 100;
	}

	.text-color {
		color: #F8ECD0;
	}

	.vipBox {
		width: calc(100% - 60rpx);
		margin: auto;
		background: linear-gradient(90deg, #F7CF93 0%, #F4D3A3 100%);
		border-radius: 32rpx;
		padding: 15rpx 0 80rpx 0;
		position: absolute;
		top: 45%;
		margin: auto;
		left: 0;
		right: 0;
		border: solid 1rpx #E1B872;
		z-index: 99;
	}

	.backColor {
		width: 100%;
		height: 500rpx;
		background-image: url('/my/static/vip/vipBack_new.png');
		background-repeat: no-repeat;
		background-size: 100% 100%;
		position: relative;
	}

	.userImage {
		border-radius: 50%;
		border: solid 5rpx #F7E8C7;
		width: 100rpx;
		height: 100rpx;
		margin-right: 20rpx;

		image {
			display: block;
			margin: auto;
		}
	}
</style>
