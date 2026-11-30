<template>
	<view class="page-container">
		<!-- 顶部Tab栏 -->
		<view class="tab-wrapper">
			<u-tabs 
				lineColor="#2D8FFE" 
				:activeStyle="activeStyle" 
				:inactiveStyle="inactiveStyle"
				:list="tabsList" 
				:scrollable="false"
				@click="click"
				:current="current"
			></u-tabs>
		</view>
		
		<!-- 订单列表 -->
		<view class="content-area">
			<view v-if="pageState === 'needLogin'" class="state-panel">
				<u-empty mode="permission" text="请先登录后查看订单">
					<template #bottom>
						<view class="state-btn" @click="goLogin">去登录</view>
					</template>
				</u-empty>
			</view>

			<view v-else-if="pageState === 'needOnboard'" class="state-panel">
				<u-empty mode="list" text="您还未完成门店入驻">
					<template #bottom>
						<view class="state-tip">入驻审核通过后，可在此查看和处理租车订单</view>
						<view class="state-btn" @click="goOnboard">立即入驻</view>
					</template>
				</u-empty>
			</view>

			<view v-else-if="pageState === 'pending'" class="state-panel pending-panel">
				<view class="pending-card">
					<view class="pending-icon-wrap">
						<u-icon name="clock-fill" color="#FF9500" size="72rpx"></u-icon>
					</view>
					<text class="pending-title">门店入驻审核中</text>
					<text class="pending-desc">您的入驻申请已提交，平台正在审核中</text>
					<text class="pending-desc">审核通过后即可查看和处理租车订单</text>
					<view class="pending-tag">
						<view class="pending-dot"></view>
						<text>预计 1-3 个工作日完成审核</text>
					</view>
					<view class="state-btn plain" @click="goOnboard">查看入驻信息</view>
				</view>
			</view>

			<view v-else-if="pageState === 'rejected'" class="state-panel">
				<u-empty mode="error" text="门店入驻未通过">
					<template #bottom>
						<view class="state-tip">请核对信息后重新提交入驻申请</view>
						<view class="state-btn" @click="goOnboard">重新提交</view>
					</template>
				</u-empty>
			</view>

			<template v-else>
				<view 
					class="order-card" 
					@click="goNav(item)" 
					v-for="(item, index) in orderList" 
					:key="index"
				>
					<!-- 订单头部：车型信息 -->
					<view class="order-header">
						<image 
							:src="item.carInformation.cover || '/static/images/my/che.png'" 
							mode="aspectFill" 
							class="car-image"
						></image>
						<view class="car-info">
							<view class="car-name-row">
								<text class="car-name">{{item.carInformation.modelName || ''}}</text>
								<view class="price">
									<text class="currency">¥</text>
									<text class="amount">{{item.actualPrice || '0.00'}}</text>
								</view>
							</view>
							<view class="car-specs">
								<text class="spec-tag">{{item.carInformation.gearbox || ''}}</text>
								<text class="spec-divider">|</text>
								<text class="spec-tag">{{item.carInformation.seatNum || ''}}座</text>
								<text class="spec-divider">|</text>
								<text class="spec-tag">{{item.carInformation.licencePlate || ''}}</text>
							</view>
						</view>
					</view>

					<!-- 订单时间线 -->
					<view class="order-timeline">
						<view class="timeline-item">
							<view class="timeline-dot start"></view>
							<text class="timeline-date">{{item.takeDate}}</text>
							<text class="timeline-time">{{item.takeClock}}</text>
						</view>
						<view class="timeline-bar">
							<view class="timeline-duration">
								<u-icon name="clock" color="#2D8FFE" size="20rpx"></u-icon>
								<text>{{item.rentDays || '1'}}天</text>
							</view>
						</view>
						<view class="timeline-item">
							<view class="timeline-dot end"></view>
							<text class="timeline-date">{{item.backDate}}</text>
							<text class="timeline-time">{{item.backClock}}</text>
						</view>
					</view>

					<!-- 地址信息 -->
					<view class="order-address" v-if="item.isTake == 2">
						<u-icon name="map-fill" color="#999999" size="24rpx"></u-icon>
						<text class="address-text text-cut">到店取还车：{{item.backAddress}}</text>
					</view>
					<view class="order-address" v-if="item.isTake == 1">
						<u-icon name="car-fill" color="#2D8FFE" size="24rpx"></u-icon>
						<text class="address-text text-cut">上门取还车：{{item.takeAddress}} - {{item.backAddress}}</text>
					</view>

					<!-- 订单底部：状态+操作按钮 -->
					<view class="order-footer">
						<view class="status-badge" :class="item.statusClass">
							<text>{{item.statusText}}</text>
						</view>
						<view class="action-btns">
							<view class="btn btn-secondary" v-if="item.orderStatus == 2" @click.stop="goNav(item)">取消订单</view>
							<view class="btn btn-primary" v-if="item.orderStatus == 2 && item.isCheck != 1" @click.stop="goNav(item)">取车验车</view>
							<view class="btn btn-primary" v-if="item.orderStatus == 2 && item.isCheck == 1 && !item.contractUrl" @click.stop="goNav(item)">合同上传</view>
							<view class="btn btn-primary" v-if="item.orderStatus == 3 || item.orderStatus == 5" @click.stop="goNav(item)">还车验车</view>
							<view class="btn btn-outline" v-if="item.orderStatus == 7 || item.orderStatus == 4" @click.stop="goNav(item)">查看订单</view>
						</view>
					</view>
				</view>

				<!-- 加载更多 -->
				<u-loadmore v-if="orderList.length >= 4" :status="status" />

				<!-- 空状态 -->
				<u-empty 
					v-if="orderList.length == 0" 
					mode="order"
					iconColor="#CCCCCC"
					iconSize="100"
				>
					<template #text>
						<text class="empty-text">暂无相关订单</text>
					</template>
				</u-empty>
			</template>
		</view>
	</view>
