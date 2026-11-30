<template>
	<view class="content">
		<view class="view1 poster-wrap" v-bind:style="{backgroundImage: 'url('+backgroundImage+')'}">
			<view class="poster-inner">
				<view class="user-bar flex align-center">
					<image :src="userImageUrl" class="user-avatar"></image>
					<view class="user-info">
						<view class="user-name">{{ nickName }}</view>
						<view class="user-id">邀请码: {{invitationCode}}</view>
					</view>
					<image v-if="qrImageUrl" :src="qrImageUrl" class="qrcode-img" mode="aspectFit"></image>
					<view v-else class="qrcode-placeholder">二维码生成中</view>
				</view>
			</view>
		</view>

		<view class="action-bar">
			<!-- #ifdef H5 -->
			<button @click="copyPromoteText()" type="default" class="btn-share">复制文案</button>
			<button @tap="generatePoster()" type="default" class="btn-poster">生成海报</button>
			<!-- #endif -->
			<!-- #ifdef APP-PLUS -->
			<button v-if="isShowWxAPPShare=='是'" @click="shareWeiXin()" type="default" class="btn-share">邀请好友</button>
			<button v-else @click="copyPromoteText()" type="default" class="btn-share">复制文案</button>
			<button @tap="generatePoster()" type="default" class="btn-poster">生成海报</button>
			<!-- #endif -->
			<!-- #ifdef MP-WEIXIN -->
			<button open-type="share" class="btn-share wx-share-btn">一键分享</button>
			<button @tap="generatePoster()" type="default" class="btn-poster">生成海报</button>
			<!-- #endif -->
		</view>

		<!-- #ifdef MP-WEIXIN -->
		<view class="copy-bar">
			<button @tap="copyPromoteText()" type="default" class="btn-copy">复制推广文案</button>
		</view>
		<!-- #endif -->
		<!-- #ifdef APP-PLUS -->
		<view class="copy-bar" v-if="isShowWxAPPShare=='是'">
			<button @tap="copyPromoteText()" type="default" class="btn-copy">复制推广文案</button>
		</view>
		<!-- #endif -->

		<!-- 海报预览弹窗 -->
		<view class="flex_row_c_c modalView" :class="qrShow?'show':''" @tap="hideQr()">
			<view class="flex_column" @tap.stop="">
				<view class="modal-img-wrap">
					<image :src="posterPath" mode="widthFix" class="posterImage"
						@longpress="onPosterLongPress"></image>
				</view>
				<view class="flex_row marginTop2vh poster-actions">
					<!-- #ifdef H5 -->
					<button type="primary" size="mini" class="save-tip-btn">长按上方图片保存</button>
					<!-- #endif -->
					<!-- #ifndef H5 -->
					<button type="primary" size="mini" @tap.stop="saveImage()" class="save-btn">保存到相册</button>
					<!-- #endif -->
					<button type="default" size="mini" @tap.stop="copyPromoteText()" class="copy-btn">复制文案</button>
				</view>
			</view>
		</view>

		<!-- 隐藏画布：用于绘制海报 -->
		<canvas canvas-id="invitePosterCanvas" class="poster_canvas"
			:style="{width: canvasW + 'px', height: canvasH + 'px'}"></canvas>

		<!-- H5/APP：用链接生成普通二维码 -->
		<!-- #ifndef MP-WEIXIN -->
		<tki-qrcode v-if="urlLink" ref="qrcode" :val="urlLink" :size="280" background="#fff" foreground="#000"
			pdground="#000" :onval="true" :loadMake="true" @result="onQrResult" :show="false"></tki-qrcode>
		<!-- #endif -->
	</view>
</template>

