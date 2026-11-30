<template>
	<view style="padding-bottom: 140rpx;">
		<!-- 车辆信息卡片 -->
		<view class="box car-info-card">
			<view class="car-info-wrap">
				<image :src="informationInfo.cover?informationInfo.cover:'/subpackage/static/che.png'" class="car-img"
					mode="aspectFill"></image>
				<view class="car-detail">
					<view class="car-name">{{informationInfo.modelName||''}}</view>
					<view class="car-spec">
						<text class="spec-tag">{{informationInfo.gearbox||''}}</text>
						<text class="spec-tag">{{informationInfo.seatNum||''}}座</text>
						<text class="spec-tag">{{informationInfo.structureName||''}}</text>
					</view>
				</view>
			</view>

			<view class="time-section">
				<view class="time-item" @click="showDatetimePicker('取车时间')">
					<view class="time-label">取车时间</view>
					<view class="time-value">{{pickCarDate.showDate||'选择时间'}}</view>
				</view>
				<view class="time-arrow">
					<view class="days-tag" v-if="daysTotal > 0">{{daysTotal}}天</view>
					<view class="arrow-flow">
						<view class="arrow-line"></view>
						<view class="arrow-icon">
							<view class="arrow-chevron"></view>
						</view>
					</view>
				</view>
				<view class="time-item" @click="showDatetimePicker('还车时间')">
					<view class="time-label">还车时间</view>
					<view class="time-value">{{returnCarDate.showDate||'选择时间'}}</view>
				</view>
			</view>

			<view class="addr-section">
				<view class="addr-item" @click="isDoor == true?selCity('取车'):bindGps()">
					<view class="addr-left">
						<view class="addr-dot green"></view>
						<text class="addr-label">取车地点</text>
					</view>
					<view class="addr-right">
						<text class="addr-text">{{takeAddress.address||'请选择'}}</text>
						<image src="/my/static/right.png" class="addr-arrow"></image>
					</view>
				</view>
				<view class="addr-divider"></view>
				<view class="addr-item" @click="isDoor == true?selCity('还车'):bindGps()">
					<view class="addr-left">
						<view class="addr-dot blue"></view>
						<text class="addr-label">还车地点</text>
					</view>
					<view class="addr-right">
						<text class="addr-text">{{backAddress.address||'请选择'}}</text>
						<image src="/my/static/right.png" class="addr-arrow"></image>
					</view>
				</view>
			</view>
		</view>

		<!-- 门店信息 -->
		<view class="box shop-card" v-if="shopInfo">
			<view class="shop-header">
				<view class="shop-name">{{shopInfo.shopName||''}}</view>
				<view class="shop-hours">
					<image src="/subpackage/static/clock.png" style="width: 22rpx;height: 22rpx;margin-right: 6rpx;" v-if="false">
					</image>
					<text>营业时间:{{shopInfo.businessHours||''}}</text>
				</view>
			</view>
			<view class="shop-tags" v-if="shopInfo.tags">
				<text class="tag" v-for="item,index in shopInfo.tags.split(',')">{{item}}</text>
			</view>
			<view class="shop-divider"></view>
			<view class="shop-rate" @click="routerGo('/subpackage/model/commentList?shopId='+shopInfo.id)">
				<view class="rate-left">
					<text class="rate-score">{{shopInfo.evaluateStar||'0.0'}}</text>
					<text class="rate-unit">分</text>
					<u-rate :count="shopInfo.evaluateStar" readonly size="14" gutter="1" :value="shopInfo.evaluateStar"
						activeColor="#FF6411"></u-rate>
					<u-rate :count="5 - Number(shopInfo.evaluateStar)" :value="5 - Number(shopInfo.evaluateStar)" readonly
						disabled size="14" gutter="1"></u-rate>
				</view>
				<view class="rate-right">
					<text>{{shopInfo.evaluateCount}}条评论</text>
					<image src="/my/static/right.png" style="width: 16rpx;height: 26rpx;margin-left:10rpx;"></image>
				</view>
			</view>
		</view>

		<!-- 优惠活动 -->
		<view class="box coupon-card"
			@click="routerGo('/my/coupon/coupon?choose=choose&price='+totalPaymentAmount+'&id='+couponInfo.id)">
			<view class="section-title">
				<view class="title-icon coupon-icon"></view>
				<text>优惠活动</text>
			</view>
			<view class="coupon-body" v-if="totalUserCoupon == 0">
				<view class="coupon-empty">
					<image src="/subpackage/static/juan.png" style="width: 36rpx;height: 36rpx;margin-right: 12rpx;"></image>
					<text>暂无优惠券</text>
				</view>
				<image src="/my/static/right.png" style="width: 16rpx;height: 26rpx;"></image>
			</view>
			<view class="coupon-body" v-if="totalUserCoupon > 0">
				<view class="coupon-active" v-if="!couponInfo.amount">
					<image src="/subpackage/static/juan.png" style="width: 36rpx;height: 36rpx;margin-right: 12rpx;"></image>
					<text>您有{{totalUserCoupon}}张优惠券</text>
				</view>
				<view class="coupon-active" v-if="couponInfo.amount">
					<image src="/subpackage/static/juan.png" style="width: 36rpx;height: 36rpx;margin-right: 12rpx;"></image>
					<text>优惠券抵扣 -￥{{couponInfo.amount}}</text>
				</view>
				<image src="/my/static/right.png" style="width: 16rpx;height: 26rpx;"></image>
			</view>
		</view>

		<!-- 用车人信息 -->
		<view class="box driver-card">
			<view class="section-header"
				@click="routerGo('/subpackage/driverInformation/index?choose=choose&driverId='+driverInfo.id)">
				<view class="section-title">
					<view class="title-icon driver-icon"></view>
					<text>用车人信息</text>
				</view>
				<view class="section-action">
					<text>{{Object.keys(driverInfo).length > 0?'更换':'选择'}}</text>
					<image src="/my/static/right.png" style="width: 16rpx;height: 26rpx;margin-left:10rpx;"></image>
				</view>
			</view>

			<view class="driver-info" v-if="Object.keys(driverInfo).length > 0">
				<view class="driver-row">
					<view class="driver-item">
						<text class="driver-label">姓名</text>
						<text class="driver-value">{{driverInfo.name}}</text>
					</view>
					<view class="driver-item">
						<text class="driver-label">身份证</text>
						<text class="driver-value">{{maskIdCard(driverInfo.idCard)}}</text>
					</view>
					<view class="driver-item">
						<text class="driver-label">手机</text>
						<text class="driver-value">{{maskedPhone(driverInfo.phone)}}</text>
					</view>
				</view>
			</view>

			<view class="driver-tips">
				<view class="tips-icon">
					<image src="/subpackage/static/qc.png" style="width: 56rpx;height: 52rpx;"></image>
				</view>
				<view class="tips-content">
					<view class="tips-item">
						<view class="tips-dot"></view>
						<text>驾驶员本人有效身份证原件</text>
					</view>
					<view class="tips-item">
						<view class="tips-dot"></view>
						<text>驾驶证原件(支持12123电子驾照)，驾龄不限制</text>
					</view>
				</view>
			</view>
		</view>

		<!-- 租车费用 -->
		<view class="box fee-card">
			<view class="section-title">
				<view class="title-icon fee-icon"></view>
				<text>租车费用</text>
			</view>
			<view class="fee-detail">
				<view class="fee-row">
					<view class="fee-name">
						<view class="fee-dot"></view>
						<text>车辆租赁费</text>
					</view>
					<view class="fee-price">¥{{rentalTotal||'0.00'}}</view>
				</view>
				<view class="fee-row">
					<view class="fee-name">
						<view class="fee-dot"></view>
						<text>基础服务费</text>
					</view>
					<view class="fee-price">¥{{shopInfo.serviceChargePrice||'0.00'}}</view>
				</view>
				<view class="fee-desc" v-if="serviceDesc">{{serviceDesc}}</view>
			</view>
		</view>

		<!-- 租车押金 -->
		<view class="box deposit-card">
			<view class="section-title">
				<view class="title-icon deposit-icon"></view>
				<text>租车押金</text>
			</view>
			<view class="deposit-body">
				<view class="deposit-item">
					<image src="/my/static/zfd.png" style="width: 48rpx;height: 45rpx;margin-right: 16rpx;"></image>
					<view class="deposit-info">
						<view class="deposit-name">支付押金</view>
						<view class="deposit-amount">￥{{totalDeposit||'0.00'}}</view>
					</view>
				</view>
			</view>
			<view class="order-total">
				<text>订单支付</text>
				<text class="order-price">￥{{totalPaymentAmount||'0.00'}}</text>
			</view>
		</view>

		<!-- 租车须知 -->
		<view class="box notice-card">
			<view class="section-title">
				<view class="title-icon notice-icon"></view>
				<text>租车须知</text>
			</view>
			<view class="notice-list">
				<view class="notice-item">
					<view class="notice-title">
						<view class="notice-num">01</view>
						<text>取消规则</text>
					</view>
					<view class="notice-text">{{rentalCancel}}</view>
				</view>
				<view class="notice-item">
					<view class="notice-title">
						<view class="notice-num">02</view>
						<text>油费及加油服务费</text>
					</view>
					<view class="notice-text">{{rentalFuel}}</view>
				</view>
				<view class="notice-item">
					<view class="notice-title">
						<view class="notice-num">03</view>
						<text>用车区域</text>
					</view>
					<view class="notice-text">{{rentalArea}}</view>
				</view>
				<view class="notice-item">
					<view class="notice-title">
						<view class="notice-num">04</view>
						<text>押金金额</text>
					</view>
					<view class="notice-text">{{rentalDeposit}}</view>
				</view>
			</view>
		</view>

		<!-- 协议勾选 -->
		<view class="agreement-wrap">
			<u-checkbox-group>
				<u-checkbox v-model="checked" shape="circle" @change="changexieyi" activeColor="#2D8FFE"></u-checkbox>
			</u-checkbox-group>
			<view class="agreement-text">
				我同意<text class="agreement-link"
					@click="routerGo('/my/setting/xieyi?key=biz_rental_contract&title=汽车租赁合同')">《汽车租赁合同》</text>并授权征信审核
			</view>
		</view>

		<!-- 底部支付栏 -->
		<view class="tabber">
			<view class="tabber-left">
				<text class="pay-label">在线支付</text>
				<view class="pay-amount">
					<text class="pay-symbol">￥</text>
					<text class="pay-num">{{totalPaymentAmount||'0.00'}}</text>
				</view>
			</view>
			<view class="tabber-right" @click="goOrder()">
				<text>立即支付</text>
			</view>
		</view>

		<!-- 支付弹窗 -->
		<u-popup :show="show" @close="show = false" round="16">
			<view class="pay-popup">
				<view class="popup-title">选择支付方式</view>
				<view class="pay-method-list">
					<view class="pay-method-item" v-for="(item,index) in openList" :key='index' @tap='selectWay(item.id)'>
						<view class="pay-method-left">
							<image :src="item.image" class="pay-method-icon"></image>
							<text class="pay-method-name">{{item.text}}</text>
						</view>
						<view class="pay-method-right">
							<radio-group name="openWay">
								<label class="tui-radio">
									<radio color="#2D8FFE" :checked="openWay === item.id ? true : false" />
								</label>
							</radio-group>
						</view>
					</view>
				</view>
				<view class="popup-btn" @tap="payOrder()">确认支付</view>
			</view>
		</u-popup>

		<u-datetime-picker :show="showDatetime" v-model="value1" mode="date" :title="titleText" ref="datetimePicker"
			@cancel="showDatetime = false" :formatter="formatter" @confirm="confirmTime"></u-datetime-picker>
	</view>
