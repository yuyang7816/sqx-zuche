<template>
	<view class="bg">
		<!-- 顶部车辆大图区 -->
		<view class="hero-section">
			<view class="hero-bg"></view>
			<view class="hero-content">
				<view class="car-badge">
					<svg width="16" height="16" viewBox="0 0 16 16" fill="none">
						<rect x="2" y="6" width="12" height="5" rx="2" fill="rgba(255,255,255,0.3)" stroke="white" stroke-width="1"/>
						<circle cx="5" cy="11" r="2" fill="white"/>
						<circle cx="11" cy="11" r="2" fill="white"/>
						<circle cx="5" cy="11" r="1" fill="#2D8FFE"/>
						<circle cx="11" cy="11" r="1" fill="#2D8FFE"/>
						<rect x="5" y="4" width="6" height="3" rx="1" fill="white" opacity="0.4"/>
					</svg>
					<text>车辆详情</text>
				</view>
				<view class="car-main-info">
					<view class="car-model text-ellipsis">{{informationInfo.modelName||''}}</view>
					<view class="car-subtitle">
						<text class="sub-tag">{{informationInfo.gearbox||''}}</text>
						<text class="sub-divider">|</text>
						<text class="sub-tag">{{informationInfo.structureName||''}}</text>
						<text class="sub-divider">|</text>
						<text class="sub-tag">{{informationInfo.seatNum||''}}座</text>
					</view>
				</view>
				<view class="car-image-wrap">
					<swiper
						v-if="carImages.length"
						class="car-swiper"
						:current="currentImageIndex"
						:indicator-dots="carImages.length > 1"
						indicator-color="rgba(255,255,255,0.45)"
						indicator-active-color="#FFFFFF"
						circular
						autoplay
						interval="4000"
						duration="300"
						@change="onSwiperChange"
					>
						<swiper-item v-for="(img, index) in carImages" :key="index">
							<image
								:src="img"
								mode="aspectFill"
								class="car-image"
								@click="previewCarImages(index)"
							></image>
						</swiper-item>
					</swiper>
					<image
						v-else
						src="/subpackage/static/che.png"
						mode="aspectFill"
						class="car-image"
					></image>
					<view v-if="carImages.length > 1" class="image-counter">{{ currentImageIndex + 1 }}/{{ carImages.length }}</view>
				</view>
			</view>
		</view>

		<!-- 配置信息区 - 改为清晰的分组展示 -->
		<view class="config-section">
			<view class="section-header">
				<view class="section-icon">
					<text class="config-glyph section-glyph">配</text>
				</view>
				<text class="section-title">车辆配置</text>
			</view>
			
			<!-- 核心参数 - 4列大卡片突出展示 -->
			<view class="core-params">
				<view class="core-item">
					<view class="core-icon-wrap">
						<text class="config-glyph">能</text>
					</view>
					<view class="core-label text-ellipsis">能源类型</view>
					<view class="core-value text-ellipsis">{{list[0].txt||'-'}}</view>
				</view>
				<view class="core-item">
					<view class="core-icon-wrap">
						<text class="config-glyph">挡</text>
					</view>
					<view class="core-label text-ellipsis">变速箱</view>
					<view class="core-value text-ellipsis">{{list[2].txt||'-'}}</view>
				</view>
				<view class="core-item">
					<view class="core-icon-wrap">
						<text class="config-glyph">油</text>
					</view>
					<view class="core-label text-ellipsis">油箱容量</view>
					<view class="core-value text-ellipsis">{{list[1].txt||'-'}}</view>
				</view>
				<view class="core-item">
					<view class="core-icon-wrap">
						<text class="config-glyph">标</text>
					</view>
					<view class="core-label text-ellipsis">燃油标号</view>
					<view class="core-value text-ellipsis">{{list[5].txt||'-'}}</view>
				</view>
			</view>

			<!-- 分割线 -->
			<view class="config-divider"></view>

			<!-- 详细参数 - 列表式展示 -->
			<view class="detail-params">
				<view class="detail-row">
					<view class="detail-item">
						<view class="detail-label text-ellipsis">远/近光灯</view>
						<view class="detail-value text-ellipsis">{{list[3].txt||'-'}}</view>
					</view>
					<view class="detail-item">
						<view class="detail-label text-ellipsis">蓝牙/充电口</view>
						<view class="detail-value text-ellipsis">{{list[4].txt||'-'}}</view>
					</view>
				</view>
				<view class="detail-row">
					<view class="detail-item">
						<view class="detail-label text-ellipsis">座椅材质</view>
						<view class="detail-value text-ellipsis">{{list[6].txt||'-'}}</view>
					</view>
					<view class="detail-item">
						<view class="detail-label text-ellipsis">天窗</view>
						<view class="detail-value text-ellipsis">{{list[7].txt||'-'}}</view>
					</view>
				</view>
			</view>
		</view>

		<!-- 底部操作栏 -->
		<!-- #ifdef MP-WEIXIN -->
		<button class="floating-share floating-share-btn" open-type="share">
			<svg width="18" height="18" viewBox="0 0 18 18" fill="none">
				<circle cx="6" cy="5" r="2.5" stroke="#2D8FFE" stroke-width="1.2" fill="none"/>
				<circle cx="12" cy="9" r="2.5" stroke="#2D8FFE" stroke-width="1.2" fill="none"/>
				<circle cx="6" cy="13" r="2.5" stroke="#2D8FFE" stroke-width="1.2" fill="none"/>
				<path d="M8 6L10 8M8 12L10 10" stroke="#2D8FFE" stroke-width="1.2" stroke-linecap="round"/>
			</svg>
			<text>分享</text>
		</button>
		<!-- #endif -->
		<!-- #ifndef MP-WEIXIN -->
		<view class="floating-share" @click="sharUrl()">
			<svg width="18" height="18" viewBox="0 0 18 18" fill="none">
				<circle cx="6" cy="5" r="2.5" stroke="#2D8FFE" stroke-width="1.2" fill="none"/>
				<circle cx="12" cy="9" r="2.5" stroke="#2D8FFE" stroke-width="1.2" fill="none"/>
				<circle cx="6" cy="13" r="2.5" stroke="#2D8FFE" stroke-width="1.2" fill="none"/>
				<path d="M8 6L10 8M8 12L10 10" stroke="#2D8FFE" stroke-width="1.2" stroke-linecap="round"/>
			</svg>
			<text>分享</text>
		</view>
		<!-- #endif -->
		<view class="tabber">
			<view class="tabberleft">
				<view class="price-wrap">
					<text class="price-symbol">￥</text>
					<text class="price-num">{{isVip == 1?informationInfo.vipPrice:informationInfo.price||'0'||'0'}}</text>
					<text class="price-unit">/日均</text>
				</view>
				<view class="vip-tag" v-if="isVip == 1">
					<svg width="12" height="12" viewBox="0 0 12 12" fill="none">
						<path d="M6 1L7.5 4.5L11 5L8.5 7.5L9 11L6 9L3 11L3.5 7.5L1 5L4.5 4.5L6 1Z" fill="#FFD700" stroke="#D4A017" stroke-width="0.5"/>
					</svg>
					<text>会员价</text>
				</view>
			</view>
			<view class="tabber-actions">
				<view class="tabberight" @click="goOrder()">
					<svg width="18" height="18" viewBox="0 0 18 18" fill="none" style="margin-right:8rpx;">
						<rect x="3" y="6" width="12" height="7" rx="2" stroke="white" stroke-width="1.5" fill="none"/>
						<circle cx="6" cy="13" r="1.5" fill="white"/>
						<circle cx="12" cy="13" r="1.5" fill="white"/>
						<path d="M5 6V4C5 3 7 2 9 2C11 2 13 3 13 4V6" stroke="white" stroke-width="1.5"/>
					</svg>
					<text>立即预约</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				list: [{
					id: 1,
					name: '能源类型',
					txt: ''
				}, {
					id: 2,
					name: '油箱容量',
					txt: ''
				}, {
					id: 3,
					name: '变速箱',
					txt: ''
				}, {
					id: 4,
					name: '远/近光灯',
					txt: ''
				}, {
					id: 5,
					name: '蓝牙/充电口',
					txt: ''
				}, {
					id: 6,
					name: '燃油标号',
					txt: ''
				}, {
					id: 7,
					name: '座椅',
					txt: ''
				}, {
					id: 8,
					name: '天窗',
					txt: ''
				}],
				informationInfo: {},
				currentImageIndex: 0,
				isVip: '',
				auditStatus: '',
				isAuthentication: '',
				userId: '',
				shareMessage: '',
				shareQuery: '',
				myInvitationCode: '',
				urlH5: '',
				tuiguangText: ''
			}
		},
		onLoad(option) {
			if (option.informationId) {
				this.informationId = option.informationId
				this.getCarInformation()
			}
			this.updateShareInfo()
			if (uni.getStorageSync('userId')) {
				this.myInvitationCode = uni.getStorageSync('invitationCode');
				this.userInvitationCode()
			}
			this.userId = uni.getStorageSync('userId')
			// #ifdef MP-WEIXIN
			if (option.scene) {
				const scene = decodeURIComponent(option.scene);
				const code = (scene.split(',')[0] || scene || '').trim();
				if (code) {
					uni.setStorageSync('otherInviterCode', code)
				}
			}
			// #endif
			if (option.otherInviterCode) {
				uni.setStorageSync('otherInviterCode', option.otherInviterCode)
			}
		},
		onShow() {
			this.userId = uni.getStorageSync('userId')
			if (this.userId) {
				this.getUserInfo()
			}
		},
		onShareAppMessage(res) {
			return {
				path: this.shareMessage,
				title: this.informationInfo.modelName || '车辆详情',
				imageUrl: this.informationInfo.cover
			}
		},
		onShareTimeline(res) {
			return {
				query: this.shareQuery,
				title: this.informationInfo.modelName || '车辆详情',
				imageUrl: this.informationInfo.cover
			}
		},
		computed: {
			carImages() {
				const list = this.informationInfo.slideshowList
				if (Array.isArray(list) && list.length) {
					return list.filter(Boolean)
				}
				if (this.informationInfo.slideshow) {
					return this.informationInfo.slideshow.split(',').map(item => item.trim()).filter(Boolean)
				}
				if (this.informationInfo.cover) {
					return [this.informationInfo.cover]
				}
				return []
			}
		},
		methods: {
			onSwiperChange(e) {
				this.currentImageIndex = e.detail.current || 0
			},
			previewCarImages(index) {
				if (!this.carImages.length) return
				uni.previewImage({
					urls: this.carImages,
					current: index
				})
			},
			updateShareInfo() {
				const query = []
				if (this.myInvitationCode) {
					query.push('otherInviterCode=' + this.myInvitationCode)
				}
				if (this.informationId) {
					query.push('informationId=' + this.informationId)
				}
				this.shareQuery = query.join('&')
				this.shareMessage = '/subpackage/model/detail' + (this.shareQuery ? '?' + this.shareQuery : '')
			},
			userInvitationCode() {
				this.updateShareInfo()
				// #ifndef MP-WEIXIN
				this.$Request.postJson('/app/config/info', {
					key: 'sys_h5_domain'
				}).then(res => {
					if (res.code === 0) {
						if (res.data && res.data.value) {
							this.urlH5 = res.data.value;
						}
					} else {
						this.urlH5 = this.$queue.publicYuMing();
					}
				})
				//#endif
				// #ifndef MP-WEIXIN
				this.$Request.postJson('/app/config/info', {
					key: 'app_h5_promotion_copy'
				}).then(res => {
					if (res.code == 0) {
						if (res.data && res.data.value) {
							this.tuiguangText = res.data.value;
						}
					}
				})
				// #endif
				// #ifdef MP-WEIXIN
				this.$Request.postJson('/app/config/info', {
					key: 'wx_promotion_copy'
				}).then(res => {
					if (res.code == 0) {
						if (res.data && res.data.value) {
							this.tuiguangText = res.data.value;
						}
					}
				})
				// #endif
			},
			sharUrl() {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/public/login'
					})
					return
				}
				// #ifndef MP-WEIXIN
				let modalContent = this.tuiguangText + '\n' + this.urlH5 + this.shareMessage;
				uni.showModal({
					title: '分享好友',
					content: modalContent,
					showCancel: true,
					cancelText: '关闭',
					confirmText: '一键复制',
					confirmColor: '#4CB6FF',
					success: res => {
						if (res.confirm) {
							uni.setClipboardData({
								data: modalContent,
								success: function() {
									uni.showToast({
										title: '复制成功',
										icon: 'none'
									})
								}
							});
						}
					}
				});
				// #endif
			},
			getCarInformation() {
				uni.showLoading({
					title: "加载中..."
				})
				let data = {
					informationId: this.informationId
				}
				this.$Request.postJson('/app/information/info', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.informationInfo = res.data
						this.currentImageIndex = 0
						this.list[0].txt = res.data.energyName
						this.list[1].txt = res.data.tankCapacity
						this.list[2].txt = res.data.gearbox
						this.list[3].txt = res.data.lightTypeName
						this.list[4].txt = res.data.bluetooth == 1 ? '有' + '/' + res.data.chargingPort : '无' + '/' + res.data.chargingPort
						this.list[5].txt = res.data.fuelOil
						this.list[6].txt = res.data.seatName
						this.list[7].txt = res.data.skylight == 1 ? '有' : '无'
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			getUserInfo() {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						uni.setStorageSync('isVip', res.data.isVip);
						this.isVip = res.data.isVip
						this.isAuthentication = res.data.isAuthentication
					}
				});
				this.$Request.get('/app/userAuthentication/myInfo').then(res => {
					if (res.code == 0) {
						if (res.data.id) {
							this.auditStatus = res.data.status
						}
					} else {}
				})
			},
			goOrder() {
				if (!uni.getStorageSync('userId')) {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								uni.navigateTo({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
					return
				}
				if (this.isAuthentication == false) {
					uni.showModal({
						title: "提示",
						content: "请先实名认证后再来",
						showCancel: false,
						success: function(res) {
							if (res.confirm) {
								uni.navigateTo({
									url: '/my/authentication/authentication'
								})
							}
						}
					})
					return
				} else {
					if (this.auditStatus == 1) {
						uni.showToast({
							title: "实名认证正在审核中...",
							icon: 'none'
						})
						return
					}
					if (this.auditStatus == 3) {
						uni.showModal({
							title: "提示",
							content: "实名认证未通过，请核对信息后重新提交",
							showCancel: false,
							success: function(res) {
								if (res.confirm) {
									uni.navigateTo({
										url: '/my/authentication/authentication'
									})
								}
							}
						})
						return
					}
				}
				uni.navigateTo({
					url: '/subpackage/model/orderDet?informationId=' + this.informationId
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #F0F4F8;
	}

	.bg {
		background: #F0F4F8;
		min-height: 100vh;
		padding-bottom: 140rpx;
	}

	.text-ellipsis {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
		max-width: 100%;
	}

	/* ========== 顶部车辆大图区 ========== */
	.hero-section {
		position: relative;
		padding: 30rpx 30rpx 0;
		overflow: hidden;
	}

	.hero-bg {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		height: 380rpx;
		background: linear-gradient(165deg, #1a6fd8 0%, #2D8FFE 40%, #4BA3FF 80%, #7BBFFF 100%);
		border-radius: 0 0 48rpx 48rpx;
	}

	.hero-content {
		position: relative;
		z-index: 1;
	}

	.car-badge {
		display: flex;
		align-items: center;
		gap: 8rpx;
		margin-bottom: 20rpx;
	}

	.car-badge text {
		font-size: 24rpx;
		color: rgba(255,255,255,0.8);
		font-weight: 500;
	}

	.car-main-info {
		margin-bottom: 24rpx;
	}

	.car-model {
		font-size: 40rpx;
		font-weight: 800;
		color: #FFFFFF;
		letter-spacing: 1rpx;
		line-height: 1.3;
		text-shadow: 0 2rpx 8rpx rgba(0,0,0,0.1);
	}

	.car-subtitle {
		display: flex;
		align-items: center;
		gap: 12rpx;
		margin-top: 12rpx;
		flex-wrap: wrap;
	}

	.sub-tag {
		font-size: 24rpx;
		color: rgba(255,255,255,0.85);
		font-weight: 500;
	}

	.sub-divider {
		font-size: 20rpx;
		color: rgba(255,255,255,0.4);
	}

	.car-image-wrap {
		position: relative;
		width: 100%;
		height: 320rpx;
		border-radius: 24rpx;
		overflow: hidden;
		background: #F8FAFD;
		box-shadow: 0 12rpx 40rpx rgba(0,0,0,0.12);
	}

	.car-swiper {
		width: 100%;
		height: 100%;
	}

	.car-image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.image-counter {
		position: absolute;
		right: 20rpx;
		bottom: 20rpx;
		padding: 6rpx 16rpx;
		border-radius: 20rpx;
		background: rgba(0, 0, 0, 0.45);
		font-size: 22rpx;
		color: #FFFFFF;
		line-height: 1.4;
		z-index: 2;
	}

	/* ========== 配置信息区 ========== */
	.config-section {
		margin: 30rpx;
		background: #FFFFFF;
		border-radius: 28rpx;
		padding: 32rpx;
		box-shadow: 0 4rpx 20rpx rgba(0,0,0,0.04);
	}

	.section-header {
		display: flex;
		align-items: center;
		gap: 12rpx;
		margin-bottom: 28rpx;
	}

	.section-icon {
		width: 36rpx;
		height: 36rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		border-radius: 10rpx;
		background: rgba(45,143,254,0.08);
	}

	.config-glyph {
		font-size: 24rpx;
		line-height: 1;
		font-weight: 700;
		color: #2D8FFE;
	}

	.section-glyph {
		font-size: 22rpx;
	}

	.section-title {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
		letter-spacing: 2rpx;
	}

	/* 核心参数 - 4列大卡片 */
	.core-params {
		display: grid;
		grid-template-columns: repeat(4, 1fr);
		gap: 16rpx;
	}

	.core-item {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 20rpx 8rpx;
		background: linear-gradient(180deg, #F8FAFD 0%, #FFFFFF 100%);
		border-radius: 16rpx;
		border: 1rpx solid #F0F2F5;
		min-width: 0;
	}

	.core-icon-wrap {
		width: 48rpx;
		height: 48rpx;
		background: rgba(45,143,254,0.08);
		border-radius: 12rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-bottom: 10rpx;
	}

	.core-label {
		font-size: 20rpx;
		color: #8A94A6;
		margin-bottom: 6rpx;
		max-width: 100%;
		text-align: center;
	}

	.core-value {
		font-size: 26rpx;
		color: #1A1A2E;
		font-weight: 700;
		text-align: center;
		max-width: 100%;
	}

	/* 分割线 */
	.config-divider {
		width: 100%;
		height: 1rpx;
		background: linear-gradient(to right, transparent, #E8ECF2, transparent);
		margin: 28rpx 0;
	}

	/* 详细参数 - 列表式 */
	.detail-params {
		display: flex;
		flex-direction: column;
		gap: 16rpx;
	}

	.detail-row {
		display: flex;
		gap: 16rpx;
	}

	.detail-item {
		flex: 1;
		display: flex;
		flex-direction: column;
		padding: 16rpx 20rpx;
		background: #F8FAFD;
		border-radius: 12rpx;
		min-width: 0;
	}

	.detail-label {
		font-size: 22rpx;
		color: #8A94A6;
		margin-bottom: 6rpx;
		max-width: 100%;
	}

	.detail-value {
		font-size: 28rpx;
		color: #1A1A2E;
		font-weight: 600;
		max-width: 100%;
	}

	.floating-share {
		position: fixed;
		right: 30rpx;
		bottom: 180rpx;
		width: 88rpx;
		height: 88rpx;
		border-radius: 50%;
		background: #FFFFFF;
		box-shadow: 0 10rpx 30rpx rgba(45, 143, 254, 0.18);
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		gap: 4rpx;
		z-index: 98;
	}

	.floating-share-btn {
		padding: 0;
		line-height: normal;
		border: none;
	}

	.floating-share-btn::after {
		border: none;
	}

	.floating-share text {
		font-size: 18rpx;
		color: #2D8FFE;
		font-weight: 600;
		line-height: 1;
	}

	/* ========== 底部操作栏 ========== */
	.tabber {
		background: #FFFFFF;
		height: 120rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		z-index: 99;
		padding: 0 30rpx;
		box-shadow: 0 -4rpx 20rpx rgba(0,0,0,0.06);
	}

	.tabberleft {
		display: flex;
		align-items: center;
		gap: 12rpx;
	}

	.price-wrap {
		display: flex;
		align-items: baseline;
	}

	.price-symbol {
		font-size: 24rpx;
		color: #FF4D4F;
		font-weight: 600;
	}

	.price-num {
		font-size: 44rpx;
		color: #FF4D4F;
		font-weight: 800;
		line-height: 1;
	}

	.price-unit {
		font-size: 22rpx;
		color: #999999;
		margin-left: 4rpx;
	}

	.vip-tag {
		display: flex;
		align-items: center;
		gap: 4rpx;
		background: linear-gradient(135deg, #FFF8E1 0%, #FFF3CD 100%);
		padding: 4rpx 12rpx;
		border-radius: 8rpx;
		border: 1rpx solid rgba(255,215,0,0.3);
	}

	.vip-tag text {
		font-size: 20rpx;
		color: #D4A017;
		font-weight: 600;
	}

	/* 底部右侧操作区 */
	.tabber-actions {
		display: flex;
		align-items: center;
	}

	.tabberight {
		width: 220rpx;
		height: 80rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1a6fd8 100%);
		border-radius: 40rpx;
		font-size: 28rpx;
		font-weight: 700;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 8rpx 24rpx rgba(45,143,254,0.3);
		position: relative;
		overflow: hidden;
	}

	.tabberight::after {
		content: '';
		position: absolute;
		top: 0;
		left: -100%;
		width: 100%;
		height: 100%;
		background: linear-gradient(90deg, transparent, rgba(255,255,255,0.2), transparent);
		animation: shimmer 3s infinite;
	}

	@keyframes shimmer {
		0% { left: -100%; }
		50% { left: 100%; }
		100% { left: 100%; }
	}
</style>
