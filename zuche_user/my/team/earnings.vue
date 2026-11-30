<template>
	<view class="content">
		<view class="box stats-card" style="padding-bottom: 20rpx;">
			<view class="card-intro">
				<view class="intro-badge">收益概览</view>
				<view class="intro-text">清晰区分团队贡献结构，便于快速查看返佣来源</view>
			</view>
			<view class="stats-wrap">
				<view class="flex align-center justify-between">
					<view class="text-center padding-left-sm stat-item" @click="golist('/my/wallet/withdraw')">
						<view class="stat-num">{{ teamMoney }}</view>
						<view class="stat-label">总收益</view>
					</view>
					<view class="text-center stat-item">
						<view class="stat-num">{{ oneTeamMoney }}</view>
						<view class="stat-label">一级收益</view>
					</view>
					<view class="text-center stat-item">
						<view class="stat-num">{{ twoTeamMoney }}</view>
						<view class="stat-label">二级收益</view>
					</view>
				</view>
			</view>
		</view>
		<view class="navbar">
			<view v-for="(item, index) in tabList" :key="index" class="nav-item" :class="{current: type == item.type}"
				@click="changeList(item.type)">
				{{item.text}}
			</view>
		</view>
		<view class="view2 member-list-card">
			<view class="section-heading">
				<view class="section-title">收益明细</view>
				<view class="section-desc">按邀请层级查看单笔奖励记录</view>
			</view>
			<view class="list-header">
				<view class="col index-col">编号</view>
				<view class="col avatar-col">头像</view>
				<view class="col name-col">昵称</view>
				<view class="col reward-col">奖励</view>
			</view>
			<view class="list-row flex justify-between align-center padding" v-for="(item, index) in list" :key="index">
				<view class="col index-col">
					<view class="row-index">{{ index + 1 }}</view>
				</view>
				<view class="col avatar-col">
					<image :src="item.avatar?item.avatar:'../../static/logo.png'" class="row-avatar round"></image>
				</view>
				<view class="col name-col">
					<view class="row-name">{{ item.userName }}</view>
				</view>
				<view class="col reward-col">
					<view class="row-money">￥{{ item.money ? item.money : 0 }}</view>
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
				total: 0,
				first: 0,
				second: 0,
				list: [],
				page: 1,
				limit: 10,
				tabIndex: 1,
				checkReZhiShu: '否',
				checkReTuanZhang: '否',
				checkReFeiZhiShu: '否',
				scrollTop: false,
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
				}, ],
				type: 1,
				teamMoney: 0,
				oneTeamMoney: 0,
				twoTeamMoney: 0,
				count: 0,
			}
		},
		onLoad() {

			this.$queue.showLoading("加载中...");
			this.getTeamMoney()
			this.getList();
		},
		onPageScroll: function(e) {
			this.scrollTop = e.scrollTop > 200;
		},
		methods: {
			golist(url) {
				uni.navigateTo({
					url
				})
			},
			changeList(e) {
				this.page = 1
				this.type = e
				this.getList()
			},
			getTeamMoney() {
				this.$Request.getT('/app/invite/getExtensionData').then(res => {
					if (res.code == 0) {
						this.teamMoney = res.data.extensionProfit
						this.oneTeamMoney = res.data.oneMoney
						this.twoTeamMoney = res.data.twoMoney
					}
				})
			},
			//收益列表
			getList() {
				uni.showLoading({
					title: '加载中...'
				});
				let data = {
					page: this.page,
					limit: this.limit,
					type: this.type
				}
				this.$Request.getT('/app/invite/getProfitList', data).then(res => {
					if (res.code == 0 && res.data) {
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
			// goTixian() {
			// 	uni.navigateTo({
			// 		url: '/mine/wallet/index'
			// 	})
			// }
		},
		onReachBottom: function() {
			if (this.list.length < this.count) {
				this.page = this.page + 1;
				this.getList();
			} else {
				uni.showToast({
					title: '没有更多了',
					icon: 'none'
				})
			}

		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.getList();
		}
	}
</script>

<style lang="scss">
	page {
		background: linear-gradient(180deg, #eef4ff 0%, #f5f7fa 100%);
	}

	.content {
		padding: 24upx 0 56upx;
	}

	/* ================= 顶部统计卡片 ================= */
	.box {
		margin: 0 32upx 32upx;
		background: linear-gradient(135deg, #dcecff 0%, #c4deff 42%, #a9cbff 100%);
		border-radius: 28upx;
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

	.stats-wrap {
		padding: 26upx 28upx 40upx;
		margin: 0 24upx;
		border-radius: 24upx;
		background: rgba(255, 255, 255, 0.34);
		border: 1upx solid rgba(255, 255, 255, 0.26);
		backdrop-filter: blur(8upx);
		position: relative;
		z-index: 1;
	}

	.stat-item {
		flex: 1;
		text-align: center;
		position: relative;
		padding: 0 10upx;

		&:active {
			opacity: 0.7;
		}

		&:not(:last-child)::after {
			content: '';
			position: absolute;
			right: 0;
			top: 50%;
			transform: translateY(-50%);
			width: 2upx;
			height: 60upx;
			background: linear-gradient(180deg, transparent 0%, #e2e8f0 50%, transparent 100%);
		}
	}

	.stat-num {
		font-size: 52upx;
		font-weight: 700;
		color: #1f5fbf;
		line-height: 1.2;
		font-family: DIN Alternate, Helvetica Neue, sans-serif;
	}

	.stat-label {
		font-size: 26upx;
		color: #7f8aa3;
		margin-top: 12upx;
		font-weight: 500;
	}

	/* ================= Tab 切换 ================= */
	.navbar {
		display: flex;
		height: 88upx;
		background: #edf2fb;
		margin: 0 32upx 24upx;
		border-radius: 20upx;
		padding: 6upx;
		position: relative;
		z-index: 10;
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
				font-weight: 600;
				box-shadow: 0 8upx 18upx rgba(45, 143, 254, 0.22);

				&:after {
					display: none;
				}
			}
		}
	}

	/* ================= 列表卡片 ================= */
	.view2 {
		background: #ffffff;
		margin: 0 32upx;
		border-radius: 28upx;
		box-shadow: 0 14upx 40upx rgba(17, 24, 39, 0.05);
		overflow: hidden;
		margin-bottom: 50upx;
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
			width: 36%;
			justify-content: flex-start;
		}

		.reward-col {
			width: 32%;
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
			width: 68upx;
			height: 68upx;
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

		.row-money {
			display: inline-flex;
			align-items: center;
			justify-content: center;
			min-width: 112upx;
			height: 52upx;
			padding: 0 16upx;
			font-size: 28upx;
			color: #ff8a00;
			font-weight: 700;
			background: rgba(255, 138, 0, 0.10);
			border-radius: 26upx;
		}

		.empty-wrap {
			padding: 90upx 0 100upx;
		}
	}
</style>
