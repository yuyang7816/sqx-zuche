<template>
	<view class="page">
		<view class="fixedBox">
			<u-tabs lineColor="#2D8FFE" :activeStyle="activeStyle" :inactiveStyle="inactiveStyle"
				:list="tabsList" :current="current" @click="click"></u-tabs>
		</view>

		<view class="list-wrap">
			<view class="order-card" v-for="(item, index) in orderList" :key="item.id || index" @click="goDetail(item)">
				<view class="card-top">
					<image :src="(item.carInformation && item.carInformation.cover) || '/static/images/my/che.png'"
						mode="aspectFill" class="car-img"></image>
					<view class="car-meta">
						<view class="car-name">{{ (item.carInformation && item.carInformation.modelName) || item.modelName || '车辆' }}</view>
						<view class="car-spec">
							{{ (item.carInformation && item.carInformation.gearbox) || '' }}/{{ (item.carInformation && item.carInformation.seatNum) || '' }}座/{{ (item.carInformation && item.carInformation.licencePlate) || '' }}
						</view>
						<view class="car-sub">{{ auditTypeText(item) }}</view>
					</view>
					<view class="price">¥{{ item.actualPrice || '0.00' }}</view>
				</view>

				<view class="card-time">
					{{ sliceTime(item.takeTime) }}
					<text class="days">{{ item.rentDays || 1 }}天</text>
					{{ sliceTime(item.backTime) }}
				</view>

				<view class="card-body" v-if="item.renewInfoList && item.renewInfoList.length">
					<text>续租至：{{ formatDate(item.renewInfoList[0].backTime) }}</text>
					<text v-if="item.renewInfoList[0].renewPrice">续租补费：¥{{ item.renewInfoList[0].renewPrice }}</text>
				</view>
				<view class="card-body" v-else-if="item.modifyLeaseList && item.modifyLeaseList.length">
					<text>新租期：{{ formatDate(item.modifyLeaseList[0].leaseTakeTime) }} ~ {{ formatDate(item.modifyLeaseList[0].leaseBackTime) }}</text>
				</view>
				<view class="card-body" v-else-if="item.updateTakeAddress || item.updateBackAddress">
					<text v-if="item.updateTakeAddress">新取车点：{{ item.updateTakeAddress }}</text>
					<text v-if="item.updateBackAddress">新还车点：{{ item.updateBackAddress }}</text>
				</view>

				<view class="card-footer">
					<text class="status">等待审核</text>
					<view class="btn" @click.stop="goDetail(item)">去审核</view>
				</view>
			</view>

			<u-loadmore v-if="orderList.length >= 4" :status="status" />
			<u-empty v-if="!loading && orderList.length == 0" mode="order" text="暂无待审核的修改申请"></u-empty>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				activeStyle: { color: '#2D8FFE', fontWeight: 700 },
				inactiveStyle: { color: '#999999' },
				tabsList: [
					{ name: '全部', type: '' },
					{ name: '续时审核', type: 'renew' },
					{ name: '还车地点', type: 'updateReturnedCar' },
					{ name: '取还时间', type: 'updateTakeCar' },
					{ name: '取还地点', type: 'updateTakeAndReturn' }
				],
				current: 0,
				filterType: '',
				orderList: [],
				page: 1,
				limit: 20,
				status: 'loadmore',
				totalPages: 1,
				loading: false,
				shopId: ''
			}
		},
		onLoad(e) {
			if (e && e.type) {
				const idx = this.tabsList.findIndex(t => t.type === e.type)
				if (idx >= 0) {
					this.current = idx
					this.filterType = e.type
				}
			}
		},
		onShow() {
			this.shopId = uni.getStorageSync('shopId')
			this.page = 1
			this.orderList = []
			this.getOrderList()
		},
		methods: {
			click(item) {
				this.current = item.index
				this.filterType = this.tabsList[item.index].type
				this.page = 1
				this.orderList = []
				this.getOrderList()
			},
			auditTypeText(item) {
				const t = this.resolveType(item)
				const map = {
					renew: '续时审核',
					updateReturnedCar: '还车地点修改',
					updateTakeCar: '取还时间修改',
					updateTakeAndReturn: '取还地点修改'
				}
				return map[t] || '订单修改审核'
			},
			resolveType(item) {
				if (item.renewInfoList && item.renewInfoList.length) return 'renew'
				if (item.modifyLeaseList && item.modifyLeaseList.length) return 'updateTakeCar'
				if (item.updateTakeAddress && item.updateBackAddress) return 'updateTakeAndReturn'
				if (item.updateBackAddress) return 'updateReturnedCar'
				return ''
			},
			matchFilter(item) {
				if (!this.filterType) return true
				return this.resolveType(item) === this.filterType
			},
			formatDate(val) {
				if (!val) return '--'
				return String(val).replace('T', ' ').slice(0, 16)
			},
			sliceTime(val) {
				if (!val) return '-- -- --:--'
				const s = String(val).replace('T', ' ')
				return (s.slice(5, 10) || '-- --') + ' ' + (s.slice(11, 16) || '--:--')
			},
			goDetail(item) {
				uni.navigateTo({
					url: '/my/order/details?id=' + item.id
				})
			},
			getOrderList() {
				if (!this.shopId) {
					uni.showToast({ title: '请先完成门店入驻', icon: 'none' })
					return
				}
				this.loading = true
				uni.showLoading({ title: '加载中...' })
				this.$Request.postJson('/app/order/pages', {
					page: this.page,
					limit: this.limit,
					shopId: this.shopId,
					isApproval: 3
				}).then(res => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					this.loading = false
					if (res.code == 0) {
						const records = (res.data.records || []).filter(item => {
							const pending = item.isApproval == 3
							return pending && this.matchFilter(item)
						}).map(item => ({
							...item,
							carInformation: item.carInformation || {}
						}))
						this.totalPages = res.data.pages || 1
						this.status = this.page < this.totalPages ? 'loadmore' : 'nomore'
						if (this.page === 1) {
							this.orderList = records
						} else {
							this.orderList = this.orderList.concat(records)
						}
					} else {
						uni.showToast({ title: res.msg || '加载失败', icon: 'none' })
					}
				}).catch(() => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					this.loading = false
				})
			}
		},
		onPullDownRefresh() {
			this.page = 1
			this.getOrderList()
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading'
				this.getOrderList()
			}
		}
	}
