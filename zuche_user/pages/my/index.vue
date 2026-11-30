<template>
	<view class="page-wrap">
		<!-- 顶部用户信息区 -->
		<view class="header-section">
			<!-- 用户信息 -->
			<view class="user-bar">
				<view class="user-left">
					<view class="avatar-wrap">
						<image :src="avatar" class="avatar" @click="goNav('/pages/my/userinfo')"></image>
						<view class="vip-badge" v-if="isVip == 1">
							<u-icon name="vip" size="12" color="#FFD700"></u-icon>
						</view>
					</view>
					<view class="user-info" v-if="!isLogin">
						<view class="name-row" @click="goNav('/pages/my/userinfo')">
							<text class="user-name">{{userName}}</text>
							<image src="../../static/images/my/vipright.png" class="name-arrow"></image>
						</view>
						<view class="user-id">ID: {{invitationCode}}</view>
					</view>
					<view class="login-btn" v-else @click="goLogin('/pages/public/login')">
						<text>点击登录</text>
						<image src="../../static/images/my/vipright.png" class="login-arrow"></image>
					</view>
				</view>
				<view class="header-actions">
					<view class="header-action-btn" @click="goLogin('/my/msg/index')">
						<u-icon name="chat" size="25" color="#FFFFFF"></u-icon>
						<u-badge type="info" max="99" :value="messageCount" bgColor="#FF4D4F"
							class="msg-badge" v-if="messageCount > 0"></u-badge>
					</view>
					<view class="header-action-btn" @click="goNav('/my/setting/index')">
						<u-icon name="setting" size="25" color="#FFFFFF"></u-icon>
					</view>
				</view>
			</view>

			<!-- 资产数据 -->
			<view class="assets-bar" v-if="XCXIsSelect != '否'">
				<view class="asset-item" @click="goNav('/my/wallet/wallet')">
					<text class="asset-num">{{dataInfo.balance||'0'}}</text>
					<text class="asset-label">余额</text>
				</view>
				<view class="asset-divider"></view>
				<view class="asset-item" @click="goNav('/my/coupon/coupon')">
					<text class="asset-num">{{dataInfo.couponCount||'0'}}</text>
					<text class="asset-label">优惠券</text>
				</view>
				<view class="asset-divider"></view>
				<view class="asset-item" @click="goNav('/subpackage/points/index')">
					<text class="asset-num">{{dataInfo.points||'0'}}</text>
					<text class="asset-label">积分</text>
				</view>
			</view>

			<!-- VIP 会员卡片 -->
			<view class="vip-card" @click="goNav('/my/vip/index')">
				<view class="vip-bg">
					<image src="../../static/images/my/vipbox.png" class="vip-bg-img"></image>
				</view>
				<view class="vip-content">
					<view class="vip-left">
						<view class="vip-icon-wrap">
							<image src="../../static/images/my/vip.png" class="vip-icon"></image>
						</view>
						<view class="vip-text">
							<text class="vip-title">{{isVip == 1?'钻石会员':'开通钻石会员'}}</text>
							<text class="vip-desc">{{isVip == 1?'到期时间: '+vipEndTime.slice(0,10):'享3大专属权益'}}</text>
						</view>
					</view>
					<view class="vip-right">
						<text>{{isVip == 1?'续费':'立即开通'}}</text>
						<image src="../../static/images/my/vipright.png" class="vip-arrow"></image>
					</view>
				</view>
			</view>
		</view>

		<!-- 我的订单 -->
		<view class="section-card">
			<view class="section-header" @click="goNav('/subpackage/order/index?index=0')">
				<text class="section-title">我的订单</text>
				<view class="section-more">
					<text>全部订单</text>
					<image src="../../static/images/my/right.png" class="more-arrow"></image>
				</view>
			</view>
			<view class="order-grid">
				<view class="order-item" @click="goNav('/subpackage/order/index?index=1')">
					<view class="order-icon-wrap">
						<image src="../../static/images/my/dfk.png" class="order-icon"></image>
					</view>
					<text class="order-label">待付款</text>
				</view>
				<view class="order-item" @click="goNav('/subpackage/order/index?index=2')">
					<view class="order-icon-wrap">
						<image src="../../static/images/my/jxz.png" class="order-icon"></image>
					</view>
					<text class="order-label">待取车</text>
				</view>
				<view class="order-item" @click="goNav('/subpackage/order/index?index=3')">
					<view class="order-icon-wrap">
						<image src="../../static/images/my/jxz.png" class="order-icon"></image>
					</view>
					<text class="order-label">进行中</text>
				</view>
				<view class="order-item" @click="goNav('/subpackage/order/index?index=4')">
					<view class="order-icon-wrap">
						<image src="../../static/images/my/ywc.png" class="order-icon"></image>
					</view>
					<text class="order-label">已完成</text>
				</view>
				<view class="order-item" @click="goNav('/subpackage/order/index?index=5')">
					<view class="order-icon-wrap">
						<image src="../../static/images/my/yqx.png" class="order-icon"></image>
					</view>
					<text class="order-label">已取消</text>
				</view>
			</view>
		</view>

		<!-- 推荐工具 -->
		<view class="section-card tools-section">
			<view class="section-header">
				<text class="section-title">推荐工具</text>
			</view>
			<view class="tools-grid">
				<view class="tool-item" @click="goNav('/my/authentication/authentication')">
					<view class="tool-icon-wrap auth-bg">
						<image src="/static/images/my/newGjImg/sm.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">身份实名</text>
				</view>
				<view class="tool-item" @click="goZM('/my/zhaomu/zhaomu')">
					<view class="tool-icon-wrap merchant-bg">
						<image src="/static/images/my/newGjImg/sj.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">商家招募</text>
				</view>
				<view class="tool-item" @click="goNav('/subpackage/driverInformation/index')">
					<view class="tool-icon-wrap info-bg">
						<image src="/static/images/my/newGjImg/xx.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">我的信息</text>
				</view>
				<view class="tool-item" v-if="XCXIsSelect != '否'&&isAgent!=1" @click="goNav('/subpackage/invoice/index')">
					<view class="tool-icon-wrap invoice-bg">
						<image src="/static/images/my/newGjImg/fp.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">开具发票</text>
				</view>
				<view class="tool-item" @click="goNav('/my/coupon/ticket')">
					<view class="tool-icon-wrap coupon-bg">
						<image src="/static/images/my/newGjImg/yhq.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">优惠券</text>
				</view>
				<view class="tool-item" @click="goNav('/pages/my/invitationUser')">
					<view class="tool-icon-wrap share-bg">
						<image src="/static/images/my/newGjImg/fx.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">分享好友</text>
				</view>
				<view class="tool-item" @click="goNav('/my/team/team')" v-if="commissionRate > 0">
					<view class="tool-icon-wrap team-bg">
						<image src="../../static/images/my/team.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">我的团队</text>
				</view>
				<view class="tool-item" @click="goNav('/my/team/earnings')" v-if="commissionRate > 0">
					<view class="tool-icon-wrap earnings-bg">
						<image src="../../static/images/my/fenxioa.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">我的分销</text>
				</view>
				<view class="tool-item" @click="goNav('/my/complaint/complaintList')" v-if="XCXIsSelect != '否'">
					<view class="tool-icon-wrap complaint-bg">
						<image src="/static/images/my/newGjImg/ts.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">我的投诉</text>
				</view>
				<view class="tool-item" @click="Changekefu()">
					<view class="tool-icon-wrap service-bg">
						<image src="/static/images/my/newGjImg/kf.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">联系客服</text>
				</view>
				<view class="tool-item" @click="goNav('/my/help/trainingList')" v-if="XCXIsSelect != '否'">
					<view class="tool-icon-wrap help-bg">
						<image src="/static/images/my/newGjImg/bz.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">帮助中心</text>
				</view>
				<view class="tool-item" @click="goNav('/my/feedback/index')">
					<view class="tool-icon-wrap feedback-bg">
						<image src="/static/images/my/newGjImg/yj.png" class="tool-icon"></image>
					</view>
					<text class="tool-label">意见反馈</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import { isLoggedIn, requireLogin } from '@/utils/authGuard.js'
	import { clearMessageTabBarBadge, syncTabBarBadgeFromStorage } from '@/utils/tabBarBadge.js'

	export default {
		data() {
			return {
				avatar: '../../static/logo.png',
				isLogin: true,
				userName: '匿名',
				userId: '',
				isVip: 0,
				vipEndTime: '',
				invitationCode: '', //邀请码
				XCXIsSelect: '是',

				isAgent: 0,
				authenticationStatus: "",
				isAuthentication: '',
				commissionRate: 0,
				shopStatus: '',
				dataInfo: {},
				messageCount: 0
			}
		},
		onLoad() {},
		onShow() {
			this.messageCount = Number(uni.getStorageSync('messageCount') || 0)
			if (isLoggedIn()) {
				this.userId = uni.getStorageSync('userId')
				this.isLogin = false
				this.getUserInfo()
				this.getData()
				syncTabBarBadgeFromStorage()
			} else {
				this.userId = ''
				this.isLogin = true
				this.userName = '匿名'
				this.avatar = '../../static/logo.png'
				this.dataInfo = {}
				this.isVip = 0
				this.messageCount = 0
				clearMessageTabBarBadge()
			}
		},
		methods: {
			getData() {
				this.$Request.get("/app/base/user/homePageCount").then(res => {
					if (res.code == 0) {
						this.dataInfo = res.data
					}
				});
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
			goNav(e, name) {
				if (!requireLogin()) {
					return
				}
				uni.navigateTo({ url: e })
			},

			goLogin(e) {
				const needLoginPaths = ['/my/msg/', '/my/wallet/', '/subpackage/order/', '/my/authentication/', '/my/coupon/', '/pages/my/userinfo']
				const needAuth = needLoginPaths.some(p => (e || '').indexOf(p) === 0)
				if (needAuth && !isLoggedIn()) {
					uni.navigateTo({ url: '/pages/public/login' })
					return
				}
				uni.navigateTo({ url: e })
			},
			getUserInfo() {
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						this.userName = res.data.userName
						this.invitationCode = res.data.invitationCode
						this.avatar = res.data.avatar ? res.data.avatar : '../../static/logo.png'
						this.commissionRate = res.data.divideScale ? res.data.divideScale : 0
						this.isVip = res.data.isVip
						this.vipEndTime = res.data.vipEndTime
						//0不是 1是
						uni.setStorageSync('isVip', res.data.isVip);
						this.isAuthentication = res.data.isAuthentication
						if (res.data.isAuthentication == true) {
							this.$Request.getT('/app/userAuthentication/myInfo').then(red => { //用户的实名认证信息
								if (red.code == 0) {
									this.authenticationStatus = red.data.status
								}
							})
						}
						this.$Request.getT('/app/shop/userShop').then(rep => { //商户入驻信息
							if (rep.code == 0 && rep.data) {
								uni.setStorageSync('shopId', rep.data.id)
								this.shopStatus = rep.data.status
							}
						})
						// authenticationStatus == 1?"待审核":(authenticationStatus == 2?'通过':'拒绝'
					}
				});
			},
			goZM(e) {
				if (this.userId) {
					if (this.isAuthentication == false) {
						uni.showModal({
							title: "提示",
							content: "请先实名认证后再来",
							showCancel: false,
							success: function(res) {
								if (res.confirm) {
									uni.navigateTo({
										url: '/my/authentication/authentication'
									})
								}
							}
						})
						return
					} else {
						if (this.authenticationStatus == 1) {
							uni.showToast({
								title: "实名认证正在审核中...",
								icon: 'none'
							})
							return
						}
						if (this.authenticationStatus == 3) {
							uni.showModal({
								title: "提示",
								content: "实名认证未通过，请核对信息后重新提交",
								showCancel: false,
								success: function(res) {
									if (res.confirm) {
										uni.navigateTo({
											url: '/my/authentication/authentication'
										})
									}
								}
							})
							return
						}
					}
					if (this.shopStatus == 1) {
						uni.showToast({
							title: "入驻信息正在审核中...",
							icon: 'none'
						})
						return
					}
					if (this.shopStatus == 3) {
						uni.showModal({
							title: "提示",
							content: "商户入驻未通过，请核对信息后重新提交",
							showCancel: false,
							success: function(res) {
								if (res.confirm) {
									uni.navigateTo({
										url: '/my/zhaomu/zhaomu'
									})
								}
							}
						})
						return
					}
					uni.navigateTo({
						url: e
					})
				} else {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								console.log('用户点击确定');
								uni.navigateTo({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
				}
			},
		}
	}
