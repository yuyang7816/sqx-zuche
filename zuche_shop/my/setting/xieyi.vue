<template>
	<view style="line-height: 26px;padding: 32upx;" class="home1">
		<view style="font-size: 28upx;" v-html="content"></view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				content: ''
			}
		},
		onLoad(option) {
			this.getGuize(option.key);
			uni.setNavigationBarTitle({
				title: option.title
			})
		},
		methods: {
			getGuize(key) {
				this.$Request.postJson('/app/config/info', {
					key: key
				}).then(res => {
					if (res.code == 0 && res.data.value) {
						this.content = res.data.value
					}
				});
			}
		}
	}
</script>

<style>
	page {
		background: #FFFFFF;
	}
</style>