</script>

<style lang="scss" scoped>
	.page {
		min-height: 100vh;
		background: #F2F2F2;
	}

	.fixedBox {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		z-index: 99;
		background: #fff;
	}

	.list-wrap {
		padding: 120rpx 24rpx 40rpx;
	}

	.order-card {
		background: #fff;
		border-radius: 24rpx;
		padding: 28rpx;
		margin-bottom: 20rpx;
	}

	.card-top {
		display: flex;
		align-items: center;
		gap: 16rpx;
	}

	.car-img {
		width: 140rpx;
		height: 80rpx;
		border-radius: 12rpx;
		flex-shrink: 0;
	}

	.car-meta {
		flex: 1;
		min-width: 0;
	}

	.car-name {
		font-size: 30rpx;
		font-weight: 700;
		color: #333;
	}

	.car-spec {
		margin-top: 6rpx;
		font-size: 22rpx;
		color: #999;
	}

	.car-sub {
		margin-top: 8rpx;
		font-size: 24rpx;
		color: #2D8FFE;
	}

	.price {
		color: #FF4B36;
		font-size: 32rpx;
		font-weight: 700;
	}

	.card-time {
		margin-top: 20rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		font-size: 26rpx;
		color: #333;
	}

	.card-time .days {
		padding: 4rpx 16rpx;
		border-radius: 20rpx;
		background: #F5F7FA;
		color: #666;
		font-size: 22rpx;
	}

	.card-body {
		margin-top: 20rpx;
		padding-top: 20rpx;
		border-top: 1rpx solid #F0F0F0;
		display: flex;
		flex-direction: column;
		gap: 8rpx;
		font-size: 26rpx;
		color: #666;
	}

	.card-footer {
		margin-top: 20rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.status {
		color: #FF9500;
		font-size: 26rpx;
		font-weight: 600;
	}

	.btn {
		background: #2D8FFE;
		color: #fff;
		padding: 14rpx 28rpx;
		border-radius: 16rpx;
		font-size: 24rpx;
	}
</style>
