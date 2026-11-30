<template>
	<view class="address-page">
		<!-- 顶部主题色区域 -->
		<view class="top-bar">
			<view class="top-bg">
				<view class="top-glow"></view>
			</view>
			<view class="top-content">
				<!-- 页面标题 -->
				<!-- <view class="page-title">
					<view class="title-icon" @click="navBack">
						<view class="back-arrow"></view>
					</view>
					<text class="title-text">选择地址</text>
					<view class="title-placeholder"></view>
				</view> -->

				<!-- 搜索卡片 -->
				<view class="search-card">
					<view class="search-row">
						<view class="city-selector">
							<view class="city-icon">
								<view class="loc-pin"></view>
							</view>
							<text class="city-name">{{city || '定位中'}}</text>
							<view class="city-arrow">
								<view class="arr-line"></view>
								<view class="arr-head"></view>
							</view>
						</view>
						<view class="search-divider"></view>
						<view class="search-input-wrap compact-search">
							<u-search @search="search" shape="round" :showAction="false" height="56" placeholder="搜索地址"
								v-model="searchAddress" @clear="clear" @change="change" bgColor="#F5F7FA"
								searchIconColor="#8B95A5" placeholderColor="#C5CCD6" color="#1a1a2e"></u-search>
						</view>
					</view>
				</view>
			</view>
		</view>

		<!-- 主内容区 -->
		<view class="main-content">
			<!-- 地址列表 -->
			<view class="address-list" v-if="addressList.length > 0">
				<view class="list-header">
					<view class="header-left">
						<view class="header-dot"></view>
						<text>我的地址</text>
					</view>
					<text class="header-count">{{addressList.length}}个</text>
				</view>

				<view class="address-item" v-for="(item,index) in addressList" :key="index"
					:class="{'active-item': item.checked, 'slide-in': true}"
					:style="{'animation-delay': index * 0.05 + 's'}"
					@click="selectAddress(item)">
					<view class="item-left">
						<view class="location-icon" :class="item.checked ? 'active-icon' : ''">
							<view class="loc-marker"></view>
						</view>
						<view class="item-info">
							<view class="info-top">
								<text class="detail-address">{{item.detailAddress||''}}</text>
							</view>
							<view class="info-bottom">
								<text class="full-address">{{item.province||''}}{{item.city||''}}{{item.district||''}}</text>
							</view>
						</view>
					</view>
					<view class="item-right" @click.stop="delAddress(item)" v-if="isSelId != item.id">
						<view class="del-btn">
							<view class="del-icon">
								<view class="del-line"></view>
							</view>
						</view>
					</view>
					<view class="item-right" v-else>
						<view class="selected-badge">
							<u-icon name="checkbox-mark" color="#2D8FFE" size="32"></u-icon>
						</view>
					</view>
				</view>

				<u-loadmore v-if="addressList.length>=8" :status="status" lineColor="#E8ECF2" />
			</view>

			<!-- 空状态 -->
			<view class="empty-state" v-if="addressList.length==0">
				<view class="empty-icon">
					<view class="empty-pin"></view>
					<view class="empty-ring r1"></view>
					<view class="empty-ring r2"></view>
				</view>
				<text class="empty-title">暂无地址</text>
				<text class="empty-sub">点击下方按钮添加您的第一个地址</text>
			</view>
		</view>

		<!-- 底部添加按钮 -->
		<view class="bottom-bar">
			<view class="add-btn" @click="selectCity">
				<view class="btn-shine"></view>
				<view class="btn-icon">
					<view class="plus-h"></view>
					<view class="plus-v"></view>
				</view>
				<text class="btn-text">添加新地址</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				keyword: '',
				city: '',
				searchAddress: '',
				page: 1,
				limit: 10,
				totalPages: 10,
				status: 'loadmore',
				addressList: [],
				type: '',
				isSelId: ''
			};
		},
		onLoad(option) {
			let that = this;
			uni.getLocation({
				type: 'wgs84',
				success: function(res) {
					console.log('当前位置的经度：' + res.longitude);
					console.log('当前位置的纬度：' + res.latitude);
					that.getCitys(res.latitude, res.longitude, 'get')
				},
				fail: function(err) {
				}
			});
			this.getAddressList()
			if (option.type) {
				this.type = option.type
			}
			if (option.id) {
				this.isSelId = option.id
			}

		},
		methods: {
			navBack() {
				uni.navigateBack();
			},
			delAddress(item) {
				let that = this;
				uni.showModal({
					title: '提示',
					content: '确认删除当前地址信息吗？',
					success: function(res) {
						if (res.confirm) {
							that.$Request.postJson('/app/userAddress/delete', {
								id: item.id
							}).then(red => {
								if (red.code == 0) {
									uni.showToast({
										title: '删除成功',
										icon: 'none'
									})
									setTimeout(() => {
										that.page = 1
										that.getAddressList()
									})
								} else {
									uni.showToast({
										title: red.msg,
										icon: 'none'
									})
								}
							})
						}
					}
				})
			},
			selectCity() {
				let that = this;
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
						that.getCitys(res.latitude, res.longitude, 'save', res.name)
					}
				});
			},
			getCitys(latitude, longitude, type, address) {
				this.$Request.get('/app/map/reverseGeocode', {
					lat: latitude,
					lng: longitude
				}).then(res => {
					if (res.code == 0) {
						if (type == 'save') {
							this.$Request.postJson('/app/userAddress/save', {
								userId: uni.getStorageSync('userId'),
								longitude: longitude,
								latitude: latitude,
								province: res.data.province,
								city: res.data.city,
								district: res.data.district,
								detailAddress: address,
								isDefault: 0
							}).then(red => {
								if (red.code == 0) {
									setTimeout(() => {
										this.page = 1
										this.getAddressList()
									}, 500)
								} else {
									uni.showToast({
										title: red.msg,
										icon: 'none'
									})
								}
							})
						} else {
							this.city = res.data.city
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			getAddressList() {
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId'),
					city: this.searchAddress
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/userAddress/page', data).then(res => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					if (res.code == 0) {
						this.totalPages = res.data.pages
						if (this.page < this.totalPages) {
							this.status = 'loadmore';
						} else {
							this.status = 'nomore';
						}
						res.data.records.map((item, index) => {
							console.log(this.isSelId == item.id, this.isSelId, item.id, "sssssssssssssss")
							if (this.isSelId == item.id) {
								item.checked = true
							} else {
								item.checked = false
							}
						})
						if (this.page === 1) {
							this.addressList = res.data.records
						} else {
							this.addressList = this.addressList.concat(res.data.records)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			selectAddress(row) {
				this.addressList.map(item => {
					item.checked = false
				})
				row.checked = true
				uni.$emit('selAddress', {
					addressInfo: row,
					type: this.type
				})
				uni.navigateBack()
			},
			search(e) {
				console.log(e, "eeeeeee")
				if (e) {
					this.searchAddress = e
					this.page = 1
					this.getAddressList()
				}
			},
			clear() {
				this.searchAddress = ''
				this.page = 1
				this.getAddressList()
			},
			change(e) {
				if (e.length == 0) {
					this.searchAddress = ''
					this.page = 1
					this.getAddressList()
				}
			}
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getAddressList();
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getAddressList();
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #F5F7FA;
		font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', sans-serif;
	}

	/* ========== 顶部主题色区域 ========== */
	.top-bar {
		position: relative;
		background: linear-gradient(180deg, #1a6fd6 0%, #2D8FFE 60%, #4A9FFF 100%);
		padding-bottom: 28rpx;
		border-radius: 0 0 40rpx 40rpx;
		overflow: hidden;
	}

	.top-bg {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
	}

	.top-glow {
		position: absolute;
		width: 500rpx;
		height: 500rpx;
		border-radius: 50%;
		background: radial-gradient(circle, rgba(255,255,255,0.15) 0%, transparent 60%);
		top: -150rpx;
		right: -100rpx;
	}

	.top-content {
		position: relative;
		z-index: 2;
		padding: 32rpx 30rpx 0;
	}

	/* 页面标题 */
	.page-title {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 20rpx;
	}

	.title-icon {
		width: 56rpx;
		height: 56rpx;
		border-radius: 16rpx;
		background: rgba(255,255,255,0.15);
		backdrop-filter: blur(8rpx);
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.back-arrow {
		width: 20rpx;
		height: 20rpx;
		border-left: 3rpx solid #FFFFFF;
		border-bottom: 3rpx solid #FFFFFF;
		transform: rotate(45deg);
		margin-left: 6rpx;
	}

	.title-text {
		font-size: 34rpx;
		font-weight: 700;
		color: #FFFFFF;
		letter-spacing: 2rpx;
	}

	.title-placeholder {
		width: 56rpx;
	}

	/* 搜索卡片 */
	.search-card {
		background: #FFFFFF;
		border-radius: 20rpx;
		padding: 10rpx 16rpx;
		box-shadow: 0 8rpx 32rpx rgba(26, 111, 214, 0.15);
	}

	.search-row {
		display: flex;
		align-items: center;
		height: 56rpx;
	}

	.city-selector {
		display: flex;
		align-items: center;
		padding-right: 12rpx;
		flex-shrink: 0;
	}

	.city-icon {
		width: 34rpx;
		height: 34rpx;
		border-radius: 8rpx;
		background: linear-gradient(135deg, #EBF5FF 0%, #DBEAFE 100%);
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 8rpx;
	}

	.loc-pin {
		width: 14rpx;
		height: 18rpx;
		position: relative;
	}

	.loc-pin::before {
		content: '';
		position: absolute;
		top: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 12rpx;
		height: 12rpx;
		border-radius: 50% 50% 50% 0;
		background: #2D8FFE;
		transform: translateX(-50%) rotate(-45deg);
	}

	.loc-pin::after {
		content: '';
		position: absolute;
		top: 4rpx;
		left: 50%;
		transform: translateX(-50%);
		width: 4rpx;
		height: 4rpx;
		border-radius: 50%;
		background: #FFFFFF;
	}

	.city-name {
		font-size: 24rpx;
		font-weight: 600;
		color: #1a1a2e;
		max-width: 124rpx;
		white-space: nowrap;
		overflow: hidden;
		text-overflow: ellipsis;
	}

	.city-arrow {
		display: flex;
		align-items: center;
		margin-left: 6rpx;
	}

	.arr-line {
		width: 10rpx;
		height: 2rpx;
		background: #C5CCD6;
	}

	.arr-head {
		width: 0;
		height: 0;
		border-top: 4rpx solid transparent;
		border-bottom: 4rpx solid transparent;
		border-left: 6rpx solid #C5CCD6;
		margin-left: -1rpx;
	}

	.search-divider {
		width: 1rpx;
		height: 30rpx;
		background: linear-gradient(180deg, transparent 0%, #E8ECF2 50%, transparent 100%);
		margin-right: 12rpx;
		flex-shrink: 0;
	}

	.search-input-wrap {
		flex: 1;
	}

	::v-deep .compact-search .u-search {
		height: 56rpx !important;
	}

	::v-deep .compact-search .u-search__content {
		height: 56rpx !important;
		padding: 0 20rpx !important;
		border-radius: 28rpx !important;
	}

	::v-deep .compact-search .u-search__content__input {
		height: 56rpx !important;
		font-size: 24rpx !important;
	}

	::v-deep .compact-search .u-search__content__icon {
		font-size: 26rpx !important;
		margin-right: 10rpx !important;
	}

	/* ========== 主内容区 ========== */
	.main-content {
		padding: 24rpx 30rpx 160rpx;
	}

	/* 列表头部 */
	.list-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 0 10rpx 20rpx;
	}

	.header-left {
		display: flex;
		align-items: center;
	}

	.header-dot {
		width: 8rpx;
		height: 8rpx;
		border-radius: 50%;
		background: #2D8FFE;
		margin-right: 12rpx;
	}

	.header-left text {
		font-size: 26rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	.header-count {
		font-size: 22rpx;
		color: #8B95A5;
		padding: 4rpx 14rpx;
		background: #FFFFFF;
		border-radius: 20rpx;
	}

	/* 地址项 */
	.address-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		background: #FFFFFF;
		border-radius: 20rpx;
		padding: 28rpx 24rpx;
		margin-bottom: 16rpx;
		border: 2rpx solid transparent;
		box-shadow: 0 2rpx 12rpx rgba(0,0,0,0.04);
		transition: all 0.3s ease;
		opacity: 0;
		transform: translateY(20rpx);
	}

	.slide-in {
		animation: slideUp 0.4s ease forwards;
	}

	@keyframes slideUp {
		to {
			opacity: 1;
			transform: translateY(0);
		}
	}

	.address-item:active {
		transform: scale(0.98);
		box-shadow: 0 4rpx 16rpx rgba(0,0,0,0.06);
	}

	.address-item.active-item {
		background: #FFFFFF;
		border-color: #2D8FFE;
		box-shadow: 0 4rpx 24rpx rgba(45,143,254,0.12);
	}

	.item-left {
		flex: 1;
		display: flex;
		align-items: center;
		min-width: 0;
	}

	.location-icon {
		width: 56rpx;
		height: 56rpx;
		border-radius: 16rpx;
		background: linear-gradient(135deg, #F0F7FF 0%, #E3F2FD 100%);
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 20rpx;
		flex-shrink: 0;
		transition: all 0.3s;
	}

	.location-icon.active-icon {
		background: linear-gradient(135deg, #EBF5FF 0%, #DBEAFE 100%);
	}

	.loc-marker {
		width: 18rpx;
		height: 22rpx;
		position: relative;
	}

	.loc-marker::before {
		content: '';
		position: absolute;
		top: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 14rpx;
		height: 14rpx;
		border-radius: 50% 50% 50% 0;
		background: #2D8FFE;
		transform: translateX(-50%) rotate(-45deg);
	}

	.loc-marker::after {
		content: '';
		position: absolute;
		top: 4rpx;
		left: 50%;
		transform: translateX(-50%);
		width: 5rpx;
		height: 5rpx;
		border-radius: 50%;
		background: #FFFFFF;
	}

	.item-info {
		flex: 1;
		min-width: 0;
	}

	.info-top {
		display: flex;
		align-items: center;
		margin-bottom: 10rpx;
	}

	.detail-address {
		font-size: 30rpx;
		font-weight: 700;
		color: #1a1a2e;
		white-space: nowrap;
		overflow: hidden;
		text-overflow: ellipsis;
		flex: 1;
	}

	.check-badge {
		width: 32rpx;
		height: 32rpx;
		border-radius: 50%;
		background: #2D8FFE;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-left: 12rpx;
		flex-shrink: 0;
		box-shadow: 0 2rpx 8rpx rgba(45,143,254,0.3);
	}

	.check-mark {
		width: 14rpx;
		height: 7rpx;
		border-left: 3rpx solid #FFFFFF;
		border-bottom: 3rpx solid #FFFFFF;
		transform: rotate(-45deg);
		margin-top: -3rpx;
	}

	.info-bottom {
		display: flex;
		align-items: center;
	}

	.full-address {
		font-size: 24rpx;
		color: #8B95A5;
		white-space: nowrap;
		overflow: hidden;
		text-overflow: ellipsis;
	}

	.item-right {
		margin-left: 16rpx;
		flex-shrink: 0;
	}

	.del-btn {
		width: 56rpx;
		height: 56rpx;
		border-radius: 14rpx;
		background: linear-gradient(135deg, #FEF2F2 0%, #FEE2E2 100%);
		display: flex;
		align-items: center;
		justify-content: center;
		transition: all 0.2s;
	}

	.del-btn:active {
		transform: scale(0.9);
	}

	.del-icon {
		width: 20rpx;
		height: 20rpx;
		position: relative;
	}

	.del-line {
		position: absolute;
		top: 50%;
		left: 0;
		right: 0;
		height: 2rpx;
		background: #EF4444;
		transform: translateY(-50%);
	}

	.selected-badge {
		width: 56rpx;
		height: 56rpx;
		border-radius: 14rpx;
		background: linear-gradient(135deg, #EBF5FF 0%, #DBEAFE 100%);
		display: flex;
		align-items: center;
		justify-content: center;
	}

	/* ========== 空状态 ========== */
	.empty-state {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding-top: 160rpx;
	}

	.empty-icon {
		position: relative;
		width: 160rpx;
		height: 160rpx;
		margin-bottom: 40rpx;
	}

	.empty-pin {
		position: absolute;
		top: 50%;
		left: 50%;
		transform: translate(-50%, -60%);
		width: 40rpx;
		height: 52rpx;
	}

	.empty-pin::before {
		content: '';
		position: absolute;
		top: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 32rpx;
		height: 32rpx;
		border-radius: 50% 50% 50% 0;
		background: #E8ECF2;
		transform: translateX(-50%) rotate(-45deg);
	}

	.empty-pin::after {
		content: '';
		position: absolute;
		top: 10rpx;
		left: 50%;
		transform: translateX(-50%);
		width: 10rpx;
		height: 10rpx;
		border-radius: 50%;
		background: #C5CCD6;
	}

	.empty-ring {
		position: absolute;
		top: 50%;
		left: 50%;
		transform: translate(-50%, -50%);
		border-radius: 50%;
		border: 2rpx solid #E8ECF2;
	}

	.empty-ring.r1 {
		width: 100rpx;
		height: 100rpx;
	}

	.empty-ring.r2 {
		width: 140rpx;
		height: 140rpx;
	}

	.empty-title {
		font-size: 32rpx;
		font-weight: 700;
		color: #1a1a2e;
		margin-bottom: 12rpx;
	}

	.empty-sub {
		font-size: 26rpx;
		color: #8B95A5;
	}

	/* ========== 底部栏 ========== */
	.bottom-bar {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		padding: 20rpx 30rpx calc(20rpx + env(safe-area-inset-bottom));
		background: #FFFFFF;
		box-shadow: 0 -4rpx 20rpx rgba(0,0,0,0.06);
		z-index: 100;
	}

	.add-btn {
		position: relative;
		width: 100%;
		height: 96rpx;
		background: linear-gradient(135deg, #1a6fd6 0%, #2D8FFE 50%, #4A9FFF 100%);
		border-radius: 48rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		overflow: hidden;
		box-shadow: 
			0 12rpx 40rpx rgba(26, 111, 214, 0.35),
			0 4rpx 12rpx rgba(0,0,0,0.08);
		transition: transform 0.2s;
	}

	.add-btn:active {
		transform: scale(0.98);
	}

	.btn-shine {
		position: absolute;
		top: 0;
		left: -100%;
		width: 200%;
		height: 100%;
		background: linear-gradient(90deg, transparent 0%, rgba(255,255,255,0.2) 50%, transparent 100%);
		animation: shimmer 3s infinite;
	}

	@keyframes shimmer {
		0% { transform: translateX(0); }
		100% { transform: translateX(50%); }
	}

	.btn-icon {
		position: relative;
		z-index: 2;
		width: 28rpx;
		height: 28rpx;
		margin-right: 12rpx;
	}

	.plus-h {
		position: absolute;
		top: 50%;
		left: 0;
		right: 0;
		height: 3rpx;
		background: #FFFFFF;
		transform: translateY(-50%);
		border-radius: 2rpx;
	}

	.plus-v {
		position: absolute;
		top: 0;
		bottom: 0;
		left: 50%;
		width: 3rpx;
		background: #FFFFFF;
		transform: translateX(-50%);
		border-radius: 2rpx;
	}

	.btn-text {
		position: relative;
		z-index: 2;
		font-size: 30rpx;
		font-weight: 700;
		color: #FFFFFF;
		letter-spacing: 3rpx;
	}
</style>
