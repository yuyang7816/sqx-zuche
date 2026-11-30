<template>
	<view>
		<!-- 发票类型 -->
		<view class="fixed_head">
			<view class="selectTypes-box">
				<view class="shgaixuan" @click="qiehuan">
					<u-icon name="list" color="#333333" size="28"></u-icon>
				</view>
			</view>
		</view>


		<!-- 筛选下拉 -->
		<u-popup :show="show" mode="top" @close="show = false" round="12">
			<view class="">
				<view class="selectDown">
					<view class="selectDown-box">
						<view class="selectDown-box-title">时间范围</view>
						<view class="selectDown-box-time ">
							<view class="selectDown-box-time-l " @click="showStartTime=true">
								{{startTime?startTime:'开始时间'}}
							</view>
							<view class="margin-lr">至</view>
							<view class="selectDown-box-time-l " @click="showEndTime=true">
								{{endtime?endtime:'结束时间'}}
							</view>
						</view>
					</view>
					<view class="selectDown-btn">
						<view class="selectDown-btn-l " @click="qiehuan">取消</view>
						<view class="selectDown-btn-r " @click="submit">确定</view>
					</view>
				</view>
			</view>
		</u-popup>
		<!-- <u-popup :show="show" mode="top" @close="close" @open="open">
			<view>
				<text>人生若只如初见，何事秋风悲画扇</text>
			</view>
		</u-popup> -->


		<!-- 可开发票列表 -->
		<view class="fpList ">

			<view class="fpListItem " v-for="(item,index) in orderList" :key="index">
				<view class="fpListItem_info ">
					<view class="fpListItem_infoCheck">
						<checkbox-group @change="checkboxChange(item)">
							<checkbox :checked="item.checked" shape="circle" activeBackgroundColor="#2D8FFE" iconColor="#FFFFFF"
								activeBorderColor="#FFFFFF" style="transform:scale(0.8)" />
						</checkbox-group>
					</view>
					<view class="fpListItem_infoCont" style="margin-left: 15rpx;" @click.stop="gototx(item.id,item.actualPrice)">
						<view class="fpListItem_infoContTop" style="margin-bottom: 15rpx;">
							<text class="fpListItem_infoContTop_state">租车订单</text>
						</view>
						<view class="fpListItem_infoContSAdd">
							车型：{{item.modelName}}
						</view>
						<view class="fpListItem_infoContEAdd">
							商户：{{item.shopName}}
						</view>
						<view class="fpListItem_infoContEAdd">
							租车时间：{{item.takeTime.slice(0,10)}} - {{item.backTime.slice(0,10)}}
						</view>
					</view>
				</view>
				<view class="fpListItem_Price">
					<text>{{item.actualPrice}}</text>
				</view>
			</view>

		</view>

		<!-- 加载数据 -->
		<u-loadmore :status="status" v-if="orderList.length>0" />
		<!-- 暂无数据 -->
		<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="orderList.length==0"
			mode="order">
		</u-empty>

		<!-- 底部操作栏 -->
		<view class="select ">
			<view class="select-se ">
				已选<text>{{count}}</text>个记录，共<text>{{price.toFixed(2)}}</text>元
			</view>
			<view class="select-box">
				<view class="flex align-center">
					<checkbox-group @change="checkboxChanges">
						<checkbox :checked="selectAll" shape="circle" activeBackgroundColor="#2D8FFE" iconColor="#FFFFFF"
							activeBorderColor="#FFFFFF" style="transform:scale(0.8)" />
					</checkbox-group>
					<view style="color: #2D8FFE;">本页全选</view>
				</view>
				<view class="select-boxBtn " v-if="ids.length==0">
					开发票
				</view>
				<view @click="gotokp()" class="select-boxBtn " style="background: #2D8FFE;" v-if="ids.length>0">
					开发票
				</view>
			</view>
		</view>

		<!-- 开始时间 -->
		<u-datetime-picker :show="showStartTime" v-model="startTimevalue" mode="date" @confirm="confirmStartTime"
			@cancel="showStartTime = false"></u-datetime-picker>

		<!-- 开始时间 -->
		<u-datetime-picker :show="showEndTime" v-model="endTimevalue" mode="date" @confirm="confirmEndTime"
			@cancel="showEndTime = false"></u-datetime-picker>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				orderList: [],
				page: 1,
				pages: 1,
				limit: 10,
				//加载状态
				status: 'loadmore',
				tabs: [{
						id: 1,
						name: '个人'
					},
					// {
					// 	id: 2,
					// 	name: '公司'
					// }
				],
				current: 0,
				show: false,
				startTime: '',
				startTimevalue: Date.now(),
				showStartTime: false,
				showEndTime: false,
				endtime: '',
				endTimevalue: Date.now(),
				count: 0,
				price: 0,
				selectAll: false,
				ids: [],
			}
		},
		onLoad(e) {
			this.selectAll = false
			this.ids.length = 0
		},
		onShow() {
			console.log(this.ids, "idsids")
			this.selectAll = false
			this.page = 1
			this.ids.length = 0
			this.count = 0
			this.price = 0
			console.log(this.ids, "idsids")
			this.getOrderList();
		},
		methods: {
			// 多个开票
			gotokp() {
				let id = this.ids.join(',')
				uni.navigateTo({
					url: '/subpackage/invoice/kaipiao?indentNumber=' + id + '&price=' + this.price
				})
			},
			// 点击筛选
			qiehuan() {
				this.show = !this.show
			},
			//选择开始时间
			confirmStartTime(e) {
				let time = timeFormat(e, 'yyyy-mm-dd');
				console.log(time)
				this.startTime = time
				this.showStartTime = false
			},
			// 选择结束时间
			confirmEndTime(e) {
				let time = timeFormat(e, 'yyyy-mm-dd');
				console.log(time)
				this.endtime = time
				this.showEndTime = false
			},
			// 点击筛选数据
			submit() {
				this.show = false
				this.page = 1
				this.getOrderList();
			},
			// 顶部tab 切换筛选
			bindTab(index, id) {
				this.current = index
				this.page = 1
				this.orderList = []
				console.log(this.orderList)
				this.getPrice()
				this.startTime = ''
				this.endtime
				this.getOrderList();
			},
			//计算单数与价格
			getPrice() {
				this.selectAll = false
				this.orderList.map(item => {
					item.checked = false
				})
				this.ids = []
				this.count = this.ids.length
				this.price = 0
			},
			// 选中某个复选框时，由checkbox时触发
			checkboxChange(e) {
				e.checked = !e.checked
				if (this.ids.indexOf(e.id) == -1) { //如果没有选中则把goodsid增加到数组中
					this.ids.push(e.id)
				} else { //如果找到了则把goodsid删除
					this.ids.splice(this.ids.indexOf(e.id), 1)
				}
				if (this.ids.length == this.orderList.length) { //判断是否全部选中
					this.selectAll = true
				} else {
					this.selectAll = false
				}
				this.count = this.ids.length
				this.price = 0
				this.orderList.map(item => {
					console.log(item.checked, "item.checked")
					if (item.checked == true) {
						this.price += item.actualPrice
					}
				})
			},
			//全选
			checkboxChanges(e) {
				this.ids.splice(0, this.ids.length);
				// debugger
				if (this.selectAll == false) {
					this.orderList.map(item => {
						item.checked = true
						this.ids.push(item.id)
					})
					this.selectAll = true
				} else {
					this.orderList.map(item => {
						item.checked = false
					})
					this.ids.length = 0
					this.selectAll = false
				}

				this.count = this.ids.length
				this.price = 0
				this.orderList.map(item => {
					if (item.checked == true) {
						this.price += item.actualPrice
					}
				})
			},
			//订单数据
			getOrderList() {
				let data = {
					page: this.page,
					limit: this.limit,
					// type: this.current + 1,
					// status: 1,
					// userId: uni.getStorageSync('userId'),
					startTime: this.startTime ? this.startTime + ' 00:00:00' : '',
					endTime: this.endtime ? this.endtime + ' 00:00:00' : ''
				}
				this.$Request.postJson("/app/invoice/orderList", data).then(res => {
					if (res.code == 0) {
						this.pages = res.data.pages
						if (this.page < this.pages) {
							this.status = 'loadmore';
						} else {
							this.status = 'nomore';
						}
						res.data.records.map(item => {
							item.checked = false
						})
						if (this.page === 1) {
							this.orderList = res.data.records
						} else {
							this.orderList = this.orderList.concat(res.data.records)
						}
						this.status = 'nomore';
					}
					this.status = 'nomore';
					uni.stopPullDownRefresh();
				});
			},
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getOrderList();
		},
		onReachBottom() {
			if (this.page < this.pages) {
				this.page += 1
				this.status = 'loading';
				this.getOrderList();
			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #F5F7FA;
	}

	/* ===== 固定头部筛选栏 ===== */
	.fixed_head {
		position: fixed;
		width: 100%;
		background-color: #FFFFFF;
		z-index: 99;
		top: 0;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.04);
	}

	.selectTypes-box {
		display: flex;
		align-items: center;
		justify-content: space-between;
		background: #FFFFFF;
		padding: 24rpx 32rpx;
		position: relative;
		z-index: 99;

		.selectTypes-boxTab {
			display: flex;
			align-items: center;

			.selectTypes-item {
				background-color: #F0F2F5;
				padding: 12rpx 24rpx;
				border-radius: 32rpx;
				margin-right: 20rpx;
				font-size: 26rpx;
				color: #4A4A5A;
				font-weight: 500;
				transition: all 0.2s;

				&:active {
					transform: scale(0.95);
				}
			}

			.active {
				background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%) !important;
				color: #FFFFFF !important;
				box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.2);
			}
		}

		.shgaixuan {
			margin-left: auto;
			width: 64rpx;
			height: 64rpx;
			background: #F0F6FF;
			border-radius: 16rpx;
			display: flex;
			align-items: center;
			justify-content: center;
			transition: all 0.2s;

			&:active {
				transform: scale(0.92);
				background: #E6F0FF;
			}

			::v-deep .u-icon {
				color: #2D8FFE !important;
			}
		}
	}

	/* ===== 筛选下拉弹窗 ===== */
	.selectDown {
		padding-top: 20rpx;

		.selectDown-box {
			padding: 0 32rpx;

			.selectDown-box-title {
				font-weight: 600;
				font-size: 30rpx;
				color: #1A1A2E;
				margin-bottom: 24rpx;
				display: flex;
				align-items: center;

				&::before {
					content: '';
					width: 6rpx;
					height: 24rpx;
					background: linear-gradient(180deg, #2D8FFE 0%, #1A7AE8 100%);
					border-radius: 4rpx;
					margin-right: 12rpx;
				}
			}

			.selectDown-box-time {
				display: flex;
				align-items: center;
				justify-content: space-between;
				margin: 20rpx 0;
				gap: 20rpx;

				.selectDown-box-time-l {
					flex: 1;
					height: 80rpx;
					background-color: #F5F7FA;
					border-radius: 16rpx;
					display: flex;
					align-items: center;
					justify-content: center;
					font-size: 28rpx;
					color: #4A4A5A;
					font-weight: 500;
					border: 2rpx solid transparent;
					transition: all 0.2s;

					&:active {
						background: #F0F6FF;
						border-color: #2D8FFE;
					}
				}

				.margin-lr {
					color: #8C8C9A;
					font-size: 26rpx;
					font-weight: 400;
					flex-shrink: 0;
				}
			}
		}

		.selectDown-btn {
			display: flex;
			align-items: center;
			justify-content: space-between;
			width: 100%;
			height: 96rpx;
			margin-top: 40rpx;
			padding: 0 32rpx;
			gap: 20rpx;

			.selectDown-btn-l {
				flex: 1;
				height: 70%;
				background-color: #F0F2F5;
				border-radius: 48rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				font-size: 30rpx;
				color: #8C8C9A;
				font-weight: 500;
				transition: all 0.2s;

				&:active {
					background: #E8EAED;
				}
			}

			.selectDown-btn-r {
				flex: 1;
				height: 70%;
				background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%);
				color: #fff;
				border-radius: 48rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				font-size: 30rpx;
				font-weight: 600;
				box-shadow: 0 4rpx 16rpx rgba(45, 143, 254, 0.25);
				transition: all 0.2s;

				&:active {
					transform: scale(0.98);
					box-shadow: 0 2rpx 8rpx rgba(45, 143, 254, 0.15);
				}
			}
		}
	}

	::v-deep .uni-checkbox-input {
		border-radius: 55px !important;
	}

	/* ===== 发票列表 ===== */
	.fpList {
		margin-top: 120rpx;
		padding-bottom: 240rpx;

		.fpListItem {
			background: #FFFFFF;
			margin: 20rpx 32rpx 0;
			border-radius: 24rpx;
			padding: 32rpx;
			display: flex;
			align-items: center;
			justify-content: space-between;
			box-shadow: 0 2rpx 16rpx rgba(0, 0, 0, 0.03);
			transition: all 0.2s;

			&:active {
				transform: scale(0.98);
				box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.06);
			}

			.fpListItem_info {
				display: flex;
				align-items: center;
				flex: 1;
				min-width: 0;

				.fpListItem_infoCheck {
					flex-shrink: 0;
					margin-right: 8rpx;
				}

				.fpListItem_infoCont {
					flex: 1;
					min-width: 0;

					.fpListItem_infoContTop {
						display: flex;
						align-items: center;
						justify-content: space-between;
						margin-bottom: 16rpx;

						.fpListItem_infoContTop_state {
							font-weight: 600;
							font-size: 30rpx;
							color: #1A1A2E;
							display: flex;
							align-items: center;

							&::before {
								content: '';
								width: 8rpx;
								height: 8rpx;
								background: #2D8FFE;
								border-radius: 50%;
								margin-right: 10rpx;
							}
						}

						.fpListItem_infoContTop_data {
							font-weight: 400;
							font-size: 24rpx;
							color: #8C8C9A;
						}
					}

					.fpListItem_infoContSAdd {
						font-weight: 400;
						font-size: 26rpx;
						color: #4A4A5A;
						margin-bottom: 8rpx;
						line-height: 1.5;
					}

					.fpListItem_infoContEAdd {
						font-weight: 400;
						font-size: 26rpx;
						color: #8C8C9A;
						margin-top: 8rpx;
						line-height: 1.5;

						&:last-child {
							color: #4A4A5A;
						}
					}
				}
			}

			.fpListItem_Price {
				display: flex;
				align-items: center;
				margin-left: 20rpx;
				flex-shrink: 0;

				text {
					font-size: 36rpx;
					font-weight: 700;
					color: #FF6B6B;
					margin-right: 4rpx;
				}

				&::after {
					content: '元';
					font-size: 24rpx;
					color: #8C8C9A;
					font-weight: 400;
				}
			}
		}
	}

	/* ===== 底部操作栏 ===== */
	.select {
		width: 100%;
		position: fixed;
		bottom: 0;
		background-color: #FFFFFF;
		z-index: 100;
		box-shadow: 0 -4rpx 24rpx rgba(0, 0, 0, 0.08);

		.select-se {
			display: flex;
			align-items: center;
			height: 64rpx;
			background-color: #F0F6FF;
			font-size: 26rpx;
			padding: 0 32rpx;
			color: #4A4A5A;
			font-weight: 500;

			text {
				margin: 0 8rpx;
				color: #2D8FFE;
				font-weight: 700;
			}
		}

		.select-box {
			display: flex;
			align-items: center;
			justify-content: space-between;
			padding: 20rpx 32rpx;
			padding-bottom: calc(20rpx + env(safe-area-inset-bottom));

			.flex.align-center {
				display: flex;
				align-items: center;
				gap: 8rpx;

				view {
					color: #2D8FFE;
					font-size: 28rpx;
					font-weight: 500;
				}
			}

			.select-boxBtn {
				display: flex;
				align-items: center;
				justify-content: center;
				width: 240rpx;
				height: 84rpx;
				border-radius: 42rpx;
				background-color: #DBDBDB;
				color: #FFFFFF;
				font-size: 30rpx;
				font-weight: 600;
				transition: all 0.2s;

				&[style*="background: #2D8FFE"],
				&[style*="background:#2D8FFE"] {
					background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%) !important;
					box-shadow: 0 6rpx 20rpx rgba(45, 143, 254, 0.3) !important;

					&:active {
						transform: scale(0.96);
						box-shadow: 0 3rpx 10rpx rgba(45, 143, 254, 0.2) !important;
					}
				}
			}
		}
	}
</style>