</template>

<script>
	import { isLoggedIn } from '@/utils/authGuard.js'
	import { syncTabBarBadgeFromStorage } from '@/utils/tabBarBadge.js'

	export default {
		data() {
			return {
				activeStyle: {
					color: '#2D8FFE',
					fontWeight: 700,
					fontSize: '24rpx'
				},
				inactiveStyle: {
					color: '#999999',
					fontSize: '24rpx'
				},
				tabsList: [
					{ name: '全部', id: '' },
					{ name: '待取车', id: 2 },
					{ name: '进行中', id: 3 },
					{ name: '已还车', id: 4 },
					{ name: '已取消', id: 7 },
					{ name: '已逾期', id: 5 }
				],
				orderList: [],
				page: 1,
				limit: 10,
				status: 'loadmore',
				totalPages: 0,
				orderStatus: '',
				current: 0,
				shopInfo: {},
				// needLogin | needOnboard | pending | rejected | ready
				pageState: 'needLogin'
			};
		},
		onShow() {
			syncTabBarBadgeFromStorage()
			this.orderList = []
			this.page = 1
			this.applyShopOrderTabStatus()
			this.checkPageState()
		},
		methods: {
			applyShopOrderTabStatus() {
				const tabStatus = uni.getStorageSync('shopOrderTabStatus')
				if (tabStatus === '' || tabStatus === undefined || tabStatus === null) {
					return
				}
				uni.removeStorageSync('shopOrderTabStatus')
				if (tabStatus === 'all') {
					this.current = 0
					this.orderStatus = ''
					return
				}
				const idx = this.tabsList.findIndex(t => t.id == tabStatus)
				if (idx >= 0) {
					this.current = idx
					this.orderStatus = this.tabsList[idx].id
				}
			},
			checkPageState() {
				if (!isLoggedIn()) {
					this.pageState = 'needLogin'
					return
				}
				if (!uni.getStorageSync('shopId')) {
					this.pageState = 'needOnboard'
					this.getUserInfo()
					return
				}
				this.getUserInfo()
			},
			goLogin() {
				uni.navigateTo({
					url: '/pages/public/login'
				})
			},
			goOnboard() {
				uni.navigateTo({
					url: '/my/zhaomu/zhaomu'
				})
			},
			goNav(item) {
				uni.navigateTo({
					url: '/my/order/details?status=' + item.type + '&id=' + item.id
				})
			},
			getOrderList() {
				if (this.pageState !== 'ready' || !this.shopInfo.id) {
					return
				}
				let data = {
					page: this.page,
					limit: this.limit,
					orderStatus: this.orderStatus,
					shopId: this.shopInfo.id
				}
				uni.showLoading({ title: "加载中..." })
				this.$Request.postJson('/app/order/pages', data).then(res => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					if (res.code == 0) {
						const records = (res.data.records || []).map(item => {
							const carInformation = item.carInformation || {}
							const takeTime = item.takeTime || ''
							const backTime = item.backTime || ''
							return {
								...item,
								carInformation,
								takeDate: takeTime ? takeTime.slice(5, 10) : '-- --',
								takeClock: takeTime ? takeTime.slice(11, 16) : '--:--',
								backDate: backTime ? backTime.slice(5, 10) : '-- --',
								backClock: backTime ? backTime.slice(11, 16) : '--:--',
								statusText: this.orderStatusText(item.orderStatus, item) || '',
								statusClass: this.statusClass(item.orderStatus) || 'status-default'
							}
						})
						this.totalPages = res.data.pages;
						if (this.page < this.totalPages) {
							this.status = 'loadmore';
						} else {
							this.status = 'nomore';
						}
						if (this.page === 1) {
							this.orderList = records
						} else {
							this.orderList = this.orderList.concat(records)
						}
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				}).catch(() => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
				})
			},
			click(item) {
				this.current = item.index
				this.orderStatus = item.id
				this.page = 1
				this.orderList = []
				this.getOrderList()
			},
			orderStatusText(val) {
				switch (val) {
					case 1: return '待支付';
					case 2: return '待取车';
					case 3: return '进行中';
					case 4: return '已还车';
					case 5: return '已逾期';
					case 6: return '已延时';
					case 7: return '已取消';
					case 8: return '待审核';
					case 9: return '审核拒绝';
					default: return '';
				}
			},
			statusClass(val) {
				switch (val) {
					case 1: return 'status-warning';
					case 2: return 'status-primary';
					case 3: return 'status-success';
					case 4: return 'status-default';
					case 5: return 'status-danger';
					case 6: return 'status-warning';
					case 7: return 'status-gray';
					case 8: return 'status-primary';
					case 9: return 'status-danger';
					default: return 'status-default';
				}
			},
			getUserInfo() {
				this.$Request.get("/app/shop/userShop").then(res => {
					if (res.code == 0 && res.data && res.data.id) {
						this.shopInfo = res.data
						uni.setStorageSync('shopId', res.data.id)
						// 商户状态 1待审核 2正常 3已拒绝 4禁用
						const shopStatus = res.data.status
						if (shopStatus == 1) {
							this.pageState = 'pending'
						} else if (shopStatus == 3 || shopStatus == 4) {
							this.pageState = 'rejected'
						} else if (shopStatus == 2) {
							this.pageState = 'ready'
							this.getOrderList()
						} else {
							this.pageState = 'needOnboard'
							uni.removeStorageSync('shopId')
						}
					} else {
						this.pageState = 'needOnboard'
						uni.removeStorageSync('shopId')
					}
				}).catch(() => {
					if (!uni.getStorageSync('shopId')) {
						this.pageState = 'needOnboard'
					}
				})
			},
		},
		onPullDownRefresh() {
			if (this.pageState !== 'ready') {
				uni.stopPullDownRefresh()
				return
			}
			this.page = 1;
			this.getOrderList();
		},
		onReachBottom() {
			if (this.pageState !== 'ready') {
				return
			}
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getOrderList();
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
	}

	/* Tab栏 */
	.tab-wrapper {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		background: #ffffff;
		z-index: 99;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.04);
	}

	::v-deep .u-tabs__wrapper__nav__item {
		padding: 0 8rpx !important;
	}

	/* 内容区域 */
	.content-area {
		padding: 120rpx 24rpx 40rpx;
	}

	/* 空状态面板 */
	.state-panel {
		padding: 120rpx 40rpx 40rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
	}

	.pending-panel {
		min-height: auto;
		justify-content: flex-start;
		padding: 32rpx 0 40rpx;
	}

	.pending-card {
		width: 100%;
		background: #ffffff;
		border-radius: 24rpx;
		padding: 64rpx 48rpx 56rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
		box-shadow: 0 8rpx 32rpx rgba(45, 143, 254, 0.08);
	}

	.pending-icon-wrap {
		width: 160rpx;
		height: 160rpx;
		border-radius: 50%;
		background: rgba(255, 149, 0, 0.1);
		display: flex;
		align-items: center;
		justify-content: center;
		margin-bottom: 32rpx;
	}

	.pending-title {
		font-size: 36rpx;
		font-weight: 700;
		color: #1a1a2e;
		margin-bottom: 20rpx;
	}

	.pending-desc {
		font-size: 26rpx;
		color: #999999;
		line-height: 1.6;
		text-align: center;
	}

	.pending-tag {
		display: flex;
		align-items: center;
		gap: 12rpx;
		margin-top: 32rpx;
		padding: 12rpx 28rpx;
		background: rgba(255, 149, 0, 0.08);
		border-radius: 32rpx;
	}

	.pending-tag text {
		font-size: 24rpx;
		color: #FF9500;
	}

	.pending-dot {
		width: 12rpx;
		height: 12rpx;
		border-radius: 50%;
		background: #FF9500;
		animation: pending-pulse 1.5s ease-in-out infinite;
	}

	@keyframes pending-pulse {
		0%, 100% { opacity: 1; transform: scale(1); }
		50% { opacity: 0.4; transform: scale(0.85); }
	}

	.state-tip {
		margin-top: 16rpx;
		font-size: 26rpx;
		color: #999999;
		text-align: center;
		line-height: 1.5;
	}

	.state-btn {
		margin-top: 40rpx;
		padding: 20rpx 64rpx;
		border-radius: 40rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		color: #ffffff;
		font-size: 28rpx;
		font-weight: 500;
		text-align: center;
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.3);
	}

	.state-btn.plain {
		background: #ffffff;
		color: #2D8FFE;
		border: 2rpx solid #2D8FFE;
		box-shadow: none;
	}

	/* 订单卡片 */
	.order-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 28rpx;
		margin-bottom: 24rpx;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		transition: transform 0.2s;
	}

	.order-card:active {
		transform: scale(0.99);
	}

	/* 订单头部 */
	.order-header {
		display: flex;
		align-items: flex-start;
		gap: 20rpx;
		padding-bottom: 24rpx;
		border-bottom: 1rpx solid #F5F5F5;
	}

	.car-image {
		width: 160rpx;
		height: 100rpx;
		border-radius: 16rpx;
		flex-shrink: 0;
		object-fit: cover;
	}

	.car-info {
		flex: 1;
		min-width: 0;
		display: flex;
		flex-direction: column;
		gap: 12rpx;
	}

	.car-name-row {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.car-name {
		font-size: 30rpx;
		font-weight: 700;
		color: #1a1a2e;
	}

	.price {
		display: flex;
		align-items: baseline;
		gap: 4rpx;
	}

	.currency {
		font-size: 24rpx;
		color: #FF4D4F;
		font-weight: 500;
	}

	.amount {
		font-size: 36rpx;
		color: #FF4D4F;
		font-weight: 700;
	}

	.car-specs {
		display: flex;
		align-items: center;
		gap: 12rpx;
	}

	.spec-tag {
		font-size: 24rpx;
		color: #999999;
	}

	.spec-divider {
		font-size: 20rpx;
		color: #E0E0E0;
	}

	/* 时间线 */
	.order-timeline {
		display: flex;
		align-items: center;
		padding: 24rpx 0;
		gap: 16rpx;
	}

	.timeline-item {
		display: flex;
		flex-direction: column;
		align-items: center;
		gap: 8rpx;
		flex-shrink: 0;
	}

	.timeline-dot {
		width: 16rpx;
		height: 16rpx;
		border-radius: 50%;
	}

	.timeline-dot.start {
		background: #2D8FFE;
		box-shadow: 0 0 8rpx rgba(45, 143, 254, 0.4);
	}

	.timeline-dot.end {
		background: #52C41A;
		box-shadow: 0 0 8rpx rgba(82, 196, 26, 0.4);
	}

	.timeline-date {
		font-size: 28rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	.timeline-time {
		font-size: 22rpx;
		color: #999999;
	}

	.timeline-bar {
		flex: 1;
		height: 2rpx;
		background: linear-gradient(90deg, #2D8FFE 0%, #52C41A 100%);
		position: relative;
		margin: 0 8rpx;
	}

	.timeline-duration {
		position: absolute;
		top: 50%;
		left: 50%;
		transform: translate(-50%, -50%);
		display: flex;
		align-items: center;
		gap: 6rpx;
		background: #ffffff;
		padding: 4rpx 16rpx;
		border-radius: 20rpx;
		border: 1rpx solid #E8E8E8;
	}

	.timeline-duration text {
		font-size: 22rpx;
		color: #666666;
	}

	/* 地址信息 */
	.order-address {
		display: flex;
		align-items: center;
		gap: 12rpx;
		padding: 20rpx 0;
		border-bottom: 1rpx solid #F5F5F5;
	}

	.address-text {
		font-size: 26rpx;
		color: #666666;
		flex: 1;
	}

	/* 订单底部 */
	.order-footer {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding-top: 20rpx;
	}

	/* 状态标签 */
	.status-badge {
		padding: 6rpx 20rpx;
		border-radius: 20rpx;
		font-size: 24rpx;
		font-weight: 500;
	}

	.status-primary {
		background: rgba(45, 143, 254, 0.1);
		color: #2D8FFE;
	}

	.status-success {
		background: rgba(82, 196, 26, 0.1);
		color: #52C41A;
	}

	.status-warning {
		background: rgba(255, 149, 0, 0.1);
		color: #FF9500;
	}

	.status-danger {
		background: rgba(255, 77, 79, 0.1);
		color: #FF4D4F;
	}

	.status-default {
		background: #F5F5F5;
		color: #999999;
	}

	.status-gray {
		background: #F0F0F0;
		color: #999999;
	}

	/* 操作按钮 */
	.action-btns {
		display: flex;
		align-items: center;
		gap: 16rpx;
	}

	.btn {
		padding: 14rpx 28rpx;
		border-radius: 28rpx;
		font-size: 24rpx;
		font-weight: 500;
		transition: all 0.2s;
	}

	.btn-primary {
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		color: #ffffff;
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.3);
	}

	.btn-primary:active {
		transform: scale(0.95);
	}

	.btn-secondary {
		background: #F5F5F5;
		color: #666666;
	}

	.btn-outline {
		background: #ffffff;
		color: #2D8FFE;
		border: 2rpx solid #2D8FFE;
	}

	/* 空状态 */
	.empty-text {
		font-size: 28rpx;
		color: #999999;
		margin-top: 20rpx;
	}

	/* 文字截断 */
	.text-cut {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}
</style>
