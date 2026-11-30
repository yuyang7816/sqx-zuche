<template>
	<view class="page">
		<view class="conv-item" v-for="(item, index) in list" :key="index" @click="openChat(item)">
			<image class="avatar" :src="getShopAvatar(item)" mode="aspectFill"></image>
			<view class="body">
				<view class="row">
					<text class="name">{{ item.shopName || item.peerName || '商家' }}</text>
					<text class="time">{{ formatTime(item.lastTime) }}</text>
				</view>
				<view class="row">
					<text class="preview text-cut">{{ item.lastContent || '暂无消息' }}</text>
					<view class="badge" v-if="item.unread > 0">{{ item.unread > 99 ? '99+' : item.unread }}</view>
				</view>
			</view>
		</view>
		<u-empty v-if="loaded && list.length === 0" text="暂无聊天记录" mode="message"
			style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);"></u-empty>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				list: [],
				loaded: false
			}
		},
		onLoad() {
			this.loadConversations()
		},
		onShow() {
			this.loadConversations()
		},
		methods: {
			formatTime(t) {
				if (!t) return ''
				return String(t).slice(0, 16)
			},
			getShopAvatar(item) {
				return item.peerAvatar || item.shopCover || '/static/images/my/che.png'
			},
			loadConversations() {
				this.$Request.postJson('/app/im/conversations', {}).then(res => {
					this.loaded = true
					if (res.code == 0) {
						this.list = res.data || []
					} else {
						uni.showToast({ title: res.msg || '加载失败', icon: 'none' })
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
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #F5F7FA;
	}

	.page {
		padding: 24rpx 0;
	}

	.conv-item {
		width: calc(100% - 60rpx);
		margin: 0 auto 20rpx;
		background: #fff;
		border-radius: 24rpx;
		padding: 28rpx;
		display: flex;
		align-items: center;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.avatar {
		width: 96rpx;
		height: 96rpx;
		border-radius: 24rpx;
		flex-shrink: 0;
		background: #eee;
	}

	.body {
		flex: 1;
		min-width: 0;
		margin-left: 24rpx;
	}

	.row {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.row + .row {
		margin-top: 12rpx;
	}

	.name {
		font-size: 30rpx;
		color: #1a1a2e;
		font-weight: 600;
	}

	.time {
		font-size: 22rpx;
		color: #A0A8B8;
		flex-shrink: 0;
		margin-left: 16rpx;
	}

	.preview {
		font-size: 26rpx;
		color: #8B95A5;
		flex: 1;
		min-width: 0;
	}

	.badge {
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

	.text-cut {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}
</style>