</template>

<script>
	import {
		applyOrderOpenList,
		ensureWechatPayReady
	} from '@/utils/platformPay.js'

	export default {
		data() {
			return {
				value1: Number(new Date()),
				showDatetime: false,
				value: 4,
				checked: false,
				show: false,
				openList: [],
				openWay: '',
				informationInfo: {},
				isTrue: true,
				takeTime: '',
				backTime: '',
				takeAddress: {},
				backAddress: {},
				shopId: '',
				shopInfo: {},
				totalUserCoupon: 0,
				rentalCancel: '',
				rentalFuel: '',
				rentalArea: '',
				rentalDeposit: '',
				serviceDesc: '',
				pickCarDate: {},
				returnCarDate: {},
				daysTotal: 1, //租车天数
				rentalTotal: 0.00, //租车天数*日均天数
				titleText: '',
				couponInfo: {},
				price: 0, //	订单原价
				isDoor: '', //是否上门取送
				driverInfo: {},
				isDistance: '',
				isVip: '',
				nowInfo: {}
			}
		},
		computed: {
			// 计算总支付金额
			totalPaymentAmount() {
				if (!this.informationInfo || !this.shopInfo) return '0.00';
				// 计算押金
				let price1 = Number(this.informationInfo.violationRuleDepositPrice) || 0;
				let price2 = Number(this.informationInfo.depositPrice) || 0;
				let totalDeposit = price1 + price2;
				// 商户基础服务费
				let serviceFee = Number(this.shopInfo.serviceChargePrice) || 0;
				// 优惠券抵扣金额
				let couponInfoAmount = this.couponInfo.amount || 0
				// 租车总价 (天数 * 单价)
				let days = Number(this.daysTotal) || 0;
				let unitPrice = this.isVip == 1 ? Number(this.informationInfo.vipPrice) : Number(this.informationInfo.price) ||
					0;
				this.rentalTotal = days * unitPrice;
				this.price = serviceFee + this.rentalTotal
				let finalTotal = serviceFee + this.rentalTotal - couponInfoAmount + totalDeposit;
				return finalTotal.toFixed(2);
			},
			// 车辆总押金
			totalDeposit() {
				if (!this.informationInfo) return '0.00';
				let price1 = Number(this.informationInfo.violationRuleDepositPrice) || 0;
				let price2 = Number(this.informationInfo.depositPrice) || 0;
				return (price1 + price2).toFixed(2)
			}
		},
		onLoad(option) {
			this.nowInfo = this.convertDateStringToTimestamp(new Date());
			this.nowInfo.nowTimestamp = new Date(this.nowInfo.saveDate).getTime()
			if (uni.getStorageSync('pickCarDate')) {
				this.pickCarDate = uni.getStorageSync('pickCarDate')
			}
			if (uni.getStorageSync('returnCarDate')) {
				this.returnCarDate = uni.getStorageSync('returnCarDate')
			}
			if (uni.getStorageSync('isDistance')) {
				this.isDistance = uni.getStorageSync('isDistance')
			}

			this.isDoor = uni.getStorageSync('isDoor')
			if (uni.getStorageSync('pickCarAddress')) {
				this.takeAddress = uni.getStorageSync('pickCarAddress')
				this.backAddress = uni.getStorageSync('pickCarAddress')
			}
			if (uni.getStorageSync('isDistance') == true) {
				this.backAddress = uni.getStorageSync('returnCarAddress')
			}
			if (this.pickCarDate && this.returnCarDate) {
				this.daysTotal = this.calculateRentDays(this.pickCarDate.saveDate, this.returnCarDate.saveDate)
			}
			// 租车取消规则
			this.$Request.postJson('/app/config/info', {
				key: 'biz_rental_cancel'
			}).then(res => {
				if (res.code == 0 && res.data.value) {
					this.rentalCancel = res.data.value
				} else {
					this.rentalCancel = '取车时间前免费取消，超过取车时间取消，将收取订单总金额的50%作为违约金'
				}
			});
			// 	租车油费及加油服务费
			this.$Request.postJson('/app/config/info', {
				key: 'biz_rental_fuel'
			}).then(res => {
				if (res.code == 0 && res.data.value) {
					this.rentalFuel = res.data.value
				} else {
					this.rentalFuel = '还车时少于发车时的油量，您需根据市价支付油费和加 油服务费。若多于发车时的油量，根据市场价返还。建议自行保留 一份油量记录。'
				}
			});
			// 	用车区域
			this.$Request.postJson('/app/config/info', {
				key: 'biz_rental_area'
			}).then(res => {
				if (res.code == 0 && res.data.value) {
					this.rentalArea = res.data.value
				} else {
					this.rentalArea = '车辆不允许驶入西藏自治区，新疆维吾尔自治区 若执意前往禁行区域，出租方有权强制收回车辆，造成 的相关费用由承租方承担'
				}
			});
			// 	押金金额规则
			this.$Request.postJson('/app/config/info', {
				key: 'biz_rental_deposit'
			}).then(res => {
				if (res.code == 0 && res.data.value) {
					this.rentalDeposit = res.data.value
				} else {
					this.rentalDeposit = '取车时/取车前，需刷取违章押金，还车后30-60天违章 自动解冻'
				}
			});
			// 	基础服务费用描述
			this.$Request.postJson('/app/config/info', {
				key: 'biz_service_charge_price_desc'
			}).then(res => {
				if (res.code == 0 && res.data.value) {
					this.serviceDesc = res.data.value
				} else {
					this.serviceDesc = '暂无'
				}
			});

			applyOrderOpenList(this, this.$Request)
			if (option.informationId) {
				this.informationId = option.informationId
				this.getCarInformation()
			}
			this.getUserCoupon()
			this.getUserDriverInfo()
			this.$Request.get("/app/base/user/info").then(res => {
				if (res.code == 0) {
					uni.setStorageSync('isVip', res.data.isVip);
					this.isVip = res.data.isVip
				}
			});
		},
		onShow() {
			uni.$once('couponInfo', data => {
				if (data) {
					this.couponInfo = data
				} else {
					this.couponInfo = {}
				}
				console.log(this.couponInfo, "couponInfo")
			})
			uni.$once('driverInfo', data => {
				if (data) {
					this.driverInfo = data
				} else {
					this.driverInfo = {}
				}
			})
			console.log(this.driverInfo, "this.driverInfo")
		},
		onReady() {
			// 微信小程序需要用此写法
			this.$refs.datetimePicker.setFormatter(this.formatter)
		},
		methods: {
			//支付
			payOrder() {
				let that = this
				if (that.isTrue == false) {
					return
				}
				console.log(this.driverInfo.userId, "this.driverInfo")
				// return
				that.isTrue = false

				// let takeAddress = this.takeAddress.address
				// let backAddress = this.backAddress.address
				let data = {
					orderType: 1, //	订单类型 1租车订单 2延时订单
					// orderStatus: 0,//	订单状态 1待支付 2待取车 3进行中 4已还车 5已逾期 6已延时 7已取消 8待审核 9审核未通过
					userId: uni.getStorageSync('userId'),
					shopId: this.informationInfo.shopId,
					carInfoId: this.informationInfo.id,
					couponId: this.couponInfo.id,
					couponMoney: this.couponInfo.amount,
					takeTime: this.pickCarDate.saveDate,
					backTime: this.returnCarDate.saveDate,
					takeAddress: this.isDoor == true || this.isDistance == true ? this.takeAddress.address : this.shopInfo
						.shopAddress, //	取车地点
					backAddress: this.isDoor == true || this.isDistance == true ? this.backAddress.address : this.shopInfo
						.shopAddress, //	还车地点
					takeLng: this.isDoor == true || this.isDistance == true ? this.takeAddress.longitude : this.shopInfo.lng,
					takeLat: this.isDoor == true || this.isDistance == true ? this.takeAddress.latitude : this.shopInfo.lat,
					backLng: this.isDoor == true || this.isDistance == true ? this.backAddress.longitude : this.shopInfo.lng,
					backLat: this.isDoor == true || this.isDistance == true ? this.backAddress.latitude : this.shopInfo.lat,
					leasePrice: this.rentalTotal, //	租车费用
					serviceChargePrice: this.shopInfo.serviceChargePrice, //	基础服务费
					price: this.price, //	订单原价
					actualPrice: this.totalPaymentAmount, //订单实付价格
					depositPrice: this.informationInfo.depositPrice, //车辆押金
					violationRuleDepositPrice: this.informationInfo.violationRuleDepositPrice, //违章押金
					userInfoId: this.driverInfo.userId, //用车人信息id
					renterName: this.driverInfo.name, //用车人姓名
					renterPhone: this.driverInfo.phone, //用车人手机
					renterIdentity: this.driverInfo.idCard, //用车人身份证号
					isTake: this.isDoor == true ? 1 : 2,
					isBack: this.isDistance == true ? 1 : 2,
					shopName: this.shopInfo.shopName,
					modelName: this.informationInfo.modelName,
					brandName: this.informationInfo.brandName
				}
				uni.showLoading({
					title: '支付中...'
				})
				console.log(data, "datadata")
				// return
				this.$Request.postJson('/app/order/save', data).then(res => {
					if (res.code == 0) {
						if (this.openWay == 3) { //余额支付
							this.$Request.postJson('/app/order/balancePay', {
								id: res.data.id
							}).then(red => {
								if (red.code == 0) {
									uni.hideLoading()
									uni.showToast({
										title: '支付成功',
										icon: 'success'
									})
									that.show = false
									that.isTrue = true
									setTimeout(() => {
										uni.redirectTo({
											url: '/subpackage/order/index?index=0'
										})
									}, 500)
								} else {
									that.isTrue = true
									uni.showToast({
										title: red.msg,
										icon: 'none'
									})
								}
							})
						} else if (this.openWay == 1) { //支付宝
							let url = '';
							let data = {
								orderId: res.data.id,
								classify: ' ' //1微信 1app微信 2微信公众号 3微信小程序 classify
							};
							// #ifdef H5
							data.classify = '5'
							// #endif
							// #ifdef APP
							data.classify = '4'
							// #endif
							this.$Request.postT('/app/aliPay/payOrder', data).then(rep => {
								if (rep.code == 0) {
									console.log(rep.data, "rep.data")
									// #ifdef APP
									this.setPayment('alipay', rep.data);
									// #endif
									// #ifdef H5
									uni.hideLoading()
									this.show = false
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
							if (!ensureWechatPayReady()) {
								that.isTrue = true
								uni.hideLoading()
								return
							}
							let url = '';
							let data = {
								orderId: res.data.id,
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
							this.$Request.postT('/app/wxPay/payOrder', data).then(rep => {
								if (rep.code == 0) {
									console.log(rep.data, "rep.data")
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
												title: '支付成功',
												icon: 'success'
											})
											that.show = false
											that.isTrue = true
											setTimeout(() => {
												uni.redirectTo({
													url: '/subpackage/order/index?index=0'
												})
											}, 500)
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
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			setPayment(name, order) {
				let that = this;
				uni.requestPayment({
					provider: name,
					orderInfo: order, //微信、支付宝订单数据
					success: function(res) {
						uni.showToast({
							title: '支付成功',
							icon: 'success'
						})
						that.show = false
						that.isTrue = true
						setTimeout(() => {
							uni.redirectTo({
								url: '/subpackage/order/index?index=0'
							})
						}, 500)
					},
					fail: function(err) {
						uni.hideLoading();
						console.log(err, "失败失败")
					}
				});
			},
			callPay: function(response) {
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
			onBridgeReady: function(response) {
				console.log('response', response)
				let that = this;
				if (!response.package) {
					return;
				}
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
						if (res.err_msg === "get_brand_wcpay_request:ok") {
							console.log('2222')
							uni.showToast({
								title: '支付成功',
								icon: 'success'
							})
							that.show = false
							that.isTrue = true
							setTimeout(() => {
								uni.redirectTo({
									url: '/subpackage/order/index?index=0'
								})
							}, 500)
						} else {
							uni.hideLoading();
						}
						WeixinJSBridge.log(response.err_msg);
					}
				);
			},
			showDatetimePicker(type) {
				this.titleText = type
				this.showDatetime = true
			},
			confirmTime(e) {
				if (this.titleText == "取车时间") {
					let pickCarDate = this.convertDateStringToTimestamp(e.value)
					let pickTimestamp = new Date(pickCarDate.saveDate).getTime();
					let returnTimestamp = new Date(this.returnCarDate.saveDate).getTime();

					if (pickTimestamp < this.nowInfo.nowTimestamp) {
						return uni.showToast({
							title: '不能选择已过日期',
							icon: 'none',
							duration: 3000
						});
					}
					if (returnTimestamp <= pickTimestamp) {
						return uni.showToast({
							title: '还车时间必须晚于取车时间',
							icon: 'none',
							duration: 3000
						});
					}
					this.pickCarDate = pickCarDate
				} else {
					let returnCarDate = this.convertDateStringToTimestamp(e.value)
					let pickTimestamp = new Date(this.pickCarDate.saveDate).getTime();
					let returnTimestamp = new Date(returnCarDate.saveDate).getTime();
					if (returnTimestamp < this.nowInfo.nowTimestamp) {
						return uni.showToast({
							title: '不能选择已过日期',
							icon: 'none',
							duration: 3000
						});
					}
					if (returnTimestamp <= pickTimestamp) {
						return uni.showToast({
							title: '还车时间必须晚于取车时间',
							icon: 'none'
						});
					}
					this.returnCarDate = returnCarDate
				}
				this.showDatetime = false
				this.daysTotal = this.calculateRentDays(this.pickCarDate.saveDate, this.returnCarDate.saveDate)
				console.log(this.daysTotal, "this.daysTotal")
			},
			// 计算取车到还车一共多少天
			calculateRentDays(startStr, endStr) {
				if (!startStr || !endStr) return 0;
				const startTime = new Date(startStr).getTime();
				const endTime = new Date(endStr).getTime();
				if (endTime <= startTime) {
					return 0;
				}
				const diffMs = endTime - startTime;
				const oneDayMs = 24 * 60 * 60 * 1000;
				// 计算天数并向上取整 (Math.ceil)，不到一天按一天算
				let days = Math.ceil(diffMs / oneDayMs);
				if (days < 1) {
					days = 1;
				}
				return days;
			},
			// 时间戳转日期+时分
			convertDateStringToTimestamp(dateString) {
				var time = new Date(dateString);
				var y = time.getFullYear();
				var M = (time.getMonth() + 1) ? '0' + (time.getMonth() + 1) : (time.getMonth() + 1);
				var d = time.getDate() < 10 ? '0' + time.getDate() : time.getDate()
				var h = time.getHours() < 10 ? '0' + time.getHours() : time.getHours();
				var m = time.getMinutes() < 10 ? '0' + time.getMinutes() : time.getMinutes();
				var s = time.getSeconds() < 10 ? '0' + time.getSeconds() : time.getSeconds();
				return {
					saveDate: y + '-' + M + '-' + d + ' ' + '00:00:00',
					showDate: M + '月' + d + '日'
				}
			},
			// 身份证号隐藏
			maskIdCard(card) {
				if (card.length <= 4) return card;
				return '*'.repeat(card.length - 4) + card.slice(-4);
			},
			// 手机号隐藏
			maskedPhone(phone) {
				const val = phone;
				if (val.length < 7) return val;
				return val.slice(0, 3) + '****' + val.slice(-4);
			},
			getCarInformation() {
				uni.showLoading({
					title: "加载中..."
				})
				let data = {
					informationId: this.informationId
				}
				this.$Request.postJson('/app/information/info', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.informationInfo = res.data
						this.shopId = res.data.shopId
						this.getShopInfo()
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 获取优惠券数量
			getUserCoupon() {
				let data = {
					status: 0,
					page: 1,
					limit: 10,
					userId: uni.getStorageSync('userId'),
				}
				this.$Request.postJson("/app/userCoupon/page", data).then(res => {
					if (res.code == 0) {
						this.totalUserCoupon = res.data.total
						console.log(res.data.total, "res.data.total")
					}
				});
			},
			// 获取商铺信息
			getShopInfo() {
				let data = {
					shopId: this.shopId
				}
				this.$Request.postJson('/app/shop/info', data).then(res => {
					if (res.code == 0) {
						this.shopInfo = res.data
						// if (this.isDoor == false) {
						// 	this.takeAddress.address = res.data.shopAddress
						// 	this.backAddress.address = res.data.shopAddress
						// }
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 导航
			bindGps() {
				uni.openLocation({
					latitude: this.shopInfo.lat - 0, //要去的纬度-地址       
					longitude: this.shopInfo.lng - 0, //要去的经度-地址
					name: this.shopInfo.shopName, //地址名称
					address: this.shopInfo.shopAddress, //详细地址名称
					success: function() {
						console.log('导航成功');
					},
					fail: function(error) {
						console.log(error)
					}
				});
			},
			selCity(type) {
				uni.navigateTo({
					url: '/my/address/address'
				})
			},
			getUserDriverInfo() {
				let data = {
					page: 1,
					limit: 999,
					userId: uni.getStorageSync('userId'),
				}
				this.$Request.postJson('/app/userDriverInfo/page', data).then(res => {
					if (res.code == 0) {
						res.data.records.map(item => {
							if (item.isDefault == 1) {
								this.driverInfo = item
							}
						})
						console.log(this.driverInfo, "this.driverInfo")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			selectWay: function(id) {
				this.openWay = id;
			},
			changexieyi(e) {
				this.checked = e
			},
			goOrder() {
				console.log(this.checked, "this.checked")
				if (Object.keys(this.driverInfo).length == 0) {
					uni.showToast({
						title: '请选择用车人信息',
						icon: 'none'
					})
					return
				}
				if (this.checked == false) {
					uni.showToast({
						title: '请查看并同意汽车租赁合同',
						icon: 'none'
					})
					return
				}

				this.show = true
			},
			routerGo(url) {
				uni.navigateTo({
					url
				})
			},
			formatter(type, value) {
				if (type === 'year') {
					return `${value}年`
				}
				if (type === 'month') {
					return `${value}月`
				}
				if (type === 'day') {
					return `${value}日`
				}
				if (type === 'minute') {
					return `${value}分`
				}
				if (type === 'hour') {
					return `${value}时`
				}
				return value
			},
		}
	}
</script>

<style lang="scss">
	page {
		background: linear-gradient(180deg, #EBF3FF 0%, #F5F8FC 200rpx, #F0F2F5 100%);
	}

	/* 通用卡片 */
	.box {
		background: #FFFFFF;
		border-radius: 20rpx;
		margin: 24rpx 24rpx 0;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	/* 区块标题 */
	.section-title {
		display: flex;
		align-items: center;
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
		margin-bottom: 24rpx;
	}

	.title-icon {
		width: 8rpx;
		height: 32rpx;
		border-radius: 4rpx;
		margin-right: 16rpx;
	}

	.coupon-icon {
		background: linear-gradient(180deg, #FF6B6B, #FF8E53);
	}

	.driver-icon {
		background: linear-gradient(180deg, #2D8FFE, #5BA8FF);
	}

	.fee-icon {
		background: linear-gradient(180deg, #00C9A7, #00D4AA);
	}

	.deposit-icon {
		background: linear-gradient(180deg, #F093FB, #F5576C);
	}

	.notice-icon {
		background: linear-gradient(180deg, #4FACFE, #00F2FE);
	}

	/* 车辆信息卡片 */
	.car-info-card {
		padding: 30rpx;
		position: relative;
		overflow: hidden;
	}

	.car-info-card::before {
		content: '';
		position: absolute;
		top: 0;
		right: 0;
		width: 200rpx;
		height: 200rpx;
		background: radial-gradient(circle, rgba(45, 143, 254, 0.08) 0%, transparent 70%);
		border-radius: 50%;
		transform: translate(30%, -30%);
	}

	.car-info-wrap {
		display: flex;
		align-items: center;
		margin-bottom: 28rpx;
		position: relative;
		z-index: 1;
	}

	.car-img {
		width: 200rpx;
		height: 130rpx;
		border-radius: 16rpx;
		object-fit: cover;
		flex-shrink: 0;
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.08);
	}

	.car-detail {
		margin-left: 24rpx;
		flex: 1;
		min-width: 0;
	}

	.car-name {
		font-size: 32rpx;
		font-weight: 700;
		color: #1A1A2E;
		line-height: 1.4;
		margin-bottom: 12rpx;
	}

	.car-spec {
		display: flex;
		flex-wrap: wrap;
		gap: 12rpx;
	}

	.spec-tag {
		font-size: 24rpx;
		color: #5B6B8F;
		background: #F0F4FA;
		padding: 6rpx 16rpx;
		border-radius: 8rpx;
	}

	/* 时间选择区 */
	.time-section {
		display: flex;
		align-items: center;
		justify-content: space-between;
		background: linear-gradient(135deg, #F8FBFF 0%, #F0F6FF 100%);
		border-radius: 16rpx;
		padding: 24rpx 20rpx;
		margin-bottom: 24rpx;
		border: 1rpx solid rgba(45, 143, 254, 0.08);
	}

	.time-item {
		flex: 1;
		text-align: center;
	}

	.time-label {
		font-size: 24rpx;
		color: #8B95A5;
		margin-bottom: 10rpx;
	}

	.time-value {
		font-size: 30rpx;
		font-weight: 700;
		color: #2D8FFE;
	}

	.time-arrow {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		width: 96rpx;
		padding: 0 8rpx;
		gap: 8rpx;
	}

	.arrow-flow {
		display: flex;
		align-items: center;
		justify-content: center;
		width: 100%;
		gap: 6rpx;
	}

	.arrow-line {
		flex: 1;
		min-width: 34rpx;
		height: 2rpx;
		background: linear-gradient(90deg, #2D8FFE, #7BB8FF);
		border-radius: 999rpx;
	}

	.arrow-icon {
		width: 18rpx;
		height: 18rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-shrink: 0;
	}

	.arrow-chevron {
		width: 10rpx;
		height: 10rpx;
		border-top: 2rpx solid #2D8FFE;
		border-right: 2rpx solid #2D8FFE;
		transform: rotate(45deg);
		border-radius: 2rpx;
	}

	.days-tag {
		display: flex;
		align-items: center;
		justify-content: center;
		min-width: 64rpx;
		height: 34rpx;
		font-size: 20rpx;
		color: #2D8FFE;
		background: #E8F2FF;
		padding: 0 12rpx;
		border-radius: 20rpx;
		font-weight: 600;
		text-align: center;
		line-height: 1;
		white-space: nowrap;
	}

	/* 地址区 */
	.addr-section {
		background: #FAFBFD;
		border-radius: 16rpx;
		overflow: hidden;
	}

	.addr-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 22rpx 20rpx;
	}

	.addr-left {
		display: flex;
		align-items: center;
	}

	.addr-dot {
		width: 14rpx;
		height: 14rpx;
		border-radius: 50%;
		margin-right: 14rpx;
		flex-shrink: 0;
	}

	.addr-dot.green {
		background: #1FC657;
		box-shadow: 0 0 8rpx rgba(31, 198, 87, 0.4);
	}

	.addr-dot.blue {
		background: #2D8FFE;
		box-shadow: 0 0 8rpx rgba(45, 143, 254, 0.4);
	}

	.addr-label {
		font-size: 28rpx;
		font-weight: 600;
		color: #1A1A2E;
	}

	.addr-right {
		display: flex;
		align-items: center;
		flex: 1;
		justify-content: flex-end;
		margin-left: 20rpx;
		min-width: 0;
	}

	.addr-text {
		font-size: 26rpx;
		color: #5B6B8F;
		text-align: right;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
		max-width: 320rpx;
	}

	.addr-arrow {
		width: 16rpx;
		height: 26rpx;
		margin-left: 16rpx;
		flex-shrink: 0;
	}

	.addr-divider {
		width: calc(100% - 40rpx);
		height: 1rpx;
		background: #F0F2F5;
		margin: 0 20rpx;
	}

	/* 门店信息 */
	.shop-card {
		padding: 28rpx 28rpx 20rpx;
	}

	.shop-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 16rpx;
	}

	.shop-name {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
	}

	.shop-hours {
		font-size: 24rpx;
		color: #8B95A5;
	}

	.shop-tags {
		display: flex;
		flex-wrap: wrap;
		gap: 12rpx;
		margin-bottom: 20rpx;
	}

	.tag {
		font-size: 22rpx;
		color: #2D8FFE;
		background: rgba(45, 143, 254, 0.08);
		padding: 4rpx 14rpx;
		border-radius: 6rpx;
	}

	.shop-divider {
		width: 100%;
		height: 1rpx;
		background: #F0F2F5;
		margin-bottom: 16rpx;
	}

	.shop-rate {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.rate-left {
		display: flex;
		align-items: center;
	}

	.rate-score {
		font-size: 36rpx;
		font-weight: 700;
		color: #FF6411;
		margin-right: 4rpx;
	}

	.rate-unit {
		font-size: 24rpx;
		color: #FF6411;
		margin-right: 12rpx;
	}

	.rate-right {
		font-size: 26rpx;
		color: #8B95A5;
		display: flex;
		align-items: center;
	}

	/* 优惠券 */
	.coupon-card {
		padding: 28rpx;
	}

	.coupon-body {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.coupon-empty,
	.coupon-active {
		display: flex;
		align-items: center;
		font-size: 28rpx;
	}

	.coupon-empty {
		color: #8B95A5;
	}

	.coupon-active {
		color: #FF4D4F;
		font-weight: 600;
	}

	/* 用车人信息 */
	.driver-card {
		padding: 28rpx;
	}

	.section-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 20rpx;
	}

	.section-action {
		font-size: 26rpx;
		color: #8B95A5;
		display: flex;
		align-items: center;
	}

	.driver-info {
		background: #FAFBFD;
		border-radius: 12rpx;
		padding: 20rpx;
		margin-bottom: 20rpx;
	}

	.driver-row {
		display: flex;
		flex-wrap: wrap;
		gap: 16rpx;
	}

	.driver-item {
		display: flex;
		align-items: center;
		gap: 12rpx;
	}

	.driver-label {
		font-size: 24rpx;
		color: #8B95A5;
	}

	.driver-value {
		font-size: 26rpx;
		color: #1A1A2E;
		font-weight: 500;
	}

	.driver-tips {
		display: flex;
		align-items: flex-start;
		background: linear-gradient(135deg, #FFF8F0 0%, #FFF0E8 100%);
		border-radius: 12rpx;
		padding: 20rpx;
	}

	.tips-icon {
		width: 56rpx;
		flex-shrink: 0;
		margin-right: 16rpx;
		display: flex;
		align-items: flex-start;
		justify-content: center;
	}

	.tips-content {
		flex: 1;
		padding-top: 2rpx;
	}

	.tips-item {
		display: flex;
		align-items: flex-start;
		margin-bottom: 10rpx;
	}

	.tips-item:last-child {
		margin-bottom: 0;
	}

	.tips-dot {
		width: 8rpx;
		height: 8rpx;
		background: #FF8E53;
		border-radius: 50%;
		margin-right: 12rpx;
		margin-top: 10rpx;
		flex-shrink: 0;
	}

	.tips-item text {
		font-size: 24rpx;
		color: #8B6E5D;
		line-height: 1.6;
	}

	/* 租车费用 */
	.fee-card {
		padding: 28rpx;
	}

	.fee-detail {
		background: #FAFBFD;
		border-radius: 12rpx;
		padding: 20rpx;
	}

	.fee-row {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 16rpx;
	}

	.fee-row:last-child {
		margin-bottom: 0;
	}

	.fee-name {
		display: flex;
		align-items: center;
		font-size: 28rpx;
		color: #5B6B8F;
	}

	.fee-dot {
		width: 8rpx;
		height: 8rpx;
		background: #2D8FFE;
		border-radius: 50%;
		margin-right: 12rpx;
	}

	.fee-price {
		font-size: 28rpx;
		font-weight: 600;
		color: #1A1A2E;
	}

	.fee-desc {
		font-size: 24rpx;
		color: #8B95A5;
		margin-top: 12rpx;
		padding-top: 12rpx;
		border-top: 1rpx dashed #E8ECF2;
	}

	/* 押金 */
	.deposit-card {
		padding: 28rpx;
	}

	.deposit-body {
		margin-bottom: 20rpx;
	}

	.deposit-item {
		display: flex;
		align-items: center;
		background: #FAFBFD;
		border-radius: 12rpx;
		padding: 24rpx;
	}

	.deposit-info {
		flex: 1;
	}

	.deposit-name {
		font-size: 28rpx;
		font-weight: 600;
		color: #1A1A2E;
		margin-bottom: 6rpx;
	}

	.deposit-amount {
		font-size: 26rpx;
		color: #FF4D4F;
		font-weight: 600;
	}

	.order-total {
		display: flex;
		align-items: center;
		justify-content: space-between;
		background: linear-gradient(135deg, #FFF8F0 0%, #FFF0E8 100%);
		border-radius: 12rpx;
		padding: 20rpx 24rpx;
		font-size: 28rpx;
		font-weight: 600;
		color: #1A1A2E;
	}

	.order-price {
		font-size: 32rpx;
		color: #FF4D4F;
		font-weight: 700;
	}

	/* 租车须知 */
	.notice-card {
		padding: 28rpx;
	}

	.notice-list {
		display: flex;
		flex-direction: column;
		gap: 24rpx;
	}

	.notice-item {
		background: #FAFBFD;
		border-radius: 12rpx;
		padding: 20rpx;
	}

	.notice-title {
		display: flex;
		align-items: center;
		margin-bottom: 12rpx;
	}

	.notice-num {
		width: 44rpx;
		height: 44rpx;
		background: linear-gradient(135deg, #2D8FFE, #5BA8FF);
		border-radius: 10rpx;
		font-size: 22rpx;
		font-weight: 700;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 14rpx;
		flex-shrink: 0;
	}

	.notice-title text {
		font-size: 28rpx;
		font-weight: 700;
		color: #1A1A2E;
	}

	.notice-text {
		font-size: 26rpx;
		color: #5B6B8F;
		line-height: 1.7;
		padding-left: 58rpx;
	}

	/* 协议 */
	.agreement-wrap {
		display: flex;
		align-items: flex-start;
		padding: 28rpx 24rpx 40rpx;
	}

	.agreement-text {
		font-size: 26rpx;
		color: #5B6B8F;
		line-height: 1.6;
		margin-left: 8rpx;
		flex: 1;
	}

	.agreement-link {
		color: #2D8FFE;
		font-weight: 600;
	}

	/* 底部支付栏 */
	.tabber {
		background: #FFFFFF;
		height: 120rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		z-index: 99;
		padding: 0 30rpx;
		box-shadow: 0 -4rpx 24rpx rgba(0, 0, 0, 0.06);
	}

	.tabber-left {
		display: flex;
		align-items: baseline;
	}

	.pay-label {
		font-size: 26rpx;
		color: #8B95A5;
		margin-right: 16rpx;
	}

	.pay-amount {
		display: flex;
		align-items: baseline;
	}

	.pay-symbol {
		font-size: 26rpx;
		color: #FF4D4F;
		font-weight: 600;
	}

	.pay-num {
		font-size: 44rpx;
		color: #FF4D4F;
		font-weight: 700;
	}

	.tabber-right {
		width: 240rpx;
		height: 84rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		border-radius: 42rpx;
		font-size: 30rpx;
		font-weight: 700;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.35);
	}

	/* 支付弹窗 */
	.pay-popup {
		padding: 0 30rpx 40rpx;
	}

	.popup-title {
		text-align: center;
		font-size: 34rpx;
		font-weight: 700;
		color: #1A1A2E;
		padding: 30rpx 0 40rpx;
	}

	.pay-method-list {
		display: flex;
		flex-direction: column;
		gap: 16rpx;
		margin-bottom: 30rpx;
	}

	.pay-method-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		background: #FAFBFD;
		border-radius: 16rpx;
		padding: 24rpx;
	}

	.pay-method-left {
		display: flex;
		align-items: center;
	}

	.pay-method-icon {
		width: 52rpx;
		height: 52rpx;
		border-radius: 50%;
		margin-right: 20rpx;
	}

	.pay-method-name {
		font-size: 30rpx;
		color: #1A1A2E;
		font-weight: 500;
	}

	.pay-method-right {
		display: flex;
		justify-content: flex-end;
	}

	.popup-btn {
		width: 100%;
		height: 88rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		color: #FFFFFF;
		text-align: center;
		line-height: 88rpx;
		border-radius: 44rpx;
		font-size: 30rpx;
		font-weight: 700;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.3);
	}
</style>
