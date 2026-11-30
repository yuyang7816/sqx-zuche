<template>
	<view>
		<view style="text-align: left;padding-bottom: 10rpx;">
			<view v-for="(item, index) in list" :key="index" class="item">
				<view>
					<view style="color: #999999;font-size: 28upx;">
						<view class="flex align-center" style="margin-bottom: 8upx">
							{{item.title}}
						</view>
						<!-- <view style="margin-bottom: 8upx">{{item.description}}</view> -->
						<view style="margin-bottom: 8upx"> 创建时间：{{item.createTime}}</view>
						<view style="margin-bottom: 8upx;text-align: right;">
							<text v-if="item.direction == 1" class="text-olive" style="font-size: 32upx;font-weight: 600"><text
									class="text-olive">+</text>{{item.amount}}元</text>
							<text v-if="item.direction == 2" class="text-red" style="font-size: 32upx;font-weight: 600"><text
									class="text-red">-</text>{{item.amount}}元</text>
						</view>
					</view>
				</view>
			</view>
			<empty v-if="list.length == 0" contont="暂无明细"></empty>
		</view>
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
				this.$Request.postJson('/app/userWalletTransaction/page', data).then(res => {
					if (res.code === 0) {
						this.pages = res.data.totalPage
						if (this.page == 1) {
							this.list = res.data.records
						} else {
							this.list = [...this.list, ...res.data.records]
						}
					}
					uni.stopPullDownRefresh();
					uni.hideLoading();
				});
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

<style lang="less">
	page {
		background: #FFFFFF;
	}

	.tui-tab-item-title {
		// color: #ffffff;
		font-size: 30rpx;
		height: 80rpx;
		line-height: 80rpx;
		flex-wrap: nowrap;
		white-space: nowrap;
	}

	.tui-tab-item-title-active {
		border-bottom: 1px solid #53D8A4;
		color: #53D8A4;
		font-size: 32upx;
		font-weight: bold;
		border-bottom-width: 6upx;
		text-align: center;
	}

	.item {
		background: #FFFFFF;
		padding: 32rpx;
		margin: 32rpx;
		font-size: 28rpx;
		box-shadow: 7px 9px 34px rgba(0, 0, 0, 0.1);
		border-radius: 16upx;
	}

	.text-olive {
		color: #70c541;
	}

	.text-red {
		color: #ff0000;
	}
</style>