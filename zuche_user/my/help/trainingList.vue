<!-- 帮助反馈页面 -->
<template>
	<view>
		<!-- <view class="bg-list">
			<view v-for="(item,index) in helpClassifyList" :key="index" :title="item.name" class="list-title padding-bottom">
				<view class="flex align-center justify-between" @click.stop="openList(item,index)">
					<view class="text-title">{{item.name}}</view>
					<view @click.stop="openList(item,index)">
						<image src="/my/static/up.png" style="width: 21rpx;height: 15rpx;" v-if="item.parentShow == true">
						</image>
						<image src="/my/static/dowm.png" style="width: 21rpx;height: 15rpx;" v-else>
						</image>
					</view>
				</view>
				<view class="list-question" hover-class="hover" @click="onClick(SonList)" v-if="item.parentShow == true">
					<view class="text-item">{{SonList.title}}</view>
				</view>
			</view>
		</view> -->
		<u-collapse @change="openList" :border="false">
			<u-collapse-item v-for="(item,index) in helpClassifyList" :key="index" :title="item.name" :border="false">
				<view class="u-collapse-content" @click="onClick(son)" v-for="(son,indexSon) in item.articleList"
					:key="indexSon">{{son.title}}</view>
			</u-collapse-item>
		</u-collapse>
		<view class="bg-box">
			<view class="bg-white-box">
				<image src="/my/static/icon-letter.png" class="image"></image>
				<view class="text-feedback" hover-class="hover" @click="Changekefu">联系客服</view>

				<view class="vertical-line"></view>

				<image src="/my/static/icon-edit.png" class="image"></image>
				<view class="text-feedback" hover-class="hover" @click="toFeedback">我要反馈</view>
			</view>

		</view>
	</view>
</template>
<script>
	export default {
		data() {
			return {
				helpClassifyList: [],
				content: '',
				SonList: [],
				sonInfo: {},
				parentShow: 0
			}
		},
		onLoad(e) {
			this.taskData();
		},
		methods: {
			// 获取任务数据
			taskData(e) {
				this.$Request.getT('/app/help/category/list').then(res => {
					if (res.code == 0) {
						this.helpClassifyList = res.data;
						this.helpClassifyList.map(item => {
							item.parentId = 1
							item.parentShow = false
						})
					}
				});
			},
			getSonList() {
				let data = {
					id: this.sonInfo.id
				}
				this.$Request.postJson('/app/help/article/info', data).then(res => {
					if (res.code == 0) {
						this.SonList = res.data;
					}
				})
			},
			openList(e) {
				console.log(e, "eeeeeeeeee")
				e.map(item => {
					if (item.status == 'open') {
						this.sonInfo = this.helpClassifyList[item.name]
						this.getSonList()
					}
				})
				// this.sonInfo = item
				// this.getSonList()
			},
			onClick(item) {
				console.log(item, "dddddddddd")
				uni.navigateTo({
					url: '/my/help/trainingCenter?title=' + item.title + '&helpWordId=' + item.id,
				})
			},
			Changekefu() {
				let SelKeFu = uni.getStorageSync('SelKeFu')
				if (SelKeFu + '' == '1') { //手机号
					uni.makePhoneCall({
						phoneNumber: uni.getStorageSync('kefuPhone')
					});
				} else if (SelKeFu + '' == '2') { //企业微信
					// #ifdef MP-WEIXIN
					wx.openCustomerServiceChat({
						extInfo: {
							url: uni.getStorageSync('kefu')
						},
						corpId: uni.getStorageSync('kefuAppId'),
						success(res) {}
					})
					// #endif
					// #ifdef H5
					window.location.href = uni.getStorageSync('kefu')
					// #endif
					// #ifdef APP
					let kefu = uni.getStorageSync('kefu')
					console.log(kefu)
					plus.runtime.openURL(kefu, function(res) {});
					// #endif
				} else { //客服二维码页面
					uni.navigateTo({
						url: '/my/setting/customer'
					})
				}
			},
			//反馈
			toFeedback() {
				if (uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/my/feedback/index'
					});
				} else {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								console.log('用户点击确定');
								uni.navigateTo({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
				}
			}

		}
	}
</script>


<style lang="scss" scoped>
	page {
		background-color: #FFFFFF;
		height: 100%;
	}

	.u-collapse-content {
		padding-bottom: 30rpx;
	}

	::v-deep .u-collapse-item__content__text {
		min-height: 60rpx !important;
	}


	.bg-box {
		background-color: #FFFFFF;
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
	}

	.bg-list {
		margin-bottom: 100rpx;
		background-color: #FFFFFF;
		padding: 30rpx
	}

	.bg-white-box {
		background-color: #F7F7F7;
		margin: 30rpx;
		display: flex;
		flex-direction: row;
		justify-content: center;
		align-items: center;
		padding: 10rpx;
		border-radius: 20rpx;
		color: #000;
		font-size: 32rpx;
	}

	.vertical-line {
		height: 20rpx;
		background-color: #cecece;
		width: 2rpx;
		margin-left: 30rpx;
		margin-right: 30rpx;
	}

	.line {
		width: 100%;
		height: 1rpx;
		background-color: #d3d3d3;
	}



	.text-title {
		color: #000;
		font-size: 32rpx;
		font-weight: bold;
	}

	.text-item {
		color: #999999;
		font-size: 28rpx;
		padding: 24rpx 0rpx;
	}

	.list-title {
		margin-bottom: 30rpx;
	}

	.list-question {
		color: #000;
		font-size: 28rpx;
	}

	.hover {
		background-color: #ffffff;
		opacity: 0.6;
	}

	.image {
		width: 40rpx;
		height: 40rpx;
		margin-left: 20rpx;
	}

	.text-feedback {
		padding: 20rpx;
		/* color: #000000; */
	}

	.text-top {
		margin: 30rpx;
		color: #000;
		font-size: 34rpx;
	}
</style>