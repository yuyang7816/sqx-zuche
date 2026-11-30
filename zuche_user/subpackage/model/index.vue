<template>
	<view>
		<!-- 顶部搜索筛选栏 -->
		<view class="headTop">
			<view class="headTop-bg"></view>
			<view class="headTop-content">
				<view class="headInput">
					<view class="location-box">
						<svg width="14" height="14" viewBox="0 0 14 14" fill="none" style="margin-right:6rpx;flex-shrink:0;">
							<path
								d="M7 1.5C4.5 1.5 2.5 3.3 2.5 5.5C2.5 8.5 7 12.5 7 12.5C7 12.5 11.5 8.5 11.5 5.5C11.5 3.3 9.5 1.5 7 1.5Z"
								fill="#2D8FFE" opacity="0.15" stroke="#2D8FFE" stroke-width="1" />
							<circle cx="7" cy="5.5" r="1.2" fill="#2D8FFE" />
						</svg>
						<text class="location-text text-ellipsis">{{city?city:pickCarAddress.address||'选择位置'}}</text>
					</view>
					<view class="date-box">
						<view class="date-item" @click="showDatetimePicker('取车时间')">
							<text>{{pickCarDate.showDate}}</text>
						</view>
						<view class="date-arrow">
							<svg width="16" height="16" viewBox="0 0 16 16" fill="none">
								<path d="M4 8H12M12 8L8 4M12 8L8 12" stroke="#2D8FFE" stroke-width="1.5" stroke-linecap="round"
									stroke-linejoin="round" />
							</svg>
						</view>
						<view class="date-item" @click="showDatetimePicker('还车时间')">
							<text>{{returnCarDate.showDate}}</text>
						</view>
					</view>
				</view>
				<view class="filter-bar">
					<ren-dropdown-filter :filterData='filterData' :border="false" :defaultIndex='defaultIndex'
						@onSelected='change' class="u-skeleton-rect"></ren-dropdown-filter>
				</view>
			</view>
		</view>

		<!-- 主体内容区 -->
		<view class="menu">
			<!-- 左侧分类菜单 -->
			<view class="menuLeft">
				<scroll-view scroll-y="true" class="menuLeft-scroll">
					<view :class="current==index?'active':''" @click="qeihuan(item.id,index)" class="menuLeft-scroll-item"
						v-for="(item,index) in carTypeList" :key="index">
						<text class="type-text text-ellipsis">{{item.typeName}}</text>
						<view class="active-indicator" v-if="current==index"></view>
					</view>
				</scroll-view>
			</view>
			<!-- 右侧车辆列表 -->
			<view class="menuRight">
				<scroll-view scroll-y="true" class="menuRight-scroll" @scrolltolower="reachbottom">
					<view class="menuRight_box" v-for="(item,index) in carList" :key='index' @click="showShopList(item)">
						<view class="car-main">
							<view class="car-image-wrap">
								<image :src="item.cover?item.cover:'../static/che.png'" mode="aspectFill" class="car-image"></image>
							</view>
							<view class="car-info">
								<view class="car-name text-ellipsis">{{item.modelName||''}}</view>
								<view class="car-tags">
									<text class="tag">{{item.gearbox||'自动'}}</text>
									<text class="tag">{{item.seatNum||'5'}}座</text>
									<text class="tag">{{item.structureName||''}}</text>
								</view>
							</view>
						</view>
						<view class="car-bottom">
							<view class="detail-btn" @click.stop="goDetail(item)">
								<text>车辆详情</text>
								<svg width="12" height="12" viewBox="0 0 12 12" fill="none">
									<path d="M4.5 2.5L8 6L4.5 9.5" stroke="#2D8FFE" stroke-width="1.5" stroke-linecap="round"
										stroke-linejoin="round" />
								</svg>
							</view>
							<view class="price-box">
								<text class="price-symbol">￥</text>
								<text class="price-num">{{(isVip == 1?item.vipPrice:item.price)||'0'}}</text>
								<text class="price-unit">/日均</text>
							</view>
							</view>
					</view>

					<u-loadmore v-if="carList.length>10" :status="status" :loadmoreText="loadingText" :loadingText="loadmoreText"
						:nomoreText="nomoreText" />
					<u-empty mode="data" v-if="carList.length == 0" text="暂无数据"></u-empty>
				</scroll-view>
			</view>
		</view>

		<!-- 店铺选择弹窗 -->
		<u-popup :show="show" @close="show = false" :round="24" mode="bottom">
			<view class="popupbox">
				<!-- 弹窗顶部车辆信息 -->
				<view class="popup-header">
					<view class="popup-car-image">
						<image :src="carInfo.cover?carInfo.cover:'/subpackage/static/che.png'" mode="aspectFill"></image>
					</view>
					<view class="popup-car-info">
						<view class="popup-car-name text-ellipsis">{{carInfo.brandName||''}}{{carInfo.modelName||''}}</view>
						<view class="popup-car-tags">
							<text class="tag">{{carInfo.gearbox||''}}</text>
							<text class="tag">{{carInfo.seatNum||''}}座</text>
							<text class="tag">{{carInfo.structureName}}</text>
						</view>
					</view>
				</view>
				<view class="popup-divider"></view>
				<!-- 店铺列表 -->
				<scroll-view scroll-y="true" class="scroll-Y" @scrolltoupper="upper" @scrolltolower="lower" @scroll="scroll">
					<view class="shop-item" v-for="(item,index) in shopList" @click="goShopInfo(item)" :key="index">
						<view class="shop-main">
							<view class="shop-header">
								<view class="shop-name text-ellipsis">{{item.shopName||''}}</view>
								<view class="shop-hours">
									<svg width="12" height="12" viewBox="0 0 12 12" fill="none" style="margin-right:4rpx;">
										<circle cx="6" cy="6" r="5" stroke="#999" stroke-width="1" fill="none" />
										<path d="M6 3V6L8 7" stroke="#999" stroke-width="1" stroke-linecap="round" />
									</svg>
									<text>{{item.businessHours||'暂无'}}</text>
								</view>
							</view>
							<view class="shop-tags">
								<text class="tag-item" v-for="tag in getTagList(item.tags)" :key="tag">{{tag}}</text>
							</view>
							<view class="shop-footer">
								<view class="shop-rating">
									<text class="rating-num">{{item.evaluateStar||'0.0'}}</text>
									<text class="rating-text">分</text>
									<u-rate :count="item.evaluateStar" readonly size="12" gutter="1" :value="item.evaluateStar"
										activeColor="#FF6411"></u-rate>
									<u-rate :count="5 - Number(item.evaluateStar)" :value="5 - Number(item.evaluateStar)" readonly
										disabled size="12" gutter="1"></u-rate>
								</view>
								<view class="shop-price">
									<text class="price-symbol">￥</text>
									<text class="price-num">{{isVip == 1?item.vipPrice:item.price||'0'}}</text>
									<text class="price-unit">/日均</text>
									<svg width="14" height="14" viewBox="0 0 14 14" fill="none" style="margin-left:8rpx;">
										<path d="M5 3L9.5 7L5 11" stroke="#2D8FFE" stroke-width="1.5" stroke-linecap="round"
											stroke-linejoin="round" />
									</svg>
								</view>
							</view>
						</view>
						<view class="shop-divider"></view>
					</view>
				</scroll-view>
			</view>
		</u-popup>

		<u-datetime-picker :show="showDatetime" v-model="value1" mode="date" :title="titleText" ref="datetimePicker"
			@cancel="showDatetime = false" :formatter="formatter" @confirm="confirmTime"></u-datetime-picker>
	</view>
