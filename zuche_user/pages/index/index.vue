<template>
	<view class="content">
		<!-- 全屏渐变背景 -->
		<view class="fullscreen-bg">
			<view class="bg-gradient"></view>
			<view class="bg-pattern"></view>
		</view>

		<!-- 顶部状态栏占位 -->
		<view class="status-bar"></view>

		<!-- 页面内容区 -->
		<view class="page-wrapper">
			<!-- 顶部品牌区 -->
			<view class="brand-section">
				<view class="brand-left">
					<view class="brand-title">租车出行</view>
					<view class="brand-subtitle">便捷 · 安心 · 品质</view>
				</view>
				<view class="brand-icon">
					<view class="car-icon">
						<view class="car-top"></view>
						<view class="car-body"></view>
						<view class="car-wheel left"></view>
						<view class="car-wheel right"></view>
					</view>
				</view>
			</view>

			<!-- 核心租车卡片 -->
			<view class="rental-card">
				<!-- 取车信息 -->
				<view class="info-row">
					<view class="info-item" @click="goNav('/my/address/address?type=取车&id='+pickCarAddress.id)">
						<view class="info-label">
							<view class="label-dot pickup"></view>
							<text>取车城市</text>
						</view>
						<view class="info-value text-ellipsis">
							{{pickCarAddress.city?pickCarAddress.city:pickCarAddress.province||'选择城市'}}</view>
					</view>
					<view class="info-divider"></view>
					<view class="info-item wide" @click="goNav('/my/address/address?type=取车&id='+pickCarAddress.id)">
						<view class="info-label">
							<view class="label-icon">
								<svg width="14" height="14" viewBox="0 0 14 14" fill="none">
									<path
										d="M7 1.5C4.5 1.5 2.5 3.3 2.5 5.5C2.5 8.5 7 12.5 7 12.5C7 12.5 11.5 8.5 11.5 5.5C11.5 3.3 9.5 1.5 7 1.5Z"
										fill="#2D8FFE" opacity="0.2" stroke="#2D8FFE" stroke-width="1" />
									<circle cx="7" cy="5.5" r="1.2" fill="#2D8FFE" />
								</svg>
							</view>
							<text>取车地点</text>
						</view>
						<view class="info-value text-ellipsis">{{pickCarAddress.address||'选择地点'}}</view>
					</view>
				</view>

				<!-- 异地还车开关 -->
				<view class="switch-row">
					<view class="switch-label">
						<svg width="16" height="16" viewBox="0 0 16 16" fill="none">
							<path d="M2 8L6 4L10 8L14 4" stroke="#2D8FFE" stroke-width="1.5" stroke-linecap="round"
								stroke-linejoin="round" />
							<path d="M2 12L6 8L10 12L14 8" stroke="#2D8FFE" stroke-width="1.5" stroke-linecap="round"
								stroke-linejoin="round" opacity="0.4" />
						</svg>
						<text>异地还车</text>
					</view>
					<u-switch class="distance-switch" v-model="isDistance" activeColor="#2D8FFE" inactiveColor="#E8E8E8" size="22"
						@change="change"></u-switch>
				</view>

				<!-- 还车信息（异地还车时显示） -->
				<view class="info-row return-row" v-if="isDistance == true"
					@click="goNav('/my/address/address?type=还车&id='+returnCarAddress.id)">
					<view class="info-item">
						<view class="info-label">
							<view class="label-dot return"></view>
							<text>还车城市</text>
						</view>
						<view class="info-value text-ellipsis">
							{{returnCarAddress.city?returnCarAddress.city:returnCarAddress.province||'选择城市'}}</view>
					</view>
					<view class="info-divider"></view>
					<view class="info-item wide">
						<view class="info-label">
							<view class="label-icon">
								<svg width="14" height="14" viewBox="0 0 14 14" fill="none">
									<path
										d="M7 1.5C4.5 1.5 2.5 3.3 2.5 5.5C2.5 8.5 7 12.5 7 12.5C7 12.5 11.5 8.5 11.5 5.5C11.5 3.3 9.5 1.5 7 1.5Z"
										fill="#FF6B6B" opacity="0.2" stroke="#FF6B6B" stroke-width="1" />
									<circle cx="7" cy="5.5" r="1.2" fill="#FF6B6B" />
								</svg>
							</view>
							<text>还车地点</text>
						</view>
						<view class="info-value text-ellipsis">{{returnCarAddress.address||'选择地点'}}</view>
					</view>
				</view>

				<!-- 时间选择 -->
				<view class="time-section">
					<view class="time-row pickup-row" @click="showDatetimePicker('取车时间')">
						<view class="time-row-left">
							<view class="time-row-meta">
								<view class="time-row-icon pickup-icon"></view>
								<view class="time-row-label">取车时间</view>
							</view>
							<view class="time-row-value text-ellipsis">{{pickCarDate.showDate}}</view>
						</view>
						<view class="time-row-right">
							<view class="time-row-arrow"></view>
						</view>
					</view>
					<view class="time-row return-time-row" @click="showDatetimePicker('还车时间')">
						<view class="time-row-left">
							<view class="time-row-meta">
								<view class="time-row-icon return-icon"></view>
								<view class="time-row-label">还车时间</view>
							</view>
							<view class="time-row-value text-ellipsis">{{returnCarDate.showDate}}</view>
						</view>
						<view class="time-row-right">
							<view class="time-row-arrow"></view>
						</view>
					</view>
				</view>

				<!-- 上门送取 -->
				<view class="door-service">
					<u-checkbox-group>
						<u-checkbox class="door-checkbox" v-model="isDoor" shape="circle" activeColor="#2D8FFE" label="上门送取"
							@change="changeCheckbox"></u-checkbox>
					</u-checkbox-group>
				</view>

				<!-- CTA按钮 -->
				<view class="cta-btn" @click="goCart()">
					<text>立即订车</text>
					<svg width="20" height="20" viewBox="0 0 20 20" fill="none">
						<path d="M4 10H16M16 10L11 5M16 10L11 15" stroke="white" stroke-width="2" stroke-linecap="round"
							stroke-linejoin="round" />
					</svg>
				</view>
			</view>

			<!-- Banner轮播 -->
			<view class="banner-section" :style="{ height: bannerHeight + 'px' }" v-if="bannerList.length">
				<swiper class="banner-swiper" :current="currentBannerIndex" circular autoplay interval="3000" duration="300"
					@change="onBannerChange">
					<swiper-item v-for="(item,index) in bannerList" :key="item.id || index">
						<view class="banner-slide" @click="goBanner(index,0)">
							<image class="banner-image" :src="item.imageUrl" mode="widthFix"></image>
						</view>
					</swiper-item>
				</swiper>
				<view class="banner-dots" v-if="bannerList.length > 1">
					<view class="banner-dot" :class="{ active: currentBannerIndex === index }" v-for="(item,index) in bannerList"
						:key="'dot-' + (item.id || index)"></view>
				</view>
			</view>

			<!-- 底部双图 -->
			<view class="bottom-banners" v-if="bannerBottomList.length">
				<view class="bottom-banner-item" v-for="(img, index) in bannerBottomList" :key="img.id || index"
					@click="goBanner(img, 1)">
					<image :src="img.imageUrl" mode="aspectFill" class="bottom-banner-img"></image>
				</view>
			</view>
		</view>

		<u-datetime-picker :show="showDatetime" v-model="value1" mode="date" :title="titleText" ref="datetimePicker"
			@cancel="showDatetime = false" :formatter="formatter" @confirm="confirmTime"></u-datetime-picker>
		<u-modal :show="showModal" title="提示" content="异地还车地点与取车地点相同，请重新选择地址" @cancel="showModal = false"
			@confirm="confirmModal" :showCancelButton="true"></u-modal>
	</view>
