<template>
	<view class="page">
		<view class="content" v-html="content"></view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				content: ''
			}
		},
		onLoad() {
			this.getGuize('sys_about_me')
		},
		methods: {
			getGuize(key) {
				this.$Request.postJson('/app/config/info', { key }).then(res => {
					if (res.code == 0 && res.data && res.data.value) {
						this.content = res.data.value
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

	.content {
		font-size: 28rpx;
		line-height: 1.8;
		color: #333333;
		word-break: break-all;
	}
</style>
