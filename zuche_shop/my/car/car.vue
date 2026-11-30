<template>
	<view style="padding-bottom: 170rpx;">
		<view class="list " v-for="(item,index) in list" :key="index">
			<view class="list-box" @click="goNav(item)">
				<view class="list-box-l flex align-center justify-between">
					<image :src="item.cover?item.cover:'/static/logo.png'" mode="aspectFill"></image>
					<view class="list-box-l-r">
						<view class="flex align-center justify-between">
							<view class="list-box-l-r-t text-cut	">{{item.modelName||''}}</view>
							<view class="">
								<view class="list-box-r" v-if="item.status == 1">空闲</view>
								<view class="list-box-r" style="color: #FF3333;" v-if="item.status == 2">禁用</view>
								<view class="list-box-r" style="color: #FF3333;" v-if="item.status == 3">租赁中</view>
							</view>
						</view>
						<view class="list-box-l-r-b" style="padding-top: 8rpx;">
							{{item.gearbox||''}}/{{item.seatNum||''}}座/{{item.structureName}}/{{item.licencePlate||''}}
						</view>
					</view>
				</view>

			</view>
		</view>
		<empty v-if="list.length === 0" contont="暂无车辆"></empty>
		<!-- 添加车辆 -->
		<view class="addBtn flex align-center justify-center">
			<view class="addBtn-box flex align-center justify-center" @click="addCar()">
				添加车辆
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				// list: [1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1],
				list: [],
				//分页
				page: 1,
				pages: 1,
				limit: 10,
				shopStatus: ''
			};
		},
		onShow() {
			this.page = 1
			this.getList({ showLoading: true })
			if (uni.getStorageSync('userId')) {
				this.getUserInfo()
			}
		},
		methods: {
			getUserInfo() {
				this.$Request.getT('/app/shop/userShop').then(red => {
					if (red.code == 0) {
						if (!red.data) {} else {
							this.shopStatus = red.data.status
						}
					}
				})
			},
			getList(options = {}) {
				const { showLoading = false } = options
				if (showLoading) {
					uni.showLoading({ title: '加载中...' })
				}
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId'),
					shopId: uni.getStorageSync('shopId')
				}
				this.$Request.postJson('/app/information/page', data).then(res => {
					if (res.code === 0) {
						this.pages = res.data.totalPage
						if (this.page == 1) {
							this.list = res.data.records
						} else {
							this.list = [...this.list, ...res.data.records]
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.stopPullDownRefresh();
					uni.hideLoading();
				});
			},
			goNav(item) {
				uni.navigateTo({
					url: '/my/car/addCar?informationId=' + item.id
				})
			},
			//添加车辆
			addCar() {
				uni.navigateTo({
					url: '/my/car/addCar'
				})
			},
			// addCar() {
			// 	if (!this.shopStatus) return uni.showToast({
			// 		title: '您还未入驻店铺，入驻后使用功能',
			// 		icon: 'none',
			// 		duration: 3000
			// 	})
			// 	// 商户状态 1待审核 2正常 3已拒绝 4禁用
			// 	if (this.shopStatus == 2) {
			// 		uni.navigateTo({
			// 			url: '/my/car/addCar'
			// 		})
			// 	} else {
			// 		if (this.shopStatus) {
			// 			let text = this.shopStatus == 1 ? '入驻申请正在审核' : (this.shopStatus == 3 ? '入驻申请正已拒绝' : '已禁用')
			// 			uni.showToast({
			// 				title: '当前商户' + text,
			// 				icon: 'none',
			// 				duration: 3000
			// 			})
			// 		} else {
			// 			uni.showToast({
			// 				title: '您还未入驻店铺，入驻后使用功能',
			// 				icon: 'none',
			// 				duration: 3000
			// 			})
			// 		}
			// 	}
			// },

		},
			onPullDownRefresh() {
				this.page = 1;
				this.getList();
			},
		onReachBottom() {
			if (this.page < this.pages) {
				this.page += 1;
				this.getList();
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: linear-gradient(180deg, #f0f5ff 0%, #f8f9fc 100%);
		min-height: 100vh;
	}

	.list {
		width: 100%;
		height: auto;
		margin-top: 24rpx;
		padding: 0 30rpx;
		box-sizing: border-box;

		&:first-child {
			margin-top: 30rpx;
		}

		.list-box {
			width: 100%;
			background: #ffffff;
			border-radius: 20rpx;
			padding: 30rpx;
			box-sizing: border-box;
			box-shadow: 0 4rpx 20rpx rgba(45, 143, 254, 0.06);
			border: 1rpx solid rgba(45, 143, 254, 0.04);
			transition: all 0.3s ease;
			position: relative;
			overflow: hidden;

			&::before {
				content: '';
				position: absolute;
				left: 0;
				top: 0;
				width: 6rpx;
				height: 100%;
				background: linear-gradient(180deg, #2D8FFE 0%, #5ba8ff 100%);
				opacity: 0;
				transition: opacity 0.3s ease;
			}

			&:active {
				transform: scale(0.98);
				box-shadow: 0 2rpx 12rpx rgba(45, 143, 254, 0.1);

				&::before {
					opacity: 1;
				}
			}
		}

		.list-box-l {
			display: flex;
			align-items: center;

			image {
				width: 200rpx;
				height: 140rpx;
				border-radius: 16rpx;
				flex-shrink: 0;
				object-fit: cover;
				box-shadow: 0 4rpx 12rpx rgba(0, 0, 0, 0.08);
			}

			.list-box-l-r {
				flex: 1;
				margin-left: 24rpx;
				min-width: 0;
			}

			.list-box-l-r-t {
				color: #1a1a2e;
				font-size: 32rpx;
				font-weight: 700;
				line-height: 1.4;
				max-width: 60%;
			}

			.list-box-l-r-b {
				color: #8b92a8;
				font-size: 24rpx;
				line-height: 1.6;
				margin-top: 12rpx;
				letter-spacing: 0.5rpx;
			}
		}

		.list-box-r {
			flex-shrink: 0;
			font-size: 24rpx;
			font-weight: 600;
			padding: 8rpx 20rpx;
			border-radius: 24rpx;
			background: rgba(45, 143, 254, 0.08);
			color: #2D8FFE;
			white-space: nowrap;

			&[style*="color: #FF3333;"] {
				background: rgba(255, 51, 51, 0.08);
			}
		}
	}

	.addBtn {
		width: 100%;
		padding: 30rpx 40rpx;
		background: linear-gradient(180deg, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.95) 40%, #ffffff 100%);
		position: fixed;
		bottom: 0;
		left: 0;
		z-index: 100;

		.addBtn-box {
			width: 100%;
			height: 92rpx;
			background: linear-gradient(135deg, #2D8FFE 0%, #1a6fd9 100%);
			border-radius: 46rpx;
			color: #ffffff;
			font-size: 30rpx;
			font-weight: 600;
			letter-spacing: 2rpx;
			box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.3);
			position: relative;
			overflow: hidden;

			&::after {
				content: '+';
				margin-right: 10rpx;
				font-size: 36rpx;
				font-weight: 400;
			}

			&:active {
				transform: scale(0.98);
				box-shadow: 0 4rpx 16rpx rgba(45, 143, 254, 0.2);
			}
		}
	}
</style>
