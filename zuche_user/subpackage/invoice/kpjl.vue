<template>
	<view>
		<view class="fpList" v-for="(item,index) in list" :key="index">
			<view class="fpList_Top" :style="item.status==3?'color:red;':'color:green;'">
				{{item.status==1?'处理中':(item.status==2?'开票完成':'开票失败')}}
				<text style="color: black;">{{item.amount}}元</text>
			</view>
			<view class="fpList_tits">发票抬头：{{item.title}}</view>
			<view class="fpList_tits">纳税人识别号：{{item.creditCode}}</view>
			<view class="fpList_tits">发票金额：{{item.amount}} </view>
			<view class="fpList_tits">开户行：{{item.openBank}}</view>
			<view class="fpList_tits">银行卡号：{{item.bankNumber}}</view>
			<view class="fpList_tits">开户手机号：{{item.phone}}</view>
			<view class="fpList_tits">开票内容：{{item.content}}</view>
			<view class="fpList_tits">接收邮箱：{{item.receiveEmail}}</view>
			<view class="fpList_tits">接收手机号：{{item.receivePhone}}</view>
			<view class="fpList_titsTime">{{item.createTime}}</view>
		</view>
		<!-- 加载数据 -->
		<u-loadmore :status="status" v-if="list.length>0" />
		<!-- 暂无数据 -->
		<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="list.length==0"
			text="数据为空" mode="order">
		</u-empty>

	</view>
</template>

<script>
	export default {
		data() {
			return {
				list: [],
				page: 1,
				pages: 1,
				limit: 10,
				//加载状态
				status: 'loadmore',
			}
		},
		onLoad(e) {},
		onShow() {
			this.page = 1
			this.getlist();
		},
		methods: {
			goNav(url) {
				uni.navigateTo({
					url
				})
			},
			//订单数据
			getlist() {
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId')
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson("/app/invoice/page", data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.pages = res.data.pages
						if (this.page < this.pages) {
							this.status = 'loadmore';
						} else {
							this.status = 'nomore';
						}
						if (this.page === 1) {
							this.list = res.data.records
						} else {
							this.list = this.list.concat(res.data.records)
						}
						this.status = 'nomore';
					}
					this.status = 'nomore';
					uni.stopPullDownRefresh();
				});
			}
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getOrderList();
		},
		onReachBottom() {
			if (this.page < this.pages) {
				this.page += 1
				this.status = 'loading';
				this.getOrderList();
			}
		}
	}
</script>


<style lang="scss">
	page {
		background-color: #f5f5f5;
	}

	.fpList {
		margin: 20rpx 30rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		padding: 30rpx;

		.fpList_Top {
			display: flex;
			align-items: center;
			justify-content: space-between;
			font-weight: bold;
			font-size: 30rpx;
			margin-bottom: 20rpx;
		}


		.fpList_tits {
			color: #999999;
			margin-top: 10rpx;
		}

		.fpList_titsTime {
			color: #999999;
			margin-top: 10rpx;
			display: flex;
			align-items: center;
			justify-content: flex-end;
		}
	}
</style>