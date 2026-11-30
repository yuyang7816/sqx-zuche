<template>
	<view>
		<view style="text-align: left;padding-bottom: 10rpx;" v-if="list.length > 0">
			<view v-for="(item, index) in list" :key="index" class="item">
				<view>
					<view style="color: #999999;font-size: 28upx;">
						<view class="flex align-center" style="margin-bottom: 8upx" @click.stop="copyClick(item.description)">
							{{item.title || ''}},{{item.description}}
							<!-- <u-icon name="order" color="#999999" size="22"></u-icon> -->
						</view>
						<view style="margin-bottom: 8upx"> 创建时间：{{item.createTime || ''}}</view>
						<view style="margin-bottom: 8upx;text-align: right;">
							<text v-if="item.direction == 1" class="text-olive" style="font-size: 32upx;font-weight: 600"><text
									class="text-olive">+</text>{{item.amount || '0'}}元</text>
							<text v-if="item.direction == 2" class="text-red" style="font-size: 32upx;font-weight: 600"><text
									class="text-red">-</text>{{item.amount || '0'}}元</text>
						</view>
					</view>
				</view>
			</view>
		</view>
		<!-- <empty v-if="list.length == 0" contont="暂无明细"></empty> -->
		<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" text="暂无明细"
			v-if="list.length==0" mode="order">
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
			}
		},
		onLoad(e) {
			this.getList();
		},
		methods: {
			copyClick(content) {
				uni.setClipboardData({
					data: content,
					success: r => {
						this.$queue.showToast('复制成功');
					}
				});
			},
			goNav(url) {
				uni.navigateTo({
					url
				})
			},
			getList() {
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId'),
					type: 1
				}
				uni.showLoading({
					title: '加载中...'
				})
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
			}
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
		},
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
		border-bottom: 1px solid #557EFD;
		color: #557EFD;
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
</style>