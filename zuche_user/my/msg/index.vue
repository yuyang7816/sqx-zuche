<template>
	<view class="page-wrap">
		<view class="header-bg">
			<view class="header-content">
				<view class="page-title">消息中心</view>
				<view class="page-subtitle">查看通知与在线客服</view>
			</view>
		</view>

		<view class="content-wrapper">
			<!-- 在线客服 -->
			<view class="msg-card" @click="selectKeFu">
				<view class="msg-icon-wrap service">
					<image src="/my/static/kf.png" mode="aspectFill" class="msg-icon"></image>
				</view>
				<view class="msg-info">
					<view class="msg-head">
						<text class="msg-title">在线客服</text>
						<view class="msg-tag online">
							<text>在线</text>
						</view>
					</view>
					<view class="msg-desc">您好，有什么需要反馈的吗？</view>
				</view>
				<view class="msg-arrow">
					<u-icon name="arrow-right" color="#C8CED8" size="28rpx"></u-icon>
				</view>
			</view>

			<!-- 通知消息 -->
			<view class="msg-card" @click="routerGo('/my/msg/msgList')">
				<view class="msg-icon-wrap notice">
					<image src="/my/static/tongzhi.png" mode="aspectFill" class="msg-icon"></image>
					<view class="icon-badge" v-if="messageCount > 0">
						<u-badge type="error" max="99" :value="messageCount" bgColor="#FF4D4F"></u-badge>
					</view>
				</view>
				<view class="msg-info">
					<view class="msg-head">
						<text class="msg-title text-cut">{{ newMessages.title || '通知消息' }}</text>
						<text class="msg-time">{{ newMessages.updateTime ? newMessages.updateTime.slice(0, 16) : '' }}</text>
					</view>
					<view class="msg-desc text-cut">{{ newMessages.content || '暂无通知消息' }}</view>
				</view>
				<view class="msg-arrow">
					<u-icon name="arrow-right" color="#C8CED8" size="28rpx"></u-icon>
				</view>
			</view>

			<!-- 商家私信 -->
			<view class="section-title" v-if="imList.length">商家私信</view>
			<view class="msg-card im-card" v-for="(item, index) in imList" :key="index" @click="openChat(item)">
				<image class="im-avatar" :src="getShopAvatar(item)" mode="aspectFill"></image>
				<view class="msg-info">
					<view class="msg-head">
						<text class="msg-title text-cut">{{ item.shopName || item.peerName || '商家' }}</text>
						<text class="msg-time">{{ formatTime(item.lastTime) }}</text>
					</view>
					<view class="msg-head" style="margin-bottom: 0;">
						<text class="msg-desc text-cut" style="flex: 1;">{{ item.lastContent || '暂无消息' }}</text>
						<view class="im-badge" v-if="item.unread > 0">{{ item.unread > 99 ? '99+' : item.unread }}</view>
					</view>
					<view class="order-tag" v-if="item.orderNo">订单：{{ item.orderNo }} · {{ item.orderStatusText }}</view>
				</view>
			</view>
			<view class="empty-tip" v-if="imLoaded && imList.length === 0">暂无商家私信</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				newMessages: {},
				messageCount: 0,
				chatCount: 0,
				imList: [],
				imLoaded: false
			}
		},
		onLoad() {
			if (uni.getStorageSync('token')) {
				this.getTzMsg()
				this.loadConversations()
			}
		},
		onShow() {
			this.loadUnreadCount()
			this.loadConversations()
		},
		methods: {
			formatTime(t) {
				if (!t) return ''
				return String(t).replace('T', ' ').slice(0, 16)
			},
			getShopAvatar(item) {
				return item.peerAvatar || item.shopCover || '/static/images/my/che.png'
			},
			loadUnreadCount() {
				this.$Request.postT('/app/messages/readCount', {}).then(res => {
					if (res.code == 0 && res.data) {
						this.chatCount = Number(res.data.chatCount || 0)
						this.messageCount = Number(res.data.messageCount || 0)
						const total = this.chatCount + this.messageCount
						uni.setStorageSync('messageCount', total)
					}
				})
			},
			loadConversations() {
				if (!uni.getStorageSync('token')) return
				this.$Request.postJson('/app/im/conversations', {}).then(res => {
					this.imLoaded = true
					if (res.code == 0) {
						this.imList = res.data || []
					}
				})
			},
			openChat(item) {
				const title = encodeURIComponent(item.shopName || item.peerName || '联系商家')
				let url = '/my/msg/msgChat?shopId=' + item.shopId + '&peerUserId=' + item.peerUserId + '&role=user&title=' + title
				if (item.orderId) {
					url += '&orderId=' + item.orderId
				}
				uni.navigateTo({ url })
			},
			getTzMsg() {
				uni.showLoading({ title: '加载中...' })
				this.$Request.post("/app/messages/lastMessage").then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.newMessages = res.data
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				})
			},
			selectKeFu() {
				let SelKeFu = uni.getStorageSync('SelKeFu')
				if (SelKeFu + '' == '1') {
					uni.makePhoneCall({ phoneNumber: uni.getStorageSync('kefuPhone') })
				} else if (SelKeFu + '' == '2') {
					// #ifdef MP-WEIXIN
					wx.openCustomerServiceChat({
						extInfo: { url: uni.getStorageSync('kefuUrl') },
						corpId: uni.getStorageSync('kefuAppId'),
						success() {}
					})
					// #endif
					// #ifdef H5
					window.location.href = uni.getStorageSync('kefuUrl')
					// #endif
					// #ifdef APP
					plus.runtime.openURL(uni.getStorageSync('kefuUrl'), function() {})
					// #endif
				} else {
					uni.navigateTo({ url: '/my/setting/customer' })
				}
			},
			routerGo() {
				uni.navigateTo({ url: '/my/msg/msgList' })
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #F5F7FA;
	}

	.page-wrap {
		min-height: 100vh;
		position: relative;
	}

	.header-bg {
		height: 280rpx;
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
		width: 240rpx;
		height: 240rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.header-bg::after {
		content: '';
		position: absolute;
		bottom: 40rpx;
		left: -50rpx;
		width: 180rpx;
		height: 180rpx;
		background: rgba(255, 255, 255, 0.04);
		border-radius: 50%;
	}

	.header-content {
		padding: 60rpx 40rpx 40rpx;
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

	.content-wrapper {
		padding: 0 30rpx 30rpx;
		margin-top: -60rpx;
		position: relative;
		z-index: 2;
	}

	.msg-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 24rpx;
		display: flex;
		align-items: center;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.msg-card:active {
		transform: scale(0.98);
	}

	.msg-icon-wrap {
		position: relative;
		width: 96rpx;
		height: 96rpx;
		border-radius: 24rpx;
		overflow: visible;
		flex-shrink: 0;
		margin-right: 24rpx;
	}

	.msg-icon-wrap.service {
		background: linear-gradient(135deg, #2D8FFE 0%, #5BA3FF 100%);
	}

	.msg-icon-wrap.notice {
		background: linear-gradient(135deg, #FF9500 0%, #FFB84D 100%);
	}

	.msg-icon {
		width: 100%;
		height: 100%;
		object-fit: cover;
		border-radius: inherit;
	}

	.icon-badge {
		position: absolute;
		top: -8rpx;
		right: -8rpx;
		z-index: 2;
	}

	.im-avatar {
		width: 96rpx;
		height: 96rpx;
		border-radius: 50%;
		flex-shrink: 0;
		margin-right: 24rpx;
		background: #eee;
	}

	.msg-info {
		flex: 1;
		min-width: 0;
	}

	.msg-head {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 12rpx;
	}

	.msg-title {
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
		flex: 1;
		min-width: 0;
	}

	.msg-tag {
		padding: 4rpx 16rpx;
		border-radius: 20rpx;
		font-size: 20rpx;
		font-weight: 500;
		flex-shrink: 0;
	}

	.msg-tag.online {
		background: rgba(45, 143, 254, 0.1);
		color: #2D8FFE;
	}

	.msg-desc {
		font-size: 26rpx;
		color: #8B95A5;
		line-height: 1.5;
	}

	.msg-time {
		font-size: 22rpx;
		color: #A0A8B8;
		flex-shrink: 0;
		margin-left: 16rpx;
	}

	.msg-arrow {
		width: 56rpx;
		height: 56rpx;
		background: #F5F7FA;
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-shrink: 0;
		margin-left: 16rpx;
	}

	.section-title {
		font-size: 26rpx;
		color: #666;
		padding: 8rpx 8rpx 16rpx;
	}

	.order-tag {
		margin-top: 8rpx;
		font-size: 22rpx;
		color: #2D8FFE;
	}

	.im-badge {
		min-width: 36rpx;
		height: 36rpx;
		line-height: 36rpx;
		padding: 0 10rpx;
		background: #FF4D4F;
		color: #fff;
		font-size: 22rpx;
		border-radius: 18rpx;
		text-align: center;
		margin-left: 12rpx;
		flex-shrink: 0;
	}

	.empty-tip {
		text-align: center;
		color: #999;
		font-size: 26rpx;
		padding: 40rpx 0 20rpx;
	}

	.text-cut {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}
</style>
