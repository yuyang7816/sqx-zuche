<template>
	<view style="text-align: left;padding-bottom: 10rpx;">
		<view v-for="(item, index) in list" :key="index" class="item">
			<view>
				<!-- 状态 0待转账 1成功 -1退款 -->
				<view style="margin-bottom: 8upx;display: flex;justify-content: space-between;">
					<view class="flex align-center">
						<text style="margin-bottom: 8upx" :style="item.state!= -1?'color: #557EFD':'color: #e10a07'"
							v-if="item.classify==2||item.classify==3"> 微信</text>
						<text style="margin-bottom: 8upx;color: #557EFD" v-if="item.state==1"> 提现成功</text>
						<text style="margin-bottom: 8upx;color: #557EFD" v-if="item.state==0"> 提现中</text>
						<text style="margin-bottom: 8upx;color: #e10a07" v-if="item.state== -1"> 提现失败</text>
					</view>
					<text style="color: #ecd4b4;font-size: 32upx;font-weight: 600"> ￥{{item.money}}</text>
				</view>
				<view style="color: #999999;font-size: 28upx;">
					<view style="margin-bottom: 8upx" class="text-cut" v-if="item.classify==1">
						支付宝账号：{{item.zhifubao}}
					</view>
					<view style="margin-bottom: 8upx" v-if="item.classify==1"> 支付宝姓名：{{item.zhifubaoName}}
					</view>
					<view style="margin-bottom: 8upx"> 提现时间：{{item.createAt}}</view>
					<view style="margin-bottom: 8upx" v-if="item.state==1">成功时间 {{item.outAt}}</view>
					<!-- <view style="margin-bottom: 8upx">
						手续费{{item.rate||'0'}}元,实际到账{{Number(item.money) - Number(item.rate)||'0'}}元
					</view> -->
					<view style="margin-bottom: 8upx;color: #e10a07" v-if="item.state== -1">{{item.reason}}</view>
				</view>

			</view>
		</view>
		<empty v-if="list.length === 0" contont="暂无提现记录"></empty>
	</view>
</template>

<script>
	import empty from '@/components/empty/empty.vue';
	export default {
		components: {
			empty
		},
		data() {
			return {
				list: [],
				//分页
				page: 1,
				pages: 1,
				limit: 10,
			};
		},
		onLoad() {
			this.getList()
		},
		methods: {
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
			getList() {
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId'),
					type: 2
				}
				uni.showLoading({
					title: "加载中..."
				})
				this.$Request.getT('/app/cash/selectPayDetails', data).then(res => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					if (res.code == 0) {
						this.pages = res.data.totalPage
						if (this.page === 1) {
							this.list = res.data.list
						} else {
							this.list = this.list.concat(res.data.list)
						}
					}
				})
			},
			goNav(url) {
				uni.navigateTo({
					url: url
				})
			},
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getList();
		},
		onReachBottom() {
			if (this.page < this.pages) {
				this.page += 1;
				this.getList();
			}
		}
	}
</script>

<style lang='scss'>
	page {
		background: #F5F5F5;
	}

	.item {
		background: #FFFFFF;
		padding: 32rpx;
		margin: 32rpx;
		font-size: 28rpx;
		/* box-shadow: 7px 9px 34px rgba(0, 0, 0, 0.1); */
		border-radius: 16rpx;
	}
</style>