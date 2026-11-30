<template>
	<view class="page-wrap">
		<view class="main-card">
			<view class="card-header">
				<view class="header-title">联系客服</view>
				<view class="header-sub">扫码或复制微信号，直接添加客服</view>
			</view>

			<view class="qrcode-panel" @click="saveImg">
				<view class="qrcode-wrap">
					<view class="qrcode-border">
						<image class="qrcode-img" :src="image" mode="aspectFit"></image>
					</view>
					<view class="qrcode-tip" v-if="isWeiXin">
						<text>长按识别二维码</text>
					</view>
					<view class="qrcode-tip" v-else>
						<text>点击二维码查看大图</text>
					</view>
				</view>

				<view class="wechat-info">
					<view class="info-main">
						<view class="info-label">客服微信号</view>
						<view class="info-value">{{weixin || '加载中...'}}</view>
					</view>
					<view class="copy-btn" @click.stop="copyHref">
						<text>复制</text>
					</view>
				</view>
			</view>

			<view class="refresh-btn" v-if="isWeiXin" @click="rests">
				<text>无法识别？点击刷新</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				image: '',
				isWeiXin: false,
				weixin: '',
				webviewStyles: {
					progress: {
						color: '#1A1929 '
					}
				}
			};
		},
		onLoad() {
			// #ifdef H5
			let ua = navigator.userAgent.toLowerCase();
			if (ua.indexOf('micromessenger') !== -1) {
				this.isWeiXin = true;
			}
			// #endif
			//获取客服二维码
			this.$Request.postJson('/app/config/info', {
				key: 'sys_customer_qrcode'
			}).then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						console.log(res.data.value)
						this.image = res.data.value;
					}
				}
			});
			this.$Request.postJson('/app/config/info', {
				key: 'sys_customer_wx_number'
			}).then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.weixin = res.data.value;
					}
				}
			});
		},
		onPullDownRefresh: function() {
			uni.stopPullDownRefresh(); // 停止刷新
		},
		methods: {
			//邀请码复制
			copyHref() {
				uni.setClipboardData({
					data: this.weixin,
					success: r => {
						this.$queue.showToast('复制成功');
					}
				});
			},
			saveImg() {
				let that = this;
				let imgArr = []
				imgArr.push(that.image);
				//预览图片
				uni.previewImage({
					urls: imgArr,
					current: imgArr[0]
				});
			},
			rests() {
				uni.showToast({
					title: '已刷新请再次长按识别',
					mask: false,
					duration: 1500,
					icon: 'none'
				});
				window.location.reload();
			},
			// 在线客服
			goChat() {
				let token = this.$queue.getData('token');
				if (token) {
					uni.navigateTo({
						url: '/my/setting/chat'
					});
				} else {
					this.goLoginInfo();
				}
			},
			//统一登录跳转
			goLoginInfo() {
				uni.navigateTo({
					url: '/pages/public/loginphone'
				});
			},
		}
	};
</script>