</script>

<style lang="scss">
	page {
		background: #F5F7FA;
	}

	.page-wrap {
		min-height: 100vh;
		padding-bottom: 40rpx;
	}

	/* 顶部用户信息区 */
	.header-section {
		background: linear-gradient(180deg, #2D8FFE 0%, #4A9FFF 60%, #F5F7FA 100%);
		padding: 40rpx 30rpx 30rpx;
		position: relative;
	}

	/* 用户栏 */
	.user-bar {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 32rpx;
	}

	.user-left {
		display: flex;
		align-items: center;
		flex: 1;
		min-width: 0;
	}

	/* 头像 */
	.avatar-wrap {
		position: relative;
		margin-right: 20rpx;
		flex-shrink: 0;
	}

	.avatar {
		width: 100rpx;
		height: 100rpx;
		border-radius: 50%;
		border: 4rpx solid rgba(255, 255, 255, 0.3);
		box-shadow: 0 4rpx 16rpx rgba(0, 0, 0, 0.15);
	}

	.vip-badge {
		position: absolute;
		bottom: -4rpx;
		right: -4rpx;
		width: 32rpx;
		height: 32rpx;
		background: linear-gradient(135deg, #FFD700, #FFA500);
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
		border: 2rpx solid #FFFFFF;
	}

	/* 用户信息 */
	.user-info {
		flex: 1;
		min-width: 0;
	}

	.name-row {
		display: flex;
		align-items: center;
		margin-bottom: 8rpx;
	}

	.user-name {
		font-size: 36rpx;
		font-weight: 700;
		color: #FFFFFF;
		margin-right: 8rpx;
	}

	.name-arrow {
		width: 11rpx;
		height: 20rpx;
		opacity: 0.8;
	}

	.user-id {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.7);
	}

	/* 登录按钮 */
	.login-btn {
		display: flex;
		align-items: center;
	}

	.login-btn text {
		font-size: 36rpx;
		font-weight: 700;
		color: #FFFFFF;
		margin-right: 8rpx;
	}

	.login-arrow {
		width: 11rpx;
		height: 20rpx;
		opacity: 0.8;
	}

	/* 顶部快捷入口 */
	.header-actions {
		display: flex;
		align-items: center;
		gap: 16rpx;
	}

	.header-action-btn {
		position: relative;
		width: 80rpx;
		height: 80rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		background: rgba(255, 255, 255, 0.15);
		border-radius: 50%;
		backdrop-filter: blur(10rpx);
	}

	.msg-badge {
		position: absolute !important;
		top: 8rpx !important;
		right: 8rpx !important;
	}

	/* 资产数据 */
	.assets-bar {
		display: flex;
		align-items: center;
		justify-content: space-around;
		background: rgba(255, 255, 255, 0.15);
		backdrop-filter: blur(10rpx);
		border-radius: 16rpx;
		padding: 24rpx 0;
		margin-bottom: 24rpx;
	}

	.asset-item {
		display: flex;
		flex-direction: column;
		align-items: center;
		flex: 1;
	}

	.asset-num {
		font-size: 36rpx;
		font-weight: 700;
		color: #FFFFFF;
		margin-bottom: 6rpx;
	}

	.asset-label {
		font-size: 24rpx;
		color: rgba(255, 255, 255, 0.8);
	}

	.asset-divider {
		width: 1rpx;
		height: 48rpx;
		background: rgba(255, 255, 255, 0.2);
	}

	/* VIP 卡片 */
	.vip-card {
		position: relative;
		height: 120rpx;
		border-radius: 16rpx;
		overflow: hidden;
	}

	.vip-bg {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
	}

	.vip-bg-img {
		width: 100%;
		height: 100%;
	}

	.vip-content {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		z-index: 2;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 0 24rpx;
	}

	.vip-left {
		display: flex;
		align-items: center;
	}

	.vip-icon-wrap {
		width: 56rpx;
		height: 56rpx;
		margin-right: 16rpx;
	}

	.vip-icon {
		width: 100%;
		height: 100%;
	}

	.vip-text {
		display: flex;
		flex-direction: column;
	}

	.vip-title {
		font-size: 28rpx;
		font-weight: 700;
		color: #FFE4B5;
		margin-bottom: 4rpx;
	}

	.vip-desc {
		font-size: 22rpx;
		color: rgba(255, 228, 181, 0.8);
	}

	.vip-right {
		display: flex;
		align-items: center;
		font-size: 24rpx;
		color: #FFE4B5;
	}

	.vip-arrow {
		width: 11rpx;
		height: 20rpx;
		margin-left: 8rpx;
	}

	/* 通用卡片 */
	.section-card {
		background: #FFFFFF;
		border-radius: 20rpx;
		margin: 20rpx 24rpx 0;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.04);
		overflow: hidden;
	}

	.tools-section {
		padding-bottom: 16rpx;
	}

	/* 区块头部 */
	.section-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 24rpx 24rpx 16rpx;
	}

	.section-title {
		font-size: 30rpx;
		font-weight: 700;
		color: #1A1A2E;
		position: relative;
		padding-left: 16rpx;
	}

	.section-title::before {
		content: '';
		position: absolute;
		left: 0;
		top: 50%;
		transform: translateY(-50%);
		width: 6rpx;
		height: 28rpx;
		background: linear-gradient(180deg, #2D8FFE, #5BA8FF);
		border-radius: 3rpx;
	}

	.section-more {
		display: flex;
		align-items: center;
		font-size: 26rpx;
		color: #8B95A5;
	}

	.more-arrow {
		width: 16rpx;
		height: 28rpx;
		margin-left: 8rpx;
	}

	/* 订单网格 */
	.order-grid {
		display: flex;
		align-items: center;
		justify-content: space-around;
		padding: 16rpx 0 24rpx;
	}

	.order-item {
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 12rpx 0;
		flex: 1;
	}

	.order-icon-wrap {
		width: 80rpx;
		height: 80rpx;
		background: linear-gradient(135deg, #F0F6FF 0%, #E8F0FF 100%);
		border-radius: 20rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-bottom: 12rpx;
	}

	.order-icon {
		width: 48rpx;
		height: 48rpx;
	}

	.order-label {
		font-size: 24rpx;
		color: #5B6B8F;
	}

	/* 工具网格 */
	.tools-grid {
		display: flex;
		flex-wrap: wrap;
		padding: 8rpx 8rpx 0;
	}

	.tool-item {
		width: 25%;
		display: flex;
		flex-direction: column;
		align-items: center;
		padding: 12rpx 0;
	}

	.tool-icon-wrap {
		width: 72rpx;
		height: 72rpx;
		border-radius: 20rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-bottom: 6rpx;
		background: transparent;
	}

	/* 常用工具图标取消背景色 */
	.auth-bg, .merchant-bg, .info-bg, .invoice-bg, .coupon-bg,
	.share-bg, .team-bg, .earnings-bg, .complaint-bg, .service-bg,
	.help-bg, .feedback-bg, .setting-bg {
		background: transparent;
	}

	.tool-icon {
		width: 40rpx;
		height: 40rpx;
	}

	.tool-label {
		font-size: 24rpx;
		color: #5B6B8F;
	}
</style>
