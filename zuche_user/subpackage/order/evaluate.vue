<template>
	<view class="">
		<view style="margin-top: 20rpx;">
			<view class="margin-tb f28 margin-left">评价</view>
			<u-textarea v-model="content" placeholder="请输入评价内容" class="plInput" autoHeight :maxlength="-1" border="none"
				maxlength="-1" :height="150"></u-textarea>
			<view class="margin-left margin-tb-sm flex align-center f28">
				订单评分<u-rate active-color="#FA3534" inactive-color="#b2b2b2" gutter="15" @change="changeStart"
					v-model="starNum"></u-rate>
			</view>
			<view class="padding" style="padding-top: 0;">
				<view class="flex align-center flex-wrap margin-bottom">
					<view class="flex align-center" v-if="contentImg.length > 0">
						<view style="	position: relative;">
							<image :src="item" mode="aspectFill" class="image" v-for="(item,index) in contentImg" :key="index">
							</image>
							<view style="z-index: 9;position: absolute;top: -10rpx;right: -10rpx;" @click="delImg(index)">
								<u-icon name="close-circle-fill" color="#4CB6FF" size="40rpx"></u-icon>
							</view>
						</view>
					</view>
					<view class="addimage" @click="chooseImages" v-if="contentImg.length <= 8">
						<image src="/static/images/my/addimage.png" mode="" style="width: 54rpx;height: 47rpx;margin-top: 40rpx;">
						</image>
						<view class="f20">添加图片</view>
					</view>
				</view>
			</view>
			<view class="fbBtn" @click="saveCommen">提交</view>
		</view>
	</view>
</template>


<script>
	import config from '@/common/config.js';
	export default {
		data() {
			return {
				// 发布评论内容
				content: '',
				// 发布评论图片
				contentImg: [],
				// 订单ID
				orderId: '',
				// 星级
				starNum: 5,
				shopId: ''
			}
		},
		onLoad(option) {
			if (option.orderId) {
				this.orderId = option.orderId
			}
			if (option.shopId) {
				this.shopId = option.shopId
			}
		},
		methods: {
			// 发布评价
			saveCommen() {

				//发送反馈
				let images = '';

				if (!this.content) {
					uni.showToast({
						icon: 'none',
						title: '请输入评价内容'
					});
					return;
				}
				// if (this.$queue.getChatSearchKeys(this.content)) {
				// 	uni.showToast({
				// 		title: '输入内容带有非法关键字请重新输入',
				// 		mask: false,
				// 		duration: 1500,
				// 		icon: "none"
				// 	});

				// 	return;
				// }
				if (this.contentImg.length == 0) {
					uni.hideLoading();
					this.$queue.showToast('请添加图片!');
					return;
				} else {
					for (var i = 0; i < this.contentImg.length; i++) {
						if (i === 0) {
							images = this.contentImg[i];
						} else {
							images = images + ',' + this.contentImg[i];
						}
					}
				}
				this.$queue.showLoading('加载中...');
				let data = {
					userId: uni.getStorageSync('userId'), //用户id
					shopId: this.shopId,
					satisfactionFlag: this.starNum,
					evaluateMessage: this.content,
					evaluateImg: images, //评价图片
					orderId:this.orderId
				}
				uni.showLoading({
					title: '评价中...'
				})
				this.$Request.postT('/app/evaluate/appEvaluate', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '评价成功'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 500)
						} else {
							uni.showToast({
								title: '评价失败',
								icon: 'none'
							})
						}
					})
			},
			// 评分
			changeStart(e) {
				this.starNum = e
				console.log(e, "eeeeeeeeeeee")
			},
			// 删除
			delImg(index) {
				this.contentImg.splice(index, 1);
			},
			chooseImages() {
				let that = this;
				uni.chooseImage({
					count: 9,
					sourceType: ['album', 'camera'],
					success: res => {
						console.log(res.tempFilePaths, "res.tempFilePaths")
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.showLoading({
								title: "上传中..."
							})
							uni.uploadFile({ // 上传接口
								url: config.UPLOADHOST + '/file/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									uni.hideLoading()
									let isImagegs = '';
									let url = JSON.parse(uploadFileRes.data).data;
									if (url.path) {
										isImagegs = that.isImage(url.path);
										if (isImagegs == false) {
											uni.showToast({
												title: '不支持上传当前图片格式',
												icon: 'none'
											})
										} else {
											that.contentImg.push(url.path)
										}
									}
								}
							});
						}
					}
				})
			},
			isImage(url) {
				return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') || url
					.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith('.GIF');
			},
			routeGo(url) {
				uni.navigateTo({
					url: url
				})
			}
		}
	}
</script>


<style lang="scss" scoped>
	page {
		background-color: #FFFFFF;
	}

	.fbBtn {
		width: calc(100% - 60rpx);
		margin: auto;
		height: 75rpx;
		border-radius: 12rpx;
		line-height: 75rpx;
		text-align: center;
		background-color: #2D8FFE;
		color: #FFFFFF;
		margin-bottom: 50rpx;
	}

	.image {
		width: 170rpx;
		height: 170rpx;
		margin-right: 10rpx;
	}

	.image:nth-child(4n) {
		margin-right: 0 !important;
	}

	.plInput {
		background-color: #EAF0F8;
		padding: 20rpx;
		border-radius: 8rpx;
		width: calc(100% - 60rpx);
		margin: auto;
		font-size: 28rpx;
		min-height: 150rpx;
	}

	::v-deep .uni-textarea-wrapper {
		min-height: 150rpx !important;
	}

	.addimage {
		border-radius: 12rpx;
		background-color: #F5F5F5;
		width: 170rpx;
		height: 170rpx;
		text-align: center;
		overflow: hidden;
	}
</style>