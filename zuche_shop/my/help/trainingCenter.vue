<template>
	<view class="page">
		<view class="help-content" v-html="content"></view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				content: ''
			}
		},
		onLoad(e) {
			if (e.helpWordId) {
				this.taskData(e.helpWordId)
			}
			if (e.title) {
				uni.setNavigationBarTitle({ title: e.title })
			}
		},
		methods: {
			taskData(id) {
				this.$Request.postJson('/app/help/article/info', { id }).then(res => {
					if (res.code == 0) {
						this.content = res.data.content || ''
					}
				})
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #FFFFFF;
	}

	.page {
		min-height: 100vh;
		padding: 32rpx;
		box-sizing: border-box;
		background: #FFFFFF;
	}

	.help-content {
		font-size: 28rpx;
		line-height: 1.8;
		color: #333333;
		word-break: break-all;
	}
</style>
