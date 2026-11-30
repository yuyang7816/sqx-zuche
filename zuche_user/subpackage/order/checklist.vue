<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<view class="header-content">
				<view class="page-title">验车单</view>
				<view class="page-subtitle">请仔细核对车辆状况信息</view>
			</view>
		</view>

		<!-- Tab切换栏 -->
		<view class="tab-wrapper">
			<view class="tab-container">
				<view 
					v-for="(item, index) in tabs" 
					:key="index"
					class="tab-item"
					:class="{'tab-active': current === index}"
					@click="select(index)"
				>
					<text class="tab-text">{{item}}</text>
					<view class="tab-indicator" v-if="current === index"></view>
				</view>
			</view>
		</view>

		<!-- 内容区域 -->
		<view class="content-area">
			<!-- 取车 -->
			<view class="panel" v-if="current === 0">
				<take :dataInfo="takeInfo" />
			</view>
			<!-- 还车 -->
			<view class="panel" v-else>
				<still :dataInfo="stillInfo" />
			</view>
		</view>

		<!-- 底部安全区域 -->
		<view class="bottom-safe"></view>
	</view>
</template>

<script>
	// 取车显示组件
	import take from '@/subpackage/components/take/take.vue'
	// 还车显示组件
	import still from '@/subpackage/components/still/still.vue'

	export default {
		components: {
			take,
			still
		},
		data() {
			return {
				current: 0,
				tabs: [],
				takeInfo: {},
				stillInfo: {},
				orderId: '',
				list: [],
				takeTime: '',
				backTime: ''
			};
		},
		onLoad(option) {
			if (option.orderId) {
				this.orderId = option.orderId
				this.getList()
			}
			if (option.takeTime) {
				this.takeTime = option.takeTime
			}
			if (option.backTime) {
				this.backTime = option.backTime
			}
		},
		methods: {
			select(index) {
				this.current = index
				this.list.map(item => {
					if (item.type == 1) {
						this.takeInfo = item
						this.takeInfo.takeTime = this.takeTime
					} else {
						this.stillInfo = item
						this.stillInfo.backTime = this.backTime
					}
				})
			},
			getList() {
				this.$Request.postJson('/app/verifySheet/page', {
					orderId: this.orderId
				}).then(res => {
					if (res.code == 0) {
						this.list = res.data.records
						this.list.map(item => {
							if (item.type == 1) {
								this.takeInfo = item
								this.takeInfo.takeTime = this.takeTime
							} else {
								this.stillInfo = item
								this.stillInfo.backTime = this.backTime
							}
							if (this.list.length == 1) {
								this.tabs = item.type == 1 ? ['取车验车单'] : ['还车验车单']
							} else {
								this.tabs = ['取车验车单', '还车验车单']
							}
						})
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #F5F7FA;
	}

	.page-container {
		min-height: 100vh;
		position: relative;
	}

	/* 顶部渐变背景 */
	.header-bg {
		height: 240rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 50%, #6BB3FF 100%);
		border-radius: 0 0 40rpx 40rpx;
		position: relative;
		overflow: hidden;
	}

	.header-bg::before {
		content: '';
		position: absolute;
		top: -60rpx;
		right: -40rpx;
		width: 220rpx;
		height: 220rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.header-bg::after {
		content: '';
		position: absolute;
		bottom: 30rpx;
		left: -50rpx;
		width: 160rpx;
		height: 160rpx;
		background: rgba(255, 255, 255, 0.04);
		border-radius: 50%;
	}

	.header-content {
		padding: 50rpx 40rpx 30rpx;
		position: relative;
		z-index: 1;
	}

	.page-title {
		font-size: 44rpx;
		font-weight: 700;
		color: #ffffff;
		margin-bottom: 10rpx;
		letter-spacing: 2rpx;
	}

	.page-subtitle {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.8);
		font-weight: 400;
	}

	/* Tab切换栏 - 悬浮在渐变背景下方 */
	.tab-wrapper {
		margin: -40rpx 30rpx 0;
		position: relative;
		z-index: 10;
	}

	.tab-container {
		display: flex;
		align-items: center;
		background: #ffffff;
		border-radius: 20rpx;
		padding: 8rpx;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.08);
	}

	.tab-item {
		flex: 1;
		height: 76rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		position: relative;
		border-radius: 14rpx;
		transition: all 0.3s ease;
		cursor: pointer;
	}

	.tab-text {
		font-size: 28rpx;
		color: #999999;
		font-weight: 500;
		transition: all 0.3s ease;
	}

	.tab-indicator {
		position: absolute;
		bottom: 6rpx;
		width: 40rpx;
		height: 4rpx;
		background: #2D8FFE;
		border-radius: 2rpx;
		transition: all 0.3s ease;
	}

	/* 激活状态 */
	.tab-active {
		background: rgba(45, 143, 254, 0.08);
	}

	.tab-active .tab-text {
		color: #2D8FFE;
		font-weight: 600;
	}

	/* 内容区域 */
	.content-area {
		padding: 24rpx 30rpx;
	}

	.panel {
		animation: fadeIn 0.3s ease;
	}

	@keyframes fadeIn {
		from {
			opacity: 0;
			transform: translateY(10rpx);
		}
		to {
			opacity: 1;
			transform: translateY(0);
		}
	}

	/* 底部安全区域 */
	.bottom-safe {
		height: 40rpx;
	}
</style>