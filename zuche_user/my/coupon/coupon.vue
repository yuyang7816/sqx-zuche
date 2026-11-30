<template>
	<view class="page-wrap">
		<!-- 顶部标签栏 -->
		<view class="tab-bar">
			<view class="tab-item" :class="{active: status == 0}" @tap="change(0)">
				<text>可使用</text>
				<view class="tab-line" v-if="status == 0"></view>
			</view>
			<view class="tab-item" :class="{active: status == 1}" @tap="change(1)">
				<text>已使用</text>
				<view class="tab-line" v-if="status == 1"></view>
			</view>
			<view class="tab-item" :class="{active: status == 2}" @tap="change(2)">
				<text>已失效</text>
				<view class="tab-line" v-if="status == 2"></view>
			</view>
		</view>

		<!-- 优惠券列表 -->
		<view class="coupon-list">
			<view class="coupon-card" v-for="(item,index) in dataList" :key='index'>
				<!-- 左侧金额区 -->
				<view class="coupon-left" :class="status == 0 ? 'left-active' : 'left-gray'">
					<view class="coupon-amount">
						<text class="amount-symbol">¥</text>
						<text class="amount-num">{{item.amount}}</text>
					</view>
					<view class="coupon-condition" v-if="item.minAmount">满{{item.minAmount}}元可用</view>
					<view class="coupon-condition" v-if="!item.minAmount">无门槛</view>
				</view>
				
				<!-- 中间分隔 -->
				<view class="coupon-divider">
					<view class="divider-dot top"></view>
					<view class="divider-line"></view>
					<view class="divider-dot bottom"></view>
				</view>
				
				<!-- 右侧信息区 -->
				<view class="coupon-right">
					<view class="coupon-info">
						<text class="coupon-name">{{item.couponName}}</text>
						<text class="coupon-time">有效期至 {{item.expireTime}}</text>
					</view>
					<view class="coupon-action">
						<view class="action-btn" :class="status == 0 ? 'btn-active' : 'btn-disabled'" 
							@click="use(item)" v-if="status == 0&&choose==false">立即使用</view>
						<template v-if="status == 0&&choose==true">
							<view class="action-btn" :class="item.isSel==false ? 'btn-active' : 'btn-selected'" 
								@click="use(item)" v-if="item.isSel==false">立即使用</view>
							<view class="action-btn btn-selected" @click="use(item)" v-if="item.isSel==true">取消使用</view>
						</template>
						<view class="status-tag" v-if="status == 1">已使用</view>
						<view class="status-tag" v-if="status == 2">已失效</view>
					</view>
				</view>
				
				<!-- 状态印章 -->
				<view class="stamp-wrap" v-if="status == 1">
					<image src="./image/has.png" mode="aspectFit" class="stamp-img"></image>
				</view>
				<view class="stamp-wrap" v-if="status == 2">
					<image src="./image/failure.png" mode="aspectFit" class="stamp-img"></image>
				</view>
			</view>
		</view>

		<u-empty mode="list" style="position: fixed;top:50%;left:50%;transform:translate(-50%,-50%);" text="暂无优惠券" v-if="dataList.length == 0">
		</u-empty>

		<u-popup v-model="popupShow" closeable mode="center" border-radius="20">
			<view class="margin-tb text-center text-lg text-bold">使用规则</view>
			<view class="padding-lr padding-bottom">
				<view style="color: #333333;font-size: 28upx;width: 550rpx;height: 70vh;" v-html="content"></view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				imgtype1: 'https://tcwm.xianmaxiong.com/file/uploadPath/2022/11/23/24b686b872b3001f0342eae67db6d482.png',
				imgtype2: 'https://tcwm.xianmaxiong.com/file/uploadPath/2022/11/23/7716e0595580f34c4778ce5626dae262.png',
				btnnum: 0,
				page: 1,
				limit: 10,
				status: 0, //0正常 1已使用 2已失效
				dataList: [],
				popupShow: false,
				content: '',
				totalCount: 0,
				choose: false,
				price: 0,
				id: ''
			};
		},
		onLoad(option) {
			if (option.choose) {
				this.choose = true
			}
			if (option.price) {
				this.price = option.price
			}
			if (option.id) {
				this.id = option.id
			}
			console.log(this.price, option.id, "this.price")

			this.getData()
			// this.getGuize()
		},
		methods: {
			change(e) {
				this.status = e
				this.page = 1
				this.dataList = []
				this.getData()
			},
			getData() {
				let data = {
					status: this.status,
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId'),
				}
				this.$Request.postJson("/app/userCoupon/page", data).then(res => {
					if (res.code == 0) {
						if (this.choose == true) {
							res.data.records.map(item => {
								if (this.id == item.id) {
									item.isSel = true
								} else {
									item.isSel = false
								}
							})
						}
						this.totalCount = res.data.totalCount
						if (this.page == 1) {
							this.dataList = res.data.records
						} else {
							this.dataList = [...this.dataList, ...res.data.records]
						}
					}
				});
			},
			//优惠卷兑换规则
			getGuize() {
				this.$Request.getT('/app/common/type/240').then(res => {
					if (res.code == 0) {
						this.content = res.data.value;
					}
				})
			},
			//去使用
			use(item) {
				if (this.choose == true) {
					if (this.price < item.minAmount) {
						uni.showToast({
							title: '不足满减金额,请重新选择',
							icon: 'none'
						})
						return
					}
					if(this.id == item.id){
						uni.$emit('couponInfo', null)
					}else{
						uni.$emit('couponInfo', item)
					}
					uni.navigateBack()
				} else {
					uni.switchTab({
						url: '/pages/index/index'
					})
				}
			}
		},
		onReachBottom: function() {
			if (this.dataList.length < this.totalCount) {
				this.page = this.page + 1;
				this.getData()
			} else {
				uni.showToast({
					title: '已经到底了',
					icon: 'none'
				})
			}
		},
	}
