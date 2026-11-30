<template>
	<view class="page-wrap">
		<view class="hero-panel">
			<view class="hero-panel-bg"></view>
			<view class="hero-panel-content">
				<view class="hero-title">{{id ? '编辑用车人' : '新增用车人'}}</view>
				<view class="hero-subtitle">请填写真实有效的驾驶员信息，用于租车审核与下单选择</view>
				<view class="hero-badge">
					<text>{{isDefault ? '默认用车人已开启' : '可设置为默认用车人'}}</text>
				</view>
			</view>
		</view>
		<!-- 表单卡片 -->
		<view class="form-card">
			<view class="form-card-head">
				<view class="form-card-title">基础信息</view>
				<view class="form-card-desc">姓名、身份证号、手机号需与驾驶员本人一致</view>
			</view>
			<!-- 姓名 -->
			<view class="form-item">
				<view class="item-left">
					<view class="item-icon name-icon">
						<u-icon name="account" size="18" color="#FFFFFF"></u-icon>
					</view>
					<text class="item-label">驾驶人姓名</text>
				</view>
				<view class="item-right">
					<input type="text" placeholder="请输入姓名" class="item-input" v-model="name"
						placeholder-style="font-size:28rpx;color:#C5C9D6;" />
				</view>
			</view>
			
			<view class="form-divider"></view>
			
			<!-- 身份证号 -->
			<view class="form-item">
				<view class="item-left">
					<view class="item-icon id-icon">
						<u-icon name="order" size="18" color="#FFFFFF"></u-icon>
					</view>
					<text class="item-label">身份证号</text>
				</view>
				<view class="item-right">
					<input type="idcard" placeholder="请输入身份证号" class="item-input" v-model="idCard"
						placeholder-style="font-size:28rpx;color:#C5C9D6;" maxlength="18" />
				</view>
			</view>
			
			<view class="form-divider"></view>
			
			<!-- 手机号 -->
			<view class="form-item">
				<view class="item-left">
					<view class="item-icon phone-icon">
						<u-icon name="phone" size="18" color="#FFFFFF"></u-icon>
					</view>
					<text class="item-label">手机号</text>
				</view>
				<view class="item-right">
					<input type="number" placeholder="请输入手机号" class="item-input" v-model="phone"
						placeholder-style="font-size:28rpx;color:#C5C9D6;" maxlength="11" />
				</view>
			</view>
			
			<view class="form-divider"></view>
			
			<!-- 是否默认 -->
			<view class="form-item switch-item">
				<view class="item-left">
					<view class="item-icon default-icon">
						<u-icon name="star" size="18" color="#FFFFFF"></u-icon>
					</view>
					<view class="switch-info">
						<text class="item-label">设为默认用车人</text>
						<text class="switch-tip">下单时自动选中</text>
					</view>
				</view>
				<view class="item-right">
					<u-switch v-model="isDefault" @change="change" activeColor="#2D8FFE" size="24"></u-switch>
				</view>
			</view>
		</view>
		
		<!-- 提示信息 -->
		<view class="tips-box">
			<u-icon name="info-circle" size="14" color="#8B95A5" class="tips-icon"></u-icon>
			<text>请确保信息真实有效，以免影响租车审核</text>
		</view>

		<!-- 底部提交按钮 -->
		<view class="bottom-bar">
			<view class="submit-btn" @click="saveUserDriverInfo">
				<text>{{id ? '保存修改' : '添加用车人'}}</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				name: '',
				idCard: '',
				phone: '',
				id: '',
				isDefault: false
			};
		},
		onLoad(option) {
			if (option.id) {
				this.id = option.id
				this.getUserDriverInfo()
			}
		},
		methods: {
			saveUserDriverInfo() {

				if (!this.name) {
					uni.showToast({
						title: '请输入驾驶人姓名',
						icon: 'none'
					})
					return
				}
				let reg = /^[1-9]\d{5}(18|19|20)\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/;
				if (!reg.test(this.idCard)) {
					uni.showToast({
						title: '请输入驾驶人身份证号',
						icon: 'none'
					})
					return
				}
				if (this.phone.length != 11 || !this.phone) {
					uni.showToast({
						title: '请输入驾驶人手机号',
						icon: 'none'
					})
					return
				}
				let data = {
					userId: uni.getStorageSync('userId'),
					name: this.name,
					idCard: this.idCard,
					phone: this.phone,
					isDefault: this.isDefault == false ? 0 : 1
				}
				let url = '';
				if (this.id) {
					url = '/app/userDriverInfo/update'
					data.id = this.id
				} else {
					url = '/app/userDriverInfo/save'
				}
				uni.showLoading({
					title: '请稍后中...'
				})
				this.$Request.postJson(url, data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: this.id ? '修改成功' : '添加成功',
							icon: 'none'
						})
						setTimeout(() => {
							uni.navigateBack()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			getUserDriverInfo() {
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.postJson('/app/userDriverInfo/info', {
					id: this.id
				}).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.name = res.data.name
						this.phone = res.data.phone
						this.idCard = res.data.idCard
						this.isDefault = res.data.isDefault == 0 ? false : true
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}
		}

	}
</script>

<style scoped lang="scss">
	page {
		background: #EEF3F9;
	}

	.page-wrap {
		min-height: 100vh;
		padding: 24rpx;
		padding-bottom: 160rpx;
		background: #EEF3F9;
	}

	.hero-panel {
		position: relative;
		margin-bottom: 24rpx;
	}

	.hero-panel-bg {
		position: absolute;
		top: -24rpx;
		left: -24rpx;
		right: -24rpx;
		height: 220rpx;
		background: linear-gradient(180deg, #2D8FFE 0%, #63B1FF 52%, #EEF3F9 100%);
	}

	.hero-panel-content {
		position: relative;
		z-index: 1;
		padding: 34rpx 30rpx;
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

	.hero-badge {
		margin-top: 18rpx;
		height: 48rpx;
		padding: 0 18rpx;
		border-radius: 999rpx;
		background: rgba(45, 143, 254, 0.10);
		color: #2D8FFE;
		font-size: 22rpx;
		font-weight: 700;
		display: inline-flex;
		align-items: center;
	}

	/* 表单卡片 */
	.form-card {
		background: #FFFFFF;
		border-radius: 24rpx;
		box-shadow: 0 10rpx 28rpx rgba(24, 39, 75, 0.06);
		overflow: hidden;
	}

	.form-card-head {
		padding: 28rpx 24rpx 18rpx;
	}

	.form-card-title {
		font-size: 30rpx;
		font-weight: 800;
		color: #162033;
	}

	.form-card-desc {
		margin-top: 8rpx;
		font-size: 22rpx;
		line-height: 1.5;
		color: #8B95A5;
	}

	/* 表单项 */
	.form-item {
		display: flex;
		align-items: center;
		padding: 28rpx 24rpx;
	}

	.form-item.switch-item {
		padding: 20rpx 24rpx;
	}

	.item-left {
		display: flex;
		align-items: center;
		flex-shrink: 0;
		margin-right: 20rpx;
	}

	/* 图标 */
	.item-icon {
		width: 58rpx;
		height: 58rpx;
		border-radius: 14rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 20rpx;
		flex-shrink: 0;
	}

	.name-icon {
		background: linear-gradient(135deg, #2D8FFE 0%, #5BA8FF 100%);
		box-shadow: 0 8rpx 18rpx rgba(45, 143, 254, 0.24);
	}

	.id-icon {
		background: linear-gradient(135deg, #00C9A7 0%, #00D4AA 100%);
		box-shadow: 0 8rpx 18rpx rgba(0, 201, 167, 0.24);
	}

	.phone-icon {
		background: linear-gradient(135deg, #FF8E53 0%, #FF6B6B 100%);
		box-shadow: 0 8rpx 18rpx rgba(255, 107, 107, 0.24);
	}

	.default-icon {
		background: linear-gradient(135deg, #F093FB 0%, #F5576C 100%);
		box-shadow: 0 8rpx 18rpx rgba(245, 87, 108, 0.24);
	}

	/* 标签 */
	.item-label {
		font-size: 30rpx;
		font-weight: 700;
		color: #162033;
		white-space: nowrap;
	}

	.switch-info {
		display: flex;
		flex-direction: column;
	}

	.switch-tip {
		font-size: 22rpx;
		color: #8B95A5;
		margin-top: 6rpx;
		line-height: 1.4;
	}

	/* 输入区 */
	.item-right {
		flex: 1;
		min-width: 0;
		display: flex;
		align-items: center;
		justify-content: flex-end;
	}

	.item-input {
		width: 100%;
		text-align: right;
		font-size: 30rpx;
		color: #162033;
		height: 56rpx;
		line-height: 56rpx;
	}

	/* 分隔线 */
	.form-divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F2F5 8%, #F0F2F5 92%, transparent 100%);
		margin: 0 24rpx;
	}

	/* 提示信息 */
	.tips-box {
		display: flex;
		align-items: flex-start;
		margin-top: 24rpx;
		padding: 20rpx 22rpx;
		background: rgba(255, 255, 255, 0.72);
		border-radius: 18rpx;
		box-shadow: 0 8rpx 24rpx rgba(24, 39, 75, 0.04);
	}

	.tips-icon {
		margin-right: 8rpx;
		margin-top: 4rpx;
		flex-shrink: 0;
	}

	.tips-box text {
		font-size: 24rpx;
		color: #8B95A5;
		line-height: 1.5;
	}

	/* 底部提交按钮 */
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

	.submit-btn {
		width: 100%;
		height: 88rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AEB 100%);
		border-radius: 44rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		color: #FFFFFF;
		font-size: 30rpx;
		font-weight: 700;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.35);
		transition: all 0.2s ease;
	}

	.submit-btn:active {
		transform: scale(0.98);
		box-shadow: 0 4rpx 12rpx rgba(45, 143, 254, 0.25);
	}
</style>
