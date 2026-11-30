<template>
	<view>
		<view style="line-height: 26px;padding: 32upx;" class="home1">
			<view style="font-size: 28upx;" v-html="content"></view>
		</view>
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
			this.$Request.postJson("/app/config/info", {
				key: 'invoice_instructions'
			}).then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.content = res.data.value;
					}
				}
			});
		},
		methods: {

		}
	}
</script>


<style lang="scss">
	page {
		background: #FFFFFF;
	}
</style>