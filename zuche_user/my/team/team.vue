<template>
	<view class="content">
		<view class="view1 stats-card">
			<view class="card-intro">
				<view class="intro-badge">团队数据</view>
				<view class="intro-text">邀请好友加入，实时查看团队规模与收益表现</view>
			</view>
			<view class="stats-header">
				<view class="stats-item">
					<view class="stats-num">{{ countChildren?countChildren:0 }}</view>
					<view class="stats-label">邀请好友（人）</view>
				</view>
				<view class="stats-divider"></view>
				<view class="stats-item" @click="goDet">
					<view class="stats-num">{{ teamMoney?teamMoney:0 }}</view>
					<view class="stats-label">我的收益</view>
				</view>
			</view>
			<view class="commission-tips">
				<view class="tips-title">返佣说明</view>
				<view class="tip-item" v-if="yijiyongjin > 0">
					<text class="tip-dot"></text>
					奖励一级好友消费佣金的{{yijiyongjin*100}}%
				</view>
				<view class="tip-item" v-if="erjiyongjin  > 0">
					<text class="tip-dot"></text>
					奖励二级好友消费佣金的{{erjiyongjin*100}}%
				</view>
			</view>
			<button class="yaoqing_btn" @click="goYao">邀请好友</button>
		</view>

		<view class="navbar">
			<view class="nav-item" :class="{current: type == 1}" @click="changeList(1)">
				一级( {{countChildren}} )
			</view>
			<view class="nav-item" :class="{current: type == 2}" @click="changeList(2)">
				二级( {{countChildrenChildren}} )
			</view>
		</view>

		<view class="view2 member-list-card">
			<view class="section-heading">
				<view class="section-title">团队成员</view>
				<view class="section-desc">按邀请层级查看成员加入时间</view>
			</view>
			<view class="list-header">
				<view class="col index-col">编号</view>
				<view class="col avatar-col">头像</view>
				<view class="col name-col">昵称</view>
				<view class="col time-col">时间</view>
			</view>
			<view class="list-row flex justify-between align-center padding" v-if="list.length > 0" v-for="(item, index) in list"
				:key="index">
				<view class="col index-col">
					<view class="row-index">{{ index + 1 }}</view>
				</view>
				<view class="col avatar-col">
					<image :src="item.avatar?item.avatar:'/static/logo.png'" class="row-avatar round"></image>
				</view>
				<view class="col name-col">
					<view class="row-name">{{ item.userName?item.userName:'' }}</view>
				</view>
				<view class="col time-col">
					<view class="row-time">{{ item.createTime.substr(0,10) }}</view>
				</view>
			</view>
			<view class="empty-wrap" v-if="list.length==0">
				<u-empty text="暂无数据" mode="order"></u-empty>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				isopen: '否',
				firstPrice: '',
				secondPice: '',
				countChildren: 0,
				countChildrenChildren: 0,
				YaoqingShangJin: 0,
				setting: 1,
				list: [],
				page: 1,
				limit: 10,
				type: 1,
				status: 0,
				teamCount: 0,
				teamMoney: 0,
				isFenxiao: '否',
				oneTeamCount: 0,
				twoTeamCount: 0,
				yijiyongjin: '',
				erjiyongjin: '',
				currentTab: 0,
				tabsnva: [{
					loadingType: ''
				}],
				tabList: [{
					state: 'zs',
					text: '一级',
					type: 1,
					number: 0
				}, {
					state: 'fzs',
					text: '二级',
					type: 2,
					number: 0
				}],
				count: 0,

			};
		},
		onLoad() {
			this.userId = uni.getStorageSync('userId')
			//用户信息
			this.getUserInfo();
			//邀请的用户
			this.getMoney();
			//用户推广信息
			this.getTeamMoney()
			// // 是固定金额还是百分比
			// this.$Request.getT(`/app/common/type/812`).then(res => {
			// 	if (res.code == 0) {
			// 		if (res.data && res.data.value) {
			// 			this.isopen = res.data.value
			// 		}
			// 	}
			// })
			// // 一级好友固定金额
			// this.$Request.getT(`/app/common/type/813`).then(res => {
			// 	if (res.code == 0) {
			// 		if (res.data && res.data.value) {
			// 			this.firstPrice = res.data.value
			// 		}
			// 	}
			// })
			// // 二级好友固定金额
			// this.$Request.getT(`/app/common/type/814`).then(res => {
			// 	if (res.code == 0) {
			// 		if (res.data && res.data.value) {
			// 			this.secondPice = res.data.value
			// 		}
			// 	}
			// })
		},
		methods: {
			//获取用户信息
			getUserInfo() {
				let data = {
					userId: this.userId
				}
				this.$Request.getT('/app/base/user/info').then(res => {
					if (res.code == 0) {
						this.yijiyongjin = res.data.divideScale ? res.data.divideScale : 0;
						this.erjiyongjin = res.data.divideTwoScale ? res.data.divideTwoScale : 0;
						uni.setStorageSync('avatar', res.data.avatar)
						uni.setStorageSync('invitation', res.data.invitationCode)
					}
				})
			},
			//用户推广信息
			getTeamMoney() {
				this.$Request.getT('/app/invite/getExtensionData').then(res => {
					if (res.code == 0) {
						this.teamMoney = res.data.extensionProfit
						this.countChildren = res.data.countChildren
						this.countChildrenChildren = res.data.countChildrenChildren
					}
				})
			},
			goYao() {
				uni.navigateTo({
					url: '/pages/my/invitationUser'
				});
			},
			changeList(zhishu) {
				this.page = 1
				this.type = zhishu

				this.getMoney()
			},
			//切换一级二级
			changeTab(e) {
				console.log('eeeeeeeee', e)
				this.currentTab = e.target.current;
				if (this.currentTab == 0) {
					this.type = 1
					this.getMoney()
				} else if (this.currentTab == 1) {
					this.type = 2
					this.getMoney()
				}
			},
			//邀请的用户
			getMoney() {
				this.loadingType = 1;
				uni.showLoading({
					title: '加载中...'
				});
				let data = {
					page: this.page,
					limit: this.limit,
					type: this.type,
				}
				this.$Request.getT('/app/invite/getExtensionList', data).then(res => {
					if (res.code == 0) {
						this.count = res.data.total
						if (this.page == 1) {
							this.list = res.data.records
						} else {
							this.list = [...this.list, ...res.data.records]
						}
					}
					uni.hideLoading();
					uni.stopPullDownRefresh();
				})
			},
			goDet() {
				uni.navigateTo({
					url: './earnings'
				})
			}
		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.getMoney();
		},
		onReachBottom() {
			if (this.list.length < this.count) {
				this.page = this.page + 1;
				this.getMoney()
			} else {
				uni.showToast({
					title: '没有更多了',
					icon: 'none'
				})
			}
		},
	};
