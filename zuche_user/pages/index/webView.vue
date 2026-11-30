<template>
	<view class="webview-page">
		<web-view v-if="url" :src="url"></web-view>
		<view v-else class="empty">
			<text>链接无效</text>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				url: ''
			}
		},
		onLoad(options) {
			if (options && options.url) {
				try {
					this.url = decodeURIComponent(options.url)
				} catch (e) {
					this.url = options.url
				}
			}
			if (options && options.title) {
				uni.setNavigationBarTitle({
					title: decodeURIComponent(options.title)
				})
			}
		}
	}
</script>

<style scoped>
	.webview-page {
		width: 100%;
		height: 100vh;
	}

	.empty {
		padding: 120rpx;
		text-align: center;
		color: #999;
		font-size: 28rpx;
	}
</style>
