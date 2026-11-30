<template>
	<view style="padding-bottom: 40rpx;">
		<view class="list">
			<view class="list-box">
				<u-collapse accordion :border="false">
					<u-collapse-item v-for="(item,index) in list" :key="index" :title="item.title" :border="false">
						<text style="color: #999999;" class="u-collapse-content">
							{{item.content}}
						</text>
					</u-collapse-item>
				</u-collapse>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				list: [],
				page: 1,
				limit: 10,
				totalPage: 0
			};
		},
		onLoad() {
			this.getCarUsagePolicy()
		},
		methods: {
			getCarUsagePolicy() {
				let data = {
					page: this.page,
					limit: this.limit
				}
				uni.showLoading({
					title: "加载中..."
				})
				this.$Request.postJson('/app/carUsagePolicy/page', data).then(res => {
					if (res.code === 0) {
						this.totalPage = res.data.totalPage
						if (this.page == 1) {
							this.list = res.data.records
						} else {
							this.list = [...this.list, ...res.data.records]
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.stopPullDownRefresh();
					uni.hideLoading();
				});
			},
		}
	}
</script>

<style lang="scss">
	page {
	}

	.list {
		width: 100%;
		height: auto;
		background-color: #ffffff;

		.list-box {
			width: 100%;
			height: 100%;
		}
	}
</style>