<style lang="scss">
	page {
		background: linear-gradient(180deg, #e7f1ff 0%, #f2f7ff 34%, #f7f9fd 68%, #ffffff 100%);
	}

	.page-wrap {
		// min-height: 100vh;
		display: flex;
		align-items: center;
		justify-content: flex-start;
		padding: 128upx 28upx 48upx;
		box-sizing: border-box;
		position: relative;
		overflow: hidden;

		&::before,
		&::after {
			content: '';
			position: absolute;
			border-radius: 50%;
			pointer-events: none;
		}

		&::before {
			width: 520upx;
			height: 520upx;
			top: -180upx;
			right: -220upx;
			background: radial-gradient(circle, rgba(45, 143, 254, 0.18) 0%, rgba(45, 143, 254, 0) 72%);
		}

		&::after {
			width: 460upx;
			height: 460upx;
			left: -220upx;
			bottom: -180upx;
			background: radial-gradient(circle, rgba(130, 182, 255, 0.12) 0%, rgba(130, 182, 255, 0) 72%);
		}
	}

	.main-card {
		width: 100%;
		max-width: 680upx;
		background: linear-gradient(180deg, #ffffff 0%, #fbfdff 100%);
		border-radius: 36upx;
		padding: 48upx 28upx 28upx;
		box-shadow: 0 28upx 72upx rgba(45, 143, 254, 0.12), 0 12upx 28upx rgba(15, 23, 42, 0.06);
		box-sizing: border-box;
		position: relative;
		overflow: hidden;
		z-index: 1;
		border: 1upx solid rgba(255, 255, 255, 0.72);

		&::before,
		&::after {
			content: '';
			position: absolute;
			border-radius: 50%;
			pointer-events: none;
		}

		&::before {
			width: 260upx;
			height: 260upx;
			top: -140upx;
			right: -100upx;
			background: radial-gradient(circle, rgba(45, 143, 254, 0.14) 0%, rgba(45, 143, 254, 0) 72%);
		}

		&::after {
			width: 220upx;
			height: 220upx;
			left: -120upx;
			bottom: -120upx;
			background: radial-gradient(circle, rgba(120, 176, 255, 0.10) 0%, rgba(120, 176, 255, 0) 72%);
		}
	}

	.card-header {
		text-align: center;
		margin-bottom: 28upx;
		position: relative;
		z-index: 1;
		padding: 0 12upx 24upx;

		&::after {
			content: '';
			position: absolute;
			left: 50%;
			bottom: 0;
			transform: translateX(-50%);
			width: 96upx;
			height: 6upx;
			border-radius: 6upx;
			background: linear-gradient(90deg, rgba(45, 143, 254, 0) 0%, rgba(45, 143, 254, 0.8) 50%, rgba(45, 143, 254, 0) 100%);
		}
	}

	.header-title {
		font-size: 44upx;
		font-weight: 700;
		color: #1f2937;
		line-height: 1.3;
		text-shadow: 0 2upx 10upx rgba(45, 143, 254, 0.08);
	}

	.header-sub {
		margin-top: 12upx;
		font-size: 24upx;
		line-height: 1.6;
		color: #7f8aa3;
	}

	.qrcode-panel {
		position: relative;
		z-index: 1;
		padding: 30upx 22upx 22upx;
		background: linear-gradient(180deg, #f9fbff 0%, #eff6ff 100%);
		border: 1upx solid rgba(45, 143, 254, 0.10);
		border-radius: 28upx;
		box-shadow: inset 0 1upx 0 rgba(255, 255, 255, 0.74), 0 12upx 28upx rgba(45, 143, 254, 0.08);

		&::before {
			content: '';
			position: absolute;
			inset: 0;
			border-radius: 28upx;
			background: linear-gradient(180deg, rgba(255, 255, 255, 0.44) 0%, rgba(255, 255, 255, 0) 100%);
			pointer-events: none;
		}
	}

	.wechat-info {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 22upx 22upx;
		margin-top: 22upx;
		background: rgba(255, 255, 255, 0.96);
		border: 1upx solid rgba(45, 143, 254, 0.06);
		border-radius: 20upx;
		box-shadow: 0 10upx 22upx rgba(45, 143, 254, 0.06), inset 0 1upx 0 rgba(255, 255, 255, 0.72);
		position: relative;
		z-index: 1;
	}

	.info-main {
		flex: 1;
		min-width: 0;
	}

	.info-label {
		font-size: 24upx;
		color: #8b92a8;
		font-weight: 500;
	}

	.info-value {
		margin-top: 10upx;
		font-size: 32upx;
		font-weight: 600;
		color: #1f2937;
		font-family: DIN Alternate, Helvetica Neue, sans-serif;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}

	.copy-btn {
		flex-shrink: 0;
		min-width: 120upx;
		height: 64upx;
		padding: 0 24upx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-left: 16upx;
		border-radius: 18upx;
		background: linear-gradient(135deg, #2d8ffe 0%, #1a6fd9 100%);
		box-shadow: 0 10upx 20upx rgba(45, 143, 254, 0.20);
		transition: transform 0.2s ease, box-shadow 0.2s ease;

		text {
			font-size: 24upx;
			font-weight: 600;
			color: #ffffff;
		}

		&:active {
			transform: scale(0.98);
			box-shadow: 0 6upx 12upx rgba(45, 143, 254, 0.16);
		}
	}

	.qrcode-wrap {
		display: flex;
		flex-direction: column;
		align-items: center;
		position: relative;
		z-index: 1;
	}

	.qrcode-border {
		width: 420upx;
		height: 420upx;
		padding: 22upx;
		box-sizing: border-box;
		display: flex;
		align-items: center;
		justify-content: center;
		background: linear-gradient(180deg, #ffffff 0%, #fdfefe 100%);
		border: 2upx solid rgba(45, 143, 254, 0.06);
		border-radius: 30upx;
		box-shadow: 0 22upx 46upx rgba(17, 24, 39, 0.08);
		position: relative;
		transform: translateY(-4upx);

		&::before {
			content: '';
			position: absolute;
			inset: 12upx;
			border-radius: 22upx;
			border: 1upx solid rgba(45, 143, 254, 0.05);
		}
	}

	.qrcode-img {
		width: 356upx;
		height: 356upx;
		border-radius: 16upx;
		display: block;
		position: relative;
		z-index: 1;
		box-shadow: 0 4upx 10upx rgba(15, 23, 42, 0.04);
	}

	.qrcode-tip {
		margin-top: 20upx;
		font-size: 24upx;
		color: #64748b;
		font-weight: 500;
		padding: 10upx 20upx;
		background: rgba(255, 255, 255, 0.72);
		border-radius: 999upx;
		box-shadow: 0 6upx 14upx rgba(45, 143, 254, 0.05);
	}

	.refresh-btn {
		margin: 20upx auto 0;
		padding: 16upx 30upx;
		display: inline-block;
		background: rgba(45, 143, 254, 0.06);
		border: 1upx solid rgba(45, 143, 254, 0.10);
		border-radius: 18upx;
		position: relative;
		z-index: 1;
		box-shadow: 0 8upx 18upx rgba(45, 143, 254, 0.05);

		text {
			font-size: 24upx;
			color: #2d8ffe;
			font-weight: 500;
		}
	}

	@media screen and (max-width: 375px) {
		.page-wrap {
			padding-left: 22upx;
			padding-right: 22upx;
			padding-top: 96upx;
		}

		.main-card {
			padding-left: 28upx;
			padding-right: 28upx;
		}

		.qrcode-panel {
			padding-left: 20upx;
			padding-right: 20upx;
		}

		.wechat-info {
			flex-direction: column;
			align-items: stretch;
		}

		.copy-btn {
			width: 100%;
			margin-left: 0;
			margin-top: 20upx;
		}

		.qrcode-border {
			width: 320upx;
			height: 320upx;
			padding: 20upx;
			transform: none;
		}

		.qrcode-img {
			width: 280upx;
			height: 280upx;
		}
	}
</style>