<script>
	let settingWritePhotosAlbum = false;
	import tkiQrcode from '../../components/tki-qrcode/tki-qrcode.vue';
	import appShare from '@/utils/share.js';
	import config from '../../common/config.js';

	export default {
		components: {
			tkiQrcode
		},
		data() {
			return {
				qrImageUrl: '',
				posterPath: '',
				qrShow: false,
				canvasW: 375,
				canvasH: 673,
				userImageUrl: '/static/logo.png',
				isShowWxAPPShare: '否',
				nickName: '',
				invitationCode: '',
				backgroundImage: '',
				tuiguang: '邀请你一起来租车，优惠多多！',
				urlLink: '',
				appDownloadLink: '',
				userInfo: '',
				posterGenerating: false
			};
		},
		onLoad() {
			this.$Request.get('/app/base/user/info').then(res => {
				if (res.code == 0) {
					this.userInfo = res.data;
					this.userImageUrl = res.data.avatar || '/static/logo.png';
					this.nickName = res.data.userName || '游客';
					this.invitationCode = res.data.invitationCode || '';
					this.initInviteData();
				}
			});
			this.getBackImageList();
			this.getWxShareSwitch();
		},
		onShareAppMessage() {
			return {
				path: '/pages/index/index?otherInviterCode=' + this.invitationCode,
				title: this.tuiguang || '邀请你一起来租车',
				imageUrl: this.backgroundImage || ''
			};
		},
		onShareTimeline() {
			return {
				title: this.tuiguang || '邀请你一起来租车',
				query: 'otherInviterCode=' + this.invitationCode,
				imageUrl: this.backgroundImage || ''
			};
		},
		methods: {
			getWxShareSwitch() {
				// #ifdef APP-PLUS
				this.$Request.postJson('/app/config/info', {
					key: 'is_show_wx_app_share'
				}).then(res => {
					if (res.code == 0 && res.data && res.data.value) {
						this.isShowWxAPPShare = res.data.value;
					}
				}).catch(() => {});
				// #endif
			},
			initInviteData() {
				const code = this.invitationCode;
				if (!code) return;

				// 推广文案
				// #ifdef MP-WEIXIN
				this.loadConfig('wx_promotion_copy', val => {
					this.tuiguang = val || this.tuiguang;
				});
				// 小程序码（扫码进入首页并绑定邀请关系）
				this.loadMpQrCode();
				// #endif

				// #ifndef MP-WEIXIN
				this.loadConfig('app_h5_promotion_copy', val => {
					this.tuiguang = val || this.tuiguang;
				});
				// #endif

				// H5 邀请链接（扫普通二维码可打开注册并带邀请码）
				this.loadConfig('sys_h5_domain', val => {
					const domain = (val || this.$queue.publicYuMing() || '').replace(/\/$/, '');
					this.urlLink = domain + '/pages/index/index?otherInviterCode=' + code;
					// #ifndef MP-WEIXIN
					// urlLink 就绪后由 tki-qrcode 生成二维码
					// #endif
				});

				// #ifdef APP-PLUS
				this.loadConfig('client_download_link', val => {
					this.appDownloadLink = val || '';
				});
				// #endif
			},
			loadConfig(key, cb) {
				this.$Request.postJson('/app/config/info', {
					key
				}).then(res => {
					if (res.code == 0 && res.data && res.data.value) {
						cb && cb(res.data.value);
					} else {
						cb && cb('');
					}
				}).catch(() => {
					cb && cb('');
				});
			},
			loadMpQrCode() {
				const url = config.APIHOST + '/app/invite/mpCreateQr?invitationCode=' +
					encodeURIComponent(this.invitationCode) + '&page=pages/index/index';
				uni.downloadFile({
					url,
					success: (res) => {
						if (res.statusCode === 200 && res.tempFilePath) {
							this.qrImageUrl = res.tempFilePath;
						} else {
							this.$queue.showToast('小程序码生成失败');
						}
					},
					fail: () => {
						this.$queue.showToast('小程序码下载失败');
					}
				});
			},
			onQrResult(path) {
				if (path) {
					this.qrImageUrl = path;
				}
			},
			getBackImageList() {
				// 与管理后台「轮播图管理-分享背景图」(classify=4) 保持一致
				this.$Request.postJson('/app/base/banner/page', {
					classify: 4,
					state: 1,
					page: 1,
					limit: 10
				}).then(res => {
					if (res.code == 0 && res.data && res.data.records && res.data.records.length) {
						this.backgroundImage = res.data.records[0].imageUrl || '';
						return;
					}
					this.loadInvitePosterFallback();
				}).catch(() => {
					this.loadInvitePosterFallback();
				});
			},
			loadInvitePosterFallback() {
				// 兼容旧版系统配置
				this.loadConfig('sys_invite_poster', val => {
					if (val) this.backgroundImage = val;
				});
			},
			getPromoteClipboardText() {
				const parts = [];
				if (this.tuiguang) parts.push(this.tuiguang);
				parts.push('邀请码：' + this.invitationCode);
				// #ifdef APP-PLUS
				if (this.appDownloadLink) {
					parts.push('下载APP：' + this.appDownloadLink);
				}
				// #endif
				if (this.urlLink) {
					parts.push('注册链接：' + this.urlLink);
				}
				return parts.join('\n');
			},
			copyPromoteText() {
				const text = this.getPromoteClipboardText();
				uni.setClipboardData({
					data: text,
					success: () => {
						this.$queue.showToast('文案复制成功');
					}
				});
			},
			shareWeiXin() {
				const relationId = this.invitationCode;
				const shareUrl = this.urlLink || this.appDownloadLink || '';
				let shareData = {
					provider: 'weixin',
					shareUrl: shareUrl,
					shareTitle: this.tuiguang || '邀请你一起来租车',
					shareContent: '下载APP并填写邀请码：' + relationId,
					shareImg: this.backgroundImage || (this.$queue.publicYuMing() + '/logo.png'),
					type: 0
				};
				appShare(shareData, res => {
					console.log('分享成功回调', res);
				});
			},
			async generatePoster() {
				if (this.posterGenerating) return;
				if (!this.backgroundImage) {
					this.$queue.showToast('海报背景未配置');
					return;
				}
				if (!this.qrImageUrl) {
					this.$queue.showToast('二维码尚未生成，请稍候再试');
					return;
				}
				this.posterGenerating = true;
				uni.showLoading({
					title: '海报生成中',
					mask: true
				});
				try {
					const path = await this.drawPoster();
					this.posterPath = path;
					this.qrShow = true;
					uni.hideLoading();
				} catch (e) {
					console.error(e);
					uni.hideLoading();
					this.$queue.showToast('海报生成失败');
				} finally {
					this.posterGenerating = false;
				}
			},
			downloadImage(url) {
				return new Promise((resolve, reject) => {
					if (!url) {
						reject(new Error('empty url'));
						return;
					}
					// 本地路径直接用
					if (url.indexOf('http') !== 0 && url.indexOf('//') !== 0) {
						resolve(url);
						return;
					}
					uni.downloadFile({
						url,
						success: (res) => {
							if (res.statusCode === 200) {
								resolve(res.tempFilePath);
							} else {
								reject(new Error('download fail'));
							}
						},
						fail: reject
					});
				});
			},
			drawPoster() {
				const that = this;
				const W = 375;
				const H = 673;
				that.canvasW = W;
				that.canvasH = H;
				return new Promise(async (resolve, reject) => {
					try {
						const bgPath = await that.downloadImage(that.backgroundImage);
						const qrPath = that.qrImageUrl;
						const ctx = uni.createCanvasContext('invitePosterCanvas', that);
						ctx.setFillStyle('#FFFFFF');
						ctx.fillRect(0, 0, W, H);
						ctx.drawImage(bgPath, 0, 0, W, 500);
						ctx.setFillStyle('#FFFFFF');
						ctx.fillRect(0, 500, W, 173);
						ctx.setFillStyle('#1a1a2e');
						ctx.setFontSize(16);
						ctx.fillText(that.nickName || '好友邀请', 20, 540);
						ctx.setFillStyle('#8b92a8');
						ctx.setFontSize(13);
						ctx.fillText('邀请码：' + that.invitationCode, 20, 568);
						ctx.setFillStyle('#333333');
						ctx.setFontSize(14);
						ctx.fillText('长按识别图中二维码', 20, 620);
						ctx.setFillStyle('#8b92a8');
						ctx.setFontSize(12);
						ctx.fillText('扫码即可注册绑定邀请关系', 20, 644);
						ctx.drawImage(qrPath, 238, 526, 120, 120);
						ctx.draw(false, () => {
							setTimeout(() => {
								uni.canvasToTempFilePath({
									canvasId: 'invitePosterCanvas',
									width: W,
									height: H,
									destWidth: W * 2,
									destHeight: H * 2,
									success: (res) => {
										resolve(res.tempFilePath);
									},
									fail: reject
								}, that);
							}, 300);
						});
					} catch (err) {
						reject(err);
					}
				});
			},
			saveImage() {
				if (!this.posterPath) {
					this.$queue.showToast('请先生成海报');
					return;
				}
				// #ifdef H5
				this.$queue.showToast('请长按图片保存');
				return;
				// #endif

				// #ifdef MP-WEIXIN
				this.saveToAlbumMp(this.posterPath);
				// #endif

				// #ifdef APP-PLUS
				uni.saveImageToPhotosAlbum({
					filePath: this.posterPath,
					success: () => {
						uni.showToast({
							title: '已保存到相册',
							icon: 'success'
						});
					},
					fail: () => {
						this.$queue.showToast('保存失败，请检查相册权限');
					}
				});
				// #endif
			},
			saveToAlbumMp(filePath) {
				uni.showLoading({
					title: '保存中'
				});
				const doSave = () => {
					uni.saveImageToPhotosAlbum({
						filePath,
						success: () => {
							uni.hideLoading();
							uni.showToast({
								title: '已保存到相册',
								icon: 'success'
							});
						},
						fail: () => {
							uni.hideLoading();
							this.$queue.showToast('保存失败');
						}
					});
				};
				if (settingWritePhotosAlbum) {
					uni.getSetting({
						success: res => {
							if (res.authSetting['scope.writePhotosAlbum']) {
								doSave();
							} else {
								uni.hideLoading();
								uni.showModal({
									title: '提示',
									content: '请先在设置页面打开“保存到相册”权限',
									confirmText: '去设置',
									success: data => {
										if (data.confirm) uni.openSetting();
									}
								});
							}
						}
					});
				} else {
					settingWritePhotosAlbum = true;
					uni.authorize({
						scope: 'scope.writePhotosAlbum',
						success: () => doSave(),
						fail: () => {
							uni.hideLoading();
							uni.showModal({
								title: '提示',
								content: '需要相册权限才能保存海报',
								confirmText: '去设置',
								success: data => {
									if (data.confirm) uni.openSetting();
								}
							});
						}
					});
				}
			},
			onPosterLongPress() {
				// #ifdef H5
				// H5 浏览器原生长按即可保存
				// #endif
				// #ifndef H5
				this.saveImage();
				// #endif
			},
			hideQr() {
				this.qrShow = false;
			}
		}
	};
