<template>
	<view class="page">
		<view class="feedback-title">
			<text>问题和意见</text>
			<text @tap="chooseMsg">快速键入</text>
		</view>
		<view class="feedback-body">
			<textarea placeholder="请详细描述你的问题和意见..." v-model="sendDate.content" class="feedback-textare" />
		</view>
		<view class="nnn">
			<text class="aaa">联系方式</text>
		</view>
		<view class="feedback-body"><input class="feedback-input" v-model="sendDate.contact" placeholder="方便我们联系你 " />
		</view>

		<button style="" class="feedback-submit" @tap="send">提交</button>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				msgContents: ['界面显示错乱', '启动缓慢，卡出翔了', 'UI无法直视，丑哭了', '偶发性崩溃'],
				sendDate: {
					score: 5,
					content: '',
					contact: ''
				}
			}
		},
		onLoad(e) {
			//#ifdef APP
			let deviceInfo = {
				appid: plus.runtime.appid,
				imei: plus.device.imei, //设备标识
				p: plus.os.name === 'Android' ? 'a' : 'i', //平台类型，i表示iOS平台，a表示Android平台。
				md: plus.device.model, //设备型号
				app_version: plus.runtime.version,
				plus_version: plus.runtime.innerVersion, //基座版本号
				os: plus.os.version,
				net: '' + plus.networkinfo.getCurrentType()
			};
			this.sendDate = deviceInfo
			//#endif

		},
		methods: {
			chooseMsg() {
				//快速输入
				uni.showActionSheet({
					itemList: this.msgContents,
					success: res => {
						this.sendDate.content = this.msgContents[res.tapIndex];
					}
				});
			},
			send() {
				//发送反馈

				if (!this.sendDate.content) {
					uni.showToast({
						icon: 'none',
						title: '请输入反馈内容'
					});
					return;
				}
				if (!this.sendDate.contact) {
					uni.showToast({
						icon: 'none',
						title: '请输入联系方式'
					});
					return;
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/feedback/save', {
					opinion: this.sendDate.contact,
					contact: JSON.stringify(this.sendDate),
					userId: uni.getStorageSync('userId')
				}).then(res => {
					if (res.code === 0) {
						uni.showToast({
							title: '提交成功'
						});
						setTimeout(function() {
							uni.navigateBack();
						}, 1000);
					} else {
						uni.hideLoading();
						uni.showModal({
							showCancel: false,
							title: '提交失败',
							content: res.msg
						});
					}
				});
			}
		}
	}
</script>


<style lang="scss">
	page {
		background: #E4EDF8;
	}

	view {
		font-size: 28rpx;
	}

	/* 主容器 */
	.page {
		position: relative;
		background: linear-gradient(180deg, #c8dcfb 0%, #dce8f7 28%, #E8EFF8 55%, #F0F4F8 100%) !important;
		padding: 24rpx 32rpx;
		box-sizing: border-box;
		min-height: 100vh;
		overflow: hidden;

		&::before {
			content: '';
			position: absolute;
			top: -120rpx;
			right: -80rpx;
			width: 360rpx;
			height: 360rpx;
			border-radius: 50%;
			background: radial-gradient(circle, rgba(255, 255, 255, 0.55) 0%, rgba(255, 255, 255, 0) 72%);
			pointer-events: none;
		}

		&::after {
			content: '';
			position: absolute;
			left: -100rpx;
			bottom: 120rpx;
			width: 320rpx;
			height: 320rpx;
			border-radius: 50%;
			background: radial-gradient(circle, rgba(45, 143, 254, 0.12) 0%, rgba(45, 143, 254, 0) 72%);
			pointer-events: none;
		}
	}

	.nnn {
		position: relative;
		z-index: 1;
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		align-items: center;
		padding: 32rpx 8rpx 20rpx;
		color: #8f8f94;
		font-size: 28rpx;
	}

	.aaa {
		font-size: 32rpx;
		font-weight: 700;
		color: #1a1a2e;
		position: relative;
		padding-left: 20rpx;

		&::before {
			content: '';
			position: absolute;
			left: 0;
			top: 50%;
			transform: translateY(-50%);
			width: 6rpx;
			height: 28rpx;
			background: linear-gradient(180deg, #2D8FFE 0%, #5ba8ff 100%);
			border-radius: 3rpx;
		}
	}

	/* 标题栏 */
	.feedback-title {
		position: relative;
		z-index: 1;
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		align-items: center;
		padding: 32rpx 8rpx 20rpx;
		color: #8f8f94;
		font-size: 28rpx;

		text:first-child {
			font-size: 32rpx;
			font-weight: 700;
			color: #1a1a2e;
			position: relative;
			padding-left: 20rpx;

			&::before {
				content: '';
				position: absolute;
				left: 0;
				top: 50%;
				transform: translateY(-50%);
				width: 6rpx;
				height: 28rpx;
				background: linear-gradient(180deg, #2D8FFE 0%, #5ba8ff 100%);
				border-radius: 3rpx;
			}
		}

		text:last-child {
			font-size: 26rpx;
			color: #2D8FFE;
			font-weight: 500;
			padding: 10rpx 24rpx;
			background: rgba(45, 143, 254, 0.08);
			border-radius: 28rpx;
			transition: all 0.2s ease;

			&:active {
				background: rgba(45, 143, 254, 0.15);
			}
		}
	}

	/* 输入卡片 */
	.feedback-body {
		position: relative;
		z-index: 1;
		font-size: 32rpx;
		background: rgba(255, 255, 255, 0.96);
		border-radius: 24rpx;
		padding: 24rpx;
		box-shadow: 0 8rpx 28rpx rgba(45, 143, 254, 0.08);
		border: 1rpx solid rgba(255, 255, 255, 0.85);
		transition: all 0.3s ease;

		&:focus-within {
			box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.08);
			border-color: rgba(45, 143, 254, 0.15);
		}
	}

	/* 多行文本域 */
	.feedback-textare {
		height: 320rpx;
		font-size: 30rpx;
		line-height: 1.6;
		width: 100%;
		box-sizing: border-box;
		padding: 16rpx;
		color: #333;
		caret-color: #2D8FFE;

		&::placeholder {
			color: #b0b8c8;
			font-size: 28rpx;
		}
	}

	/* 单行输入框 */
	.feedback-input {
		font-size: 30rpx;
		height: 60rpx;
		padding: 15rpx 16rpx;
		line-height: 60rpx;
		color: #333;
		caret-color: #2D8FFE;

		&::placeholder {
			color: #b0b8c8;
			font-size: 28rpx;
		}
	}

	/* 提交按钮 */
	.feedback-submit {
		position: relative;
		z-index: 1;
		background: linear-gradient(135deg, #2D8FFE 0%, #1a6fd9 100%) !important;
		color: #ffffff;
		margin: 60rpx 0 40rpx;
		height: 92rpx;
		line-height: 92rpx;
		border-radius: 46rpx;
		font-size: 32rpx;
		font-weight: 600;
		letter-spacing: 4rpx;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.3);
		border: none;
		transition: all 0.2s ease;

		&:active {
			transform: scale(0.98);
			box-shadow: 0 4rpx 16rpx rgba(45, 143, 254, 0.2);
		}

		&::after {
			border: none;
		}
	}
</style>
