<template>
	<view class="page-wrap">
		<view class="hero-panel">
			<view class="hero-panel-bg"></view>
			<view class="hero-panel-content">
				<view class="hero-title">{{choose ? '选择用车人' : '用车人管理'}}</view>
				<view class="hero-subtitle">{{choose ? '请选择本次订单要使用的驾驶员信息' : '集中管理常用驾驶员信息，订车时可直接选择'}}</view>
				<view class="hero-meta">
					<view class="hero-badge">
						<text>{{driverList.length}}位用车人</text>
					</view>
				</view>
			</view>
		</view>
		<view class="list-container">
			<view class="driver-card" v-for="item,index in driverList" :key="index">
				<!-- 头部信息 -->
				<view class="card-header">
					<view class="driver-avatar">
						<text class="avatar-text">{{item.name ? item.name.charAt(0) : '用'}}</text>
					</view>
					<view class="driver-info">
						<view class="info-row">
							<text class="driver-name">{{item.name}}</text>
							<view class="default-tag" v-if="choose==true?item.isSel == 1:item.isDefault == true">
								<text>{{choose == true?'已选':'默认'}}</text>
							</view>
						</view>
						<view class="driver-phone">
							<u-icon name="phone-fill" size="12" color="#8B95A5" class="meta-icon"></u-icon>
							<text>{{item.phone}}</text>
						</view>
						<view class="driver-note">驾车信息已实名认证，可直接用于下单</view>
					</view>
				</view>
				
				<!-- 分隔线 -->
				<view class="divider"></view>
				
				<!-- 底部操作 -->
				<view class="card-actions">
					<view class="action-btn primary" @click.stop="choose==true?selectDriverInfo(item):updateDefault(item)">
						<u-icon :name="choose==true?(item.isSel == 1?'checkmark-circle-fill':'checkmark-circle'):(item.isDefault == true?'checkmark-circle-fill':'checkmark-circle')" 
							:color="choose==true?(item.isSel == 1?'#2D8FFE':'#8B95A5'):(item.isDefault == true?'#2D8FFE':'#8B95A5')" 
							size="18" class="action-icon"></u-icon>
						<text :class="choose==true?(item.isSel == 1?'active-text':''):(item.isDefault == true?'active-text':'')">
							{{choose == true?'选择':'设为默认'}}
						</text>
					</view>
					<view class="action-divider"></view>
					<view class="action-btn" @click="delMsg(item)">
						<u-icon name="trash" size="18" color="#8B95A5" class="action-icon"></u-icon>
						<text>删除</text>
					</view>
					<view class="action-divider"></view>
					<view class="action-btn" @click="routerGo('/subpackage/driverInformation/addDriver?id='+item.id)">
						<u-icon name="edit-pen" size="18" color="#8B95A5" class="action-icon"></u-icon>
						<text>编辑</text>
					</view>
				</view>
			</view>
			
			<u-loadmore v-if="driverList.length>=4" :status="status" />
			<u-empty style="position: fixed;top: 50%;left: 50%;transform: translate(-50%,-50%);" v-if="driverList.length==0"
				text="暂无数据" mode="order">
			</u-empty>
		</view>
		
		<!-- 底部添加按钮 -->
		<view class="bottom-bar">
			<view class="add-btn" @click="routerGo('/subpackage/driverInformation/addDriver')">
				<u-icon name="plus" color="#FFFFFF" size="16" class="add-icon"></u-icon>
				<text>添加用车人</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				totalPages: 0,
				status: 'loadmore',
				driverList: [],
				choose: false,
				driverId: ''
			};
		},
		onLoad(option) {
			if (option.choose) {
				this.choose = true
			}
			if (option.driverId) {
				this.driverId = option.driverId
			}
		},
		onShow() {
			this.getUserDriverList()
		},
		methods: {
			selectDriverInfo(item) {
				if (this.choose == true) {
					if (this.driverId == item.id) {
						uni.$emit('driverInfo', null)
					} else {
						uni.$emit('driverInfo', item)
					}
					uni.navigateBack()
				}
			},
			updateDefault(item) {
				let data = {
					id: item.id,
					userId: uni.getStorageSync('userId'),
					isDefault: item.isDefault
				}
				this.$Request.postJson('/app/userDriverInfo/updateDefault', data).then(res => {
					if (res.code == 0) {
						setTimeout(() => {
							this.getUserDriverList()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 删除
			delMsg(item) {
				let that = this;
				uni.showModal({
					title: '提示',
					content: '确认删除当前用车人信息吗？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								id: item.id
							}
							uni.showLoading({
								title: '请稍后...'
							})
							that.$Request.postJson('/app/userDriverInfo/delete', data).then(red => {
								uni.hideLoading()
								if (red.code == 0) {
									uni.showToast({
										title: '删除成功',
										icon: 'none'
									})
									setTimeout(() => {
										that.getUserDriverList()
									}, 500)
								} else {
									uni.showToast({
										title: red.msg,
										icon: 'none'
									})
								}
							})
						}
					}
				})
			},
			getUserDriverList() {
				let data = {
					page: this.page,
					limit: this.limit,
					userId: uni.getStorageSync('userId')
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/userDriverInfo/page', data).then(res => {
					uni.hideLoading()
					uni.stopPullDownRefresh()
					if (res.code == 0) {
						if (this.choose == true) {
							res.data.records.map(item => {
								if (this.driverId == item.id) {
									item.isSel = true
								} else {
									item.isSel = false
								}
							})
						}
						this.totalPages = res.data.pages
						if (this.page < this.totalPages) {
							this.status = 'loadmore'
						} else {
							this.status = 'nomore'
						}
						if (this.page == 1) {
							this.driverList = res.data.records
						} else {
							this.driverList = this.driverList.concat(...res.data.records)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			routerGo(url) {
				uni.navigateTo({
					url
				})
			}
		},
		onPullDownRefresh() {
			this.page = 1;
			this.getUserDriverList();
		},
		onReachBottom: function() {
			if (this.dataList.length < this.totalCount) {
				this.page = this.page + 1;
				this.getUserDriverList()
			} else {
				uni.showToast({
					title: '已经到底了',
					icon: 'none'
				})
			}
		},
	}
</script>

<style scoped lang="scss">
	page {
		background: #EEF3F9;
	}

	.page-wrap {
		min-height: 100vh;
		padding-bottom: 140rpx;
		background: #EEF3F9;
	}

	.hero-panel {
		position: relative;
		padding: 24rpx 24rpx 0;
	}

	.hero-panel-bg {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		height: 220rpx;
		background: linear-gradient(180deg, #2D8FFE 0%, #63B1FF 52%, #EEF3F9 100%);
	}

	.hero-panel-content {
		position: relative;
		z-index: 1;
		padding: 32rpx 28rpx;
		border-radius: 28rpx;
		background: rgba(255, 255, 255, 0.94);
		box-shadow: 0 14rpx 38rpx rgba(28, 57, 111, 0.10);
		backdrop-filter: blur(8rpx);
	}

	.hero-title {
		font-size: 38rpx;
		font-weight: 800;
		color: #162033;
		line-height: 1.3;
	}

	.hero-subtitle {
		margin-top: 10rpx;
		font-size: 24rpx;
		line-height: 1.6;
		color: #6D7890;
	}

	.hero-meta {
		margin-top: 18rpx;
		display: flex;
		align-items: center;
	}

	.hero-badge {
		height: 48rpx;
		padding: 0 18rpx;
		border-radius: 999rpx;
		background: rgba(45, 143, 254, 0.10);
		color: #2D8FFE;
		font-size: 22rpx;
		font-weight: 700;
		display: flex;
		align-items: center;
	}

	/* 列表容器 */
	.list-container {
		padding: 24rpx;
	}

	/* 用车人卡片 */
	.driver-card {
		background: #FFFFFF;
		border-radius: 22rpx;
		margin-bottom: 20rpx;
		box-shadow: 0 10rpx 28rpx rgba(24, 39, 75, 0.06);
		overflow: hidden;
		transition: transform 0.15s ease;
	}

	.driver-card:active {
		transform: scale(0.98);
	}

	/* 卡片头部 */
	.card-header {
		display: flex;
		align-items: flex-start;
		padding: 28rpx 28rpx 22rpx;
	}

	/* 头像 */
	.driver-avatar {
		width: 82rpx;
		height: 82rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #5BA8FF 100%);
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-shrink: 0;
		margin-right: 22rpx;
		box-shadow: 0 8rpx 18rpx rgba(45, 143, 254, 0.24);
	}

	.avatar-text {
		font-size: 30rpx;
		font-weight: 700;
		color: #FFFFFF;
	}

	/* 信息区 */
	.driver-info {
		flex: 1;
		min-width: 0;
	}

	.info-row {
		display: flex;
		align-items: center;
		flex-wrap: wrap;
		gap: 10rpx;
		margin-bottom: 10rpx;
	}

	.driver-name {
		font-size: 32rpx;
		font-weight: 800;
		color: #162033;
	}

	/* 默认/已选标签 */
	.default-tag {
		background: rgba(45, 143, 254, 0.10);
		border: 1rpx solid rgba(45, 143, 254, 0.18);
		border-radius: 999rpx;
		padding: 4rpx 14rpx;
	}

	.default-tag text {
		font-size: 20rpx;
		color: #2D8FFE;
		font-weight: 600;
	}

	.driver-phone {
		display: flex;
		align-items: center;
		font-size: 26rpx;
		color: #8B95A5;
	}

	.meta-icon {
		margin-right: 8rpx;
	}

	.driver-note {
		margin-top: 12rpx;
		font-size: 22rpx;
		line-height: 1.5;
		color: #95A0B3;
	}

	/* 分隔线 */
	.divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F2F5 10%, #F0F2F5 90%, transparent 100%);
		margin: 0 28rpx;
	}

	/* 底部操作区 */
	.card-actions {
		display: flex;
		align-items: center;
		padding: 18rpx 8rpx;
	}

	.action-btn {
		flex: 1;
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 24rpx;
		color: #7D889C;
		padding: 14rpx 0;
		transition: all 0.2s ease;
	}

	.action-icon {
		margin-right: 8rpx;
	}

	.action-btn:active {
		opacity: 0.7;
	}

	.action-btn.primary {
		color: #64748B;
	}

	.action-btn.primary .active-text {
		color: #2D8FFE;
		font-weight: 700;
	}

	.action-divider {
		width: 1rpx;
		height: 32rpx;
		background: #F0F2F5;
	}

	/* 底部添加按钮 */
	.bottom-bar {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		background: rgba(255, 255, 255, 0.96);
		backdrop-filter: blur(10rpx);
		padding: 20rpx 30rpx;
		padding-bottom: calc(20rpx + env(safe-area-inset-bottom));
		box-shadow: 0 -8rpx 28rpx rgba(24, 39, 75, 0.08);
		z-index: 99;
	}

	.add-btn {
		width: 100%;
		height: 88rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		border-radius: 44rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		color: #FFFFFF;
		font-size: 30rpx;
		font-weight: 600;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.35);
		transition: all 0.2s ease;
	}

	.add-icon {
		margin-right: 12rpx;
	}

	.add-btn:active {
		transform: scale(0.98);
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.25);
	}
</style>