</script>

<style scoped>
	page {
		background: #F5F7FA;
	}

	.page-wrap {
		min-height: 100vh;
	}

	/* 顶部标签栏 */
	.tab-bar {
		display: flex;
		align-items: center;
		justify-content: space-around;
		background: #FFFFFF;
		padding: 0 40rpx;
		position: sticky;
		top: 0;
		z-index: 10;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.04);
	}

	.tab-item {
		position: relative;
		padding: 28rpx 0;
		text-align: center;
		flex: 1;
	}

	.tab-item text {
		font-size: 28rpx;
		color: #8B95A5;
		font-weight: 500;
		transition: all 0.3s ease;
	}

	.tab-item.active text {
		font-size: 32rpx;
		color: #1A1A2E;
		font-weight: 700;
	}

	.tab-line {
		position: absolute;
		bottom: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 40rpx;
		height: 4rpx;
		background: linear-gradient(90deg, #2D8FFE, #5BA8FF);
		border-radius: 2rpx;
	}

	/* 优惠券列表 */
	.coupon-list {
		padding: 24rpx;
	}

	/* 优惠券卡片 - 经典票券样式 */
	.coupon-card {
		display: flex;
		align-items: stretch;
		background: #FFFFFF;
		border-radius: 20rpx;
		margin-bottom: 20rpx;
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.06);
		overflow: hidden;
		position: relative;
	}

	/* 左侧金额区 */
	.coupon-left {
		width: 200rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		padding: 32rpx 20rpx;
		flex-shrink: 0;
		position: relative;
	}

	.left-active {
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
	}

	.left-gray {
		background: linear-gradient(135deg, #C5C9D6 0%, #A0A8B8 100%);
	}

	.coupon-amount {
		display: flex;
		align-items: baseline;
		margin-bottom: 8rpx;
	}

	.amount-symbol {
		font-size: 28rpx;
		color: #FFFFFF;
		font-weight: 600;
		margin-right: 2rpx;
	}

	.amount-num {
		font-size: 56rpx;
		color: #FFFFFF;
		font-weight: 700;
		line-height: 1;
	}

	.coupon-condition {
		font-size: 22rpx;
		color: rgba(255, 255, 255, 0.9);
	}

	/* 中间分隔 */
	.coupon-divider {
		width: 20rpx;
		position: relative;
		flex-shrink: 0;
		background: #FFFFFF;
	}

	.divider-line {
		position: absolute;
		top: 0;
		bottom: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 2rpx;
		border-left: 2rpx dashed #E8ECF2;
	}

	.divider-dot {
		position: absolute;
		left: 50%;
		transform: translateX(-50%);
		width: 20rpx;
		height: 20rpx;
		background: #F5F7FA;
		border-radius: 50%;
	}

	.divider-dot.top {
		top: -10rpx;
	}

	.divider-dot.bottom {
		bottom: -10rpx;
	}

	/* 右侧信息区 */
	.coupon-right {
		flex: 1;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 28rpx 24rpx 28rpx 16rpx;
		min-width: 0;
	}

	.coupon-info {
		display: flex;
		flex-direction: column;
		flex: 1;
		min-width: 0;
		padding-right: 16rpx;
	}

	.coupon-name {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
		margin-bottom: 10rpx;
		line-height: 1.3;
	}

	.coupon-time {
		font-size: 24rpx;
		color: #8B95A5;
	}

	.coupon-action {
		flex-shrink: 0;
	}

	.action-btn {
		padding: 10rpx 24rpx;
		border-radius: 28rpx;
		font-size: 24rpx;
		font-weight: 600;
		text-align: center;
		min-width: 120rpx;
		transition: all 0.2s ease;
	}

	.btn-active {
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		color: #FFFFFF;
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.3);
	}

	.btn-active:active {
		transform: scale(0.95);
		box-shadow: 0 2rpx 6rpx rgba(45, 143, 254, 0.2);
	}

	.btn-selected {
		background: #F0F2F5;
		color: #8B95A5;
		border: 2rpx solid #E0E4EC;
	}

	.btn-disabled {
		background: #F0F2F5;
		color: #C5C9D6;
	}

	.status-tag {
		font-size: 24rpx;
		color: #C5C9D6;
		font-weight: 500;
	}

	/* 状态印章 */
	.stamp-wrap {
		position: absolute;
		top: 16rpx;
		right: 16rpx;
		width: 100rpx;
		height: 100rpx;
		opacity: 0.6;
		pointer-events: none;
	}

	.stamp-img {
		width: 100%;
		height: 100%;
	}
</style>