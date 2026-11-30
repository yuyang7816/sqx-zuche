<template>
	<view class="page">
		<view class="help-body">
			<u-collapse @change="openList" :border="false">
				<u-collapse-item v-for="(item,index) in helpClassifyList" :key="index" :title="item.name" :border="false">
					<view class="u-collapse-content" @click="onClick(son)" v-for="(son,indexSon) in item.articleList"
						:key="indexSon">{{son.title}}</view>
				</u-collapse-item>
			</u-collapse>
			<view class="bottom-placeholder"></view>
		</view>

		<view class="bottom-bar">
			<view class="bottom-bar-inner">
				<view class="bar-item" hover-class="bar-item-hover" @click="Changekefu">
					<u-icon name="phone-fill" color="#2D8FFE" size="40rpx"></u-icon>
					<text class="bar-text">联系客服</text>
				</view>
				<view class="bar-divider"></view>
				<view class="bar-item" hover-class="bar-item-hover" @click="toFeedback">
					<u-icon name="edit-pen-fill" color="#2D8FFE" size="40rpx"></u-icon>
					<text class="bar-text">我要反馈</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import { isLoggedIn } from '@/utils/authGuard.js'

	export default {
		data() {
			return {
				helpClassifyList: [],
				SonList: [],
				sonInfo: {}
			}
		},
		onLoad() {
			this.taskData()
		},
		methods: {
			taskData() {
				this.$Request.getT('/app/help/category/list').then(res => {
					if (res.code == 0) {
						this.helpClassifyList = res.data || []
					}
				})
			},
			getSonList() {
				this.$Request.postJson('/app/help/article/info', {
					id: this.sonInfo.id
				}).then(res => {
					if (res.code == 0) {
						this.SonList = res.data
					}
				})
			},
			openList(e) {
				e.map(item => {
					if (item.status == 'open') {
						this.sonInfo = this.helpClassifyList[item.name]
						this.getSonList()
					}
				})
			},
			onClick(item) {
				uni.navigateTo({
					url: '/my/help/trainingCenter?title=' + item.title + '&helpWordId=' + item.id
				})
			},
			Changekefu() {
				const kefu = this.$queue.getData('SelKeFu')
				const kefuPhone = this.$queue.getData('kefuPhone')
				if (kefu == 1) {
					uni.makePhoneCall({ phoneNumber: kefuPhone })
				} else if (kefu == 3) {
					uni.navigateTo({ url: '/my/setting/customer' })
				} else {
					// #ifdef MP-WEIXIN
					try {
						wx.openCustomerServiceChat({
							extInfo: { url: this.$queue.getData('kefuUrl') },
							corpId: this.$queue.getData('kefuAppId'),
							success() {},
							fail(res) { console.error(res) }
						})
					} catch (error) {
						uni.showToast({ title: '请更新至微信最新版本', icon: 'none' })
					}
					// #endif
					// #ifndef MP-WEIXIN
					const url = this.$queue.getData('kefuUrl')
					if (url && (url.indexOf('/pages/') !== -1 || url.indexOf('/my/') !== -1)) {
						uni.navigateTo({ url })
					} else if (url) {
						// #ifndef H5
						uni.navigateTo({ url: '/pages/index/webView?url=' + encodeURIComponent(url) })
						// #endif
						// #ifdef H5
						window.location.href = url
						// #endif
					}
					// #endif
				}
			},
			toFeedback() {
				if (isLoggedIn()) {
					uni.navigateTo({ url: '/my/feedback/index' })
					return
				}
				uni.showModal({
					title: '提示',
					content: '您还未登录，请先登录',
					success: (res) => {
						if (res.confirm) {
							uni.navigateTo({ url: '/pages/public/login' })
						}
					}
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #FFFFFF;
	}

	.page {
		min-height: 100vh;
		background: #FFFFFF;
	}

	.help-body {
		padding: 24rpx 24rpx 0;
	}

	.u-collapse-content {
		padding: 8rpx 0 24rpx;
		font-size: 28rpx;
		color: #666666;
		line-height: 1.5;
	}

	::v-deep .u-collapse-item__content__text {
		min-height: 60rpx !important;
	}

	.bottom-placeholder {
		height: 160rpx;
	}

	.bottom-bar {
		position: fixed;
		left: 0;
		right: 0;
		bottom: 0;
		background: #FFFFFF;
		padding: 16rpx 24rpx calc(16rpx + env(safe-area-inset-bottom));
		box-shadow: 0 -4rpx 20rpx rgba(0, 0, 0, 0.06);
	}

	.bottom-bar-inner {
		display: flex;
		align-items: center;
		justify-content: center;
		background: #F7F9FC;
		border-radius: 20rpx;
		padding: 20rpx 0;
	}

	.bar-item {
		flex: 1;
		display: flex;
		align-items: center;
		justify-content: center;
		gap: 12rpx;
	}

	.bar-item-hover {
		opacity: 0.7;
	}

	.bar-text {
		font-size: 30rpx;
		color: #1A1A2E;
		font-weight: 500;
	}

	.bar-divider {
		width: 2rpx;
		height: 36rpx;
		background: #E0E4EA;
	}
</style>
