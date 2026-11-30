<template>
	<view>
		<view class="info flex align-center justify-center">
			<view class="info-box">
				<view class="info-box-top">
					<view class="info-box-top-title">
						问题类型
					</view>
					<view class="info-box-top-type">
						{{complaintInfo.illegal||''}}
					</view>
				</view>
				<view class="info-box-bom">
					<view class="info-box-bom-title">
						投诉说明
					</view>
					<view class="info-box-bom-txt">{{complaintInfo.wrongExplain||''}}</view>
				</view>
			</view>
		</view>
		<!-- 上传图片 -->
		<view class="img flex align-center justify-center">
			<view class="img-box">
				<view class="img-box-title">
					举证图片
				</view>
				<view class="img-box-uploud flex align-center  flex-wrap">
					<view v-for="(item,index) in complaintInfo.complaintImg.split(',')" :key="index" class="img-box-uploud-item">
						<image :src="item" mode="aspectFill"></image>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				typeContent: '',
				show: false,
				imgs: [1, 1, 1, 1, 1],
				content: '',

				complaintInfo: {},
				complaintId: ''
			};
		},
		onLoad(option) {
			if (option.complaintId) {
				this.complaintId = option.complaintId
				this.getComplaintDetail()
			}
		},
		methods: {
			getComplaintDetail() {
				let data = {
					complaintId: this.complaintId,
					userId: uni.getStorageSync('userId')
				}
				this.$Request.get('/app/complaint/findComplaint', data).then(res => {
					if (res.code == 0) {
						this.complaintInfo = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #edf0f7;
	}

	::v-deep .u-textarea {
		background-color: #f2f5f5 !important;
		border-color: #f2f5f5 !important;
		font-size: 24rpx !important;
	}

	.info {
		width: 100%;
		height: auto;
		margin-top: 30rpx;

		.info-box {
			width: 686rpx;
			height: 100%;
			background-color: #ffffff;
			border-radius: 8rpx;
			padding: 30rpx;
		}

		.info-box-top {
			margin-top: 18rpx;

			.info-box-top-title {
				width: 100%;
				color: #333333;
				font-size: 28rpx;
				font-weight: 800;
			}

			.info-box-top-type {
				margin-top: 20rpx;
				width: 100%;
				border-bottom: 1px solid #E6E6E6;
				color: #333333;
				font-size: 24rpx;
				font-weight: 400;
				padding-bottom: 20rpx;
			}
		}

		.info-box-bom {
			margin-top: 50rpx;

			.info-box-bom-title {
				width: 100%;
				color: #333333;
				font-size: 28rpx;
				font-weight: 800;
			}

			.info-box-bom-txt {
				margin-top: 20rpx;
				width: 100%;
				height: 300rpx;
				background-color: #F5F7FF;
				border-radius: 8rpx;
				padding: 30rpx;
			}
		}
	}

	.img {
		width: 100%;
		height: auto;
		margin-top: 30rpx;

		.img-box {
			width: 686rpx;
			height: 100%;
			border-radius: 4rpx;
			background-color: #ffffff;
			padding: 30rpx;
		}

		.img-box-title {
			width: 100%;
			color: #333333;
			font-size: 28rpx;
			font-weight: 800;
		}

		.img-box-uploud {
			width: 100%;
		}

		.img-box-uploud-item {
			width: 150rpx;
			height: 150rpx;
			background-color: #F5F5F5;
			margin-top: 20rpx;
			align-content: center;
			position: relative;
			border-radius: 12rpx;

			.closeIcon {
				position: absolute;
				right: -10rpx;
				top: -10rpx;
			}

			image {
				width: 100%;
				height: 100%;
			}
		}

		.img-box-uploud-item-txt {
			color: #333333;
			font-size: 20rpx;
		}
	}

	.submit {
		width: 100%;
		height: 88rpx;
		margin-top: 40rpx;

		.submit-box {
			width: 686rpx;
			height: 100%;
			border-radius: 4rpx;
			background-color: #2D8FFE;
			color: #ffffff;
			font-size: 32rpx;
			font-weight: 500;
		}
	}
</style>