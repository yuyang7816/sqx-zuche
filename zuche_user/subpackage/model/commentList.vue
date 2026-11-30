<template>
	<view class="padding-bottom-xl">
		<view class="list_Box" v-for="item,index in list">
			<view class="flex align-center justify-between">
				<view class="flex align-center ">
					<image :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"
						style="width: 50rpx;height: 50rpx;border-radius: 50%;margin-right: 15rpx;"></image>
					<view class="f28">{{item.userName||'匿名'}}</view>
				</view>
				<view class="">
					<u-rate count="5" v-model="value" inactive-color="#CCCCCC" inactiveIcon="star-fill" size="14"
						readonly></u-rate>
				</view>
			</view>
			<view class="f28 margin-top">{{item.evaluateMessage||'暂无'}}</view>
			<view class="margin-top">
				<view class="flex align-center flex-wrap" v-if="item.evaluateImg">
					<image :src="img" mode="aspectFill" class="imageList" v-for="img,imgIndex in item.evaluateImg.split(',')"
						@click="previewImage(item.evaluateImg.split(','),imgIndex)"></image>
				</view>
			</view>
			<view class="f28 margin-top-xs c66">2020-9-19</view>
		</view>
		<!-- 加载更多 -->
		<u-loadmore v-if="list.length>=4" :status="status" />
		<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="list.length==0"
			text="暂无评价" mode="order">
		</u-empty>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				value: 4,
				shopId: '',
				page: 1,
				limit: 10,
				status: 'loadmore',
				totalPages: 0,
				list: []
			}
		},
		onLoad(option) {
			if (option.shopId) {
				this.shopId = option.shopId
				this.getList()
			}
		},
		methods: {
			getList() {
				let data = {
					page: this.page,
					limit: this.limit,
					shopId: this.shopId
				}
				uni.showLoading({
					title: "加载中..."
				})
				this.$Request.get('/app/shop/getEvaluateList', data).then(res => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					if (res.code == 0) {
						this.totalPages = res.data.pages
						if (this.page < this.totalPages) {
							this.status = 'loadmore'
						} else {
							this.status = 'nomore'
						}
						if (this.page == 1) {
							this.list = res.data.records
						} else {
							this.list = this.list.concat(...res.data.records)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 图片预览
			previewImage(urls, index) {
				uni.previewImage({
					urls: urls,
					current: index,
					success: function() {},
					complete: function() {},
				});
			},
			goNav(url) {
				uni.navigateTo({
					url
				})
			}
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getList();
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getList();
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #f5f5f5;
	}

	.imageList {
		width: 145rpx;
		height: 145rpx;
		border-radius: 12rpx;
		margin-right: 15rpx;
		margin-bottom: 15rpx;
	}

	.imageList:nth-child(4n) {
		margin-right: 0 !important;
	}

	.list_Box {
		background-color: #FFFFFF;
		border-radius: 12rpx;
		width: calc(100% - 60rpx);
		margin: auto;
		padding: 30rpx;
		margin-top: 30rpx;
	}
</style>