<template>
	<view class="can">
		<view class="backColor">
			<view class="searchWrap">
				<u-search class="shopSearch" placeholder="输入车辆品牌或型号搜索" bgColor="#FFFFFF" :showAction="false"
					v-model="brandName" @search="searchInput" @change="changeInput" @clear="clearInput"></u-search>
			</view>
			<view class="shopInfo">
				<view class="">
					<view class="f32 text-bold">{{shopInfo.shopName||'未知'}}</view>
					<view class="flex align-center margin-top-xs"><u-rate :count="shopInfo.evaluateStar" readonly size="14"
							gutter="1" :value="shopInfo.evaluateStar" activeColor="#FF6411"></u-rate><u-rate
							:count="5 - Number(shopInfo.evaluateStar)" :value="5 - Number(shopInfo.evaluateStar)" readonly disabled
							size="14" gutter="1"></u-rate><text class="f28"
							style="font-weight: 600;margin-right: 4rpx;">{{shopInfo.evaluateStar||'0.0'}}</text></view>
					<view class="margin-tb-xs flex" v-if="shopInfo.tags">
						<view class="tags" v-for="item in shopInfo.tags.split(',')">{{item}}</view>
					</view>
					<view class="c66 f24">营业时间:{{shopInfo.businessHours || '暂无'}}</view>
				</view>
				<view class="">
					<image src="/subpackage/static/che.png" mode="widthFix"
						style="width: 190rpx;height: 140rpx;border-radius: 16rpx;">
					</image>
				</view>
			</view>
		</view>

		<view class="carList_box">
			<view>
				<ren-dropdown-filter :filterData='filterData' :border="false" :defaultIndex='defaultIndex' @onSelected='change'
					class="u-skeleton-rect">
				</ren-dropdown-filter>
			</view>
			<view class="carList" v-for="item,index in carList" :key="index" @click="goDetail(item)">
				<view class="flex align-center justify-between">
					<view class="flex align-center">
						<image :src="item.cover?item.cover:'/subpackage/static/che.png'" mode="aspectFill"
							style="width: 180rpx;height: 75rpx;margin-right: 15rpx;border-radius: 15rpx;"></image>
						<view class="">
							<view class="f32 text-bold">{{item.modelName||''}}</view>
							<view class="c99 f24">{{item.gearbox||''}}/{{item.seatNum||''}}座/{{item.licencePlate}}</view>
						</view>
					</view>
					<view class="mainColor f26 text-bold" v-if="item.status == 1">空闲</view>
					<view class="mainColor f26 text-bold" v-if="item.status == 3">租赁中</view><!-- 车辆状态 1空闲 2禁用 3租赁中 -->
				</view>
				<view class="flex align-center justify-between margin-top">
					<view class="flex align-center" style="align-items: baseline;">
						<view class="c99 f24">车辆详情</view>
						<image src="/my/static/right.png" mode="" style="width: 10rpx;height: 16rpx;margin-left: 10rpx;"></image>
					</view>
					<view>
						<text class="f24 CF33" style="font-weight: 600;">￥</text><text class="f32 CF33"
							style="font-weight: 600;">{{(isVip == 1?item.vipPrice:item.price)||'0'}}</text><text
							class="f24 c66">/日均</text>
					</view>
				</view>
			</view>
		</view>
		<!-- 加载更多 -->
		<u-loadmore v-if="carList.length>=4" :status="status" />
		<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="carList.length==0"
			text="暂无车辆" mode="order">
		</u-empty>
	</view>
</template>

<script>
	import { buildTakeBackFilter } from '@/utils/index.js'
	export default {
		data() {
			return {
				value: 3,
				defaultIndex: [0, 0, 0],
				filterData: [
					[{
						label: '全部',
						value: '',
					}],
					[{
						label: '能源类型',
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
				shopId: '',
				page: 1,
				limit: 10,
				totalPages: 0,
				status: 'loadmore',
				carList: [],
				shopInfo: {},
				isVip: '',
				priceSort: '',
				energyId: '',
				brandName: ''
			}

		},
		onLoad(option) {
			if (option.shopId) {
				this.shopId = option.shopId
				this.getStopInfo()
				this.getShopCarList()
			}
			this.getUserInfo()
			this.popupTypeData()
		},
		methods: {
			getUserInfo() {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						uni.setStorageSync('isVip', res.data.isVip);
						this.isVip = res.data.isVip
					}
				});
			},
			// 获取商铺详情
			getStopInfo() {
				let data = {
					shopId: this.shopId
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/shop/info', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.shopInfo = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 获取店铺车辆列表（沿用首页上门/异地勾选；未勾选则不按该条件过滤）
			getShopCarList() {
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId'),
					status: 1,
					shopId: this.shopId,
					energyId: this.energyId,
					brandName: this.brandName,
					priceSort: this.priceSort,
					...buildTakeBackFilter()
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/information/page', data).then(res => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					if (res.code == 0) {
						this.totalPages = res.data.psges
						if (this.page < this.totalPages) {
							this.status = 'loadmore'
						} else {
							this.status = 'nomore'
						}
						if (this.page == 1) {
							this.carList = res.data.records
						} else {
							this.carList = this.carList.concat(...res.data.records)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				});
			},
			goDetail(item) {
				uni.navigateTo({
					url: '/subpackage/model/detail?informationId=' + item.id
				})
			},
			change(e) {
				this.priceSort = e[2][0].value
				this.energyId = e[1][0].value
				this.page = 1
				console.log(this.energyId, "this.energyId")
				this.getShopCarList()
			},
			searchInput(e) {
				this.brandName = e
				this.page = 1
				this.getShopCarList()
			},
			clearInput() {
				this.brandName = ''
				this.page = 1
				this.getShopCarList()
			},
			changeInput(e) {
				if (e.length == 0) {
					this.brandName = ''
					this.page = 1
					this.getShopCarList()
				}
			},
			popupTypeData() {
				let data = {
					page: this.page,
					limit: this.limit,
					energyName: ''
				}
				this.$Request.postJson('/app/energy/page', data).then(res => {
					if (res.code === 0) {
						res.data.records.map(item => {
							this.filterData[1].push({
								label: item.energyName,
								value: item.id,
							})
						})
					}
				});
			},
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getShopCarList();
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getShopCarList();
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #F5F7FF;
	}

	.can {
		background: #F5F7FF;
		min-height: 100vh;
	}

	.carList_box {
		/* #ifndef H5 */
		margin-top: 1rpx;
		/* #endif */
	}

	.carList {
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		padding: 30rpx;
		border-radius: 16rpx;
		margin-bottom: 25rpx;
	}

	::v-deep .filter-wrapper .inner-wrapper .navs {
		background-color: transparent !important;
	}

	::v-deep .filter-wrapper .inner-wrapper .mask.show {
		height: 78vh !important;
		margin-top: 60% !important;
	}

	.tags {
		font-size: 20rpx;
		color: #999999;
		background-color: #F2F2F2;
		border-radius: 6rpx;
		width: max-content;
		padding: 6rpx 12rpx;
		margin-right: 10rpx;
	}

	.shopInfo {
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		border-radius: 24rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 30rpx;
	}

	.searchWrap {
		width: calc(100% - 60rpx);
		margin: 0 auto 24rpx;
	}

	.shopSearch {
		width: 100%;
		font-size: 26rpx;
	}

	.backColor {
		background: linear-gradient(180deg, #2D8FFE 0%, #F5F7FF 100%);
		padding-top: 50rpx;
	}
</style>