</script>

<style lang="scss">
	@import '../../static/css/index.css';

	page {
		background: linear-gradient(180deg, #eef4ff 0%, #f7f9fd 100%);
	}

	.content {
		padding: 24upx 0 56upx;
	}

	/* ================= 顶部统计卡片 ================= */
	.view1 {
		background: linear-gradient(135deg, #dcecff 0%, #c4deff 42%, #a9cbff 100%);
		width: auto;
		margin: 0 32upx;
		padding-bottom: 40upx;
		border-radius: 28upx !important;
		box-shadow: 0 16upx 48upx rgba(45, 143, 254, 0.10);
		overflow: hidden;
		position: relative;

		&::before,
		&::after {
			content: '';
			position: absolute;
			border-radius: 50%;
			pointer-events: none;
		}

		&::before {
			top: -90upx;
			right: -60upx;
			width: 260upx;
			height: 260upx;
			background: radial-gradient(circle, rgba(255, 255, 255, 0.45) 0%, rgba(255, 255, 255, 0) 70%);
		}

		&::after {
			left: -80upx;
			bottom: -120upx;
			width: 300upx;
			height: 300upx;
			background: radial-gradient(circle, rgba(120, 176, 255, 0.24) 0%, rgba(120, 176, 255, 0) 72%);
		}
	}

	.card-intro {
		padding: 36upx 32upx 16upx;
		background: linear-gradient(180deg, rgba(255, 255, 255, 0.28) 0%, rgba(255, 255, 255, 0) 100%);
		position: relative;
		z-index: 1;
	}

	.intro-badge {
		display: inline-flex;
		align-items: center;
		height: 44upx;
		padding: 0 18upx;
		background: rgba(45, 143, 254, 0.10);
		border-radius: 22upx;
		font-size: 22upx;
		font-weight: 600;
		color: #2D8FFE;
	}

	.intro-text {
		margin-top: 16upx;
		font-size: 24upx;
		line-height: 1.7;
		color: #577194;
	}

	.stats-header {
		display: flex;
		align-items: center;
		justify-content: center;
		padding: 30upx 20upx 32upx;
		position: relative;
		margin: 0 24upx;
		border-radius: 24upx;
		background: rgba(255, 255, 255, 0.34);
		border: 1upx solid rgba(255, 255, 255, 0.26);
		backdrop-filter: blur(8upx);
		z-index: 1;
	}

	.stats-item {
		flex: 1;
		text-align: center;
		position: relative;
		z-index: 1;
		padding: 0 12upx;
	}

	.stats-num {
		font-size: 56upx !important;
		font-weight: 700;
		color: #1f5fbf;
		line-height: 1.2;
		font-family: DIN Alternate, Helvetica Neue, sans-serif;
	}

	.stats-label {
		font-size: 26upx !important;
		color: #7f8aa3;
		margin-top: 12upx;
		font-weight: 500;
	}

	.stats-divider {
		width: 2upx;
		height: 60upx;
		background: linear-gradient(180deg, transparent 0%, #e2e8f0 50%, transparent 100%);
	}

	/* ================= 佣金提示 ================= */
	.commission-tips {
		margin: 0 22rpx 32upx;
		padding: 24upx;
		background: rgba(255, 255, 255, 0.44);
		border-radius: 20upx;
		border: 1upx solid rgba(255, 255, 255, 0.38);
		position: relative;
		z-index: 1;
		margin-top: 20rpx;
	}

	.tips-title {
		font-size: 24upx;
		font-weight: 600;
		color: #54709a;
		margin-bottom: 8upx;
	}

	.tip-item {
		font-size: 26upx !important;
		color: #2D8FFE;
		line-height: 1.8;
		display: flex;
		align-items: center;
	}

	.tip-dot {
		width: 12upx;
		height: 12upx;
		background: #2D8FFE;
		border-radius: 50%;
		margin-right: 12upx;
		flex-shrink: 0;
		box-shadow: 0 2upx 6upx rgba(45, 143, 254, 0.3);
	}

	/* ================= 邀请按钮 ================= */
	.yaoqing_btn {
		line-height: 88upx;
		margin: 0 32upx;
		height: 88upx;
		color: #FFFFFF;
		background: linear-gradient(135deg, #2D8FFE 0%, #1b69d2 100%) !important;
		border-radius: 44upx;
		font-size: 30upx;
		font-weight: 600;
		box-shadow: 0 12upx 28upx rgba(45, 143, 254, 0.28);
		transition: all 0.2s ease;

		&:active {
			transform: scale(0.98);
			box-shadow: 0 4upx 12upx rgba(45, 143, 254, 0.2);
		}
	}

	::v-deep uni-button:after {
		border: none;
	}

	/* ================= Tab 切换 ================= */
	.navbar {
		display: flex;
		height: 88upx;
		position: relative;
		z-index: 10;
		margin: 32upx 32upx 24upx;
		border-radius: 20upx;
		overflow: hidden;
		background-color: #edf2fb;
		padding: 6upx;
		box-shadow: inset 0 0 0 1upx rgba(45, 143, 254, 0.04);

		.nav-item {
			flex: 1;
			display: flex;
			justify-content: center;
			align-items: center;
			height: 100%;
			font-size: 28upx;
			color: #7f8aa3;
			font-weight: 500;
			border-radius: 16upx;
			transition: all 0.3s ease;

			&.current {
				background: linear-gradient(135deg, #2D8FFE 0%, #4e98ff 100%);
				color: #FFFFFF;
				box-shadow: 0 8upx 18upx rgba(45, 143, 254, 0.22);
				font-weight: 600;

				&:after {
					display: none;
				}
			}
		}
	}

	/* ================= 列表卡片 ================= */
	.view2 {
		background-color: #FFFFFF;
		width: auto;
		margin: 0 32upx;
		border-radius: 28upx !important;
		box-shadow: 0 14upx 40upx rgba(17, 24, 39, 0.05);
		overflow: hidden;
		padding-bottom: 20upx;
	}

	.section-heading {
		display: flex;
		flex-direction: column;
		align-items: flex-start;
		padding: 30upx 24upx 20upx;
	}

	.section-title {
		font-size: 30upx;
		font-weight: 700;
		color: #1f2937;
	}

	.section-desc {
		font-size: 22upx;
		color: #9aa5b6;
		margin-top: 8upx;
		line-height: 1.6;
	}

	.member-list-card {
		.col {
			display: flex;
			align-items: center;
			min-width: 0;
		}

		.index-col {
			width: 14%;
			justify-content: center;
		}

		.avatar-col {
			width: 18%;
			justify-content: center;
		}

		.name-col {
			width: 30%;
			justify-content: flex-start;
		}

		.time-col {
			width: 38%;
			justify-content: center;
		}

		.list-header {
			display: flex;
			flex-direction: row;
			padding: 24upx;
			background: #f8fbff;
			border-bottom: 1upx solid #f0f2f5;

			.col {
				font-size: 24upx;
				color: #8a96ab;
				font-weight: 600;
			}
		}

		.list-row {
			padding: 28upx 24upx;
			margin-bottom: 0;
			position: relative;
			transition: all 0.2s ease;

			&:not(:last-child)::after {
				content: '';
				position: absolute;
				bottom: 0;
				left: 24upx;
				right: 24upx;
				height: 1upx;
				background: #f5f5f5;
			}

			&:active {
				background: #fafbfc;
			}
		}

		.row-index {
			font-size: 28upx;
			color: #2D8FFE;
			font-weight: 700;
		}

		.row-avatar {
			width: 68upx !important;
			height: 68upx !important;
			border-radius: 50%;
			border: 2upx solid #eef4ff;
			box-shadow: 0 6upx 14upx rgba(15, 23, 42, 0.08);
		}

		.row-name {
			font-size: 28upx;
			color: #1f2937;
			font-weight: 500;
			overflow: hidden;
			text-overflow: ellipsis;
			white-space: nowrap;
			width: 100%;
		}

		.empty-wrap {
			padding: 90upx 0 100upx;
		}

		.row-time {
			font-size: 24upx;
			color: #9aa5b6;
			font-weight: 400;
		}
	}
</style>
