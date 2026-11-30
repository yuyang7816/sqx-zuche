<template>
	<view class="page-container">
		<!-- 顶部装饰背景 -->
		<view class="header-bg"></view>

		<view class="content-wrapper">
			<!-- 页面标题 -->
			<view class="page-header">
				<view class="page-title">投诉反馈</view>
				<view class="page-subtitle">请详细描述您遇到的问题，我们会尽快处理</view>
			</view>

			<!-- 表单卡片 -->
			<view class="form-card">
				<!-- 问题类型 -->
				<view class="form-item" @click="show = true">
					<view class="form-label">
						<view class="label-icon">
							<view class="icon-dot"></view>
						</view>
						<text>问题类型</text>
					</view>
					<view class="form-value" :class="{'placeholder': !typeContent}">
						<text>{{typeContent || '请选择问题类型'}}</text>
						<u-icon name="arrow-right" color="#2D8FFE" size="24rpx"></u-icon>
					</view>
				</view>

				<!-- 分割线 -->
				<view class="divider"></view>

				<!-- 投诉说明 -->
				<view class="form-item form-item-vertical">
					<view class="form-label">
						<view class="label-icon">
							<view class="icon-dot"></view>
						</view>
						<text>投诉说明</text>
					</view>
					<view class="textarea-wrapper">
						<u--textarea 
							maxlength="-1" 
							v-model="content" 
							height="200" 
							placeholder="请描述事情经过，并提供相关举证..."
							border="none"
						></u--textarea>
					</view>
				</view>
			</view>

			<!-- 上传举证 -->
			<view class="form-card upload-card">
				<view class="upload-header">
					<view class="form-label">
						<view class="label-icon">
							<view class="icon-dot"></view>
						</view>
						<text>上传举证</text>
					</view>
					<text class="upload-count">{{imgs.length}}/9</text>
				</view>
				
				<view class="upload-grid">
					<!-- 已上传图片 -->
					<view class="upload-item" v-for="(item, index) in imgs" :key="index">
						<image :src="item" mode="aspectFill" class="upload-image"></image>
						<view class="delete-btn" @click.stop="delImg(index)">
							<u-icon name="close-circle-fill" color="#ff4d4f" size="36rpx"></u-icon>
						</view>
					</view>
					
					<!-- 添加按钮 -->
					<view class="upload-item upload-add" @click="chooseImages" v-if="imgs.length < 9">
						<view class="add-icon">
							<u-icon name="plus" color="#2D8FFE" size="40rpx"></u-icon>
						</view>
						<text class="add-text">添加图片</text>
					</view>
				</view>
			</view>

			<!-- 底部占位，防止被固定按钮遮挡 -->
			<view class="bottom-safe"></view>
		</view>

		<!-- 底部固定提交按钮 -->
		<view class="fixed-footer">
			<view class="submit-btn" @click="saveComplaint">
				<text>提交投诉</text>
			</view>
		</view>

		<!-- 理由类型选择框 -->
		<u-action-sheet 
			round="18" 
			@close="show = false" 
			cancelText="取消" 
			:closeOnClickAction="true" 
			@select="selectClick"
			:actions="list" 
			:title="title" 
			:show="show"
		></u-action-sheet>
	</view>
</template>

