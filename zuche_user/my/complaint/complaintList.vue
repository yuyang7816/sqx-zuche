<template>
	<view style="padding-bottom: 30rpx;">
		<view style="margin-top: 30rpx;">
			<!-- 订单列表 -->
			<view class="orderList flex align-center justify-center" @click="goNav(item)" v-for="(item,index) in orderList"
				:key="index">
				<view class="orderList-box">
					<view class="flex align-center padding-lr padding-top padding-bottom-xs">
						<view class="">问题类型：</view>
						<view class="">{{item.illegal||''}}</view>
					</view>
					<view class="flex align-center padding-lr padding-bottom-xs">
						<view class="">投诉说明：</view>
						<view class="">{{item.wrongExplain||''}}</view>
					</view>
					<view class="orderList-box-title flex align-center justify-between">
						<!-- <view class="orderList-box-title-r" v-if="item.type==1">
							待审核
						</view>
						<view class="orderList-box-title-r" v-if="item.type==2">
							已通过
						</view>
						<view class="orderList-box-title-r" v-if="item.type==3">
							已驳回
						</view> -->
						<view class="orderList-box-title-l">
							{{item.complaintTime}}
						</view>
					</view>
				</view>
			</view>
			<!-- 加载更多 -->
			<u-loadmore v-if="orderList.length>=4" :status="status" />
			<u-empty text="数据为空" style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);"
				v-if="orderList.length==0" mode="order">
			</u-empty>
		</view>

	</view>
</template>

<script>
	export default {
		data() {
			return {
				status: 'loadmore', //loading / nomore
				activeStyle: {
					color: '#2D8FFE'
				},
				list: [{
					name: '全部',
					id: ''
				}, {
					name: '待审核',
					id: 1
				}, {
					name: '已通过',
					id: 2
				}, {
					name: '已驳回',
					id: 3
				}],
				current: 0,
				orderList: [],
				page: 1,
				status: 'loadmore',
				totalPages: 1,
				limit: 10,
				// orderList: []
			}
		},
		onLoad(option) {
			if (option.index) {
				this.current = parseInt(option.index)
			} else {
				this.current = 0
			}
			this.getOrderList()
		},
		onShow() {

		},
		methods: {
			// 获取投诉列表
			getOrderList() {
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId'),
				}
				this.$Request.get('/app/complaint/getUserComplaint', data).then(res => {
					if (res.code == 0) {
						this.totalPages = res.data.pages;
						if (this.page < this.totalPages) {
							this.status = 'loadmore';
						} else {
							this.status = 'nomore';
						}
						if (this.page === 1) {
							this.orderList = res.data.records
						} else {
							this.orderList = this.orderList.concat(res.data.records)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			//去详情
			goNav(item) {
				uni.navigateTo({
					url: '/my/complaint/complaintDetail?complaintId=' + item.complaintId
				})
			},
			orderStatusText(val) {
				switch (val) {
					case 1:
						return '待审核';
					case 2:
						return '已通过';
					case 3:
						return '已驳回';
				}
			}
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getOrderList();
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getOrderList();
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #edf0f7;
	}

	.topBox {
		position: fixed;
		top: 0;
		background-color: #FFFFFF;
		width: 100%;
	}

	.orderList {
		width: 100%;
		height: auto;
		margin-bottom: 20rpx;

		.orderList-box {
			width: 690rpx;
			height: 100%;
			border-radius: 24rpx;
			background-color: #ffffff;
		}

		.orderList-box-title {
			width: 100%;
			// height: 76rpx;
			font-size: 28rpx;
			padding: 0rpx 30rpx 20rpx 30rpx;
		}

		.orderList-box-title-l {
			color: #666666;
			font-weight: 500;
		}

		.orderList-box-title-r {
			color: #2D8FFE;

			// font-weight: bold;
		}

		.orderList-box-info {
			width: 100%;
			padding: 20rpx 30rpx 0rpx 30rpx;
			// border: 1px solid #E6E6E6;
		}

		.orderList-box-info-t,
		.orderList-box-info-c,
		.orderList-box-info-b {
			width: 100%;
		}

		.orderList-box-info-t-l {
			width: 72rpx;
			height: 38rpx;
			color: #2D8FFE;
			font-size: 26rpx;
			background-color: #C0DEFF;
			border-radius: 4rpx;
		}

		.orderList-box-info-t-r {
			width: calc(100% - 120rpx);
			font-size: 28rpx;
			white-space: nowrap;
			overflow: hidden;
			text-overflow: ellipsis;

		}

		.orderList-box-info-c {
			margin: 20rpx 0;
		}

		.orderList-box-info-c-l {
			font-weight: 500;
			font-size: 26rpx;
		}

		.orderList-box-info-c-r {
			width: calc(100% - 92rpx);
			font-size: 28rpx;
			font-weight: 500;
			white-space: nowrap;
			overflow: hidden;
			text-overflow: ellipsis;

		}

		.orderList-box-info-b-l {
			width: 72rpx;
			height: 38rpx;
			color: #666666;
			font-size: 26rpx;
			background-color: #E9E9E9;
			border-radius: 4rpx;
		}

		.orderList-box-info-b-r {
			width: calc(100% - 92rpx);
			font-size: 28rpx;
			font-weight: 500;
			white-space: nowrap;
			overflow: hidden;
			text-overflow: ellipsis;

		}

		.orderList-box-btn {
			width: 100%;
			height: 106rpx;
			padding: 0 30rpx;
		}

		.orderList-box-btn-l {
			color: #FF4B36;
			font-size: 38rpx;
			font-weight: 800;

			text {
				font-size: 26rpx;

			}
		}

		.orderList-box-btn-rx {
			width: 150rpx;
			height: 60rpx;
			background-color: #2D8FFE;
			border-radius: 16rpx;
			color: #FFFFFF;
			font-size: 24rpx;
			margin-left: 10rpx;
		}

		.orderList-box-btn-rq {
			width: 150rpx;
			height: 60rpx;
			border-radius: 16rpx;
			color: #666666;
			font-size: 24rpx;
			border: 1px solid #666666;
		}
	}
</style>