<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<!-- 用户信息 -->
			<view class="user-section">
				<view class="user-info" @click="handleUserInfoClick">
					<view class="avatar-wrap">
						<image :src="avatar || '/static/logo.png'" mode="aspectFill" class="avatar"></image>
						<view class="avatar-badge" v-if="userId"></view>
					</view>
					<view class="user-meta">
						<text class="user-name">{{userName || '点击登录'}}</text>
						<text class="user-role" v-if="userId">商户端</text>
					</view>
				</view>
				<view class="header-actions">
					<view class="action-btn" @click="goNav('/my/msg/index')">
						<u-icon name="bell-fill" color="#ffffff" size="36rpx"></u-icon>
						<u-badge absolute max="99" :value="messageCount" bgColor="#FF4D4F" :offset="[-6, -6]"></u-badge>
					</view>
				</view>
			</view>

			<!-- 收益卡片 -->
			<view class="revenue-card">
				<view class="revenue-header">
					<view class="revenue-title">
						<text class="label">累计收益</text>
						<text class="currency">(元)</text>
					</view>
					<view class="withdraw-btn" @click="goNav('/my/wallet/wallet')">
						<u-icon name="rmb-circle-fill" color="#FFFFFF" size="18" style="margin-right: 6rpx;"></u-icon>
						<text>立即提现</text>
					</view>
				</view>
				<view class="revenue-amount">
					<text class="currency">¥</text>
					<text class="number">{{shopData.totalRevenue > 0 ? shopData.totalRevenue : '0.00'}}</text>
				</view>
				
				<!-- 收益统计 -->
				<view class="revenue-stats">
					<view class="stat-item">
						<text class="stat-value">
							<text class="small-currency">¥</text>{{shopData.todayRevenue > 0 ? shopData.todayRevenue : '0.00'}}
						</text>
						<text class="stat-label">今日预估</text>
					</view>
					<view class="stat-divider"></view>
					<view class="stat-item">
						<text class="stat-value">
							<text class="small-currency">¥</text>{{shopData.monthRevenue > 0 ? shopData.monthRevenue : '0.00'}}
						</text>
						<text class="stat-label">本月预估</text>
					</view>
					<view class="stat-divider"></view>
					<view class="stat-item">
						<text class="stat-value">
							<text class="small-currency">¥</text>{{shopData.monthWithdraw > 0 ? shopData.monthWithdraw : '0.00'}}
						</text>
						<text class="stat-label">本月提现</text>
					</view>
				</view>

				<!-- 提现记录入口 -->
				<view class="revenue-footer" @click="goNav('/my/wallet/cashList')">
					<text class="footer-hint">每日可提现一次，扣除相应手续费</text>
					<view class="footer-link">
						<text>提现记录</text>
						<u-icon name="arrow-right" color="#2D8FFE" size="22rpx"></u-icon>
					</view>
				</view>
			</view>
		</view>

		<!-- 功能列表 -->
		<view class="content-wrapper">
			<view class="menu-card">
				<view 
					class="menu-item" 
					v-for="(item, index) in czList" 
					:key="index"
					@click="goNav(item.url, index)"
				>
					<view class="item-left">
					<view class="item-icon" :class="item.iconClass">
							<image :src="item.src" mode="aspectFill"></image>
						</view>
						<text class="item-name">{{item.name}}</text>
					</view>
					<view class="item-right">
						<u-icon name="arrow-right" color="#C8CED8" size="28rpx"></u-icon>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import { isLoggedIn, guardNav } from '@/utils/authGuard.js'
	import { clearMessageTabBarBadge, syncTabBarBadgeFromStorage } from '@/utils/tabBarBadge.js'

	export default {
		data() {
			return {
				czList: [
					{ id: 5, name: '门店入驻', src: '/static/images/my/mycar.png', url: '/my/zhaomu/zhaomu', iconClass: 'blue' },
					{ id: 1, name: '车辆管理', src: '/static/images/my/clgl.png', url: '/my/car/car', iconClass: 'green' },
					// { id: 6, name: '订单对账', src: '/static/images/my/yj.png', url: '/my/wallet/settlement', iconClass: 'orange' },
					{ id: 2, name: '联系客服', src: '/static/images/my/kefu.png', url: '', iconClass: 'orange' },
					{ id: 3, name: '关于我们', src: '/static/images/my/mywm.png', url: '/my/setting/xieyi?key=sys_about_me&title=关于我们', iconClass: 'purple' },
					{ id: 4, name: '意见反馈', src: '/static/images/my/yj.png', url: '/my/feedback/index', iconClass: 'red' },
					{ id: 5, name: '设置中心', src: '/static/images/my/setting.png', url: '/my/setting/index', iconClass: 'gray' }
				],
				shopData: {
					totalRevenue: 0,
					todayRevenue: 0,
					monthRevenue: 0,
					monthWithdraw: 0
				},
				avatar: '',
				userName: '',
				phone: '',
				userId: '',
				shopStatus: '',
				messageCount: 0
			};
		},
		onLoad() {
			this.userId = uni.getStorageSync('userId')
		},
		onShow() {
			if (isLoggedIn()) {
				this.userId = uni.getStorageSync('userId')
				this.getUserInfo()
				this.messageCount = uni.getStorageSync('messageCount') || 0
				syncTabBarBadgeFromStorage()
			} else {
				this.userId = ''
				this.userName = '登录'
				this.avatar = ''
				this.phone = ''
				this.shopData.totalRevenue = '0.00'
				this.shopData.todayRevenue = '0.00'
				this.shopData.monthRevenue = '0.00'
				this.shopData.monthWithdraw = '0.00'
				this.messageCount = 0
				clearMessageTabBarBadge()
			}
		},
		methods: {
			handleUserInfoClick() {
				if (!isLoggedIn()) {
					this.goLogin()
					return
				}
				this.goNav('/my/zhaomu/zhaomu')
			},
			goLogin() {
				uni.navigateTo({ url: '/pages/public/login' })
			},
			getUserInfo() {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						this.avatar = res.data.avatar
						this.userName = res.data.userName
						this.userId = res.data.userId
						this.$Request.getT('/app/shop/userShop').then(red => {
							if (red.code == 0) {
								if (red.data) {
									this.getShopData()
									this.shopStatus = red.data.status
									this.userName = red.data.shopName
									this.phone = red.data.phone ? red.data.phone : '暂无'
									uni.setStorageSync('shopId', red.data.id)
									this.czList[0].name = red.data.status == 2 ? '门店信息' : '门店入驻'
								} else {
									this.shopStatus = ''
									uni.removeStorageSync('shopId')
								}
							}
						})
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				});
			},
			getShopData() {
				this.$Request.postJson('/app/order/shopRevenueData', {
					shopId: uni.getStorageSync('shopId')
				}).then(res => {
					if (res.code == 0) {
						this.shopData.totalRevenue = res.data.totalMoney
						this.shopData.todayRevenue = res.data.todayMoney
						this.shopData.monthRevenue = res.data.monthMoney
						this.shopData.monthWithdraw = res.data.monthCash
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				})
			},
			Changekefu() {
				let that = this
				let kefu = this.$queue.getData('SelKeFu');
				let kefuPhone = this.$queue.getData('kefuPhone');
				if (kefu == 1) {
					uni.makePhoneCall({ phoneNumber: kefuPhone });
				} else if (kefu == 3) {
					uni.navigateTo({ url: '/my/setting/customer' });
				} else {
					// #ifdef MP-WEIXIN
					try {
						wx.openCustomerServiceChat({
							extInfo: { url: that.$queue.getData('kefuUrl') },
							corpId: that.$queue.getData('kefuAppId'),
							success(res) {},
							fail(res) { console.error(res) }
						})
					} catch (error) {
						uni.showToast({ title: '请更新至微信最新版本' });
					}
					// #endif
					// #ifndef MP-WEIXIN
					let url = this.$queue.getData('kefuUrl');
					if (url.indexOf('/pages/') !== -1 || url.indexOf('/my/') !== -1) {
						uni.navigateTo({ url });
					} else {
						//#ifndef H5
						uni.navigateTo({ url: '/pages/index/webView?url=' + url });
						//#endif
						//#ifdef H5
						window.location.href = url;
						//#endif
					}
					// #endif
				}
			},
			goNav(url, index) {
				const item = this.czList[index]
				if (item && item.id == 2) {
					if (!isLoggedIn()) {
						uni.navigateTo({ url: '/pages/public/login' })
						return
					}
					this.Changekefu()
					return
				}
				if (!guardNav(url, this.shopStatus)) {
					return
				}
				uni.navigateTo({ url: url })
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
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 50%, #6BB3FF 100%);
		border-radius: 0 0 40rpx 40rpx;
		padding: 40rpx 30rpx 60rpx;
		position: relative;
		overflow: hidden;
	}

	.header-bg::before {
		content: '';
		position: absolute;
		top: -80rpx;
		right: -60rpx;
		width: 280rpx;
		height: 280rpx;
		background: rgba(255, 255, 255, 0.05);
		border-radius: 50%;
	}

	.header-bg::after {
		content: '';
		position: absolute;
		bottom: 100rpx;
		left: -60rpx;
		width: 200rpx;
		height: 200rpx;
		background: rgba(255, 255, 255, 0.03);
		border-radius: 50%;
	}

	/* 用户信息 */
	.user-section {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 40rpx;
		position: relative;
		z-index: 1;
	}

	.user-info {
		display: flex;
		align-items: center;
		gap: 20rpx;
	}

	.avatar-wrap {
		position: relative;
	}

	.avatar {
		width: 96rpx;
		height: 96rpx;
		border-radius: 50%;
		border: 4rpx solid rgba(255, 255, 255, 0.3);
	}

	.avatar-badge {
		position: absolute;
		bottom: 4rpx;
		right: 4rpx;
		width: 20rpx;
		height: 20rpx;
		background: #52C41A;
		border-radius: 50%;
		border: 3rpx solid #2D8FFE;
	}

	.user-meta {
		display: flex;
		flex-direction: column;
		gap: 8rpx;
	}

	.user-name {
		font-size: 36rpx;
		font-weight: 700;
		color: #ffffff;
	}

	.user-role {
		font-size: 22rpx;
		color: rgba(255, 255, 255, 0.8);
		background: rgba(255, 255, 255, 0.15);
		padding: 4rpx 16rpx;
		border-radius: 12rpx;
		align-self: flex-start;
	}

	.header-actions {
		display: flex;
		align-items: center;
		gap: 20rpx;
	}

	.action-btn {
		position: relative;
		width: 64rpx;
		height: 64rpx;
		background: rgba(255, 255, 255, 0.15);
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	/* 收益卡片 */
	.revenue-card {
		background: rgba(255, 255, 255, 0.95);
		backdrop-filter: blur(10rpx);
		border-radius: 28rpx;
		padding: 32rpx;
		position: relative;
		z-index: 1;
		box-shadow: 0 8rpx 32rpx rgba(45, 143, 254, 0.15);
	}

	.revenue-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 16rpx;
	}

	.revenue-title {
		display: flex;
		align-items: baseline;
		gap: 8rpx;
	}

	.label {
		font-size: 28rpx;
		color: #666666;
		font-weight: 500;
	}

	.currency {
		font-size: 22rpx;
		color: #999999;
	}

	.withdraw-btn {
		display: flex;
		align-items: center;
		padding: 10rpx 24rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		border-radius: 28rpx;
	}

	.withdraw-btn text {
		font-size: 24rpx;
		color: #ffffff;
		font-weight: 600;
	}

	.revenue-amount {
		display: flex;
		align-items: baseline;
		gap: 4rpx;
		margin-bottom: 32rpx;
	}

	.revenue-amount .currency {
		font-size: 36rpx;
		color: #2D8FFE;
		font-weight: 600;
	}

	.number {
		font-size: 64rpx;
		font-weight: 700;
		color: #1a1a2e;
		letter-spacing: -1rpx;
	}

	/* 收益统计 */
	.revenue-stats {
		display: flex;
		align-items: center;
		padding: 24rpx 0;
		border-top: 1rpx solid #F0F0F0;
		border-bottom: 1rpx solid #F0F0F0;
		margin-bottom: 20rpx;
	}

	.stat-item {
		flex: 1;
		display: flex;
		flex-direction: column;
		align-items: center;
		gap: 8rpx;
	}

	.stat-divider {
		width: 1rpx;
		height: 50rpx;
		background: #F0F0F0;
	}

	.stat-value {
		font-size: 32rpx;
		font-weight: 700;
		color: #1a1a2e;
	}

	.small-currency {
		font-size: 22rpx;
		color: #999999;
		margin-right: 2rpx;
	}

	.stat-label {
		font-size: 22rpx;
		color: #999999;
	}

	/* 底部提示 */
	.revenue-footer {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.footer-hint {
		font-size: 22rpx;
		color: #999999;
	}

	.footer-link {
		display: flex;
		align-items: center;
		gap: 6rpx;
	}

	.footer-link text {
		font-size: 24rpx;
		color: #2D8FFE;
		font-weight: 500;
	}

	/* 内容区域 */
	.content-wrapper {
		padding: 0 30rpx;
		margin-top: -30rpx;
		position: relative;
		z-index: 2;
	}

	/* 菜单卡片 */
	.menu-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 16rpx 0;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.menu-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 28rpx 30rpx;
		transition: background 0.2s;
	}

	.menu-item:active {
		background: #F8F9FC;
	}

	.item-left {
		display: flex;
		align-items: center;
		gap: 20rpx;
	}

	.item-icon {
		width: 72rpx;
		height: 72rpx;
		border-radius: 18rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		overflow: hidden;
	}

	.item-icon.blue {
		background: rgba(45, 143, 254, 0.1);
	}

	.item-icon.green {
		background: rgba(82, 196, 26, 0.1);
	}

	.item-icon.orange {
		background: rgba(255, 149, 0, 0.1);
	}

	.item-icon.purple {
		background: rgba(114, 46, 209, 0.1);
	}

	.item-icon.red {
		background: rgba(255, 77, 79, 0.1);
	}

	.item-icon.gray {
		background: rgba(153, 153, 153, 0.1);
	}

	.item-icon image {
		width: 40rpx;
		height: 40rpx;
		object-fit: contain;
	}

	.item-name {
		font-size: 30rpx;
		color: #1a1a2e;
		font-weight: 500;
	}

	.item-right {
		width: 56rpx;
		height: 56rpx;
		background: #F5F7FA;
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
	}
</style>
