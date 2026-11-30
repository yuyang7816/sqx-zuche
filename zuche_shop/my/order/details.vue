<template>
	<view style="padding-bottom: 160rpx;">
		<!-- 订单状态 -->
		<view class="bg flex align-center justify-center">
			<view class="bg-box">
				<view class="bg-box-status">{{orderStatusText(orderInfo.orderStatus)}}</view>
			</view>
		</view>
		<!-- 车辆信息 -->
		<view class="carInfo flex align-center justify-center">
			<view class="carInfo-box">
				<view class="carInfo-box-top flex align-center" v-if="orderInfo.carInformation">
					<image :src="orderInfo.carInformation.cover?orderInfo.carInformation.cover:'/static/images/my/che.png'"
						mode="aspectFill" style="border-radius: 12rpx;"></image>
					<view class="carInfo-box-top-c">
						<view class="carInfo-box-top-c-t">
							{{orderInfo.carInformation.modelName||''}}
						</view>
						<view class="carInfo-box-top-c-b">
							{{orderInfo.carInformation.gearbox||''}}/{{orderInfo.carInformation.seatNum||''}}座/{{orderInfo.carInformation.licencePlate}}
						</view>
					</view>
				</view>
				<view class="carInfo-box-time flex align-center justify-between" v-if="orderInfo.takeTime">
					<view class="carInfo-box-time-l">
						<view class="carInfo-box-time-l-title">
							取车时间
						</view>
						<view class="carInfo-box-time-l-time">
							{{orderInfo.modifyLeaseList&&orderInfo.isApproval == 1?formatDate(orderInfo.modifyLeaseList[0].leaseTakeTime):formatDate(orderInfo.takeTime)||'暂无'}}
						</view>
					</view>
					<view class="carInfo-box-time-c">
						<image src="../../static/images/my/goRight.png" mode=""></image>
						<view class="carInfo-box-time-c-txt">{{orderInfo.rentDays||'1'}}天</view>
					</view>
					<view class="carInfo-box-time-l">
						<view class="carInfo-box-time-l-title">
							还车时间
						</view>
						<view class="carInfo-box-time-l-time"
							v-if="orderInfo.backTime||orderInfo.renewInfoList||orderInfo.modifyLeaseList">
							{{orderInfo.renewInfoList&&orderInfo.isApproval == 1?formatDate(orderInfo.renewInfoList[0].backTime):(orderInfo.modifyLeaseList&&orderInfo.isApproval == 1?formatDate(orderInfo.modifyLeaseList[0].leaseBackTime):formatDate(orderInfo.backTime))||'暂无'}}
						</view>
					</view>
				</view>
				<view class="carInfo-box-address flex justify-between">
					<view class="carInfo-box-address-l flex align-center">
						<view class="dian"></view>
						<text>取车地点</text>
					</view>
					<view class="carInfo-box-address-r text-cut" style="width: 74%;">
						{{orderInfo.isApproval == 1&&orderInfo.updateTakeAddress?orderInfo.updateTakeAddress:orderInfo.takeAddress||'暂无'}}
					</view>
				</view>
				<view class="carInfo-box-address flex align-center justify-between" style="border: none;">
					<view class="carInfo-box-address-l flex align-center">
						<view class="dian" style="background-color: #539CFD;"></view>
						<text>还车地点</text>
					</view>
					<view class="carInfo-box-address-r text-cut" style="width: 74%;">
						{{orderInfo.isApproval == 1&&orderInfo.updateBackAddress?orderInfo.updateBackAddress:orderInfo.backAddress||'暂无'}}
					</view>
				</view>
			</view>
		</view>
		<!-- 订单修改审核 -->
		<view class="orderUp flex align-center justify-center"
			v-if="(orderInfo.orderStatus == 2||orderInfo.orderStatus == 3)&&(orderInfo.modifyLeaseList || orderInfo.updateBackAddress||orderInfo.renewInfoList)">
			<view class="orderUp-box">
				<view class="orderUp-box-title">
					订单修改审核
				</view>
				<view class="orderUp-box-con" v-if="orderInfo&&orderInfo.orderStatus == 2">
					<view class="orderUp-box-con-t flex align-center" v-if="orderInfo.modifyLeaseList">
						<text>{{formatDate(orderInfo.modifyLeaseList[0].leaseTakeTime)||''}}</text>
						<view class="orderUp-box-con-t-c">
							<image src="../../static/images/my/goRight.png" mode=""></image>
							<text>{{orderInfo.modifyLeaseList[0].leaseDays||'0'}}天</text>
						</view>
						<text>{{formatDate(orderInfo.modifyLeaseList[0].leaseBackTime)||''}}</text>
					</view>
					<view class="" v-if="orderInfo.updateBackAddress&&orderInfo.updateTakeAddress">
						<view class="carInfo-box-address flex align-center justify-between"
							style="padding-top: 0;align-items: baseline;">
							<view class="carInfo-box-address-l flex align-center">
								<view class="dian"></view>
								<text>取车地点</text>
							</view>
							<view class="carInfo-box-address-r" style="width: 74%;">
								{{orderInfo.updateTakeAddress||'暂无'}}
							</view>
						</view>
						<view class="carInfo-box-address flex justify-between"
							style="border: none;padding-bottom: 0;align-items: baseline;">
							<view class="carInfo-box-address-l flex align-center">
								<!-- <span style="background-color: #539CFD;"></span> -->
								<view class="dian" style="background-color: #539CFD;"></view>
								<text>还车地点</text>
							</view>
							<view class="carInfo-box-address-r" style="width: 74%;">
								{{orderInfo.updateBackAddress||'暂无'}}
							</view>
						</view>
					</view>
				</view>
				<view class="orderUp-box-con" v-if="orderInfo&&orderInfo.orderStatus == 3">
					<view class="orderUp-box-con-t flex align-center" style="margin-bottom: 15rpx;"
						v-if="orderInfo.renewInfoList">
						<text>续租：{{formatDate(orderInfo.renewInfoList[0].backTime)||''}}</text>
					</view>
					<view class="orderUp-box-con-t flex align-center" style="margin-bottom: 15rpx;"
						v-if="orderInfo.renewInfoList&&orderInfo.renewInfoList[0].renewPrice">
						<text>续租补费：{{orderInfo.renewInfoList[0].renewPrice||'0.00'}}元</text>
					</view>
					<view class="orderUp-box-con-b" style="margin-top: 0;" v-if="orderInfo.updateBackAddress">
						还车地点: {{orderInfo.updateBackAddress}}
					</view>
					<view class="orderUp-box-con-b" style="margin-top: 15rpx;"
						v-if="orderInfo.remark != ' ' && orderInfo.remark != null">
						拒绝原因: {{orderInfo.remark}}
					</view>
				</view>
				<view class="orderUp-box-btn flex align-center justify-between">
					<view class="orderUp-box-btn-l">
						{{orderInfo.isApproval == 3?'等待审核':(orderInfo.isApproval == 2?'已拒绝':'已通过')}}
					</view>
					<!-- 1通过 2拒绝  3待审核 -->
					<view class="orderUp-box-btn-r flex align-center" v-if="orderInfo.isApproval == 3">
						<view class="orderUp-box-btn-r-item" style="background-color: #E6E6E6;color: #666666;"
							@click="shShow = true">
							拒绝审核
						</view>
						<view class="orderUp-box-btn-r-item" style="background-color: #2D8FFE;color: #ffffff;"
							@click="orderExamine(1)">
							审核通过
						</view>
					</view>
				</view>
			</view>
		</view>
		<!-- 行程助手 -->
		<view class="boxItem flex align-center justify-center" v-if="orderInfo.orderStatus != 1">
			<view class="boxItem-box">
				<view class="boxItem-box-title">
					行程助手
				</view>
				<view class="boxItem-box-icon flex flex-wrap align-center">
					<view class="boxItem-box-icon-item" v-if="orderInfo.isCheck == 1"
						@click="goNav('/my/order/checklist?orderId='+orderId+'&takeTime='+orderInfo.takeTime+'&backTime='+orderInfo.backTime)">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/chedan.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							车辆验车单
						</view>
					</view>
					<view class="boxItem-box-icon-item" v-if="orderInfo.contractUrl" @click="checkContract">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/hetong.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							查看合同
						</view>
					</view>
					<view class="boxItem-box-icon-item" @click="goNavWz('/my/order/weizhangMsg?orderId='+orderId)">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/tongzhi.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							违章通知
						</view>
					</view>
				</view>
			</view>
		</view>
		<!-- 驾驶员信息 -->
		<view class="boxItem flex align-center justify-center">
			<view class="boxItem-box">
				<view class="boxItem-box-title flex align-center justify-between">
					<text>驾驶员信息</text>
					<view class="im-btn im-btn-sm" @click="openUserIm" v-if="canContactUserIm">
						<u-icon name="chat" color="#ffffff" size="28rpx" style="margin-right: 8rpx;"></u-icon>
						<text>在线私信</text>
					</view>
				</view>
				<view class="boxItem-box-info">
					<view class="boxItem-box-info-item">
						姓名 {{orderInfo.renterName ||'暂无'}}
					</view>
					<view class="boxItem-box-info-item" v-if="orderInfo.renterIdentity">
						身份证 {{maskIdCard(orderInfo.renterIdentity) ||'暂无'}}
					</view>
					<view class="boxItem-box-info-item" v-if="orderInfo.renterPhone">
						手机号 {{maskedPhone(orderInfo.renterPhone) ||'暂无'}}
					</view>
					<view class="im-btn im-btn-block" @click="openUserIm" v-if="canContactUserIm">
						<u-icon name="chat" color="#ffffff" size="32rpx" style="margin-right: 10rpx;"></u-icon>
						<text>在线联系用户</text>
					</view>
				</view>
			</view>
		</view>
		<!-- 租车费用 -->
		<view class="boxItem flex align-center justify-center">
			<view class="boxItem-box">
				<view class="boxItem-box-title">
					租车费用
				</view>
				<view class="boxItem-box-price">
					<view class="boxItem-box-price-item flex align-center justify-between">
						<view class="boxItem-box-price-item-l">车辆租赁费</view>
						<view class="boxItem-box-price-item-r" v-if="!orderInfo.couponMoney">¥{{orderInfo.leasePrice||'0.00'}}
						</view>
						<view class="boxItem-box-price-item-r" v-else>
							¥{{Number(orderInfo.leasePrice) - Number(orderInfo.couponMoney)||'0.00'}}</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between" v-if="orderInfo.couponMoney">
						<view class="boxItem-box-price-item-l">优惠金额</view>
						<view class="boxItem-box-price-item-r">¥{{orderInfo.couponMoney||'0.00'}}</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between">
						<view class="boxItem-box-price-item-l">基础服务费</view>
						<view class="boxItem-box-price-item-r">¥{{orderInfo.serviceChargePrice||'0.00'}}</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between" v-if="orderInfo.modifyLeaseList">
						<view class="boxItem-box-price-item-l">修改租期补费金额</view>
						<view class="boxItem-box-price-item-r">¥{{orderInfo.modifyLeaseList[0].actualMoney||'0.00'}}</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between" v-if="orderInfo.renewInfoList">
						<view class="boxItem-box-price-item-l">续租补费金额</view>
						<view class="boxItem-box-price-item-r">¥{{orderInfo.renewInfoList[0].renewPrice||'0.00'}}</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between">
						<view class="boxItem-box-price-item-l">车辆押金</view>
						<view class="boxItem-box-price-item-r">¥{{orderInfo.depositPrice||'0.00'}}</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between">
						<view class="boxItem-box-price-item-l">违章押金</view>
						<view class="boxItem-box-price-item-r">¥{{orderInfo.violationRuleDepositPrice||'0.00'}}</view>
					</view>
				</view>
			</view>
		</view>
		<!-- 订单信息 -->
		<view class="boxItem flex align-center justify-center">
			<view class="boxItem-box">
				<view class="boxItem-box-title">
					订单信息
				</view>
				<view class="boxItem-box-price">
					<view class="boxItem-box-price-item flex align-center justify-between">
						<view class="boxItem-box-price-item-l">
							订单号
						</view>
						<view class="boxItem-box-price-item-r flex align-center" @click="copyClick(orderInfo.orderNo)">
							{{orderInfo.orderNo||'暂无'}}<u-icon name="order" size="20"></u-icon>
						</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between" v-if="orderInfo.userEmail">
						<view class="boxItem-box-price-item-l">
							邮箱
						</view>
						<view class="boxItem-box-price-item-r flex align-center" @click="copyClick(orderInfo.userEmail)">
							{{orderInfo.userEmail||'暂无'}}<u-icon name="order" size="20"></u-icon>
						</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between">
						<view class="boxItem-box-price-item-l">
							下单时间
						</view>
						<view class="boxItem-box-price-item-r">
							{{orderInfo.createTime||'暂无'}}
						</view>
					</view>
				</view>
			</view>
		</view>
		<!-- 取消/待取车 -->
		<view class="submit flex align-center justify-center" v-if="orderInfo.orderStatus == 2">
			<!-- 验车单和合同均已提交：等待用户确认取车 -->
			<view class="submit-btn submit-btn-wait flex align-center justify-center" style="width:686rpx"
				v-if="orderInfo.isCheck == 1 && orderInfo.contractUrl">
				等待用户确认取车
			</view>
			<view class="submit-btn flex align-center justify-between" style="background-color:#F5F5F5;width:686rpx" v-else>
				<view style="width:333rpx;height:100%;background-color:#CCCCCC;"
					class="submit-btn flex align-center justify-center" v-if="orderInfo.isCheck !=1" @click="shopCancelOrder">
					取消订单
				</view>
				<view @click="goNav('/my/order/checkCar?type=取车&orderId='+orderId)" style="width:333rpx;height:100%"
					v-if="orderInfo.isCheck !=1" class="submit-btn flex align-center justify-center">
					取车验车
				</view>
				<view v-if="orderInfo.isCheck ==1&&!orderInfo.contractUrl" style="width:100%;height:100%"
					class="submit-btn flex align-center justify-center" @click="popupShow = true">
					合同上传
				</view>
			</view>
		</view>
		<!-- 已取车未完成 -->
		<view class="submit flex align-center justify-center"
			v-if="(orderInfo.orderStatus == 3||orderInfo.orderStatus == 5)&&orderInfo.isCheckBack != 1">
			<view class="submit-btn flex align-center justify-between" style="background-color:#F5F5F5;width:686rpx">
				<view style="width:333rpx;height:100%;background-color:#CCCCCC;" @click="popupShowWz = true"
					class="submit-btn flex align-center justify-center">
					上传违章信息
				</view>
				<view class="submit-btn flex align-center justify-center" style="width:333rpx"
					@click="goNav('/my/order/checkCar?type=还车&orderId='+orderId)">
					还车验车
				</view>
			</view>
		</view>
		<view class="submit flex align-center justify-center"
			v-if="(orderInfo.orderStatus == 4||orderInfo.orderStatus == 3||orderInfo.orderStatus == 5)&&orderInfo.isCheckBack == 1">
			<view style="width:calc(100% - 60rpx);margin: auto;" @click="popupShowWz = true"
				class="submit-btn flex align-center justify-center">
				上传违章信息
			</view>
		</view>
		<!-- 上传合同信息 -->
		<u-popup round="12" :show="popupShow" @close="popupShow = false">
			<view class="padding">
				<view class="text-center text-heavy f32 padding-bottom-xl">上传合同图片</view>
				<view class="flex align-center flex-wrap margin-bottom">
					<view class="flex align-center" v-if="contentImg.length > 0">
						<view style="position: relative;" v-for="(item,index) in contentImg" :key="index">
							<image :src="item" mode="aspectFill" class="image">
							</image>
							<view style="z-index: 9;position: absolute;top: -10rpx;right: -10rpx;" @click="delImg(index)">
								<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
							</view>
						</view>
					</view>
					<view class="addimage" @click="chooseImages('ht')" v-if="contentImg.length <= 11">
						<image src="/static/images/my/addimage.png" mode="" style="width: 54rpx;height: 47rpx;margin-top: 40rpx;">
						</image>
						<view class="f20">添加图片</view>
					</view>
				</view>
				<view class="updateBtn" @click="uploadContract">立即上传</view>
			</view>
		</u-popup>
		<!-- 违章信息 -->
		<u-popup round="12" :show="popupShowWz" @close="popupShowWz = false">
			<view class="padding">
				<view class="text-center text-heavy f32 padding-bottom-xl">违章信息</view>
				<view class=" text-heavy f32 padding-bottom">违章金额</view>
				<input type="number" placeholder="请填写违章金额" class="wzInput" v-model="fineAmount" />
				<view class=" text-heavy f32 padding-bottom">上传图片</view>
				<view class="flex align-center flex-wrap margin-bottom">
					<view class="flex align-center" v-if="contentImgWz.length > 0">
						<view style="position: relative;" v-for="(item,index) in contentImgWz" :key="index">
							<image :src="item" mode="aspectFill" class="image">
							</image>
							<view style="z-index: 9;position: absolute;top: -10rpx;right: -10rpx;" @click="delImgWz(index)">
								<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
							</view>
						</view>
					</view>
					<view class="addimage" @click="chooseImages('wz')" v-if="contentImgWz.length <= 11">
						<image src="/static/images/my/addimage.png" mode="" style="width: 54rpx;height: 47rpx;margin-top: 40rpx;">
						</image>
						<view class="f20">添加图片</view>
					</view>
				</view>
				<view class="updateBtn" @click="uploadWz">立即上传</view>
			</view>
		</u-popup>
		<!-- 拒绝备注 -->
		<u-popup round="12" :show="shShow" @close="shShow = false" mode="center" :customStyle="{'width':'80%'}">
			<view class="padding">
				<view class="text-center text-heavy f32 padding-bottom-xl">拒绝原因</view>
				<input type="text" placeholder="请填写拒绝原因" v-model="remark" style="font-size: 30rpx;" />
				<view class="updateBtn" @click="orderExamine(2)">立即提交</view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	import config from '@/common/config.js';
	export default {
		data() {
			return {
				contentImgWz: [],
				popupShowWz: false,
				shShow: false,
				remark: '',
				id: '', //详情id
				status: '', //状态
				orderInfo: {},
				orderId: '',
				isCheckBack: '', //是否已上传还车验车单 1是
				isCheck: '', //是否已上传取车验车单 1是
				popupShow: false,
				contentImg: [],
				fineAmount: null
			};
		},
		computed: {
			canContactUserIm() {
				const uid = uni.getStorageSync('userId')
				if (!this.orderInfo.userId) return false
				return String(uid) !== String(this.orderInfo.userId)
			}
		},
		onLoad(option) {
			if (option.status) {
				this.status = option.status
			}
			if (option.id) {
				this.orderId = option.id
			}
			if (option.isCheckBack) {
				this.isCheckBack = option.isCheckBack
			}
			if (option.isCheck) {
				this.isCheck = option.isCheck
			}
		},
		onShow() {
			this.getOrderDetail()
		},
		methods: {
			// 查看合同
			checkContract() {
				if (!this.orderInfo.contractUrl) {
					uni.showToast({
						title: '还未上传合同',
						icon: 'none'
					})
					return
				}
				this.goNav('/my/order/contract?orderId=' + this.orderId)
			},
			// 取消
			shopCancelOrder() {
				let that = this;
				uni.showModal({
					title: '提示',
					content: '确定取消当前订单吗？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								id: that.orderId,
								shopId: uni.getStorageSync('shopId')
							}
							that.$Request.postJson('/app/order/shopCancelOrder', data).then(red => {
								if (red.code == 0) {
									uni.showToast({
										title: '取消成功',
										icon: 'none'
									})
									setTimeout(() => {
										that.getOrderDetail()
									}, 500)
								} else {
									uni.showToast({
										title: res.msg,
										icon: 'none'
									})
								}
							})
						}
					}
				})
			},
			// 上传违章信息
			uploadWz() {
				if (this.fineAmount <= 0) {
					uni.showToast({
						title: '请输入违章金额',
						icon: 'none'
					})
					return
				}
				if (this.contentImgWz.length == 0) {
					uni.showToast({
						title: '请上传图片',
						icon: 'none'
					})
					return
				}
				let data = {
					shopId: this.orderInfo.shopId,
					orderId: this.orderId,
					fineAmount: this.fineAmount,
					fineUrl: this.contentImgWz.toString()
				};
				this.$Request.postJson('/app/order/violation', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '上传成功',
							icon: 'none'
						})
						this.popupShowWz = false
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 订单审核
			orderExamine(type) {
				let that = this;
				if (type == 2 && !that.remark) {
					uni.showToast({
						title: '请填写拒绝原因',
						icon: 'none'
					})
					return
				}

				let orderType = null;
				// 审核的类型:1修改取车地点 2修改租期 3修改还车地点 4续租
				if (this.orderInfo.modifyLeaseList && this.orderInfo.orderStatus == 2) { //修改租期
					orderType = 2
				} else if (this.orderInfo.updateTakeAddress && this.orderInfo.updateBackAddress && this.orderInfo.orderStatus ==
					2) {
					orderType = 1
				} else if (this.orderInfo.renewInfoList && this.orderInfo.orderStatus == 3) { //续租
					orderType = 4
				} else {
					orderType = 3
				}
				this.shShow = false
				uni.showModal({
					title: '提示',
					content: type == 1 ? '确定对当前订单审核通过吗？' : '确定对当前订单审核拒绝吗？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								orderId: that.orderId,
								status: type,
								remark: that.remark,
								type: orderType
							};
							uni.showLoading({
								title: '提交中...'
							})
							that.$Request.postJson('/app/order/examine', data).then(red => {
								uni.hideLoading()
								if (red.code == 0) {
									uni.showToast({
										title: '提交成功',
										icon: 'none'
									})
									setTimeout(() => {
										that.getOrderDetail()
									}, 500)
								} else {
									uni.showToast({
										title: red.msg,
										icon: 'none'
									})
								}
							})
						}
					}
				})
			},
			// 上传合同图片
			uploadContract() {
				let that = this;
				let data = {
					shopId: this.orderInfo.shopId,
					id: this.orderId,
					contractUrl: this.contentImg.toString()
				}
				that.$Request.postJson('/app/order/uploadContract', data).then(red => {
					if (red.code == 0) {
						uni.showToast({
							title: '提交成功',
							icon: 'none'
						})
						setTimeout(() => {
							this.popupShow = false
							this.contentImg = []
							that.getOrderDetail()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 审核订单
			reviewOrder(type) {
				let that = this;
				uni.showModal({
					title: '提示',
					content: '确定审核' + type == 2 ? '拒绝' : '通过' + '吗？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								orderId: that.orderId,
								userId: uni.getStorageSync('userId'),
								status: type,
							}
							that.$Request.postJson('/app/order/examine', data).then(red => {
								if (red.code == 0) {
									uni.showToast({
										title: '审核成功',
										icon: 'none'
									})
									setTimeout(() => {
										that.getOrderDetail()
									}, 500)
								} else {
									uni.showToast({
										title: res.msg,
										icon: 'none'
									})
								}
							})
						}
					}
				})
			},
			getOrderDetail() {
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/order/info', {
					orderId: this.orderId,
					userId: uni.getStorageSync('userId')
				}).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.orderInfo = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			//跳转
			goNav(url) {
				uni.navigateTo({
					url: url
				})
			},
			openUserIm() {
				const shopId = this.orderInfo.shopId || uni.getStorageSync('shopId')
				const peerUserId = this.orderInfo.userId
				if (!shopId || !peerUserId) {
					uni.showToast({ title: '用户信息缺失', icon: 'none' })
					return
				}
				const title = encodeURIComponent(this.orderInfo.renterName || '联系用户')
				let url = '/my/msg/msgChat?shopId=' + shopId + '&peerUserId=' + peerUserId + '&title=' + title
				if (this.orderId) {
					url += '&orderId=' + this.orderId
				}
				uni.navigateTo({ url })
			},
			// 修改时间格式
			formatDate(dateString) {
				if (!dateString) return
				// 创建日期对象
				const date = new Date(dateString.replace(/-/g, '/')); // 兼容某些浏览器

				// 获取月份、日期、小时、分钟
				const month = String(date.getMonth() + 1).padStart(2, '0'); // 月份从0开始，需+1
				const day = String(date.getDate()).padStart(2, '0');
				const hours = String(date.getHours()).padStart(2, '0');
				const minutes = String(date.getMinutes()).padStart(2, '0');

				// 拼接格式
				return `${month}月${day}日`;
			},
			goNavWz(url) {
				if (!this.orderInfo.fineAmount) {
					uni.showToast({
						title: '暂无违章信息',
						icon: 'none',
						duration: 3000
					})
					return
				}
				uni.navigateTo({
					url
				})
			},
			orderStatusText(val) {
				switch (val) { //	订单状态 1待支付 2待取车 3进行中 4已还车 5已逾期 6已延时 7已取消 8待审核 9审核未通过
					case 1:
						return '待支付';
					case 2:
						return '待取车';
					case 3:
						return '进行中';
					case 4:
						return '已还车';
					case 5:
						return '已逾期';
					case 6:
						return '已延时';
					case 7:
						return '已取消';
					case 8:
						return '待审核';
					case 9:
						return '审核拒绝';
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
			// 删除
			delImg(index) {
				this.contentImg.splice(index, 1);
			},
			chooseImages(type) {
				let that = this;
				uni.chooseImage({
					count: 9,
					sourceType: ['album', 'camera'],
					success: res => {
						console.log(res.tempFilePaths, "res.tempFilePaths")
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.showLoading({
								title: "上传中..."
							})
							uni.uploadFile({ // 上传接口
								url: config.UPLOADHOST + '/file/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									uni.hideLoading()
									let isImagegs = '';
									let url = JSON.parse(uploadFileRes.data).data;
									if (url.path) {
										isImagegs = that.isImage(url.path);
										if (isImagegs == false) {
											uni.showToast({
												title: '不支持上传当前图片格式',
												icon: 'none'
											})
										} else {
											if (type == 'ht') {
												that.contentImg.push(url.path)
											} else {
												that.contentImgWz.push(url.path)
											}
										}
									}
								}
							});
						}
					}
				})
			},
			isImage(url) {
				return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') || url
					.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith('.GIF');
			},
			copyClick(title) {
				uni.setClipboardData({
					data: title,
					success: function(res) {
						uni.showToast({
							title: "复制成功",
							icon: 'none',
						});
					},
				});
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #F5F7FA;
	}

	.wzInput {
		font-size: 28rpx;
		background-color: #F5F5F5;
		height: 80rpx;
		border-radius: 12rpx;
		padding-left: 30rpx;
		margin-bottom: 30rpx;
	}

	.updateBtn {
		background-color: #2D8FFE;
		color: #FFFFFF;
		font-size: 32rpx;
		font-weight: 500;
		text-align: center;
		width: 100%;
		margin: auto;
		border-radius: 12rpx;
		height: 80rpx;
		line-height: 80rpx;
		margin-top: 50rpx;
	}

	.image {
		width: 165rpx;
		height: 165rpx;
		margin-right: 10rpx;
	}

	.addimage {
		border-radius: 12rpx;
		background-color: #F5F5F5;
		width: 165rpx;
		height: 165rpx;
		text-align: center;
		overflow: hidden;
		border-radius: 12rpx;
	}

	.image:nth-child(4n) {
		margin-right: 0 !important;
	}


	.orderUp {
		width: 100%;
		padding: 0 30rpx;
		margin-top: 20rpx;
		box-sizing: border-box;

		.orderUp-box {
			width: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			overflow: hidden;
			box-shadow: 0 2rpx 16rpx rgba(0,0,0,0.03);
		}

		.orderUp-box-title {
			color: #1A1A2E;
			font-size: 32rpx;
			font-weight: 700;
			padding: 32rpx 32rpx 20rpx 32rpx;
			position: relative;
			padding-left: 52rpx;

			&::before {
				content: '';
				position: absolute;
				left: 32rpx;
				top: 50%;
				transform: translateY(-50%);
				width: 6rpx;
				height: 28rpx;
				background: linear-gradient(180deg, #2D8FFE 0%, #1A7AE8 100%);
				border-radius: 4rpx;
			}
		}

		.orderUp-box-con {
			padding: 24rpx 32rpx;
			border-top: 1rpx solid #F0F2F5;

			.orderUp-box-con-t {
				display: flex;
				align-items: center;
				margin-bottom: 16rpx;
				padding: 0;

				text {
					color: #1A1A2E;
					font-size: 28rpx;
					font-weight: 500;
				}
			}

			.orderUp-box-con-b {
				color: #FF6B6B;
				font-size: 26rpx;
				font-weight: 500;
				margin-top: 16rpx;
				padding: 16rpx 20rpx;
				background: #FFF2F0;
				border-radius: 12rpx;
				border: 1rpx solid #FFCCC7;
			}

			.orderUp-box-con-t-c {
				position: relative;
				margin: 0 24rpx;
				display: flex;
				align-items: center;

				image {
					width: 140rpx;
					height: 12rpx;
				}

				text {
					position: absolute;
					top: 50%;
					left: 50%;
					transform: translate(-50%, -50%);
					color: #2D8FFE;
					font-size: 20rpx;
					font-weight: 600;
					white-space: nowrap;
				}
			}
		}

		.orderUp-box-btn {
			padding: 20rpx 32rpx 32rpx 32rpx;
			display: flex;
			align-items: center;
			justify-content: space-between;

			.orderUp-box-btn-l {
				color: #2D8FFE;
				font-size: 28rpx;
				font-weight: 600;
				display: flex;
				align-items: center;
				padding-left: 0;

				&::before {
					content: '';
					width: 8rpx;
					height: 8rpx;
					background: #2D8FFE;
					border-radius: 50%;
					margin-right: 10rpx;
				}
			}

			.orderUp-box-btn-r {
				margin-right: 0;

				.orderUp-box-btn-r-item {
					padding: 20rpx 30rpx;
					border-radius: 16rpx;
					font-size: 24rpx;
					margin-left: 20rpx;
				}
			}
		}
	}

	.bg {
		width: 100%;
		height: 360rpx;
		background: linear-gradient(165deg, #2D8FFE 0%, #1A6FD8 50%, #0D5BB8 100%);
		position: relative;
		overflow: hidden;

		&::before {
			content: '';
			position: absolute;
			top: -80rpx;
			right: -60rpx;
			width: 320rpx;
			height: 320rpx;
			background: rgba(255,255,255,0.05);
			border-radius: 50%;
		}

		&::after {
			content: '';
			position: absolute;
			bottom: -100rpx;
			left: -80rpx;
			width: 400rpx;
			height: 400rpx;
			background: rgba(255,255,255,0.03);
			border-radius: 50%;
		}

		.bg-box {
			width: 686rpx;
			height: 100%;
			position: relative;
			z-index: 1;
			margin: auto;
		}

		.bg-box-status {
			color: #ffffff;
			font-size: 44rpx;
			font-weight: 700;
			margin-top: 60rpx;
			letter-spacing: 2rpx;
			text-shadow: 0 2rpx 12rpx rgba(0,0,0,0.15);
			display: flex;
			align-items: center;

			&::before {
				content: '';
				width: 8rpx;
				height: 36rpx;
				background: rgba(255,255,255,0.8);
				border-radius: 4rpx;
				margin-right: 16rpx;
			}
		}
	}

	.carInfo {
		width: 100%;
		margin-top: -220rpx;
		padding: 0 30rpx;
		box-sizing: border-box;
		position: relative;
		z-index: 2;

		.carInfo-box {
			width: 100%;
			background-color: #ffffff;
			border-radius: 28rpx;
			box-shadow: 0 8rpx 32rpx rgba(45,143,254,0.1);
			overflow: hidden;
		}

		.carInfo-box-top {
			padding: 36rpx 32rpx 28rpx 32rpx;
			display: flex;
			align-items: center;
			border-bottom: 1rpx solid #F0F2F5;

			image {
				width: 220rpx;
				height: 140rpx;
				border-radius: 16rpx;
				margin-right: 24rpx;
				object-fit: cover;
				background: #F5F7FA;
				box-shadow: 0 4rpx 12rpx rgba(0,0,0,0.06);
			}

			.carInfo-box-top-c {
				flex: 1;
				min-width: 0;
			}

			.carInfo-box-top-c-t {
				color: #1A1A2E;
				font-size: 34rpx;
				font-weight: 700;
				line-height: 1.4;
				margin-bottom: 14rpx;
			}

			.carInfo-box-top-c-b {
				color: #8C8C9A;
				font-size: 24rpx;
				font-weight: 400;
				line-height: 1.5;
			}
		}

		.carInfo-box-time {
			padding: 32rpx;
			border-bottom: 1rpx solid #F0F2F5;
			display: flex;
			align-items: center;
			justify-content: space-between;

			.carInfo-box-time-c {
				position: relative;
				margin: 0 16rpx;
				flex-shrink: 0;

				image {
					width: 140rpx;
					height: 12rpx;
				}

				.carInfo-box-time-c-txt {
					position: absolute;
					top: 50%;
					left: 50%;
					transform: translate(-50%, -50%);
					color: #2D8FFE;
					font-size: 20rpx;
					font-weight: 600;
					white-space: nowrap;
				}
			}

			.carInfo-box-time-l-title {
				color: #8C8C9A;
				font-size: 24rpx;
				font-weight: 400;
				margin-bottom: 12rpx;
			}

			.carInfo-box-time-l-time {
				color: #1A1A2E;
				font-size: 32rpx;
				font-weight: 700;
				margin-top: 0;
			}
		}
	}

	.carInfo-box-address {
		padding: 24rpx 32rpx;
		border-bottom: 1rpx solid #F0F2F5;
		width: 100%;
		display: flex;
		align-items: center;
		justify-content: space-between;

		&:last-child {
			border-bottom: none;
		}

		.carInfo-box-address-l {
			flex: 1;
			display: flex;
			align-items: center;
			min-width: 0;

			.dian {
				display: inline-block;
				width: 14rpx;
				height: 14rpx;
				border-radius: 50%;
				background-color: #52C41A;
				flex-shrink: 0;
				margin-right: 12rpx;
				box-shadow: 0 0 8rpx rgba(82,196,26,0.3);
			}

			text {
				color: #8C8C9A;
				font-size: 26rpx;
				font-weight: 400;
				flex-shrink: 0;
				margin: 0 16rpx 0 0;
			}
		}

		.carInfo-box-address-r {
			color: #1A1A2E;
			font-size: 28rpx;
			font-weight: 500;
			line-height: 1.4;
		}
	}

	.boxItem {
		width: 100%;
		padding: 0 30rpx;
		margin-top: 20rpx;
		box-sizing: border-box;

		.boxItem-box {
			width: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 32rpx;
			box-shadow: 0 2rpx 16rpx rgba(0,0,0,0.03);
		}

		.boxItem-box-title {
			color: #1A1A2E;
			font-size: 32rpx;
			font-weight: 700;
			position: relative;
			padding-left: 20rpx;
			margin-top: 0;
			padding-top: 0;
			padding-right: 0;

			&::before {
				content: '';
				position: absolute;
				left: 0;
				top: 50%;
				transform: translateY(-50%);
				width: 6rpx;
				height: 28rpx;
				background: linear-gradient(180deg, #2D8FFE 0%, #1A7AE8 100%);
				border-radius: 4rpx;
			}
		}

		.boxItem-box-icon {
			margin-top: 28rpx;
			display: flex;
			flex-wrap: wrap;
			width: 100%;

			.boxItem-box-icon-item {
				width: 25%;
				margin-bottom: 32rpx;
				display: flex;
				flex-direction: column;
				align-items: center;

				> view:first-child {
					width: 100rpx;
					height: 100rpx;
					background: linear-gradient(135deg, #F0F6FF 0%, #E8F1FF 100%);
					border-radius: 28rpx;
					display: flex;
					align-items: center;
					justify-content: center;
					margin-bottom: 14rpx;
					transition: all 0.2s;
					box-shadow: 0 4rpx 12rpx rgba(45,143,254,0.08);

					&:active {
						transform: scale(0.92);
						background: linear-gradient(135deg, #E6F0FF 0%, #DCE8FF 100%);
					}
				}

				.boxItem-box-icon-item-txt {
					color: #4A4A5A;
					font-size: 24rpx;
					font-weight: 500;
					text-align: center;
					margin-top: 0;
				}
			}
		}

		.boxItem-box-info {
			margin-top: 24rpx;
			width: 100%;

			.boxItem-box-info-item {
				padding: 20rpx 0;
				color: #4A4A5A;
				font-size: 28rpx;
				font-weight: 400;
				border-bottom: 1rpx solid #F5F7FA;
				display: flex;
				align-items: center;
				margin-bottom: 0;

				&:last-child {
					border-bottom: none;
				}

				&::before {
					content: '';
					width: 6rpx;
					height: 6rpx;
					background: #C8C8D4;
					border-radius: 50%;
					margin-right: 12rpx;
					flex-shrink: 0;
				}
			}
		}

		.im-btn {
			display: inline-flex;
			align-items: center;
			justify-content: center;
			background: linear-gradient(135deg, #2D8FFE 0%, #539CFD 100%);
			color: #ffffff;
			font-weight: 600;
			box-shadow: 0 6rpx 16rpx rgba(45, 143, 254, 0.28);
		}

		.im-btn-sm {
			height: 56rpx;
			padding: 0 24rpx;
			border-radius: 28rpx;
			font-size: 24rpx;
			flex-shrink: 0;
		}

		.im-btn-block {
			width: 100%;
			height: 88rpx;
			border-radius: 16rpx;
			font-size: 30rpx;
			margin-top: 10rpx;
			margin-bottom: 10rpx;
		}

		.boxItem-box-price {
			margin-top: 24rpx;
			width: 100%;

			.boxItem-box-price-item {
				padding: 18rpx 0;
				display: flex;
				align-items: center;
				justify-content: space-between;
				margin-bottom: 0;

				&:not(:last-child) {
					border-bottom: 1rpx solid #F5F7FA;
				}

				.boxItem-box-price-item-l {
					color: #8C8C9A;
					font-size: 28rpx;
					font-weight: 400;
				}

				.boxItem-box-price-item-r {
					color: #1A1A2E;
					font-size: 28rpx;
					font-weight: 600;
				}
			}
		}
	}

	.submit {
		width: 100%;
		height: auto;
		min-height: 140rpx;
		background: #ffffff;
		position: fixed;
		bottom: 0;
		left: 0;
		padding: 20rpx 32rpx;
		padding-bottom: calc(20rpx + env(safe-area-inset-bottom));
		box-sizing: border-box;
		box-shadow: 0 -4rpx 24rpx rgba(0,0,0,0.08);
		display: flex;
		align-items: center;
		justify-content: center;
		z-index: 100;

		.submit-btn-wait {
			background: #F0F2F5 !important;
			color: #8C8C9A !important;
			box-shadow: none !important;
			font-size: 30rpx;
			font-weight: 500;
			pointer-events: none;
		}

		.submit-btn {
			width: 100%;
			max-width: 686rpx;
			height: 92rpx;
			border-radius: 46rpx;
			background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%);
			color: #ffffff;
			font-size: 32rpx;
			font-weight: 600;
			display: flex;
			align-items: center;
			justify-content: center;
			letter-spacing: 2rpx;
			box-shadow: 0 8rpx 24rpx rgba(45,143,254,0.3);
			transition: all 0.2s;

			&:active {
				transform: scale(0.98);
				box-shadow: 0 4rpx 12rpx rgba(45,143,254,0.2);
			}

			> view {
				border-radius: 46rpx !important;
				font-size: 30rpx;
				font-weight: 600;
				letter-spacing: 1rpx;
				height: 100% !important;
				display: flex;
				align-items: center;
				justify-content: center;

				&:first-child {
					background: #F0F2F5 !important;
					color: #8C8C9A !important;
					box-shadow: none !important;
				}

				&:last-child {
					background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%) !important;
					color: #ffffff !important;
					box-shadow: 0 8rpx 24rpx rgba(45,143,254,0.3) !important;
				}
			}
		}
	}
</style>