</template>

<script>
	import { buildTakeBackFilter } from '@/utils/index.js'
	export default {
		data() {
			return {
				value1: Number(new Date()),
				value2: '',
				value3: '',
				showDatetime: false,
				pickCar: "",
				returnCar: "",
				defaultIndex: [0, 0, 0],
				filterData: [
					[{
							label: '综合排序',
							value: '',
						},
						{
							label: '距离优先',
							value: 3,
						},
						{
							label: '人气优先',
							value: 2,
						},
						{
							label: '同城优先',
							value: 1,
						}
					],
					[{
						label: '品牌',
						value: '',
					}],
					[{
							label: '价格',
							value: '',
						},
						{
							label: '从高到低',
							value: '2',
						},
						{
							label: '从低到高',
							value: '1',
						}
					],
				],
				current: 0,
				show: false,
				list: [{
					id: 1,
					value: 4
				}, {
					id: 2,
					value: 4
				}, {
					id: 2,
					value: 4
				}, {
					id: 1,
					value: 4
				}],
				carTypeList: [],
				page: 1,
				pages: 1,
				limit: 10,
				typeName: '',
				typeId: '',
				carList: [],
				carInfo: {},
				shopList: [],
				pickCarDate: {},
				returnCarDate: {},
				titleText: '',
				isDoor: '',
				pickCarAddress: {},
				returnCarAddress: {},
				city: '',
				isVip: 2,
				nowInfo: {},
				brandId: '',
				priceSort: '',
				pageLoadingCount: 0
			}
		},
		onLoad(option) {
			this.nowInfo = this.convertDateStringToTimestamp(new Date());
			this.nowInfo.nowTimestamp = new Date(this.nowInfo.saveDate).getTime()
			this.pickCarDate = JSON.parse(decodeURIComponent(option.pickCar));
			this.returnCarDate = JSON.parse(decodeURIComponent(option.returnCar));
			this.isDoor = uni.getStorageSync('isDoor')
			if (uni.getStorageSync('pickCarAddress')) {
				this.pickCarAddress = uni.getStorageSync('pickCarAddress')
			} else {
				this.city = uni.getStorageSync('city')
			}
			if (uni.getStorageSync('returnCarAddress')) {
				this.returnCarAddress = uni.getStorageSync('returnCarAddress')
			}
			this.loadPageData()
		},
		onReady() {
			this.$refs.datetimePicker.setFormatter(this.formatter)
		},
		methods: {
			showPageLoading(title = '页面加载中...') {
				if (this.pageLoadingCount === 0) {
					uni.showLoading({
						title,
						mask: true
					})
				}
				this.pageLoadingCount += 1
			},
			hidePageLoading() {
				if (this.pageLoadingCount > 0) {
					this.pageLoadingCount -= 1
				}
				if (this.pageLoadingCount === 0) {
					uni.hideLoading()
				}
			},
			loadPageData() {
				this.showPageLoading()
				const tasks = [
					this.getList({
						silent: true
					}),
					this.getCarList({
						silent: true
					}),
					this.popupTypeData({
						silent: true
					})
				]
				if (uni.getStorageSync('userId')) {
					tasks.push(this.getUserInfo({
						silent: true
					}))
				}
				Promise.all(tasks).finally(() => {
					this.hidePageLoading()
				})
			},
			getTagList(tags) {
				if (!tags) {
					return []
				}
				return tags.split(',').map(item => item.trim()).filter(Boolean)
			},
			popupTypeData(options = {}) {
				const {
					silent = false
				} = options
				let data = {
					page: this.page,
					limit: this.limit,
					brandName: ''
				}
				if (!silent) {
					this.showPageLoading('加载中...')
				}
				return this.$Request.postJson('/app/brand/page', data).then(res => {
					if (res.code === 0) {
						this.filterData[1] = this.filterData[1].slice(0, 1)
						res.data.records.map(item => {
							this.filterData[1].push({
								label: item.brandName,
								value: item.id,
							})
						})
					}
				}).catch(() => {
					return Promise.resolve()
				}).finally(() => {
					if (!silent) {
						this.hidePageLoading()
					}
				});
			},
			change(e) {
				this.priceSort = e[2][0].value
				this.brandId = e[1][0].value
				this.page = 1
				this.getCarList()
			},
			getUserInfo(options = {}) {
				const {
					silent = false
				} = options
				if (!silent) {
					this.showPageLoading('加载中...')
				}
				return this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						uni.setStorageSync('isVip', res.data.isVip);
						this.isVip = res.data.isVip
					}
				}).catch(() => {
					return Promise.resolve()
				}).finally(() => {
					if (!silent) {
						this.hidePageLoading()
					}
				});
			},
			showDatetimePicker(type) {
				this.titleText = type
				this.showDatetime = true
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
				var h = time.getHours() < 10 ? '0' + time.getHours() : time.getHours();
				var m = time.getMinutes() < 10 ? '0' + time.getMinutes() : time.getMinutes();
				var s = time.getSeconds() < 10 ? '0' + time.getSeconds() : time.getSeconds();
				return {
					saveDate: y + '-' + M + '-' + d + ' ' + '00:00:00',
					showDate: M + '月' + d + '日'
				}
			},
			qeihuan(id, index) {
				this.current = index
				this.typeId = id
				this.page = 1
				this.getCarList()
			},
			showShopList(item) {
				this.show = true
				this.carInfo = item
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.get('/app/shop/getByModelId', {
					modelId: item.modelId,
					...buildTakeBackFilter()
				}).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.shopList = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			getCarList(options = {}) {
				const {
					silent = false
				} = options
				if (!silent) {
					uni.showLoading({
						title: '加载中...'
					})
				}
				let data = {
					page: this.page,
					limit: this.limit,
					typeId: this.typeId,
					status: 1,
					priceSort: this.priceSort,
					brandId: this.brandId,
					...buildTakeBackFilter()
				}
				return this.$Request.postJson('/app/information/page', data).then(res => {
					if (res.code === 0) {
						this.pages = res.data.totalPage
						if (this.page == 1) {
							this.carList = res.data.records
						} else {
							this.carList = [...this.carList, ...res.data.records]
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.stopPullDownRefresh();
				}).catch(() => {
					return Promise.resolve()
				}).finally(() => {
					uni.stopPullDownRefresh();
					if (!silent) {
						uni.hideLoading();
					}
				});
			},
			getList(options = {}) {
				const {
					silent = false
				} = options
				let data = {
					page: this.page,
					limit: 999,
					typeName: this.typeName
				}
				if (!silent) {
					this.showPageLoading('加载中...')
				}
				return this.$Request.postJson('/app/type/page', data).then(res => {
					if (res.code === 0) {
						this.carTypeList = res.data.records
						this.carTypeList.unshift({
							typeName: '全部车型',
							id: ''
						})
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				}).catch(() => {
					return Promise.resolve()
				}).finally(() => {
					uni.stopPullDownRefresh();
					if (!silent) {
						this.hidePageLoading()
					}
				});
			},
			goDetail(item) {
				this.show = false
				uni.navigateTo({
					url: '/subpackage/model/detail?informationId=' + item.id
				})
				uni.setStorageSync('pickCarDate', this.pickCarDate)
				uni.setStorageSync('returnCarDate', this.returnCarDate)
			},
			goShopInfo(item) {
				this.show = false
				uni.navigateTo({
					url: '/subpackage/model/shopInfo?shopId=' + item.id
				})
				uni.setStorageSync('pickCarDate', this.pickCarDate)
				uni.setStorageSync('returnCarDate', this.returnCarDate)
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
			reachbottom(e) {
				if (this.page < this.pages) {
					this.page += 1
					this.getCarList();
				}
			}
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

	/* ========== 顶部搜索筛选栏 ========== */
	.headTop {
		position: fixed;
		/* #ifdef H5 */
		// top: 85rpx;
		/* #endif */
		/* #ifndef H5 */
		top: 0;
		/* #endif */
		left: 0;
		right: 0;
		z-index: 99;
	}

	.headTop-bg {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		height: 100%;
		background: linear-gradient(180deg, #FFFFFF 0%, #F8FAFD 100%);
		box-shadow: 0 2rpx 16rpx rgba(0, 0, 0, 0.04);
	}

	.headTop-content {
		position: relative;
		z-index: 1;
		padding: 16rpx 30rpx 0;
	}

	.headInput {
		height: 72rpx;
		background: #F0F4F8;
		border-radius: 36rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 0 24rpx;
		border: 1rpx solid rgba(45, 143, 254, 0.08);
	}

	.location-box {
		display: flex;
		align-items: center;
		flex-shrink: 0;
		max-width: 45%;
	}

	.location-text {
		font-size: 26rpx;
		font-weight: 600;
		color: #1A1A2E;
	}

	.date-box {
		display: flex;
		align-items: center;
		flex-shrink: 0;
	}

	.date-item {
		font-size: 24rpx;
		color: #4A5568;
		font-weight: 500;
		padding: 4rpx 12rpx;
		background: rgba(45, 143, 254, 0.06);
		border-radius: 8rpx;
	}

	.date-arrow {
		padding: 0 12rpx;
		display: flex;
		align-items: center;
	}

	.filter-bar {
		margin-top: 12rpx;
		padding-bottom: 12rpx;
		margin-left: -30rpx;
		margin-right: -30rpx;
	}

	::v-deep .filter-wrapper {
		width: 100% !important;
		border-radius: 0;
		overflow: hidden;
	}

	::v-deep .filter-wrapper .inner-wrapper {
		background: transparent;
	}

	::v-deep .filter-wrapper .inner-wrapper .navs {
		background: #FFFFFF !important;
		border-radius: 0;
		box-shadow: 0 6rpx 20rpx rgba(17, 24, 39, 0.04);
	}

	::v-deep .filter-wrapper .inner-wrapper .popup {
		background: #FFFFFF;
		box-shadow: 0 12rpx 36rpx rgba(17, 24, 39, 0.08);
		border-radius: 0;
		overflow: hidden;
	}

	::v-deep .filter-wrapper .inner-wrapper .mask.show {
		height: 90vh !important;
		margin-top: 87px !important;
	}

	::v-deep .filter-wrapper .inner-wrapper .popup .item-opt:last-child {
		border-bottom: none;
	}

	/* ========== 主体内容区 ========== */
	.menu {
		width: 100%;
		/* #ifdef H5 */
		height: calc(100vh - 90px);
		/* #endif */
		/* #ifdef MP-WEIXIN */
		height: calc(100vh - 90px);
		/* #endif */
		/* #ifdef APP */
		height: calc(100vh - 90px);
		/* #endif */
		display: flex;
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		z-index: 1;
		overflow: hidden;
	}

	/* ========== 左侧分类菜单 ========== */
	.menuLeft {
		width: 28%;
		height: 100%;
		background: #F0F4F8;
		border-right: 1rpx solid rgba(0, 0, 0, 0.03);
	}

	.menuLeft-scroll {
		width: 100%;
		height: 100%;
	}

	.menuLeft-scroll-item {
		width: 100%;
		min-height: 100rpx;
		display: flex;
		justify-content: center;
		align-items: center;
		font-size: 26rpx;
		color: #6B7280;
		position: relative;
		padding: 0 16rpx;
		box-sizing: border-box;
	}

	.type-text {
		text-align: center;
	}

	.menuLeft-scroll-item.active {
		background: #FFFFFF;
		color: #2D8FFE;
		font-weight: 700;
	}

	.active-indicator {
		position: absolute;
		left: 0;
		top: 50%;
		transform: translateY(-50%);
		width: 6rpx;
		height: 32rpx;
		background: linear-gradient(180deg, #2D8FFE 0%, #4BA3FF 100%);
		border-radius: 0 4rpx 4rpx 0;
	}

	/* ========== 右侧车辆列表 ========== */
	.menuRight {
		width: 72%;
		height: 100%;
		padding: 20rpx;
		overflow-y: scroll;
		background: #F0F4F8;
	}

	.menuRight-scroll {
		width: 100%;
		height: calc(100% - 0rpx);
	}

	/* 车辆卡片 */
	.menuRight_box {
		margin-bottom: 20rpx;
		background: #FFFFFF;
		border-radius: 20rpx;
		padding: 24rpx;
		display: flex;
		flex-direction: column;
		gap: 16rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		transition: transform 0.2s ease;
	}

	.car-main {
		display: flex;
		gap: 20rpx;
		align-items: stretch;
	}

	.car-image-wrap {
		width: 180rpx;
		height: 120rpx;
		border-radius: 16rpx;
		overflow: hidden;
		flex-shrink: 0;
		background: #F8FAFD;
	}

	.car-image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.car-info {
		flex: 1;
		min-width: 0;
		display: flex;
		flex-direction: column;
		justify-content: space-between;
	}

	.car-name {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
		line-height: 1.3;
	}

	.car-tags {
		display: flex;
		flex-wrap: wrap;
		gap: 8rpx;
		margin-top: 8rpx;
	}

	.car-tags .tag {
		font-size: 20rpx;
		color: #8A94A6;
		background: #F0F4F8;
		padding: 4rpx 12rpx;
		border-radius: 6rpx;
	}

	.car-bottom {
		display: flex;
		flex-direction: row;
		align-items: center;
		justify-content: space-between;
		margin-top: 16rpx;
		gap: 12rpx;
	}

	.detail-btn {
		display: flex;
		align-items: center;
		justify-content: flex-start;
		height: auto;
		padding: 0;
		font-size: 20rpx;
		color: #2D8FFE;
		font-weight: 600;
		gap: 4rpx;
		white-space: nowrap;
		flex-shrink: 0;
	}

	.price-box {
		display: flex;
		align-items: baseline;
		justify-content: flex-end;
		margin-left: auto;
		min-width: 0;
		white-space: nowrap;
	}

	.price-symbol {
		font-size: 22rpx;
		color: #FF4D4F;
		font-weight: 600;
	}

	.price-num {
		font-size: 36rpx;
		color: #FF4D4F;
		font-weight: 800;
		line-height: 1;
	}

	.price-unit {
		font-size: 20rpx;
		color: #999999;
		margin-left: 4rpx;
		white-space: nowrap;
	}

	/* ========== 弹窗 ========== */
	.popupbox {
		background: #FFFFFF;
		border-radius: 32rpx 32rpx 0 0;
		max-height: 80vh;
		overflow: hidden;
	}

	.popup-header {
		display: flex;
		align-items: center;
		gap: 20rpx;
		padding: 32rpx;
		background: #FFFFFF;
	}

	.popup-car-image {
		width: 200rpx;
		height: 130rpx;
		border-radius: 16rpx;
		overflow: hidden;
		flex-shrink: 0;
		background: #F8FAFD;
	}

	.popup-car-image image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.popup-car-info {
		flex: 1;
		min-width: 0;
	}

	.popup-car-name {
		font-size: 32rpx;
		font-weight: 700;
		color: #1A1A2E;
		line-height: 1.3;
	}

	.popup-car-tags {
		display: flex;
		flex-wrap: wrap;
		gap: 8rpx;
		margin-top: 12rpx;
	}

	.popup-car-tags .tag {
		font-size: 22rpx;
		color: #8A94A6;
		background: #F0F4F8;
		padding: 4rpx 12rpx;
		border-radius: 6rpx;
	}

	.popup-divider {
		width: 100%;
		height: 1rpx;
		background: linear-gradient(to right, transparent, #E8ECF2, transparent);
	}

	.scroll-Y {
		height: calc(80vh - 208rpx);
	}

	/* 店铺项 */
	.shop-item {
		padding: 0 32rpx;
	}

	.shop-tags:empty {
		display: none;
	}

	.shop-main {
		padding: 28rpx 0;
	}

	.shop-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		gap: 16rpx;
	}

	.shop-name {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
		flex: 1;
		min-width: 0;
	}

	.shop-hours {
		display: flex;
		align-items: center;
		font-size: 22rpx;
		color: #999999;
		flex-shrink: 0;
	}

	.shop-tags {
		display: flex;
		flex-wrap: wrap;
		gap: 10rpx;
		margin-top: 14rpx;
	}

	.tag-item {
		font-size: 20rpx;
		color: #2D8FFE;
		background: rgba(45, 143, 254, 0.08);
		padding: 6rpx 14rpx;
		border-radius: 8rpx;
		font-weight: 500;
	}

	.shop-footer {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-top: 18rpx;
	}

	.shop-rating {
		display: flex;
		align-items: center;
		gap: 6rpx;
	}

	.rating-num {
		font-size: 28rpx;
		font-weight: 800;
		color: #FF6411;
	}

	.rating-text {
		font-size: 22rpx;
		color: #999999;
		margin-right: 8rpx;
	}

	.shop-price {
		display: flex;
		align-items: baseline;
	}

	.shop-price .price-symbol {
		font-size: 22rpx;
		color: #FF4D4F;
		font-weight: 600;
	}

	.shop-price .price-num {
		font-size: 36rpx;
		color: #FF4D4F;
		font-weight: 800;
		line-height: 1;
	}

	.shop-price .price-unit {
		font-size: 20rpx;
		color: #999999;
		margin-left: 4rpx;
	}

	.shop-divider {
		width: 100%;
		height: 1rpx;
		background: #F0F2F5;
	}
</style>