</script>

<style lang="scss">
	page {
		background: linear-gradient(180deg, #eef4ff 0%, #f5f7fa 100%);
		min-height: 100vh;
	}

	.poster-wrap {
		border-radius: 28upx;
		background-size: 100% 100%;
		margin: 32upx 32upx 0;
		box-shadow: 0 12upx 48upx rgba(45, 143, 254, 0.12), 0 4upx 16upx rgba(0, 0, 0, 0.06);
		overflow: hidden;
		position: relative;

		&::after {
			content: '';
			position: absolute;
			top: 0;
			left: 0;
			right: 0;
			bottom: 0;
			border-radius: 28upx;
			border: 2upx solid rgba(255, 255, 255, 0.3);
			pointer-events: none;
		}
	}

	.poster-inner {
		padding-top: 820upx;
	}

	.user-bar {
		width: 100%;
		min-height: 160upx;
		display: flex;
		align-items: center;
		background: rgba(255, 255, 255, 0.96);
		backdrop-filter: blur(20upx);
		-webkit-backdrop-filter: blur(20upx);
		padding: 24upx 24upx 24upx 32upx;
		border-radius: 0 0 24upx 24upx;
		box-sizing: border-box;
	}

	.user-avatar {
		width: 100upx;
		height: 100upx;
		border-radius: 50%;
		border: 3upx solid #ffffff;
		box-shadow: 0 4upx 16upx rgba(0, 0, 0, 0.1);
		flex-shrink: 0;
	}

	.user-info {
		flex: 1;
		margin-left: 24upx;
		min-width: 0;
	}

	.user-name {
		font-size: 32upx;
		font-weight: 700;
		color: #1a1a2e;
		line-height: 1.4;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}

	.user-id {
		font-size: 24upx;
		color: #8b92a8;
		margin-top: 12upx;
		font-weight: 500;
		letter-spacing: 1upx;
		background: linear-gradient(135deg, #f0f5ff 0%, #e8f0fe 100%);
		display: inline-block;
		padding: 6upx 16upx;
		border-radius: 12upx;
	}

	.qrcode-img {
		width: 140upx;
		height: 140upx;
		flex-shrink: 0;
		margin-left: 16upx;
		background: #ffffff;
		border-radius: 12upx;
		padding: 8upx;
		box-sizing: border-box;
		box-shadow: 0 2upx 8upx rgba(0, 0, 0, 0.06);
	}

	.qrcode-placeholder {
		width: 140upx;
		height: 140upx;
		flex-shrink: 0;
		margin-left: 16upx;
		background: #f5f7fa;
		border-radius: 12upx;
		font-size: 20upx;
		color: #8b92a8;
		display: flex;
		align-items: center;
		justify-content: center;
		text-align: center;
		padding: 8upx;
		box-sizing: border-box;
	}

	.action-bar {
		display: flex;
		flex-direction: row;
		padding: 48upx 40upx 16upx;
		justify-content: center;
		gap: 32upx;
	}

	.copy-bar {
		padding: 0 40upx 40upx;
	}

	button {
		margin: 0;
		padding: 0;
		border: none;

		&::after {
			border: none;
		}
	}

	.btn-share {
		flex: 1;
		max-width: 320upx;
		height: 92upx;
		line-height: 92upx;
		background: linear-gradient(135deg, #FFCB49 0%, #FFB300 100%) !important;
		color: #ffffff !important;
		font-size: 30upx !important;
		font-weight: 700 !important;
		border-radius: 46upx !important;
		box-shadow: 0 8upx 28upx rgba(255, 203, 73, 0.35);
		letter-spacing: 2upx;

		&:active {
			transform: scale(0.97);
		}
	}

	.wx-share-btn {
		background: linear-gradient(135deg, #07C160 0%, #06AD56 100%) !important;
		box-shadow: 0 8upx 28upx rgba(7, 193, 96, 0.35);
	}

	.btn-poster {
		flex: 1;
		max-width: 320upx;
		height: 92upx;
		line-height: 92upx;
		background: linear-gradient(135deg, #557EFD 0%, #2D8FFE 100%) !important;
		color: #ffffff !important;
		font-size: 30upx !important;
		font-weight: 700 !important;
		border-radius: 46upx !important;
		box-shadow: 0 8upx 28upx rgba(45, 143, 254, 0.35);
		letter-spacing: 2upx;

		&:active {
			transform: scale(0.97);
		}
	}

	.btn-copy {
		width: 100%;
		height: 80upx;
		line-height: 80upx;
		background: #ffffff !important;
		color: #2D8FFE !important;
		font-size: 28upx !important;
		font-weight: 600 !important;
		border-radius: 40upx !important;
		border: 2upx solid #2D8FFE !important;
		box-sizing: border-box;
	}

	.modalView {
		width: 100%;
		height: 100%;
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		opacity: 0;
		outline: 0;
		transform: scale(1.2);
		perspective: 2500upx;
		background: rgba(0, 0, 0, 0.65);
		backdrop-filter: blur(8upx);
		-webkit-backdrop-filter: blur(8upx);
		transition: all .3s ease-in-out;
		pointer-events: none;
		backface-visibility: hidden;
		z-index: 999;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.modalView.show {
		opacity: 1;
		transform: scale(1);
		pointer-events: auto;
	}

	.modal-img-wrap {
		background: #ffffff;
		padding: 24upx;
		border-radius: 24upx;
		box-shadow: 0 20upx 60upx rgba(0, 0, 0, 0.2);
	}

	.posterImage {
		width: 60vw;
		border-radius: 16upx;
		display: block;
	}

	.poster-actions {
		justify-content: center;
		gap: 24upx;
		flex-wrap: wrap;
	}

	.save-btn,
	.save-tip-btn,
	.copy-btn {
		margin-top: 32upx;
		height: 72upx;
		line-height: 72upx;
		font-size: 28upx !important;
		font-weight: 600 !important;
		border-radius: 36upx !important;
		padding: 0 40upx !important;

		&::after {
			border: none;
		}
	}

	.save-btn,
	.save-tip-btn {
		background: linear-gradient(135deg, #2D8FFE 0%, #1a6fd9 100%) !important;
		color: #ffffff !important;
		box-shadow: 0 6upx 20upx rgba(45, 143, 254, 0.3);
	}

	.copy-btn {
		background: #ffffff !important;
		color: #2D8FFE !important;
		border: 2upx solid #2D8FFE !important;
	}

	.flex_row_c_c {
		display: flex;
		flex-direction: row;
		justify-content: center;
		align-items: center;
	}

	.flex_column {
		display: flex;
		flex-direction: column;
		align-items: center;
	}

	.flex_row {
		display: flex;
		flex-direction: row;
	}

	.marginTop2vh {
		margin-top: 2vh;
	}

	.poster_canvas {
		width: 375px;
		height: 673px;
		position: fixed;
		top: -9999px;
		left: 0;
		z-index: -1;
	}

	.view1 {
		border-radius: 28upx;
		background-size: 100% 100%;
		margin: 32upx 32upx 0;
	}
</style>
