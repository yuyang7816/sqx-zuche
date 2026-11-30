<template>
	<view class="page-wrap">
		<view class="hero-card">
			<view class="section-title hero-section-title">
				<text>添加客服微信咨询</text>
			</view>
			<view class="hero-desc">复制微信号或识别二维码，快速联系人工客服处理问题。</view>

			<view class="section-title">
				<text>联系方式</text>
			</view>
			<view class="section-body contact-card">
				<view class="wechat-value">{{weixin || '暂未配置'}}</view>
				<view class="copy-btn" @click="copyHref">一键复制</view>
			</view>

			<view class="qrcode-panel">
				<view class="qrcode-frame" @click="saveImg">
					<image class="qrcode-image" :src="image"></image>
				</view>
				<view class="qrcode-tip" v-if="isWeiXin">长按识别上方二维码</view>
				<view class="qrcode-subtip">点击二维码可预览大图</view>
			</view>

			<!-- <view @click="goChat" class="chat-entry">联系在线客服</view> -->
			<view v-if="isWeiXin" class="refresh-link" @click="rests">无法识别？点击刷新二维码</view>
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
				// uni.saveImageToPhotosAlbum({
				// 	filePath: that.image,
				// 	success(res) {
				// 		that.$queue.showToast('保存成功');
				// 	}
				// });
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

<style scoped>
	page {
		background: #f3f6fb;
	}

	.page-wrap {
		min-height: 100vh;
		padding: 32rpx 24rpx 48rpx;
		box-sizing: border-box;
	}

	.hero-card {
		position: relative;
		padding: 40rpx 32rpx 48rpx;
		border-radius: 32rpx;
		background: linear-gradient(180deg, #ffffff 0%, #f8fbff 100%);
		box-shadow: 0 16rpx 48rpx rgba(39, 84, 158, 0.12);
		overflow: hidden;
	}

	.hero-card::before {
		content: '';
		position: absolute;
		top: -120rpx;
		right: -80rpx;
		width: 320rpx;
		height: 320rpx;
		border-radius: 50%;
		background: rgba(85, 126, 253, 0.08);
	}

	.hero-card::after {
		content: '';
		position: absolute;
		left: -100rpx;
		bottom: -140rpx;
		width: 280rpx;
		height: 280rpx;
		border-radius: 50%;
		background: rgba(31, 194, 167, 0.08);
	}

	.hero-title,
	.hero-desc,
	.section-title,
	.section-body,
	.qrcode-panel,
	.refresh-link {
		position: relative;
		z-index: 1;
	}

	.hero-section-title {
		margin-top: 0;
	}

	.hero-desc {
		margin-top: 16rpx;
		font-size: 26rpx;
		line-height: 1.7;
		color: #6d7890;
	}

	.section-title {
		margin-top: 36rpx;
		padding: 0 8rpx 20rpx;
		color: #8f8f94;
		font-size: 28rpx;
	}

	.section-title text {
		font-size: 32rpx;
		font-weight: 700;
		color: #1a1a2e;
		position: relative;
		padding-left: 20rpx;
	}

	.section-title text::before {
		content: '';
		position: absolute;
		left: 0;
		top: 50%;
		transform: translateY(-50%);
		width: 6rpx;
		height: 28rpx;
		background: linear-gradient(180deg, #2d8ffe 0%, #5ba8ff 100%);
		border-radius: 3rpx;
	}

	.section-body {
		font-size: 32rpx;
		background: #ffffff;
		border-radius: 24rpx;
		padding: 24rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		border: 1rpx solid rgba(0, 0, 0, 0.03);
	}

	.contact-card {
		display: flex;
		flex-direction: column;
		gap: 24rpx;
	}

	.wechat-value {
		font-size: 36rpx;
		line-height: 1.4;
		font-weight: 700;
		color: #1f2a44;
		word-break: break-all;
	}

	.copy-btn {
		margin-top: 24rpx;
		height: 84rpx;
		border-radius: 20rpx;
		background: linear-gradient(135deg, #557efd 0%, #6aa8ff 100%);
		color: #ffffff;
		font-size: 30rpx;
		font-weight: 600;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.qrcode-panel {
		margin-top: 36rpx;
		padding: 32rpx 28rpx;
		border-radius: 28rpx;
		background: #ffffff;
		text-align: center;
		box-shadow: inset 0 0 0 2rpx rgba(85, 126, 253, 0.06);
	}

	.qrcode-frame {
		width: 360rpx;
		height: 360rpx;
		margin: 0 auto;
		padding: 18rpx;
		border-radius: 28rpx;
		background: linear-gradient(180deg, #f7faff 0%, #eef4ff 100%);
		box-sizing: border-box;
	}

	.qrcode-image {
		width: 100%;
		height: 100%;
		border-radius: 20rpx;
		background: #eef2f8;
	}

	.qrcode-tip {
		margin-top: 24rpx;
		font-size: 28rpx;
		font-weight: 600;
		color: #2a7f6f;
	}

	.qrcode-subtip {
		margin-top: 12rpx;
		font-size: 24rpx;
		color: #8b94a7;
	}

	.refresh-link {
		margin-top: 36rpx;
		text-align: center;
		font-size: 24rpx;
		color: #557efd;
	}

	.chat-entry {
		margin-top: 24rpx;
		text-align: center;
		font-size: 28rpx;
		color: #557efd;
	}
</style>
