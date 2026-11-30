<template>
	<view class="">
		<view class="container_box">
			<view class="msgList" v-for="item,index in list" :key="index">
				<view class="margin-left-xs">
					<view class="flex align-center justify-between">
						<view class="f32">{{item.title || ''}}</view>
						<view class="f28 c99">{{item.createTime ||' '}}</view>
					</view>
					<view class="f28 c99" style="margin-top: 6rpx;">{{item.content||''}}</view>
				</view>
			</view>
			<u-loadmore :status="status" v-if="list.length>0" />
			<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="list.length==0"
				text="暂无数据" mode="order">
			</u-empty>
		</view>
	</view>
</template>


<script>
	export default {
		data() {
			return {
				// 搜索框绑定值
				keyword: '',

				list: [],
				// 总页数
				totalPages: 1,
				// 页数
				page: 1,
				limit: 10,
				//加载状态
				status: 'loadmore',
			}
		},
		onLoad(e) {
			this.getTzMsg();
		},
		methods: {
			//通知消息
			getTzMsg() {
				let data = {
					page: this.page,
					limit: this.limit,
					excludeType: 4,
				}
				uni.showLoading({
					title: '加载中...'
				})
				// /app/messages/info查看详情  传id
				this.$Request.postJson("/app/messages/page", data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.totalPages = res.data.pages;
						if (this.page < this.totalPages) {
							this.status = 'loadmore';
						} else {
							this.status = 'nomore';
						}
						if (this.page === 1) {
							this.list = res.data.records
						} else {
							this.list = [...this.list, ...res.data.records]
						}
						// this.clearUnread()
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			clearUnread() {
				this.$Request.get("").then(res => {
					if (res.code == 0) {} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getTzMsg();
		},
		onReachBottom() {
			if (this.page < this.totalPages) {
				this.page += 1
				this.status = 'loading';
				this.getTzMsg();
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #edf0f7;
	}

	.searchBox {
		position: fixed;
		top: 0%;
		background-color: #FFFFFF;
		width: 100%;
		padding: 25rpx 0;
		z-index: 9;
	}

	.msgList {
		width: calc(100% - 60rpx);
		margin: auto;
		background-color: #FFFFFF;
		border-radius: 18rpx;
		margin-bottom: 20rpx;
		// display: flex;
		// align-items: center;
		padding: 20rpx;
	}

	.u-search {
		width: calc(100% - 60rpx);
		margin: auto !important;
	}

	.container_box {
		margin-top: 30rpx;
	}
</style>