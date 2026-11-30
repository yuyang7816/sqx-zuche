<template>
	<view class="">
		<!-- <u-navbar back-text="优惠券"></u-navbar> -->
		<view style="padding-bottom: 100rpx;">
			<view>
				<view class="wdq_view">
					<view class="wdq_toptext">优惠劵商城，您的省钱小帮手</view>
				</view>
				<view class="" style="width: calc(100% - 60rpx);margin: auto;">
					<view class="wdq_my">
						<view class="flex justify-between align-center">
							<view class="wdq_mytext">我的优惠券</view>
							<view class="flex align-center">
								<view class="wdq_mychakan" @tap="routerGo('/my/coupon/coupon')">查看更多</view>
								<u-icon name="arrow-right" color="#000000" size="11"></u-icon>
							</view>
						</view>
					</view>
					<view style="margin-top: -25%;">
						<scroll-view class="scroll-view_H" scroll-x="true" scroll-left="0" v-if="myCouponList.length > 0">
							<view class="flex">
								<view class="wdq_itemview" v-for="(item,index) in myCouponList" :key="index">
									<!-- <image src="../static/yhqbackgroud.png" class="wdq_itemimage"></image> -->
									<view class="itemview_item">
										<view class="item_moneyview">￥<text>{{item.amount}}</text> </view>
										<view class="item_rightview">
											<view>
												<view class="item_coupName">{{item.couponName}}</view>
												<view class="item_coupEndTime">
													将于{{item.expireTime.replace(/T/g," ")}}到期</view>
												<!-- <view class="item_coupEndTime" v-else> 永久有效</view> -->
											</view>
											<!-- <view class="item_coupBtn" @click="shiyong()">去使用</view> -->
										</view>
									</view>
								</view>
							</view>
						</scroll-view>
						<view style="width: 100%;display: flex;justify-content: center;margin-top: -28%;" v-else>
							<image src="../static/noyhq.png" style="width: 251rpx;height: 178rpx;"></image>
						</view>
					</view>

				</view>
			</view>

			<view class="hd_yhqview">
				<view class="hd_topview">优惠券</view>

				<view class="margin-top">
					<scroll-view class="hdscroll-view_H" scroll-x="true" scroll-left="0" v-if="couponList.length > 0">
						<view class="flex">
							<view class="hdwdq_itemview" v-for="(item,index) in couponList" :key="index">
								<image src="../static/hdyhq1.png" class="hdwdq_itemimage"></image>
								<view class="hditemview_item">
									<view class="hd_itemname">{{item.name}}</view>
									<view class="hditem_moneyview">￥<text>{{item.amount}}</text> </view>
									<view class="hd_itemtext">满{{item.minAmount}}元使用</view>
									<!-- <view class="hd_itemtext" v-else>无门槛使用</view> -->
									<view class="hd_itembtn" @click="saveCoupon(item)" v-if="item.isReceive == false">去领取</view>
									<view class="hd_itembtn" v-if="item.isReceive == true">已领取</view>
								</view>
							</view>
						</view>
					</scroll-view>
					<view style="width: 100%;display: flex;justify-content: center;margin-top: 40rpx;" v-else>
						<image src="../static/noyhq1.png" style="width: 251rpx;height: 178rpx;"></image>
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
				myCouponList: [],
				couponList: []
			};
		},
		onLoad() {
			this.getCouponList()
			this.getMyCouponList()
		},
		methods: {
			getMyCouponList() {
				let data = {
					page: 1,
					limit: 10,
					status: 0,
					userId: uni.getStorageSync('userId')
				}
				this.$Request.postJson('/app/userCoupon/page', data).then(res => {
					if (res.code == 0) {
						this.myCouponList = res.data.records
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			getCouponList() {
				let data = {
					page: 1,
					limit: 999,
					status: 1
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/coupon/page', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.couponList = res.data.records
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			saveCoupon(item) {
				let data = {
					userId: uni.getStorageSync('userId'),
					couponId: item.id
				}
				this.$Request.postJson('/app/userCoupon/receive', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '领取成功',
							icon: 'none',
							duration: 2000
						})
						setTimeout(() => {
							this.getMyCouponList()
						}, 1000)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			routerGo(url) {
				uni.navigateTo({
					url: url
				})
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #F2F2F2;
	}

	.popu_view {
		width: 690rpx;
		height: 420rpx;
		padding: 40rpx 30rpx;

		.popu_viewtitle {
			width: 100%;
			text-align: center;
			font-size: 34rpx;
			font-family: PingFang SC;
			font-weight: bold;
			color: #333333;
		}

		.kami_btn {
			width: 640rpx;
			height: 88rpx;
			background: #2D8FFE;
			border-radius: 44rpx;
			text-align: center;
			line-height: 88rpx;
			font-size: 28rpx;
			font-family: PingFang SC;
			font-weight: bold;
			color: #FFFFFF;
			margin-top: 40rpx;
		}

		.popu_kamiview {
			display: flex;
			align-items: center;
			width: 630rpx;
			height: 100rpx;
			background: #F7F5F5;
			border-radius: 10rpx;
			margin-top: 60rpx;
			padding: 0rpx 20rpx;

			.kamiview_lefttext {
				font-size: 32rpx;
				font-family: PingFang SC;
				font-weight: 500;
				color: #999999;
			}

			.kamiview_righttext {
				width: 480rpx;
				height: 100rpx;
				font-size: 30rpx;
				color: #333333;
			}

		}

		.placeholderclass {
			font-size: 30rpx;
			color: #333333;
		}
	}


	.qb_view {
		width: 686rpx;
		height: 800rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;

		.qbscroll-view_H {
			width: 100%;
			height: 700rpx;
			padding: 30rpx 0rpx;
		}

		.qb_itemview {
			width: 626rpx;
			height: 160rpx;
			background: #FFFFFF;
			border: 1rpx solid #FEE3C0;
			border-radius: 24rpx;
			padding: 20rpx;
			margin-top: 20rpx;
			display: flex;
			align-items: center;

			.qb_btn {
				width: 140rpx;
				height: 60rpx;
				background: linear-gradient(90deg, #71affe 0%, #2D8FFE 100%);
				border-radius: 30rpx;
				text-align: center;
				line-height: 60rpx;
				font-size: 24rpx;
				font-family: PingFang SC;
				font-weight: 500;
				color: #FFFFFF;
				margin-left: 20rpx;
			}

			.qb_itemname {
				width: 200rpx;
				overflow: hidden;
				white-space: nowrap;
				text-overflow: ellipsis;
				font-size: 28rpx;
				font-family: PingFang SC;
				font-weight: bold;
				color: #1A1A1A;
			}

			.qb_money {
				font-size: 24rpx;
				font-family: PingFang SC;
				font-weight: bold;
				color: #F01B1F;
			}

			.qb_oldmoney {
				font-size: 24rpx;
				font-family: PingFang SC;
				font-weight: 500;
				// text-decoration: line-through;
				color: #999999;
				margin-left: 10rpx;
			}

			image {
				width: 195rpx;
				height: 96rpx;
			}
		}
	}

	.hd_topview {
		font-size: 32rpx;
		font-family: PingFang SC;
		font-weight: 800;
		color: #050505;

		text {
			font-size: 24rpx;
			font-family: PingFang SC;
			font-weight: 500;
			color: #999999;
			margin-left: 20rpx;
		}
	}

	.wdq_view {
		width: calc(100% - 64rpx);
		margin: auto;
		height: 130rpx;
		// background: linear-gradient(90deg, #31A1FE 0%, #2589FF 100%);
		background: linear-gradient(90deg, #82bafe 0%, #2D8FFE 100%);
		border-radius: 24rpx;
		margin-top: 30rpx;
	}

	.wdq_itemview:first-child {
		// margin-left: 30rpx !important;
	}

	.wdq_itemview {
		width: 560rpx;
		height: 140rpx;
		margin: 15rpx auto;
		margin-right: 20rpx;
		background-image: url('/my/static/yhqbackgroud.png');
		background-repeat: no-repeat;
		background-size: 100% 100%;

		.wdq_itemimage {
			width: 560rpx;
			height: 140rpx;
		}

		.itemview_item {
			display: flex;
			// position: absolute;
			top: 10rpx;
			width: 560rpx;
			height: 140rpx;
			align-items: center;
			z-index: 99;

			.item_moneyview {
				font-size: 24rpx;
				font-family: PingFang SC;
				font-weight: bold;
				color: #84592B;
				width: 140rpx;
				text-align: center;

				text {
					font-size: 48rpx;
				}
			}

			.item_rightview {
				margin-left: 40rpx;
				display: flex;
				justify-content: space-between;
				width: 360rpx;
				height: 140rpx;
				align-items: center;

				.item_coupName {
					font-size: 28rpx;
					font-family: PingFang SC;
					font-weight: 800;
					color: #1A1A1A;
					width: 200rpx;
					overflow: hidden;
					white-space: nowrap;
					text-overflow: ellipsis;
				}

				.item_coupEndTime {
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: 500;
					color: #999999;
					margin-top: 16rpx;
				}

				.item_coupBtn {
					width: 130rpx;
					height: 50rpx;
					background: linear-gradient(90deg, #ED724B 0%, #FD4136 100%);
					border-radius: 25rpx;
					text-align: center;
					line-height: 50rpx;
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: 500;
					color: #FFFFFF;
				}
			}
		}
	}

	.scroll-view_H {
		white-space: nowrap;
		width: calc(100% - 60rpx);
		// height: 150rpx;
		margin: auto;
		display: flex;
	}

	.wdq_my {
		width: 100%;
		margin: auto;
		height: 240rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		// position: absolute;
		// /* #ifdef H5 */	
		// top: 0rpx;
		// margin-top: 110rpx;
		// /* #endif */
		// /* #ifndef H5 */
		// top: 130rpx;
		// /* #endif */
		// // z-index: 99;
		padding: 30rpx;
		margin-top: -5%;

		.wdq_mytext {
			font-size: 32rpx;
			font-family: PingFang SC;
			font-weight: 800;
			color: #050505;
		}

		.wdq_mychakan {
			font-size: 24rpx;
			font-family: PingFang SC;
			font-weight: 500;
			color: #999999;
			margin-right: 10rpx;
		}

		image {
			width: 11rpx;
			height: 20rpx;
		}
	}

	.popup_pay {
		width: 100%;
		position: relative;
		padding-bottom: 45rpx;
	}

	.pay_btn {
		width: 90%;
		margin: 0 auto;
		text-align: center;
		background: #0278FE;
		height: 80rpx;
		border-radius: 16rpx;
		color: #ffffff;
		line-height: 80rpx;

	}

	.wdq_toptext {
		font-size: 30rpx;
		font-family: PingFang SC;
		font-weight: bold;
		color: #FFFFFF;
		padding: 30rpx;
	}

	.imag_dw {
		position: absolute;
		top: 18rpx;
		left: 15rpx;
		z-index: 99;
		color: #ED724B;
		font-size: 32rpx;
		font-weight: bold;
		letter-spacing: 1rpx;
	}

	.imag_dw text {
		font-size: 24rpx;
	}

	.hd_yhqview {
		width: calc(100% - 60rpx);
		// margin: auto;	
		height: 380rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 40rpx 30rpx;
		padding: 30rpx;

		.hdscroll-view_H {
			white-space: nowrap;
			width: 100%;
			height: 280rpx;
			display: flex;
		}

		.hdwdq_itemview {
			margin-right: 20rpx;
			width: 220rpx;
			height: 260rpx;

			.hdwdq_itemimage {
				width: 220rpx;
				height: 260rpx;
			}

			.hditemview_item {
				position: absolute;
				top: 0rpx;
				width: 220rpx;
				height: 260rpx;
				z-index: 99;
				text-align: center;
				padding: 20rpx 0rpx;
				justify-content: center;

				.hd_itemname {
					font-size: 28rpx;
					font-family: PingFang SC;
					font-weight: bold;
					color: #1A1A1A;
					width: calc(100% - 40rpx);
					margin: auto;
					overflow: hidden;
					text-overflow: ellipsis;
					white-space: nowrap;
				}

				.hd_itemtext {
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: 500;
					color: #999999;
				}

				.hd_itembtn {
					width: 130rpx;
					height: 50rpx;
					background: #FEFAEF;
					border-radius: 25rpx;
					margin-top: 30rpx;
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: bold;
					color: #F90C14;
					text-align: center;
					line-height: 50rpx;
					margin-left: 44rpx;
				}

				.hditem_moneyview {
					font-size: 24rpx;
					font-family: PingFang SC;
					font-weight: bold;
					color: #F01B1F;
					width: 220rpx;
					text-align: center;
					margin: 8rpx 0rpx;

					text {
						font-size: 40rpx;
					}
				}
			}
		}
	}
</style>