</template>

<script>
	import citySelect from '@/components/city-select/city-select.vue'
	import { isLoggedIn, requireLogin } from '@/utils/authGuard.js'
	import { syncTabBarBadgeFromStorage } from '@/utils/tabBarBadge.js'
	export default {
		data() {
			return {
				showModal: false,
				isDistance: false,
				isDoor: false,
				value1: Number(new Date()),
				showDatetime: false,
				titleText: "取车时间",
				pickCarDate: {
					showDate: '',
					saveDate: ''
				},
				pickCarAddress: {},
				returnCarDate: {
					showDate: '',
					saveDate: ''
				},
				returnCarAddress: {},
				auditStatus: '',
				nowInfo: {},
				bannerList: [],
				bannerBottomList: [],
				bannerHeights: [],
				bannerHeight: 148,
				currentBannerIndex: 0,
				bannerWidth: 0
			}
		},
		onLoad(option) {
			this.initBannerWidth()
			this.getBannerConfig()
			this.nowInfo = this.convertDateStringToTimestamp(new Date());
			this.nowInfo.nowTimestamp = new Date(this.nowInfo.saveDate).getTime()
			let that = this;
			if (isLoggedIn()) {
				this.getUserInfo()
			}
			if (option.otherInviterCode) {
				uni.setStorageSync('otherInviterCode', option.otherInviterCode)
			}
			// #ifdef MP-WEIXIN
			// 扫小程序码进入：scene 为邀请码（mpCreateQr 写入）
			if (option.scene) {
				const scene = decodeURIComponent(option.scene);
				const code = (scene.split(',')[0] || scene || '').trim();
				if (code) {
					uni.setStorageSync('otherInviterCode', code)
				}
			}
			wx.getSetting({
				success(res) {
					if (!res.authSetting['scope.writePhotosAlbum']) {
						wx.authorize({
							scope: 'scope.writePhotosAlbum',
							success() {}
						});
					}
				}
			});
			// #endif
			let now = new Date();
			let nextHour = new Date(now.getTime());
			this.pickCarDate = this.convertDateStringToTimestamp(nextHour);
			let nextDay = new Date(now.getTime() + 24 * 60 * 60 * 1000);
			this.returnCarDate = this.convertDateStringToTimestamp(nextDay);
			uni.getLocation({
				type: 'wgs84',
				success: function(res) {
					that.getCitys(res.latitude, res.longitude)
				},
				fail: function(err) {}
			});
		},
		onShow() {
			syncTabBarBadgeFromStorage()
			uni.$once('selAddress', data => {
				if (data.type == '取车') {
					this.pickCarAddress = data.addressInfo
					this.pickCarAddress.address = data.addressInfo.detailAddress
				} else {
					this.returnCarAddress = data.addressInfo
					this.returnCarAddress.address = data.addressInfo.detailAddress
				}
			})
		},
		onReady() {
			this.$refs.datetimePicker.setFormatter(this.formatter)
		},
		methods: {
			initBannerWidth() {
				const systemInfo = uni.getSystemInfoSync();
				this.bannerWidth = systemInfo.windowWidth - uni.upx2px(60);
			},
			onBannerChange(e) {
				this.currentBannerIndex = e.detail.current;
				this.updateBannerHeight();
			},
			updateBannerHeight() {
				const nextHeight = this.bannerHeights[this.currentBannerIndex];
				if (nextHeight) {
					this.bannerHeight = nextHeight;
				}
			},
			resolveBannerHeights(list) {
				if (!list || !list.length) {
					this.bannerHeights = [];
					this.bannerHeight = 148;
					return;
				}
				const tasks = list.map(item => new Promise(resolve => {
					uni.getImageInfo({
						src: item.imageUrl,
						success: res => {
							if (!res.width || !res.height || !this.bannerWidth) {
								resolve(148);
								return;
							}
							const displayHeight = Math.round(this.bannerWidth * res.height / res.width);
							resolve(displayHeight);
						},
						fail: () => resolve(148)
					});
				}));
				Promise.all(tasks).then(heights => {
					this.bannerHeights = heights;
					this.currentBannerIndex = 0;
					this.updateBannerHeight();
				});
			},
			changeCheckbox(e) {
				this.isDoor = e
			},
			getUserInfo() {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						uni.setStorageSync('isVip', res.data.isVip);
						if (res.data.isAuthentication == true) {
							this.$Request.getT('/app/userAuthentication/myInfo').then(red => {
								if (red.code == 0) {
									this.authenticationStatus = red.data.status
									if (res.data.id) {
										this.auditStatus = res.data.status
									}
								}
							})
						}
						this.$Request.getT('/app/shop/userShop').then(rep => {
							if (rep.code == 0 && rep.data) {
								uni.setStorageSync('shopId', rep.data.id)
								this.shopStatus = rep.data.status
							}
						})
					}
				});
			},
			getCitys(latitude, longitude) {
				this.$Request.get('/app/map/reverseGeocode', {
					lat: latitude,
					lng: longitude
				}).then(res => {
					if (res.code == 0) {
						this.pickCarAddress = res.data
						this.pickCarAddress.latitude = latitude
						this.pickCarAddress.longitude = longitude
						this.returnCarAddress = res.data
						this.returnCarAddress.longitude = longitude
						this.returnCarAddress.latitude = latitude
						uni.setStorageSync('city', res.data.address)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			confirmTime(e) {
				if (this.titleText == "取车时间") {
					let pickCarDate = this.convertDateStringToTimestamp(e.value)
					let pickTimestamp = new Date(pickCarDate.saveDate).getTime();
					let returnTimestamp = new Date(this.returnCarDate.saveDate).getTime();
					if (pickTimestamp < this.nowInfo.nowTimestamp) {
						return uni.showToast({
							title: '不能选择已过日期',
							icon: 'none',
							duration: 3000
						});
					}
					if (returnTimestamp <= pickTimestamp) {
						return uni.showToast({
							title: '还车时间必须晚于取车时间',
							icon: 'none',
							duration: 3000
						});
					}
					this.pickCarDate = pickCarDate
				} else {
					let returnCarDate = this.convertDateStringToTimestamp(e.value)
					let pickTimestamp = new Date(this.pickCarDate.saveDate).getTime();
					let returnTimestamp = new Date(returnCarDate.saveDate).getTime();
					if (returnTimestamp < this.nowInfo.nowTimestamp) {
						return uni.showToast({
							title: '不能选择已过日期',
							icon: 'none',
							duration: 3000
						});
					}
					if (returnTimestamp <= pickTimestamp) {
						return uni.showToast({
							title: '还车时间必须晚于取车时间',
							icon: 'none'
						});
					}
					this.returnCarDate = returnCarDate
				}
				this.showDatetime = false
			},
			convertDateStringToTimestamp(dateString) {
				var time = new Date(dateString);
				var y = time.getFullYear();
				var M = (time.getMonth() + 1) ? '0' + (time.getMonth() + 1) : (time.getMonth() + 1);
				var d = time.getDate() < 10 ? '0' + time.getDate() : time.getDate()
				return {
					saveDate: y + '-' + M + '-' + d + ' ' + '00:00:00',
					showDate: M + '月' + d + '日'
				}
			},
			showDatetimePicker(type) {
				this.titleText = type;
				this.showDatetime = true
			},
			goNav(url) {
				if (!requireLogin()) {
					return
				}
				uni.navigateTo({ url: url })
			},
			change(e) {
				this.isDistance = e
			},
			confirmModal() {
				if (!requireLogin()) {
					return
				}
				this.showModal = false
				this.persistSearchOptions()
				uni.navigateTo({
					url: '/subpackage/model/index?pickCar=' + encodeURIComponent(JSON.stringify(this.pickCarDate)) +
						'&returnCar=' + encodeURIComponent(JSON.stringify(this.returnCarDate))
				})
			},
			goCart() {
				if (!requireLogin()) {
					return
				}
				if (!this.pickCarAddress.address || (this.isDistance == true && !this.returnCarAddress.address)) {
					uni.showToast({
						title: '请选择地址',
						icon: 'none'
					})
					return
				}
				if (this.isDistance == true && this.pickCarAddress.address == this.returnCarAddress.address) {
					this.showModal = true
					return
				}
				this.persistSearchOptions()
				uni.navigateTo({
					url: '/subpackage/model/index?pickCar=' + encodeURIComponent(JSON.stringify(this.pickCarDate)) +
						'&returnCar=' + encodeURIComponent(JSON.stringify(this.returnCarDate))
				})
			},
			// 必须先于页面跳转写入，避免选车页 onLoad 读到旧的 isDoor/isDistance
			persistSearchOptions() {
				uni.setStorageSync('pickCarAddress', this.pickCarAddress)
				if (this.isDistance == true) {
					uni.setStorageSync('returnCarAddress', this.returnCarAddress)
				} else {
					uni.removeStorageSync('returnCarAddress')
				}
				uni.setStorageSync('isDoor', this.isDoor === true)
				uni.setStorageSync('isDistance', this.isDistance === true)
			},
			getBannerConfig() {
				this.$Request.postJson('/app/base/banner/page', {
					"classify": 1,
					"state": 1
				}).then(res => {
					if (res.code == 0) {
						this.bannerList = res.data.records
						this.resolveBannerHeights(this.bannerList)
					}
				})
				this.$Request.postJson('/app/base/banner/page', {
					"classify": 3,
					"state": 1
				}).then(res => {
					if (res.code == 0) {
						this.bannerBottomList = res.data.records
					}
				})
			},
			goBanner(imgMsg, type) {
				const item = type == 0 ? this.bannerList[imgMsg] : imgMsg
				if (!item) return
				this.navigateByBanner(item)
			},
			navigateByBanner(item) {
				const url = (item.url || '').trim()
				const name = item.name || ''
				const description = (item.description || item.describes || '').trim()

				if (name.indexOf('客服') !== -1 || url.indexOf('客服') !== -1 || description.indexOf('客服') !== -1) {
					return
				}
				if (!url) {
					return
				}

				if (url.indexOf('跳转小程序') !== -1) {
					const path = url.substring(url.indexOf(',') + 1).trim()
					const appId = description
					if (!appId) {
						uni.showToast({
							title: '请在备注中填写小程序appId',
							icon: 'none'
						})
						return
					}
					uni.navigateToMiniProgram({
						appId,
						path,
						envVersion: 'release'
					})
					return
				}

				if (/^https?:\/\//i.test(url)) {
					// #ifdef H5
					window.location.href = url
					// #endif
					// #ifndef H5
					uni.navigateTo({
						url: '/pages/index/webView?url=' + encodeURIComponent(url)
					})
					// #endif
					return
				}

				let path = url
				if (path.charAt(0) !== '/') {
					path = '/' + path
				}

				const tabPath = path.split('?')[0]
				const tabBarPages = ['/pages/index/index', '/pages/my/index']
				if (tabBarPages.indexOf(tabPath) !== -1) {
					uni.switchTab({
						url: tabPath
					})
					return
				}

				if (path.indexOf('/pages/') === 0 || path.indexOf('/my/') === 0 || path.indexOf('/subpackage/') === 0) {
					uni.navigateTo({
						url: path
					})
					return
				}

				uni.showToast({
					title: '链接配置无效',
					icon: 'none'
				})
			},
			formatter(type, value) {
				if (type === 'year') {
					return `${value}年`
				}
				if (type === 'month') {
					return `${value}月`
				}
				if (type === 'day') {
					return `${value}日`
				}
				if (type === 'minute') {
					return `${value}分`
				}
				if (type === 'hour') {
					return `${value}时`
				}
				return value
			},
		}
	}
</script>

<style lang="scss">
	page {
		background: #F0F4F8;
	}

	.text-ellipsis {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
		max-width: 100%;
	}

	/* 全屏背景 */
	.fullscreen-bg {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		z-index: 0;
		overflow: hidden;
	}

	.bg-gradient {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		height: 520rpx;
		background: linear-gradient(165deg, #1a6fd8 0%, #2D8FFE 35%, #4BA3FF 70%, #7BBFFF 100%);
		border-radius: 0 0 60rpx 60rpx;
	}

	.bg-pattern {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		height: 520rpx;
		background-image: radial-gradient(circle at 20% 30%, rgba(255, 255, 255, 0.08) 0%, transparent 40%),
			radial-gradient(circle at 80% 20%, rgba(255, 255, 255, 0.06) 0%, transparent 35%),
			radial-gradient(circle at 60% 70%, rgba(255, 255, 255, 0.05) 0%, transparent 30%);
		border-radius: 0 0 60rpx 60rpx;
	}

	/* 状态栏 */
	.status-bar {
		height: var(--status-bar-height);
	}

	/* 页面包装 */
	.page-wrapper {
		position: relative;
		z-index: 1;
		padding: 0 30rpx calc(42rpx + env(safe-area-inset-bottom));
	}

	/* 品牌区 */
	.brand-section {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 20rpx 8rpx 32rpx;
	}

	.brand-title {
		font-size: 48rpx;
		font-weight: 800;
		color: #FFFFFF;
		letter-spacing: 2rpx;
		text-shadow: 0 2rpx 8rpx rgba(0, 0, 0, 0.1);
	}

	.brand-subtitle {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.72);
		margin-top: 10rpx;
		letter-spacing: 4rpx;
	}

	.brand-icon {
		width: 94rpx;
		height: 94rpx;
		background: rgba(255, 255, 255, 0.15);
		border-radius: 22rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		backdrop-filter: blur(10rpx);
		border: 1rpx solid rgba(255, 255, 255, 0.2);
		box-shadow: inset 0 1rpx 0 rgba(255, 255, 255, 0.2);
	}

	.car-icon {
		position: relative;
		width: 48rpx;
		height: 40rpx;
	}

	.car-top {
		position: absolute;
		top: 2rpx;
		left: 12rpx;
		width: 24rpx;
		height: 12rpx;
		border: 3rpx solid #FFFFFF;
		border-bottom: none;
		border-radius: 10rpx 10rpx 0 0;
		opacity: 0.95;
	}

	.car-body {
		position: absolute;
		left: 4rpx;
		top: 12rpx;
		width: 40rpx;
		height: 16rpx;
		border: 3rpx solid #FFFFFF;
		border-radius: 10rpx;
	}

	.car-wheel {
		position: absolute;
		bottom: 0;
		width: 10rpx;
		height: 10rpx;
		border-radius: 50%;
		background: #FFFFFF;
	}

	.car-wheel.left {
		left: 10rpx;
	}

	.car-wheel.right {
		right: 10rpx;
	}

	/* 租车卡片 */
	.rental-card {
		background: #FFFFFF;
		border-radius: 32rpx;
		padding: 30rpx 28rpx 32rpx;
		box-shadow: 0 8rpx 40rpx rgba(45, 143, 254, 0.08), 0 2rpx 12rpx rgba(0, 0, 0, 0.04);
		margin-bottom: 24rpx;
	}

	/* 信息行 */
	.info-row {
		display: flex;
		align-items: center;
		padding: 12rpx 0;
	}

	.info-item {
		flex: 1;
		min-width: 0;
	}

	.info-item.wide {
		flex: 2;
	}

	.info-label {
		display: flex;
		align-items: center;
		margin-bottom: 8rpx;
	}

	.info-label text {
		font-size: 22rpx;
		color: #8A94A6;
		margin-left: 8rpx;
	}

	.label-dot {
		width: 10rpx;
		height: 10rpx;
		border-radius: 50%;
		flex-shrink: 0;
	}

	.label-dot.pickup {
		background: #2D8FFE;
		box-shadow: 0 0 8rpx rgba(45, 143, 254, 0.4);
	}

	.label-dot.return {
		background: #FF6B6B;
		box-shadow: 0 0 8rpx rgba(255, 107, 107, 0.4);
	}

	.label-icon {
		display: flex;
		align-items: center;
		flex-shrink: 0;
	}

	.info-value {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
		padding-left: 16rpx;
		line-height: 1.4;
	}

	.info-divider {
		width: 2rpx;
		height: 54rpx;
		background: linear-gradient(to bottom, transparent, #E8ECF2, transparent);
		margin: 0 18rpx;
		flex-shrink: 0;
	}

	/* 还车行特殊样式 */
	.return-row {
		margin-top: 0;
		padding-top: 18rpx;
		border-top: 1rpx solid #F0F2F5;
	}

	/* 异地还车开关 */
	.switch-row {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 18rpx 0;
		margin: 0;
		border-top: 1rpx solid #F0F2F5;
	}

	.switch-row+.time-section {
		margin-top: 6rpx;
	}

	.switch-label {
		display: flex;
		align-items: center;
	}

	.switch-label text {
		font-size: 24rpx;
		color: #4A5568;
		margin-left: 12rpx;
		font-weight: 500;
	}

	::v-deep .distance-switch .u-switch {
		transform: scale(0.94);
		transform-origin: right center;
	}

	/* 时间选择区 */
	.time-section {
		padding: 20rpx 0 10rpx;
		margin-top: 0;
	}

	.time-row {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 20rpx 18rpx;
		border-radius: 18rpx;
		border: 1rpx solid #EEF3F8;
		background: linear-gradient(180deg, #FCFDFF 0%, #F7FAFE 100%);
		margin-bottom: 14rpx;
	}

	.time-row:last-child {
		margin-bottom: 0;
	}

	.pickup-row {
		box-shadow: 0 6rpx 18rpx rgba(45, 143, 254, 0.05);
	}

	.return-time-row {
		box-shadow: 0 6rpx 18rpx rgba(255, 107, 107, 0.04);
	}

	.time-row-left {
		min-width: 0;
		flex: 1;
		display: flex;
		flex-direction: column;
	}

	.time-row-meta {
		display: flex;
		align-items: center;
		margin-bottom: 10rpx;
	}

	.time-row-icon {
		width: 18rpx;
		height: 18rpx;
		border-radius: 50%;
		margin-right: 10rpx;
		flex-shrink: 0;
		position: relative;
	}

	.time-row-icon::after {
		content: '';
		position: absolute;
		top: 50%;
		left: 50%;
		width: 6rpx;
		height: 6rpx;
		border-radius: 50%;
		transform: translate(-50%, -50%);
		background: #FFFFFF;
	}

	.pickup-icon {
		background: #2D8FFE;
		box-shadow: 0 0 0 6rpx rgba(45, 143, 254, 0.12);
	}

	.return-icon {
		background: #FF6B6B;
		box-shadow: 0 0 0 6rpx rgba(255, 107, 107, 0.12);
	}

	.time-row-label {
		font-size: 22rpx;
		color: #8A94A6;
		line-height: 1;
		letter-spacing: 1rpx;
	}

	.time-row-value {
		font-size: 36rpx;
		font-weight: 700;
		color: #1A1A2E;
		line-height: 1.1;
	}

	.time-row-right {
		width: 52rpx;
		height: 52rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-shrink: 0;
		margin-left: 18rpx;
		border-radius: 50%;
		background: rgba(45, 143, 254, 0.08);
	}

	.time-row-arrow {
		width: 12rpx;
		height: 12rpx;
		border-top: 3rpx solid #B9C3D0;
		border-right: 3rpx solid #B9C3D0;
		transform: rotate(45deg);
	}

	/* 上门服务 */
	.door-service {
		padding: 12rpx 0 4rpx;
	}

	::v-deep .door-service .u-checkbox__icon-wrap {
		border-color: #D0D8E0 !important;
		transform: scale(0.94);
	}

	::v-deep .door-service .u-checkbox__label {
		font-size: 24rpx !important;
		color: #4A5568 !important;
		margin-left: 10rpx !important;
	}

	/* CTA按钮 */
	.cta-btn {
		width: 100%;
		height: 92rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1a6fd8 100%);
		border-radius: 46rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-top: 22rpx;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.3);
		position: relative;
		overflow: hidden;
	}

	.cta-btn::after {
		content: '';
		position: absolute;
		top: 0;
		left: -100%;
		width: 100%;
		height: 100%;
		background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.2), transparent);
		animation: shimmer 3s infinite;
	}

	@keyframes shimmer {
		0% {
			left: -100%;
		}

		50% {
			left: 100%;
		}

		100% {
			left: 100%;
		}
	}

	.cta-btn text {
		font-size: 30rpx;
		font-weight: 700;
		color: #FFFFFF;
		margin-right: 12rpx;
		letter-spacing: 2rpx;
	}

	/* Banner区 */
	.banner-section {
		margin-bottom: 20rpx;
		border-radius: 22rpx;
		overflow: hidden;
		box-shadow: 0 6rpx 22rpx rgba(36, 65, 108, 0.08);
		position: relative;
		background: #FFFFFF;
	}

	.banner-swiper {
		width: 100%;
		height: 100%;
	}

	.banner-slide {
		width: 100%;
		height: 100%;
	}

	.banner-image {
		width: 100%;
		display: block;
	}

	.banner-dots {
		position: absolute;
		left: 50%;
		bottom: 14rpx;
		transform: translateX(-50%);
		display: flex;
		align-items: center;
		gap: 10rpx;
		z-index: 2;
	}

	.banner-dot {
		width: 18rpx;
		height: 6rpx;
		border-radius: 999rpx;
		background: rgba(255, 255, 255, 0.65);
		transition: all 0.2s ease;
	}

	.banner-dot.active {
		width: 32rpx;
		background: #2D8FFE;
	}

	/* 底部双图 */
	.bottom-banners {
		display: flex;
		gap: 16rpx;
		margin-top: 6rpx;
	}

	.bottom-banner-item {
		flex: 1;
		height: 152rpx;
		border-radius: 20rpx;
		overflow: hidden;
		position: relative;
		background: #FFFFFF;
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.06);
	}

	.bottom-banner-img {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.bottom-banner-overlay {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(to top, rgba(0, 0, 0, 0.15) 0%, transparent 50%);
		pointer-events: none;
	}
</style>