<script>
	import config from '@/common/config.js';
	export default {
		data() {
			return {
				typeContent: '',
				show: false,
				imgs: [],
				content: '',
				title: '请选择问题类型',
				list: [],
				illegalId: '',
				orderNumber: '',
				shopId: ''
			};
		},
		onLoad(e) {
			this.orderNumber = e.orderNumber
			this.shopId = e.shopId
			this.getSelectIllegalTypeList()
		},
		methods: {
			saveComplaint() {
				if (!this.typeContent) {
					uni.showToast({
						title: '请选择问题类型',
						icon: 'none'
					})
					return
				}
				if (!this.content) {
					uni.showToast({
						title: '请填写投诉说明',
						icon: 'none'
					})
					return
				}
				if (this.imgs.length == 0) {
					uni.showToast({
						title: '请上传举证图片',
						icon: 'none'
					})
					return
				}
				uni.showLoading({
					title: '提交中...'
				})
				let data = {
					illegalId: this.illegalId,
					orderNumber: this.orderNumber,
					wrongExplain: this.content,
					defendantUserId: this.shopId,
					complaintImg: this.imgs.toString()
				}
				this.$Request.postJson('/app/complaint/insertComplaint', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: '提交成功',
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
			selectClick(row) {
				this.typeContent = row.name
				this.illegalId = row.id
			},
			getSelectIllegalTypeList() {
				this.$Request.getT('/app/illegalType/selectIllegalTypeList').then(res => {
					if (res.code == 0) {
						res.data.map(item => {
							this.list.push({
								name: item.illegal,
								...item
							})
						})
						console.log(this.list, "this.list")
					}
				})
			},
			delImg(index) {
				this.imgs.splice(index, 1);
			},
			chooseImages() {
				let that = this;
				uni.chooseImage({
					count: 9,
					sourceType: ['album', 'camera'],
					success: res => {
						console.log(res.tempFilePaths, "res.tempFilePaths")
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.showLoading({
								title: "上传中..."
							})
							uni.uploadFile({
								url: config.UPLOADHOST + '/file/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									uni.hideLoading()
									let isImagegs = '';
									let url = JSON.parse(uploadFileRes.data).data;
									if (url.path) {
										isImagegs = that.isImage(url.path);
										if (isImagegs == false) {
											uni.showToast({
												title: '不支持上传当前图片格式',
												icon: 'none'
											})
										} else {
											that.imgs.push(url.path)
										}
									}
								}
							});
						}
					}
				})
			},
			isImage(url) {
				return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') || url
					.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith('.GIF');
			},
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: linear-gradient(180deg, #E8F4FF 0%, #F5F7FA 30%, #F5F7FA 100%);
	}

	.page-container {
		min-height: 100vh;
		position: relative;
	}

	/* 顶部装饰背景 */
	.header-bg {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		height: 320rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #5BA3FF 50%, #8BC4FF 100%);
		border-radius: 0 0 40rpx 40rpx;
		z-index: 0;
	}

	.header-bg::after {
		content: '';
		position: absolute;
		bottom: 0;
		left: 0;
		right: 0;
		height: 100rpx;
		background: linear-gradient(180deg, transparent 0%, rgba(232, 244, 255, 0.8) 100%);
	}

	.content-wrapper {
		position: relative;
		z-index: 1;
		padding: 0 30rpx;
		padding-top: 60rpx;
	}

	/* 页面标题 */
	.page-header {
		margin-bottom: 40rpx;
	}

	.page-title {
		font-size: 44rpx;
		font-weight: 700;
		color: #ffffff;
		margin-bottom: 12rpx;
		letter-spacing: 2rpx;
	}

	.page-subtitle {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.85);
		font-weight: 400;
	}

	/* 表单卡片 */
	.form-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 24rpx;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.upload-card {
		padding-bottom: 20rpx;
	}

	/* 表单项 */
	.form-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		min-height: 96rpx;
	}

	.form-item-vertical {
		flex-direction: column;
		align-items: flex-start;
		justify-content: flex-start;
		min-height: auto;
		padding-top: 20rpx;
	}

	.form-label {
		display: flex;
		align-items: center;
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	.label-icon {
		width: 8rpx;
		height: 32rpx;
		background: linear-gradient(180deg, #2D8FFE 0%, #5BA3FF 100%);
		border-radius: 4rpx;
		margin-right: 16rpx;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.icon-dot {
		width: 8rpx;
		height: 32rpx;
		background: linear-gradient(180deg, #2D8FFE 0%, #5BA3FF 100%);
		border-radius: 4rpx;
	}

	.form-value {
		display: flex;
		align-items: center;
		font-size: 28rpx;
		color: #333333;
		gap: 12rpx;
	}

	.form-value.placeholder {
		color: #999999;
	}

	/* 分割线 */
	.divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #E8E8E8 20%, #E8E8E8 80%, transparent 100%);
		margin: 8rpx 0;
	}

	/* 文本域 */
	.textarea-wrapper {
		width: 100%;
		margin-top: 20rpx;
		background: #F8FAFC;
		border-radius: 16rpx;
		padding: 16rpx;
	}

	::v-deep .u-textarea {
		background-color: transparent !important;
		border: none !important;
		font-size: 28rpx !important;
		padding: 0 !important;
	}

	::v-deep .u-textarea__field {
		font-size: 28rpx !important;
	}

	/* 上传区域 */
	.upload-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-bottom: 24rpx;
	}

	.upload-count {
		font-size: 24rpx;
		color: #999999;
		font-weight: 400;
	}

	.upload-grid {
		display: flex;
		flex-wrap: wrap;
		gap: 20rpx;
	}

	.upload-item {
		width: 200rpx;
		height: 200rpx;
		border-radius: 16rpx;
		overflow: hidden;
		position: relative;
		flex-shrink: 0;
	}

	.upload-image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.delete-btn {
		position: absolute;
		top: -8rpx;
		right: -8rpx;
		width: 40rpx;
		height: 40rpx;
		background: #ffffff;
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 2rpx 8rpx rgba(0, 0, 0, 0.1);
		z-index: 2;
	}

	.upload-add {
		background: #F0F7FF;
		border: 2rpx dashed #2D8FFE;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		gap: 12rpx;
	}

	.add-icon {
		width: 64rpx;
		height: 64rpx;
		background: rgba(45, 143, 254, 0.1);
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.add-text {
		font-size: 24rpx;
		color: #2D8FFE;
		font-weight: 500;
	}

	/* 底部安全区域 */
	.bottom-safe {
		height: 160rpx;
	}

	/* 固定底部 */
	.fixed-footer {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		padding: 20rpx 30rpx;
		padding-bottom: calc(20rpx + env(safe-area-inset-bottom));
		background: rgba(255, 255, 255, 0.95);
		backdrop-filter: blur(10rpx);
		border-top: 1rpx solid rgba(0, 0, 0, 0.04);
		z-index: 100;
	}

	.submit-btn {
		width: 100%;
		height: 92rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #4A9FFF 100%);
		border-radius: 46rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		box-shadow: 0 8rpx 24rpx rgba(45, 143, 254, 0.3);
		transition: transform 0.2s;
	}

	.submit-btn:active {
		transform: scale(0.98);
	}

	.submit-btn text {
		font-size: 32rpx;
		font-weight: 600;
		color: #ffffff;
		letter-spacing: 2rpx;
	}
</style>