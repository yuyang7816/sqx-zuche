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
				<view class="carInfo-box-top flex align-center">
					<image :src="carInfo.cover?carInfo.cover:'/subpackage/static/che.png'" mode="aspectFill"
						style="border-radius: 12rpx;"></image>
					<view class="carInfo-box-top-c">
						<view class="carInfo-box-top-c-t">
							{{carInfo.modelName||''}}
						</view>
						<view class="carInfo-box-top-c-b">
							{{shopInfo.shopName||''}}/{{carInfo.gearbox||''}}/{{carInfo.seatNum||''}}座
						</view>
					</view>
				</view>
				<view class="carInfo-box-time flex align-center justify-between">
					<view class="carInfo-box-time-l">
						<view class="carInfo-box-time-l-title">
							取车时间
						</view>
						<view class="carInfo-box-time-l-time" v-if="orderInfo.takeTime||orderInfo.modifyLeaseList">
							{{orderInfo.modifyLeaseList&&orderInfo.isApproval == 1?formatDate(orderInfo.modifyLeaseList[0].leaseTakeTime):formatDate(orderInfo.takeTime)||'暂无'}}
						</view>
					</view>
					<view class="carInfo-box-time-l">
						<view class="carInfo-box-time-l-title">
							还车时间
						</view>
						<!-- renewInfoList  续租   modifyLeaseList  修改租期 -->
						<view class="carInfo-box-time-l-time"
							v-if="orderInfo.backTime||orderInfo.renewInfoList||orderInfo.modifyLeaseList">
							{{orderInfo.renewInfoList&&orderInfo.isApproval == 1?formatDate(orderInfo.renewInfoList[0].backTime):(orderInfo.modifyLeaseList&&orderInfo.isApproval == 1?formatDate(orderInfo.modifyLeaseList[0].leaseBackTime):formatDate(orderInfo.backTime))||'暂无'}}
						</view>
					</view>
				</view>
				<view class="carInfo-box-address flex align-center justify-between">
					<view class="carInfo-box-address-l flex " style="width: 78%;align-items: baseline;">
						<view style="width: 35%;">
							<view class="dian"></view>
							<text>还车地点</text>
						</view>
					
						<view style="width: 67%;" class="text-cut">
							{{orderInfo.isApproval == 1&&orderInfo.updateBackAddress?orderInfo.updateBackAddress:orderInfo.backAddress||'暂无'}}
						</view>
					</view>
					<view class="carInfo-box-address-r">
						<image src="/static/images/my/order/address.png" mode="" class="margin-right-sm" @click="bindGps('take')">
						</image>
						<image src="/static/images/my/order/call.png" mode="" @click="callShop"></image>
					</view>
				</view>
				<view class="carInfo-box-address flex align-center justify-between" style="border: none;">
					<view class="carInfo-box-address-l flex " style="width: 78%;align-items: baseline;">
						<view style="width: 35%;">
							<view class="dian" style="background-color: #539CFD;"></view>
							<text>取车地点</text>
						</view>
						<view style="width: 67%;" class="text-cut">
							{{orderInfo.isApproval == 1&&orderInfo.updateTakeAddress?orderInfo.updateTakeAddress:orderInfo.takeAddress||'暂无'}}
						</view>
					</view>
					<view class="carInfo-box-address-r">
						<image src="/static/images/my/order/address.png" mode="" class="margin-right-sm" @click="bindGps('back')">
						</image>
						<image src="/static/images/my/order/call.png" mode="" @click="callShop"></image>
					</view>
				</view>
			</view>
		</view>
		<!-- 等待商家处理引导 -->
		<view class="wait-tip" v-if="waitMerchantTip">
			<view class="wait-tip-title">{{waitMerchantTip.title}}</view>
			<view class="wait-tip-desc">{{waitMerchantTip.desc}}</view>
			<view class="wait-tip-actions">
				<view class="wait-tip-btn" @click="callShop">联系商家催办</view>
			</view>
		</view>
		<!-- 订单修改审核 -->
		<view class="orderUp flex align-center justify-center"
			v-if="(orderInfo.orderStatus == 2||orderInfo.orderStatus == 3)&&(orderInfo.modifyLeaseList || orderInfo.updateBackAddress||orderInfo.remark)">
			<view class="orderUp-box">
				<view class="orderUp-box-title">
					订单修改申请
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
						<view class="carInfo-box-address flex align-center justify-between" style="padding-top: 0;">
							<view class="carInfo-box-address-l flex align-center">
								<span></span>
								<text>取车地点</text>
							</view>
							<view class="carInfo-box-address-r" style="width: 74%;">
								{{orderInfo.updateTakeAddress||'暂无'}}
							</view>
						</view>
						<view class="carInfo-box-address flex justify-between" style="border: none;padding-bottom: 0;">
							<view class="carInfo-box-address-l flex align-center">
								<span style="background-color: #539CFD;"></span>
								<text>还车地点</text>
							</view>
							<view class="carInfo-box-address-r" style="width: 74%;">
								{{orderInfo.updateBackAddress||'暂无'}}
							</view>
						</view>
					</view>
					<view class="orderUp-box-con-b" style="margin-top: 15rpx;" v-if="orderInfo.remark">
						拒绝原因: {{orderInfo.remark}}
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
						@click="goNav('/subpackage/order/checklist?orderId='+orderId+'&takeTime='+orderInfo.takeTime+'&backTime='+orderInfo.backTime)">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/chedan.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							商家验车单
						</view>
					</view>
					<view class="boxItem-box-icon-item" v-if="orderInfo.contractUrl"
						@click="goNav('/my/contract/contract?orderId='+orderId)">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/hetong.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							查看合同
						</view>
					</view>
					<view class="boxItem-box-icon-item" @click="goNavWz('/subpackage/order/weizhangMsg?orderId='+orderId)">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/tongzhi.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							违章通知
						</view>
					</view>
					<view class="boxItem-box-icon-item" v-if="orderInfo.orderStatus != 1"
						@click="goNav('/subpackage/order/complaint?orderNumber='+orderInfo.orderNo+'&shopId='+shopInfo.id)">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/tousu.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							订单投诉
						</view>
					</view>
					<!-- 待取车修改去还地点 isTake是否选中上门取送----选中则可修改---未选中不可修改(因为取的是商家地址,商家可能不支持上门取送)-->
					<view class="boxItem-box-icon-item" @click="showUpdateAddress('1')"
						v-if="orderInfo.orderStatus == 2&&orderInfo.isCheck != 1&&(orderInfo.isTake == 1||orderInfo.isBack == 1)&&!orderInfo.updateTakeAddress">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/didian.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							修改地点
						</view>
					</view>
					<view class="boxItem-box-icon-item" @click="showUpdateAddress('2')"
						v-if="orderInfo.orderStatus == 3&&orderInfo.isCheckBack != 1&&!orderInfo.updateBackAddress">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/didian.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							修改还车地点
						</view>
					</view>
					<view class="boxItem-box-icon-item" @click="showXz = true"
						v-if="orderInfo.orderStatus == 3&&orderInfo.isCheckBack != 1&&!orderInfo.renewInfoList">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/time.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							续租时间
						</view>
					</view>
					<view class="boxItem-box-icon-item" @click="updateTime"
						v-if="(orderInfo.orderStatus == 1||orderInfo.orderStatus == 2)&&orderInfo.isCheck != 1&&!orderInfo.modifyLeaseList">
						<view class="flex align-center justify-center">
							<u-icon size="25" name="/static/images/my/order/time.png"></u-icon>
						</view>
						<view class="boxItem-box-icon-item-txt">
							修改租期
						</view>
					</view>
				</view>
			</view>
		</view>
		<!-- 驾驶员信息 -->
		<view class="boxItem flex align-center justify-center">
			<view class="boxItem-box">
				<view class="boxItem-box-title">
					驾驶员信息
				</view>
				<view class="boxItem-box-info">
					<view class="boxItem-box-info-item">
						姓名 {{orderInfo.renterName||'暂无'}}
					</view>
					<view class="boxItem-box-info-item" v-if="orderInfo.renterIdentity">
						身份证 {{maskIdCard(orderInfo.renterIdentity)||'暂无'}}
					</view>
					<view class="boxItem-box-info-item" v-if="orderInfo.renterPhone">
						手机号 {{maskedPhone(orderInfo.renterPhone)||'暂无'}}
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
						<view class="boxItem-box-price-item-l">
							车辆租赁费
						</view>
						<view class="boxItem-box-price-item-r" v-if="!orderInfo.couponMoney">
							¥{{orderInfo.leasePrice||'0.00'}}
						</view>
						<view class="boxItem-box-price-item-r" v-else>
							¥{{Number(orderInfo.leasePrice) - Number(orderInfo.couponMoney)||'0.00'}}
						</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between" v-if="orderInfo.modifyLeaseList">
						<view class="boxItem-box-price-item-l">
							修改租期补费金额
						</view>
						<view class="boxItem-box-price-item-r">
							¥{{orderInfo.modifyLeaseList[0].actualMoney||'0.00'}}
						</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between" v-if="orderInfo.renewInfoList">
						<view class="boxItem-box-price-item-l">
							续租补费金额
						</view>
						<view class="boxItem-box-price-item-r">
							¥{{orderInfo.renewInfoList[0].renewPrice||'0.00'}}
						</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between">
						<view class="boxItem-box-price-item-l">
							基础服务费
						</view>
						<view class="boxItem-box-price-item-r">
							¥{{orderInfo.serviceChargePrice||'0.00'}}
						</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between" v-if="orderInfo.couponMoney">
						<view class="boxItem-box-price-item-l">
							优惠金额
						</view>
						<view class="boxItem-box-price-item-r">
							¥{{orderInfo.couponMoney||'0.00'}}
						</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between">
						<view class="boxItem-box-price-item-l">
							<view class="">车辆押金</view>
						</view>
						<view class="boxItem-box-price-item-r">¥{{orderInfo.depositPrice||'0.00'}}</view>
					</view>
					<view class="boxItem-box-price-item  flex align-center justify-between">
						<view class="boxItem-box-price-item-l">
							<view class="">违章押金</view>
						</view>
						<view class="boxItem-box-price-item-r">¥{{orderInfo.violationRuleDepositPrice||'0.00'}}</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between" v-if="orderInfo.fineAmount > 0">
						<view class="boxItem-box-price-item-l">违章罚款</view>
						<view class="boxItem-box-price-item-r" style="color:#FF4D4F;">¥{{orderInfo.fineAmount||'0.00'}}</view>
					</view>
					<view class="boxItem-box-price-item flex align-center justify-between"
						v-if="orderInfo.orderStatus==4 || orderInfo.fineAmount > 0">
						<view class="boxItem-box-price-item-l">押金预计可退</view>
						<view class="boxItem-box-price-item-r" style="color:#52C41A;font-weight:700;">¥{{depositRefundPreview}}</view>
					</view>
				</view>
			</view>
		</view>
		<!-- 发票 -->
		<view class="fapiao flex align-center justify-center" @click="goNav('/subpackage/invoice/Invoicing')">
			<view class="fapiao-box flex align-center justify-between">
				<view class="fapiao-box-l">
					<view class="fapiao-icon invoice-icon">
						<u-icon name="file-text" color="#FFFFFF" size="20"></u-icon>
					</view>
					发票
				</view>
				<view class="fapiao-box-r flex align-center">
					发票申请
					<u-icon style="margin-left:10rpx;" name="arrow-right" color="#999999" size="16"></u-icon>
				</view>
			</view>
		</view>
		<!-- 发票 -->
		<view class="fapiao flex align-center justify-center">
			<view class="fapiao-box flex align-center justify-between" @click="goNav('/my/useCarRule/useCarRule')">
				<view class="fapiao-box-l">
					<view class="fapiao-icon rule-icon">
						<u-icon name="order" color="#FFFFFF" size="20"></u-icon>
					</view>
					用车规则
				</view>
				<view class="fapiao-box-r flex align-center">
					<u-icon style="margin-left:10rpx;" name="arrow-right" color="#999999" size="16"></u-icon>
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

		<!-- 立即还车（进行中，且无续租补费） -->
		<view class="submit flex align-center justify-center"
			v-if="orderInfo.orderStatus==3 && !(orderInfo.renewInfoList && orderInfo.renewInfoList[0].renewPrice > 0 && orderInfo.renewInfoList[0].isPay != 1 && orderInfo.isApproval == 1)">
			<view class="submit-btn submit-btn-wait flex align-center justify-center" style="width:686rpx"
				v-if="orderInfo.isCheckBack != 1">
				等待商家上传还车验车单
			</view>
			<view class="submit-btn flex align-center justify-center" style="width:686rpx" v-else @click="returnCar">
				立即还车
			</view>
		</view>
		<!-- 逾期：可还车则去还车，否则重新下单（与列表一致） -->
		<view class="submit flex align-center justify-center" v-if="orderInfo.orderStatus==5">
			<view class="submit-btn flex align-center justify-between" style="background-color:#F5F5F5;width:686rpx">
				<view style="width:333rpx;height:100%;background-color:#CCCCCC;" @click="goBackIndex()"
					class="submit-btn flex align-center justify-center">
					重新下单
				</view>
				<view style="width:333rpx;height:100%" class="submit-btn flex align-center justify-center"
					v-if="orderInfo.isCheckBack != 1" @click="returnCar">
					去还车
				</view>
				<view style="width:333rpx;height:100%" class="submit-btn flex align-center justify-center"
					v-else @click="callShop">
					联系商家
				</view>
			</view>
		</view>
		<!-- 待审核 / 审核拒绝 -->
		<view class="submit flex align-center justify-center" v-if="orderInfo.orderStatus==8">
			<view class="submit-btn flex align-center justify-between" style="background-color:#F5F5F5;width:686rpx">
				<view style="width:333rpx;height:100%;background-color:#CCCCCC;" @click="callShop"
					class="submit-btn flex align-center justify-center">
					联系商家
				</view>
				<view style="width:333rpx;height:100%" class="submit-btn flex align-center justify-center"
					@click="getOrderDetail">
					刷新状态
				</view>
			</view>
		</view>
		<view class="submit flex align-center justify-center" v-if="orderInfo.orderStatus==9">
			<view class="submit-btn flex align-center justify-between" style="background-color:#F5F5F5;width:686rpx">
				<view style="width:333rpx;height:100%;background-color:#CCCCCC;" @click="callShop"
					class="submit-btn flex align-center justify-center">
					联系商家
				</view>
				<view style="width:333rpx;height:100%" class="submit-btn flex align-center justify-center"
					@click="goBackIndex()">
					重新下单
				</view>
			</view>
		</view>
		<!-- 已取消：查看退款进度 -->
		<view class="submit flex align-center justify-center" v-if="orderInfo.orderStatus==7 && orderInfo.orderIsPay==1">
			<view class="submit-btn flex align-center justify-center" style="width:686rpx"
				@click="goNav('/subpackage/order/refund?orderId='+orderId)">
				查看退款进度
			</view>
		</view>
		<!-- 取消/支付 -->
		<view class="submit flex align-center justify-center" v-if="orderInfo.orderStatus==1">
			<view class="submit-btn flex align-center justify-between" style="background-color:#F5F5F5;width:686rpx">
				<view style="width:333rpx;height:100%;background-color:#CCCCCC;" @click="cancelOrder"
					class="submit-btn flex align-center justify-center">
					取消订单
				</view>
				<view style="width:333rpx;height:100%" class="submit-btn flex align-center justify-center" @click="show = true">
					去支付
				</view>
			</view>
		</view>
		<!-- 取消/待取车 -->
		<view class="submit flex align-center justify-center" v-if="orderInfo.orderStatus==2">
			<!-- 商家已验车，等待上传合同 -->
			<view class="submit-btn submit-btn-wait flex align-center justify-center" style="width:686rpx"
				v-if="orderInfo.isCheck == 1 && !orderInfo.contractUrl">
				等待商家上传合同
			</view>
			<!-- 合同已上传，确认取车 -->
			<view class="submit-btn flex align-center justify-center" style="width:686rpx"
				v-else-if="orderInfo.contractUrl" @click="pickUpCar">
				已取车
			</view>
			<!-- 修改租期待支付补费 -->
			<view class="submit-btn flex align-center justify-center" style="width:686rpx"
				v-else-if="orderInfo.isApproval == 1 && orderInfo.modifyLeaseList && orderInfo.modifyLeaseList[0].actualMoney > 0 && orderInfo.modifyLeaseList[0].leaseIsPay != 1"
				@click="show = true">
				支付补费
			</view>
			<!-- 可取消订单 -->
			<view class="submit-btn submit-btn-cancel flex align-center justify-center" style="width:686rpx"
				v-else-if="orderInfo.isApproval != 1" @click="showTimeOut = true">
				取消订单
			</view>
			<!-- 其他等待商家处理 -->
			<view class="submit-btn submit-btn-wait flex align-center justify-center" style="width:686rpx" v-else>
				等待商家处理
			</view>
		</view>
		<view class="submit flex align-center justify-center"
			v-if="orderInfo.orderStatus==3&&(orderInfo.renewInfoList&&orderInfo.renewInfoList[0].renewPrice > 0&&orderInfo.renewInfoList[0].isPay != 1&&orderInfo.isApproval == 1)">
			<view class="submit-btn flex align-center justify-between" style="background-color:#F5F5F5;width:686rpx">
				<view style="height:100%;width: 100%;"
					v-if="orderInfo.renewInfoList&&orderInfo.renewInfoList[0].renewPrice > 0&&orderInfo.renewInfoList[0].isPay != 1"
					class="submit-btn flex align-center justify-center" @click="show = true">
					支付补费
				</view>
			</view>
		</view>
		<!-- 重新下单 -->
		<view class="submit flex align-center justify-center" v-if="orderInfo.orderStatus==4">
			<view class="submit-btn flex align-center justify-center" style="width:686rpx" @click="goBackIndex()">
				重新下单
			</view>
		</view>
		<!-- 支付 -->
		<u-popup :show="show" @close="show = false">
			<view>
				<view
					style="width: 100%;text-align: center;font-size:38rpx;font-weight: bold;margin-top:15rpx;margin-bottom: 80rpx;">
					选择支付方式
				</view>
				<view style="display: flex;height: 100upx;align-items: center;padding: 20upx 30rpx;"
					v-for="(item,index) in openList" :key='index'>
					<view style="display: flex;width:80%;align-items: center;">
						<image :src="item.image" style="width: 55upx;height: 55upx;border-radius: 50upx;"></image>
						<view style="font-size: 30upx;margin-left: 20upx;width: 70%;">{{item.text}}
						</view>
					</view>
					<view style="width: 20%;display: flex;justify-content: flex-end;">
						<radio-group name="openWay" style="margin-left: 20upx;" @tap='selectWay(item.id)'>
							<label class="tui-radio">
								<radio color="#1789FD" :checked="openWay === item.id ? true : false" />
							</label>
						</radio-group>
					</view>
				</view>
				<view
					style="width: 690rpx;height: 80rpx;background:#1789FD;color:#FFFFFF;text-align: center;line-height: 80rpx;border-radius: 50rpx;margin: 30rpx;"
					@tap="payOrder()">确认支付</view>
			</view>
		</u-popup>
		<!-- 已支付订单取消提示 -->
		<u-popup :show="showTimeOut" @close="showTimeOut = false" round="12">
			<view>
				<view class="popupTitle">订单取消规则说明</view>
				<view class="padding">
					<view class="cancel-rule-box">
						<view class="cancel-rule-row">
							<text class="rule-label">取消规则</text>
							<text class="rule-value">取车时间前取消：租金原路退回（可能含手续说明）</text>
						</view>
						<view class="cancel-rule-row">
							<text class="rule-label">超时取消</text>
							<text class="rule-value">超过取车时间取消：扣除订单实付金额的 {{timeoutPctPercent}}%</text>
						</view>
						<view class="cancel-rule-row">
							<text class="rule-label">订单实付</text>
							<text class="rule-value">¥{{orderInfo.actualPrice || '0.00'}}</text>
						</view>
						<view class="cancel-rule-row" v-if="isOverdue">
							<text class="rule-label">预计扣除</text>
							<text class="rule-value danger">¥{{timeOutMoney}}</text>
						</view>
						<view class="cancel-rule-row" v-if="isOverdue">
							<text class="rule-label">预计退还</text>
							<text class="rule-value ok">¥{{cancelRefundPreview}}</text>
						</view>
						<view class="cancel-rule-row" v-else>
							<text class="rule-label">预计退还</text>
							<text class="rule-value ok">¥{{orderInfo.actualPrice || '0.00'}}（未超时）</text>
						</view>
					</view>
					<view class="text-center margin-top" v-if="isOverdue">
						<view class="">当前已超过取车时间，确认取消将扣除 <text class="f34 cf928 text-bold">{{timeOutMoney}}</text> 元</view>
					</view>
					<view class="margin-top" v-else>
						<view class="">确定取消订单吗？当前未超过取车时间，取消后将按规则退款。</view>
					</view>
				</view>
				<view class="flex align-center justify-between">
					<view class="btnBorder" @click="showTimeOut = false">不取消</view>
					<view class="btnBack" @click="cancelOrder">确认取消</view>
				</view>
			</view>
		</u-popup>
		<!-- 修改租期 -->
		<u-popup :show="showPicker" @close="showPicker = false" round="12">
			<view>
				<view class="popupTitle">修改租期</view>
				<view class="padding">
					<view class="flex align-center justify-between">
						<view class="flex align-center ">
							<view class="">取车时间：</view>
							<view class="text-bold f32">{{updateStartDateInfo.showDate}}</view>
						</view>
						<view class="changeBtn" @click="showDatetimePicker('取车')">修改</view>
					</view>
					<view class="flex align-center margin-top-xl justify-between">
						<view class="flex align-center">
							<view class="">还车时间：</view>
							<view class="text-bold f32">{{updateEndDateInfo.showDate}} </view>
						</view>
						<view class="changeBtn" @click="showDatetimePicker('还车')">修改</view>
					</view>
					<view class="flex align-center margin-top-xl justify-start">
						<view class="">租期天数：</view>
						<view class="text-bold f32">{{updateDays||'0'}}天</view>
					</view>
					<view class="flex align-center margin-top-xl justify-start">
						<view class="">已付租金：</view>
						<view class="text-bold f32">{{orderInfo.leasePrice||'0.00'}}元</view>
					</view>
					<view class="flex align-center margin-top-xl justify-start" v-if="updateAmount">
						<view class="">补费金额：</view>
						<view class="text-bold f32">{{updateAmount||'0.00'}}元</view>
					</view>
				</view>
				<view class="flex align-center justify-between">
					<view class="btnBorder" @click="showPicker = false">取消</view>
					<view class="btnBack" @click="sureUpdateZq">确认修改</view>
				</view>
			</view>
		</u-popup>
		<!-- 修改地点 -->
		<u-popup :show="showAddress" @close="showAddress = false" round="12">
			<view class="address-popup">
				<view class="popupTitle">{{ selAddressType == 2 ? '修改还车地点' : '修改地点' }}</view>
				<view class="padding">
					<view class="address-popup-card" v-if="selAddressType == 1">
						<view class="address-popup-row">
							<view class="address-popup-label">
								<view class="address-dot blue"></view>
								<text>取车地点</text>
							</view>
							<view class="address-popup-value text-cut">
								{{ pickUpUpdateAddress.detailAddress ? pickUpUpdateAddress.detailAddress : orderInfo.takeAddress }}
							</view>
						</view>
						<view class="address-popup-action">
							<view class="changeBtn" @click="goNav('/my/address/address?type=取车')">选择地址</view>
						</view>
					</view>
					<view class="address-popup-card" :class="{'address-popup-card-only': selAddressType == 2}">
						<view class="address-popup-row">
							<view class="address-popup-label">
								<view class="address-dot green"></view>
								<text>还车地点</text>
							</view>
							<view class="address-popup-value text-cut"
								v-if="orderInfo.isApproval == 1 && orderInfo.updateBackAddress && !backUpdateAddress.detailAddress">
								{{ orderInfo.updateBackAddress }}
							</view>
							<view class="address-popup-value text-cut" v-else>
								{{ backUpdateAddress.detailAddress ? backUpdateAddress.detailAddress : orderInfo.backAddress }}
							</view>
						</view>
						<view class="address-popup-action">
							<view class="changeBtn" @click="goNav('/my/address/address?type=还车')">选择地址</view>
						</view>
					</view>
					<view class="address-popup-tip">修改后需等待商家审核通过</view>
				</view>
				<view class="flex align-center justify-between">
					<view class="btnBorder" @click="showAddress = false">取消</view>
					<view class="btnBack" @click="sureUpdateAddress">确认修改</view>
				</view>
			</view>
		</u-popup>
		<!-- 还车时间修改---续租提示 -->
		<u-popup :show="showXz" @close="showXz = false" round="12">
			<view>
				<view class="popupTitle">续租提示</view>
				<view class="padding">
					<view class="flex align-center justify-between">
						<view class="flex align-center ">
							<view class="">还车时间：</view>
							<view class="text-bold f32" v-if="orderInfo.backTime||orderInfo.renewInfoList||orderInfo.modifyLeaseList">
								{{orderInfo.renewInfoList&&orderInfo.isApproval == 1?formatDate(orderInfo.renewInfoList[0].leaseBackTime):(orderInfo.modifyLeaseList&&orderInfo.isApproval == 1?formatDate(orderInfo.modifyLeaseList[0].leaseBackTime):formatDate(orderInfo.backTime))||'暂无'}}
							</view>
						</view>
					</view>
					<view class="flex align-center margin-top-xl justify-between">
						<view class="flex align-center">
							<view class="">续租时间：</view>
							<view class="text-bold f32">{{dateTimeInfo.showDate?dateTimeInfo.showDate:'选择时间'}}</view>
						</view>
						<view class="changeBtn" @click="showDatetimePicker('续租')">选择时间</view>
					</view>
					<view class="flex align-center margin-top-xl justify-start" v-if="xzDays">
						<view class="">续租天数：</view>
						<view class="text-bold f32">{{xzDays}}天</view>
					</view>
					<view class="flex align-center margin-top-xl justify-start" v-if="topUpAmount">
						<view class="">补费金额：</view>
						<view class="text-bold f32">{{topUpAmount||'0.00'}}元</view>
					</view>
				</view>
				<view class="flex align-center justify-between">
					<view class="btnBorder" @click="showXz = false">取消</view>
					<view class="btnBack" @click="comfirmChangeTimePayMoney">确认提交</view>
				</view>
			</view>
		</u-popup>

		<u-datetime-picker :show="showDatetime" v-model="value1" mode="date" title="选择时间" ref="datetimePicker"
			@cancel="showDatetime = false" :formatter="formatter" @confirm="confirmTime"
			:minDate="this.nowInfo.nowTimestamp"></u-datetime-picker>

		<!-- <u-modal :show="timeShow" title="提示" :content="contentModal" @cancel="timeShow = false" :showCancelButton="true"
			@comfirm="comfirmChangeTime"></u-modal> -->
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
				showAddress: false,
				showXz: false,
				topUpAmount: null,
				timeShow: false,
				showTimeOut: false,
				orderId: '', //详情id
				status: '', //状态
				orderInfo: {},
				show: false,
				openList: [],
				openWay: '',
				timeoutPct: '0.1',
				value1: Number(new Date()),
				showDatetime: false,
				dateTimeInfo: {},
				showPicker: false,
				updateStartDateInfo: {},
				updateEndDateInfo: {},
				typeTime: '',
				xzDays: null,
				shopInfo: {},
				carInfo: {},
				changeTime: false,
				updateDays: 0, //修改租期天数
				updateAmount: '', //修改租期的补费金额
				driverInfo: {},
				backUpdateAddress: {}, //修改的还车地址
				pickUpUpdateAddress: {}, //修改的取车地址
				nowInfo: {},
				selAddressType: '',
				isVip: 0
			};
		},
		onLoad(option) {
			this.nowInfo.saveDate = this.formatSaveDate(new Date());
			this.nowInfo.showDate = this.formatShowDate(new Date());
			this.nowInfo.nowTimestamp = new Date(this.nowInfo.saveDate).getTime()
			if (option.id) {
				this.orderId = option.id
			}

			applyOrderOpenList(this, this.$Request)
			// 取车超时扣订单金额百分比
			this.$Request.postJson('/app/config/info', {
				key: 'penalty_for_overdue_deduction'
			}).then(res => {
				if (res.code == 0 && res.data.value) {
					this.timeoutPct = res.data.value
				}
			});
		},
		onShow() {
			this.getOrderDetail()
			uni.$once('selAddress', data => {
				if (data.type == '取车') {
					this.pickUpUpdateAddress = data.addressInfo
				} else {
					this.backUpdateAddress = data.addressInfo
				}
				console.log(this.backUpdateAddress, "dddddddddddd")
			})
			if (uni.getStorageSync('userId')) {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						this.isVip = res.data.isVip
					}
				});
			}
		},
		onReady() {
			// 微信小程序需要用此写法
			this.$refs.datetimePicker.setFormatter(this.formatter)
		},
		computed: {
			canContactShopIm() {
				const uid = uni.getStorageSync('userId')
				const shopOwnerId = this.shopInfo && this.shopInfo.userId
				if (!shopOwnerId) return false
				return String(uid) !== String(shopOwnerId)
			},
			isOverdue() { // 取车是否已超时
				if (Object.keys(this.orderInfo).length == 0) return
				if (!this.orderInfo.takeTime) return false
				let now = new Date().getTime();
				let safeTimeStr = this.orderInfo.takeTime.replace(/-/g, '/');
				let pickupTime = new Date(safeTimeStr).getTime();
				return now > pickupTime
			},
			timeOutMoney() { //已支付并且取车超时-------取消订单扣除的违约金额
				if (!this.isOverdue) {
					return "0.00";
				}
				const basePrice = this.orderInfo.actualPrice; //订单金额
				const money = Math.round(basePrice * this.timeoutPct);
				return money.toFixed(2);
			},
			timeoutPctPercent() {
				const pct = Number(this.timeoutPct || 0)
				return (pct * 100).toFixed(pct * 100 % 1 === 0 ? 0 : 1)
			},
			cancelRefundPreview() {
				const paid = Number(this.orderInfo.actualPrice || 0)
				const deduct = Number(this.timeOutMoney || 0)
				const refund = paid - deduct
				return (refund > 0 ? refund : 0).toFixed(2)
			},
			// 取还车等待商家处理 / 审核状态引导
			waitMerchantTip() {
				const info = this.orderInfo || {}
				if (!info.orderStatus) return null
				if (info.orderStatus == 8) {
					return {
						title: '订单待审核',
						desc: '您的订单正在审核中，请耐心等待。如需加急可联系商家。'
					}
				}
				if (info.orderStatus == 9) {
					return {
						title: '订单审核未通过',
						desc: info.remark ? ('拒绝原因：' + info.remark) : '审核未通过，请联系商家了解原因后重新下单。'
					}
				}
				if (info.orderStatus == 2 && !info.contractUrl) {
					return {
						title: '等待商家上传合同',
						desc: '商家上传租车合同后，您才可确认「已取车」。可联系商家催办。'
					}
				}
				if (info.orderStatus == 2 && info.isCheck != 1) {
					return {
						title: '等待商家完成取车验车',
						desc: '商家上传取车验车单后，行程助手中可查看验车信息。'
					}
				}
				if ((info.orderStatus == 3 || info.orderStatus == 5) && info.isCheckBack != 1) {
					return {
						title: '等待商家上传还车验车单',
						desc: '商家上传还车验车单后，您才可确认还车。可联系商家催办。'
					}
				}
				if (info.isApproval == 3) {
					return {
						title: '修改申请审核中',
						desc: '您提交的续租/改期/改地点申请正在等待商家审核。'
					}
				}
				return null
			},
			depositRefundPreview() {
				const info = this.orderInfo || {}
				const deposit = Number(info.depositPrice || 0)
				const violationDeposit = Number(info.violationRuleDepositPrice || 0)
				const fine = Number(info.fineAmount || 0)
				const violationLeft = Math.max(0, violationDeposit - fine)
				let refund = deposit + violationLeft
				if (refund < 0) refund = 0
				return refund.toFixed(2)
			}
		},
		methods: {
			// 修改取还地址
			sureUpdateAddress() {
				let takeAddress = this.pickUpUpdateAddress.province + this.pickUpUpdateAddress.city + this.pickUpUpdateAddress
					.district + this
					.pickUpUpdateAddress.detailAddress
				let backAddress = this.backUpdateAddress.province + this.backUpdateAddress.city + this.backUpdateAddress
					.district + this
					.backUpdateAddress.detailAddress
				let data = {
					orderId: this.orderId,
					updateTakeAddress: takeAddress, //修改的取车地点
					updateBackAddress: backAddress, //修改的还车地点
					updateTakeLng: this.pickUpUpdateAddress.longitude, //修改的取车经度
					updateTakeLat: this.pickUpUpdateAddress.latitude, //	修改的取车纬度
					updateBackLng: this.backUpdateAddress.longitude, //修改还车的经度
					updateBackLat: this.backUpdateAddress.latitude, //修改还车的纬度
					type: this.selAddressType == 2 ? 3 : 1
				}
				this.$Request.postJson('/app/order/update', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '提交成功，等待商家审核',
							icon: 'none',
							duration: 3000
						})
						setTimeout(() => {
							this.showAddress = false
							this.getOrderDetail()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			showUpdateAddress(type) {
				this.selAddressType = type
				this.showAddress = true
			},
			updateTime() {
				// 取车前几个小时内不能改
				if (this.orderInfo.modifyLeaseList && this.orderInfo.modifyLeaseList.length > 0 && this.orderInfo.isApproval ==
					1) {
					this.updateStartDateInfo.saveDate = this.orderInfo.modifyLeaseList[0].leaseTakeTime
					this.updateStartDateInfo.showDate = this.formatDate(this.orderInfo.modifyLeaseList[0].leaseTakeTime)
				} else {
					this.updateStartDateInfo.showDate = this.formatDate(this.orderInfo.takeTime)
					this.updateStartDateInfo.saveDate = this.orderInfo.takeTime
				}
				this.updateStartDateInfo.timestamp = new Date(this.updateStartDateInfo.saveDate).getTime()
				if (this.orderInfo.renewInfoList && this.orderInfo.renewInfoList.length > 0 && this.orderInfo.isApproval == 1) {
					this.updateEndDateInfo.showDate = this.formatDate(this.orderInfo.renewInfoList[0].leaseBackTime)
					this.updateEndDateInfo.saveDate = this.orderInfo.renewInfoList[0].leaseBackTime
				} else if (this.orderInfo.modifyLeaseList && this.orderInfo.modifyLeaseList.length > 0 && this.orderInfo
					.isApproval == 1) {
					this.updateEndDateInfo.showDate = this.formatDate(this.orderInfo.modifyLeaseList[0].leaseBackTime)
					this.updateEndDateInfo.saveDate = this.orderInfo.modifyLeaseList[0].leaseBackTime
				} else {
					this.updateEndDateInfo.showDate = this.formatDate(this.orderInfo.backTime)
					this.updateEndDateInfo.saveDate = this.orderInfo.backTime
				}
				this.updateEndDateInfo.timestamp = new Date(this.updateEndDateInfo.saveDate).getTime()
				this.updateDays = this.orderInfo.rentDays
				this.showPicker = true
			},

			// 修改租期
			sureUpdateZq() {
				// if (this.updateStartDateInfo.saveDate == this.orderInfo.takeTime || this.updateEndDateInfo.saveDate == this
				// 	.orderInfo.backTime) {
				// 	uni.showToast({
				// 		title: '请重新选择租期',
				// 		icon: 'none'
				// 	})
				// 	return
				// }
				let data = {
					orderId: this.orderId,
					backTime: this.updateEndDateInfo.saveDate,
					takeTime: this.updateStartDateInfo.saveDate,
					leasePrice: this.updateAmount || '0',
					price: this.updateAmount || '0', //	订单原价
					actualPrice: this.updateAmount || '0', //订单实付价格
					type: 2
				}
				this.$Request.postJson('/app/order/update', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '提交成功',
							icon: 'none'
						})
						setTimeout(() => {
							this.showPicker = false
							this.getOrderDetail()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 续租
			comfirmChangeTimePayMoney() {
				let data = {
					orderId: this.orderId,
					userId: uni.getStorageSync('userId'),
					backTime: this.dateTimeInfo.saveDate,
					price: this.topUpAmount,
					type: 4
				}
				this.$Request.postJson('/app/order/delay', data).then(res => {
					if (res.code == 0) {
						this.showXz = false
						setTimeout(() => {
							this.getOrderDetail()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 修改取车时间、地点
			updateTakeInfo() {
				let data = {
					orderId: this.orderId,
					userId: uni.getStorageSync('userId'),
					takeTime: "",
					takeAddress: ""
				}
				uni.showLoading({
					title: '请稍后...'
				})
				this.$Request.postJson('/app/order/update', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: '修改成功',
							icon: 'none'
						})
						setTimeout(() => {
							this.getOrderDetail()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			confirmTime(e) {
				if (this.typeTime == '续租') {
					// this.dateTimeInfo.saveDate = this.formatSaveDate(e.value);
					// this.dateTimeInfo.showDate = this.formatShowDate(e.value);
					let startTimeStr = null; //取车时间
					if (this.orderInfo.renewInfoList && this.orderInfo.renewInfoList.length > 0 && this.orderInfo.isApproval ==
						1) {
						startTimeStr = this.orderInfo.renewInfoList[0].leaseBackTime
					} else if (this.orderInfo.modifyLeaseList && this.orderInfo.modifyLeaseList.length > 0 && this.orderInfo
						.isApproval == 1) {
						startTimeStr = this.orderInfo.modifyLeaseList[0].leaseBackTime
					} else {
						startTimeStr = this.orderInfo.backTime
					}
					let dateTimeInfo = {
						saveDate: this.formatSaveDate(e.value),
						showDate: this.formatShowDate(e.value),
						timestamp: e.value
					}
					let xzTimestamp = new Date(dateTimeInfo.saveDate).getTime();
					let xzBackTimestamp = new Date(startTimeStr).getTime();
					if (xzTimestamp <= xzBackTimestamp) {
						return uni.showToast({
							title: '续租时间必须晚于还车时间',
							icon: 'none',
							duration: 3000
						});
					}
					this.dateTimeInfo = dateTimeInfo

					this.xzDays = this.validateAndCalculateTime(startTimeStr, this.dateTimeInfo.saveDate);
					let carPrice = this.isVip == 0 ? this.orderInfo.carInformation.price : this.orderInfo.carInformation.vipPrice
					this.topUpAmount = (this.xzDays * Number(carPrice)).toFixed(2)
					this.showXz = true
				} else {
					if (this.typeTime == "取车") {
						let pickCarDate = {
							saveDate: this.formatSaveDate(e.value),
							showDate: this.formatShowDate(e.value),
							timestamp: e.value
						}
						let pickTimestamp = new Date(pickCarDate.saveDate).getTime();
						let returnTimestamp = new Date(this.updateEndDateInfo.saveDate).getTime();
						if (returnTimestamp <= pickTimestamp) {
							return uni.showToast({
								title: '还车时间必须晚于取车时间',
								icon: 'none',
								duration: 3000
							});
						}
						this.updateStartDateInfo = pickCarDate
					} else {
						let returnCarDate = {
							saveDate: this.formatSaveDate(e.value),
							showDate: this.formatShowDate(e.value),
							timestamp: e.value
						}
						let pickTimestamp = new Date(this.updateStartDateInfo.saveDate).getTime();
						let returnTimestamp = new Date(returnCarDate.saveDate).getTime();
						if (returnTimestamp <= pickTimestamp) {
							return uni.showToast({
								title: '还车时间必须晚于取车时间',
								icon: 'none'
							});
						}
						this.updateEndDateInfo = returnCarDate
					}
					if (this.updateStartDateInfo.timestamp && this.updateEndDateInfo.timestamp) {
						const start = this.updateStartDateInfo.timestamp;
						const end = this.updateEndDateInfo.timestamp;
						if (end > start) {
							const diffMs = end - start;
							const oneDayMs = 24 * 60 * 60 * 1000;
							const newDays = Math.ceil(diffMs / oneDayMs);
							let updateAmount = 0;
							// 天数相等则不补费
							if (newDays > this.orderInfo.rentDays) {
								const dayDiff = newDays - this.orderInfo.rentDays;
								updateAmount = dayDiff * this.orderInfo.carInformation.price;
							}
							this.updateDays = newDays;
							this.updateAmount = updateAmount;
						}
					}
				}
				this.showDatetime = false
			},
			validateAndCalculateTime(startTimeStr, endTimeStr) {
				let startDate = new Date(startTimeStr.replace(/-/g, '/'));
				let endDate = new Date(endTimeStr.replace(/-/g, '/'));

				let diffMs = endDate.getTime() - startDate.getTime();
				// 转换天数 (1天 = 24 * 60 * 60 * 1000 毫秒)
				let diffDaysExact = diffMs / (1000 * 60 * 60 * 24);
				if (diffDaysExact < 1) {
					return {
						success: false,
						message: "续租时间必须大于1天",
						days: 0
					};
				}
				let chargeDays = Math.ceil(diffDaysExact);
				return chargeDays;
			},
			// 时间戳转日期+时分
			formatSaveDate(timestamp) {
				const date = new Date(timestamp);
				const y = date.getFullYear();
				const M = String(date.getMonth() + 1).padStart(2, '0');
				const d = String(date.getDate()).padStart(2, '0');
				const h = String(date.getHours()).padStart(2, '0');
				const m = String(date.getMinutes()).padStart(2, '0');
				const s = String(date.getSeconds()).padStart(2, '0');
				return `${y}-${M}-${d} 00:00:00`;
			},

			// 将时间戳转换为 'MM月dd日 HH:mm'
			formatShowDate(timestamp) {
				const date = new Date(timestamp);
				const M = String(date.getMonth() + 1).padStart(2, '0');
				const d = String(date.getDate()).padStart(2, '0');
				const h = String(date.getHours()).padStart(2, '0');
				const m = String(date.getMinutes()).padStart(2, '0');
				return `${M}月${d}日`;
			},
			showDatetimePicker(type) {
				this.typeTime = type
				this.showDatetime = true
			},
			// 取车
			pickUpCar() {
				let that = this;
				uni.showModal({
					title: '提示',
					content: '确认已取到车辆吗？',
					success: function(res) {
						if (res.confirm) {
							that.$Request.postJson('/app/order/confirmPickup', {
								id: that.orderId
							}).then(res => {
								if (res.code == 0) {
									// uni.showToast({
									// 	title: '成功',
									// 	icon: 'none'
									// })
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
			// 还车
			returnCar() {
				if (this.orderInfo.isCheckBack != 1) {
					uni.showToast({
						title: '商家还未上传还车验车单,上传后才能还车',
						icon: 'none'
					})
					return
				}
				let that = this;
				uni.showModal({
					title: '提示',
					content: '确认还车吗？确认后不可续租',
					success: function(res) {
						if (res.confirm) {
							that.$Request.postJson('/app/order/confirmReturn', {
								id: that.orderId
							}).then(res => {
								if (res.code == 0) {
									uni.showToast({
										title: '还车成功',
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
			// 取消订单
			cancelOrder() {
				let that = this;
				uni.showLoading({
					title: '处理中...'
				})
				that.$Request.postJson('/app/order/cancelOrder', {
					id: this.orderId
				}).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.showTimeOut = false
						const wasPaid = this.orderInfo.orderIsPay == 1 || this.orderInfo.orderStatus == 2
						uni.showToast({
							title: wasPaid ? '取消成功，退款处理中' : '取消成功',
							icon: 'none',
							duration: 2000
						})
						setTimeout(() => {
							if (wasPaid) {
								uni.redirectTo({
									url: '/subpackage/order/refund?orderId=' + that.orderId
								})
							} else {
								that.getOrderDetail()
							}
						}, 800)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
						this.showTimeOut = false
					}
				}).catch(() => {
					uni.hideLoading()
				})
			},
			// 导航
			bindGps(type) {
				let lat = type == 'take' ? this.orderInfo.takeLat : this.orderInfo.backLat
				let lng = type == 'take' ? this.orderInfo.takeLng : this.orderInfo.backLng
				let name = type == 'take' ? this.orderInfo.takeAddress : this.orderInfo.backAddress
				uni.openLocation({
					latitude: lat - 0, //要去的纬度-地址       
					longitude: lng - 0, //要去的经度-地址
					name: name, //地址名称
					address: name, //详细地址名称
					success: function() {
						console.log('导航成功');
					},
					fail: function(error) {
						console.log(error)
					}
				});
			},
			// 联系
			callShop() {
				const phone = (this.shopInfo && this.shopInfo.phone) ? String(this.shopInfo.phone) : ''
				if (this.canContactShopIm) {
					uni.showActionSheet({
						itemList: ['在线私信商家', '拨打电话'],
						success: (res) => {
							if (res.tapIndex === 0) {
								this.openShopIm()
							} else if (res.tapIndex === 1) {
								if (!phone) {
									uni.showToast({ title: '暂无商家联系电话', icon: 'none' })
									return
								}
								uni.makePhoneCall({ phoneNumber: phone })
							}
						}
					})
				} else if (phone) {
					uni.makePhoneCall({ phoneNumber: phone })
				} else {
					uni.showToast({ title: '暂无商家联系电话', icon: 'none' })
				}
			},
			openShopIm() {
				const shopId = this.orderInfo.shopId || (this.shopInfo && this.shopInfo.id)
				const peerUserId = (this.shopInfo && this.shopInfo.userId) || ''
				if (!shopId || !peerUserId) {
					uni.showToast({ title: '商家信息缺失，暂无法私信', icon: 'none' })
					return
				}
				const title = encodeURIComponent((this.shopInfo && this.shopInfo.shopName) || '联系商家')
				let url = '/my/msg/msgChat?shopId=' + shopId + '&peerUserId=' + peerUserId + '&role=user&title=' + title
				if (this.orderId) {
					url += '&orderId=' + this.orderId
				}
				uni.navigateTo({ url })
			},
			// 修改还车地点----判断一下当前车辆店铺是否支持上门
			selectCity() {
				let that = this;
				uni.navigateTo({
					url: '/my/address/address'
				})
				// uni.chooseLocation({
				// 	success: function(res) {
				// 		console.log('位置名称：' + res.name);
				// 		console.log('详细地址：' + res.address);
				// 		console.log('纬度：' + res.latitude);
				// 		console.log('经度：' + res.longitude);
				// 		that.getCitys(res.latitude, res.longitude)
				// 	}
				// });
			},
			getCitys(latitude, longitude) {
				this.$Request.get('/app/map/reverseGeocode', {
					lat: latitude,
					lng: longitude
				}).then(res => {
					if (res.code == 0) {
						// 修改还车地址接口
						this.$Request.get('', {}).then(ret => {
							if (ret.code == 0) {
								uni.showToast({
									title: '修改成功',
									icon: 'none'
								})
								setTimeout(() => {
									this.getOrderDetail()
								}, 500)
							} else {
								uni.showToast({
									title: ret.msg,
									icon: 'none'
								})
							}
						})
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			//支付
			payOrder() {
				let that = this
				if (that.isTrue == false) {
					return
				}
				that.isTrue = false
				if (this.openWay == 3) { //余额支付
					let url = '';
					if (this.orderInfo.orderStatus == 1) { //待支付订单
						url = '/app/order/balancePay';
					} else if (this.orderInfo.orderStatus == 2 && this.orderInfo.modifyLeaseList[0].actualMoney > 0) { //修改租期
						url = '/app/order/balancePayModify';
					} else { //续租
						url = "/app/order/balanceContinuePay";
					}
					this.$Request.postJson(url, {
						id: this.orderInfo.id
					}).then(red => {
						if (red.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '支付成功',
								icon: 'success'
							})
							that.show = false
							that.isTrue = true
							setTimeout(function() {
								that.getOrderDetail()
							}, 1000);
						} else {
							uni.showToast({
								title: red.msg,
								icon: 'none'
							})
						}
					})
				} else if (this.openWay == 1) { //支付宝
					let url = '';
					let data = {
						orderId: this.orderId,
						classify: ' ' //1微信 1app微信 2微信公众号 3微信小程序 classify
					};
					// #ifdef H5
					data.classify = '5'
					// #endif
					// #ifdef APP
					data.classify = '4'
					// #endif
					if (this.orderInfo.orderStatus == 1) { //待支付订单
						url = '/app/aliPay/payOrder';
					} else if (this.orderInfo.orderStatus == 2 && this.orderInfo.modifyLeaseList[0].actualMoney > 0) { //修改租期
						url = '/app/aliPay/payModifyOrder ';
					} else { //续租
						url = "/app/aliPay/payRenewOrder";
					}
					this.$Request.postT(url, data).then(rep => {
						if (rep.code == 0) {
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
						orderId: this.orderId,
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
					if (this.orderInfo.orderStatus == 1) { //待支付订单
						url = '/app/wxPay/payOrder';
					} else if (this.orderInfo.orderStatus == 2 && this.orderInfo.modifyLeaseList[0].actualMoney > 0) { //修改租期
						url = '/app/wxPay/payModifyOrder';
					} else { //续租
						url = "/app/wxPay/payRenewOrder";
					}
					this.$Request.postT(url, data).then(rep => {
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
										title: '支付成功',
										icon: 'success'
									})
									that.show = false
									that.isTrue = true
									setTimeout(function() {
										that.getOrderDetail()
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
							uni.showLoading({
								title: '支付成功'
							});
							setTimeout(function() {
								that.isTrue = true
								uni.hideLoading();
							}, 1000);
							that.show = false
							that.getOrderDetail()
						} else {
							that.isTrue = true
							uni.hideLoading();
						}
						WeixinJSBridge.log(response.err_msg);
					}
				);
			},
			isCheckPay(status, name, order) {
				let that = this
				if (status == 0) {
					this.setPayment(name, order);
				} else {
					uni.hideLoading();
					that.isTrue = true
					uni.showToast({
						title: '支付信息有误',
						icon: 'none'
					});
				}
			},
			setPayment(name, order) {
				let that = this
				console.log('*-*-*')
				uni.requestPayment({
					provider: name,
					orderInfo: order, //微信、支付宝订单数据
					success: function(res) {
						console.log(res)
						uni.hideLoading();
						uni.showLoading({
							title: '支付成功'
						});
						that.show = false
						that.getOrderDetail()
						that.isTrue = true
					},
					fail: function(err) {
						console.log(err)
						that.isTrue = true
						uni.hideLoading();
					},
					complete() {
						that.isTrue = true
						uni.hideLoading();
					}
				});
			},
			selectWay: function(id) {
				this.openWay = id;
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
						this.getShopInfo(res.data.shopId)
						this.getCarInfo(res.data.carInfoId)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			getCarInfo(carInfoId) {
				this.$Request.postJson('/app/information/info', {
					informationId: carInfoId
				}).then(rep => {
					uni.hideLoading()
					if (rep.code == 0) {
						this.carInfo = rep.data
					} else {
						uni.showToast({
							title: rep.msg,
							icon: 'none'
						})
					}
				})
			},
			getShopInfo(shopId) {
				// 店铺信息
				this.$Request.postJson('/app/shop/info', {
					shopId: shopId
				}).then(red => {
					if (red.code == 0) {
						this.shopInfo = red.data
					} else {
						uni.showToast({
							title: red.msg,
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
			},
			goBackIndex() {
				uni.switchTab({
					url: '/pages/index/index'
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.wait-tip {
		margin: 24rpx 32rpx 0;
		padding: 28rpx;
		background: #FFF7E8;
		border-radius: 16rpx;
		border: 1rpx solid #FFE4B5;
	}

	.wait-tip-title {
		font-size: 30rpx;
		font-weight: 700;
		color: #FF9500;
		margin-bottom: 12rpx;
	}

	.wait-tip-desc {
		font-size: 26rpx;
		color: #666;
		line-height: 1.6;
	}

	.wait-tip-actions {
		margin-top: 20rpx;
	}

	.wait-tip-btn {
		display: inline-flex;
		padding: 12rpx 28rpx;
		background: #2D8FFE;
		color: #fff;
		border-radius: 28rpx;
		font-size: 24rpx;
	}

	.cancel-rule-box {
		background: #F7F9FC;
		border-radius: 12rpx;
		padding: 20rpx;
	}

	.cancel-rule-item {
		display: flex;
		align-items: flex-start;
		gap: 12rpx;
		margin-bottom: 16rpx;
		font-size: 26rpx;
		color: #666;
		line-height: 1.5;
	}

	.cancel-rule-item:last-child {
		margin-bottom: 0;
	}

	.rule-dot {
		width: 32rpx;
		height: 32rpx;
		border-radius: 50%;
		background: #2D8FFE;
		color: #fff;
		font-size: 20rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-shrink: 0;
		margin-top: 4rpx;
	}
</style>
<style lang="scss">
	page {
		background: #F5F7FA;
	}

	/* ===== 订单状态头部 ===== */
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

	/* ===== 车辆信息卡片 ===== */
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
				display: flex;
				align-items: center;
				flex-wrap: wrap;
				gap: 8rpx;

				&::before {
					content: '';
					display: inline-block;
					width: 4rpx;
					height: 4rpx;
					background: #C8C8D4;
					border-radius: 50%;
					margin: 0 4rpx;
				}
			}
		}

		/* 时间轴样式 */
		.carInfo-box-time {
			padding: 32rpx;
			border-bottom: 1rpx solid #F0F2F5;
			display: flex;
			align-items: center;
			justify-content: space-between;
			position: relative;

			&::after {
				content: '';
				position: absolute;
				left: 50%;
				top: 50%;
				transform: translate(-50%, -50%);
				width: 1rpx;
				height: 60rpx;
				background: linear-gradient(180deg, transparent 0%, #E8ECF2 50%, transparent 100%);
			}

			.carInfo-box-time-l {
				flex: 1;
				text-align: left;

				&:first-child {
					padding-right: 20rpx;
				}

				&:last-child {
					padding-left: 20rpx;
					text-align: right;
				}

				&:first-child .carInfo-box-time-l-title {
					justify-content: flex-start;
				}

				&:last-child .carInfo-box-time-l-title {
					justify-content: flex-end;
				}
			}

			.carInfo-box-time-l-title {
				color: #8C8C9A;
				font-size: 24rpx;
				font-weight: 400;
				margin-bottom: 12rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				gap: 8rpx;

				&:first-child::before {
					content: '';
					width: 10rpx;
					height: 10rpx;
					background: #52C41A;
					border-radius: 50%;
				}

				&:last-child::before {
					content: '';
					width: 10rpx;
					height: 10rpx;
					background: #2D8FFE;
					border-radius: 50%;
				}
			}

			.carInfo-box-time-l-time {
				color: #1A1A2E;
				font-size: 32rpx;
				font-weight: 700;
			}
		}

		/* 地址信息 */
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
				align-items: baseline;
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

					&[style*="539CFD"],
					&[style*="background-color: #539CFD"] {
						background-color: #2D8FFE !important;
						box-shadow: 0 0 8rpx rgba(45,143,254,0.3);
					}
				}

				text {
					color: #8C8C9A;
					font-size: 26rpx;
					font-weight: 400;
					flex-shrink: 0;
					margin-right: 16rpx;
					min-width: 112rpx;
				}

				.text-cut {
					color: #1A1A2E;
					font-size: 28rpx;
					font-weight: 500;
					flex: 1;
					line-height: 1.4;
				}
			}

			.carInfo-box-address-r {
				display: flex;
				align-items: center;
				gap: 16rpx;
				flex-shrink: 0;
				margin-left: 20rpx;

				image {
					width: 56rpx;
					height: 56rpx;
					border-radius: 50%;
					padding: 12rpx;
					background: #F0F6FF;
					transition: all 0.2s;

					&:active {
						transform: scale(0.92);
						background: #E6F0FF;
					}
				}
			}
		}
	}

	/* ===== 订单修改审核 ===== */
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

				text {
					color: #1A1A2E;
					font-size: 28rpx;
					font-weight: 500;
				}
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

				&::before {
					content: '';
					width: 8rpx;
					height: 8rpx;
					background: #2D8FFE;
					border-radius: 50%;
					margin-right: 10rpx;
				}
			}
		}
	}

	/* ===== 通用内容卡片 ===== */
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

		/* 行程助手图标 */
		.boxItem-box-icon {
			margin-top: 28rpx;
			display: flex;
			flex-wrap: wrap;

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
				}
			}
		}

		/* 驾驶员信息 */
		.boxItem-box-info {
			margin-top: 24rpx;

			.boxItem-box-info-item {
				padding: 20rpx 0;
				color: #4A4A5A;
				font-size: 28rpx;
				font-weight: 400;
				border-bottom: 1rpx solid #F5F7FA;
				display: flex;
				align-items: center;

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

		/* 费用明细 */
		.boxItem-box-price {
			margin-top: 24rpx;

			.boxItem-box-price-item {
				padding: 18rpx 0;
				display: flex;
				align-items: center;
				justify-content: space-between;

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

					/* 复制图标 */
					u-icon[name="order"] {
						margin-left: 8rpx;
						color: #2D8FFE;
					}
				}
			}
		}
	}

	/* ===== 发票/用车规则入口 ===== */
	.fapiao {
		width: 100%;
		padding: 0 30rpx;
		margin-top: 20rpx;
		box-sizing: border-box;

		.fapiao-box {
			width: 100%;
			padding: 30rpx 32rpx;
			background: #ffffff;
			border-radius: 24rpx;
			display: flex;
			align-items: center;
			justify-content: space-between;
			box-shadow: 0 2rpx 16rpx rgba(0,0,0,0.03);
			transition: all 0.2s;

			&:active {
				transform: scale(0.98);
				background: #FAFBFC;
			}

			.fapiao-box-l {
				color: #1A1A2E;
				font-weight: 600;
				font-size: 30rpx;
				display: flex;
				align-items: center;
			}

			.fapiao-icon {
				width: 40rpx;
				height: 40rpx;
				border-radius: 10rpx;
				margin-right: 16rpx;
				flex-shrink: 0;
				display: flex;
				align-items: center;
				justify-content: center;
				background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%);
			}

			.invoice-icon {
				background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%);
			}

			.rule-icon {
				background: linear-gradient(135deg, #5B9CFF 0%, #2D8FFE 100%);
			}

			.fapiao-box-r {
				color: #8C8C9A;
				font-weight: 400;
				font-size: 26rpx;
				display: flex;
				align-items: center;
			}
		}
	}

	/* ===== 底部操作按钮 ===== */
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

		.submit-btn-cancel {
			background: #CCCCCC !important;
			color: #666666 !important;
			box-shadow: none !important;
			font-size: 30rpx;
			font-weight: 600;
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

			/* 双按钮模式 */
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

	/* ===== 弹窗样式优化 ===== */
	.popupTitle {
		width: 100%;
		text-align: center;
		font-size: 36rpx;
		font-weight: 700;
		color: #1A1A2E;
		margin-top: 30rpx;
		margin-bottom: 40rpx;
	}

	.changeBtn {
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%);
		color: #FFFFFF;
		border-radius: 12rpx;
		text-align: center;
		width: max-content;
		padding: 12rpx 32rpx;
		font-size: 26rpx;
		font-weight: 500;
		box-shadow: 0 4rpx 12rpx rgba(45,143,254,0.2);
	}

	.btnBack {
		flex: 1;
		height: 88rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%);
		color: #FFFFFF;
		text-align: center;
		line-height: 88rpx;
		border-radius: 44rpx;
		margin: 30rpx 15rpx;
		font-size: 30rpx;
		font-weight: 600;
		box-shadow: 0 4rpx 16rpx rgba(45,143,254,0.25);
	}

	.btnBorder {
		flex: 1;
		height: 88rpx;
		background: #F0F2F5;
		color: #8C8C9A;
		text-align: center;
		line-height: 88rpx;
		border-radius: 44rpx;
		margin: 30rpx 15rpx;
		font-size: 30rpx;
		font-weight: 500;
	}

	/* 修改地点弹窗 */
	.address-popup {
		padding-bottom: env(safe-area-inset-bottom);
	}

	.address-popup-card {
		background: #F7F9FC;
		border-radius: 16rpx;
		padding: 28rpx;
		margin-bottom: 20rpx;
		border: 1rpx solid #EEF2F8;
	}

	.address-popup-card-only {
		margin-bottom: 0;
	}

	.address-popup-row {
		margin-bottom: 20rpx;
	}

	.address-popup-label {
		display: flex;
		align-items: center;
		margin-bottom: 12rpx;
	}

	.address-dot {
		width: 12rpx;
		height: 12rpx;
		border-radius: 50%;
		margin-right: 12rpx;
		flex-shrink: 0;
	}

	.address-dot.blue {
		background: #2D8FFE;
		box-shadow: 0 0 8rpx rgba(45, 143, 254, 0.35);
	}

	.address-dot.green {
		background: #52C41A;
		box-shadow: 0 0 8rpx rgba(82, 196, 26, 0.35);
	}

	.address-popup-label text {
		font-size: 26rpx;
		color: #8C8C9A;
		font-weight: 500;
	}

	.address-popup-value {
		font-size: 28rpx;
		color: #1A1A2E;
		font-weight: 600;
		line-height: 1.5;
		word-break: break-all;
	}

	.address-popup-action {
		display: flex;
		justify-content: flex-end;
	}

	.address-popup-tip {
		margin-top: 8rpx;
		font-size: 24rpx;
		color: #999999;
		text-align: center;
		line-height: 1.5;
	}
</style>
