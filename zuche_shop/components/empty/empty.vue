<template>
	<view style="padding-top: 200rpx;">
		<u-empty :mode="image" :text="contont">
		</u-empty>
	</view>
</template>

<script>
	export default {
		props: {
			//内容
			contont: {
				type: String,
				default: '暂无数据'
			},
			//图片
			image: {
				type: String,
				default: 'list'
			}
		}
	}
</script>

<style lang="scss">

</style>