<template>
	<view class="page">
		<view class="conv-item" v-for="(item, index) in list" :key="index" @click="openChat(item)">
			<image class="avatar" :src="item.peerAvatar || '/static/images/my/che.png'" mode="aspectFill"></image>
			<view class="body">
				<view class="row">
					<text class="name">{{ item.peerName || '用户' }}</text>
					<text class="time">{{ formatTime(item.lastTime) }}</text>
				</view>
				<view class="row">
					<text class="preview text-cut">{{ item.lastContent || '暂无消息' }}</text>
					<view class="badge" v-if="item.unread > 0">{{ item.unread > 99 ? '99+' : item.unread }}</view>
				</view>
			</view>
		</view>
		<empty v-if="loaded && list.length === 0"></empty>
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
				const title = encodeURIComponent(item.peerName || '联系用户')
				let url = '/my/msg/msgChat?shopId=' + item.shopId + '&peerUserId=' + item.peerUserId + '&title=' + title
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
		background: #edf0f7;
	}

	.page {
		padding: 24rpx 0;
	}

	.conv-item {
		width: calc(100% - 60rpx);
		margin: 0 auto 20rpx;
		background: #fff;
		border-radius: 18rpx;
		padding: 24rpx;
		display: flex;
		align-items: center;
	}

	.avatar {
		width: 88rpx;
		height: 88rpx;
		border-radius: 50%;
		flex-shrink: 0;
		background: #eee;
	}

	.body {
		flex: 1;
		min-width: 0;
		margin-left: 20rpx;
	}

	.row {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.row + .row {
		margin-top: 10rpx;
	}

	.name {
		font-size: 30rpx;
		color: #333;
		font-weight: 500;
	}

	.time {
		font-size: 22rpx;
		color: #999;
		flex-shrink: 0;
		margin-left: 16rpx;
	}

	.preview {
		font-size: 26rpx;
		color: #999;
		flex: 1;
		min-width: 0;
	}

	.badge {
		min-width: 36rpx;
		height: 36rpx;
		line-height: 36rpx;
		padding: 0 10rpx;
		background: #ff4d4f;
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
