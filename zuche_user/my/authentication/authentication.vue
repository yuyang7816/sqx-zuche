<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<view class="header-content">
				<view class="page-title">实名认证</view>
				<view class="page-subtitle">提交本人真实身份信息，审核通过后可继续使用相关租车能力</view>
				<view class="status-badge" :class="statusClass">
					<u-icon :name="statusIcon" :color="statusColor" size="24rpx" style="margin-right: 8rpx;"></u-icon>
					<text>{{auditStatus == 2 ? '已认证' : (auditStatus == 1 ? '审核中' : '待提交')}}</text>
				</view>
			</view>
		</view>

		<!-- 拒绝原因提示 -->
		<view class="reject-alert" v-if="reason && auditStatus == 3">
			<view class="alert-icon">
				<u-icon name="error-circle-fill" color="#FF4D4F" size="32rpx"></u-icon>
			</view>
			<view class="alert-content">
				<text class="alert-title">审核未通过</text>
				<text class="alert-desc">{{reason}}</text>
			</view>
		</view>

		<!-- 内容区域 -->
		<view class="content-wrapper">
			<!-- 身份信息卡片 -->
			<view class="form-card">
				<view class="card-header">
					<view class="header-icon blue">
						<u-icon name="account-fill" color="#2D8FFE" size="28rpx"></u-icon>
					</view>
					<text class="card-title">身份信息</text>
					<text class="card-subtitle">请填写与身份证一致的信息</text>
				</view>

				<view class="form-list">
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>真实姓名</text>
						</view>
						<u-input 
							placeholder="请填写真实姓名" 
							border="none" 
							fontSize="28rpx" 
							color="#333333" 
							v-model="name"
							:disabled="auditStatus == 2" 
							disabledColor="#F5F7FA"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>联系方式</text>
						</view>
						<u-input 
							placeholder="请填写手机号" 
							border="none" 
							fontSize="28rpx" 
							color="#333333" 
							type="number" 
							maxlength="11"
							v-model="contact" 
							:disabled="auditStatus == 2" 
							disabledColor="#F5F7FA"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>身份证号</text>
						</view>
						<u-input 
							placeholder="请填写身份证号" 
							border="none" 
							fontSize="28rpx" 
							color="#333333" 
							type="idcard"
							:disabled="auditStatus == 2" 
							disabledColor="#F5F7FA" 
							v-model="idCard"
						></u-input>
					</view>
				</view>
			</view>

			<!-- 证件照片卡片 -->
			<view class="form-card">
				<view class="card-header">
					<view class="header-icon orange">
						<u-icon name="photo-fill" color="#FF9500" size="28rpx"></u-icon>
					</view>
					<text class="card-title">证件照片</text>
					<text class="card-subtitle">上传清晰无遮挡的身份证正反面照片</text>
				</view>

				<view class="upload-section">
					<view class="upload-label">
						<text class="required">*</text>
						<text>身份证正面</text>
					</view>
					<view class="upload-area" @click="auditStatus != 2 ? upImg(1) : ''" v-if="!idCardFront">
						<view class="upload-icon">
							<u-icon name="camera-fill" color="#2D8FFE" size="48rpx"></u-icon>
						</view>
						<text class="upload-text">点击上传身份证正面</text>
						<text class="upload-hint">人像面</text>
					</view>
					<view class="upload-preview" v-else>
						<image :src="idCardFront" mode="aspectFill" @click="auditStatus != 2 ? upImg(1) : ''"></image>
						<view class="delete-btn" v-if="auditStatus != 2" @click.stop="delImg(1)">
							<u-icon name="close-circle-fill" color="#FF4D4F" size="40rpx"></u-icon>
						</view>
						<view class="preview-overlay">
							<u-icon name="eye-fill" color="#ffffff" size="32rpx"></u-icon>
						</view>
					</view>
				</view>

				<view class="upload-section">
					<view class="upload-label">
						<text class="required">*</text>
						<text>身份证反面</text>
					</view>
					<view class="upload-area" @click="auditStatus != 2 ? upImg(2) : ''" v-if="!idCardBack">
						<view class="upload-icon">
							<u-icon name="camera-fill" color="#2D8FFE" size="48rpx"></u-icon>
						</view>
						<text class="upload-text">点击上传身份证反面</text>
						<text class="upload-hint">国徽面</text>
					</view>
					<view class="upload-preview" v-else>
						<image :src="idCardBack" mode="aspectFill" @click="auditStatus != 2 ? upImg(2) : ''"></image>
						<view class="delete-btn" v-if="auditStatus != 2" @click.stop="delImg(2)">
							<u-icon name="close-circle-fill" color="#FF4D4F" size="40rpx"></u-icon>
						</view>
						<view class="preview-overlay">
							<u-icon name="eye-fill" color="#ffffff" size="32rpx"></u-icon>
						</view>
					</view>
				</view>
			</view>

			<!-- 底部安全区域 -->
			<view class="bottom-safe"></view>
		</view>

		<!-- 底部固定提交按钮 -->
		<view class="fixed-footer" v-if="auditStatus != 2">
			<view class="submit-btn" @click="userAuthenticationSave">
				<text>提交认证</text>
			</view>
		</view>
	</view>
</template>

<script>
	import config from '@/common/config.js';
	export default {
		data() {
			return {
				auditStatus: '',
				reason: '',
				id: '',
				name: '',
				idCardFront: '',
				idCardBack: '',
				contact: '',
				idCard: '',
			};
		},
		computed: {
			statusClass() {
				if (this.auditStatus == 2) return 'status-success';
				if (this.auditStatus == 1) return 'status-pending';
				return 'status-default';
			},
			statusIcon() {
				if (this.auditStatus == 2) return 'checkmark-circle-fill';
				if (this.auditStatus == 1) return 'clock-fill';
				return 'edit-pen-fill';
			},
			statusColor() {
				if (this.auditStatus == 2) return '#52C41A';
				if (this.auditStatus == 1) return '#FF9500';
				return '#2D8FFE';
			}
		},
		onLoad() {
			this.getUserAuthenticationfo()
		},
		methods: {
			delImg(type) {
				if (type == 1) {
					this.idCardFront = ''
				} else if (type == 2) {
					this.idCardBack = ''
				}
			},
			userAuthenticationSave() {
				if (!this.name) {
					uni.showToast({
						title: '请填写真实姓名',
						icon: 'none'
					});
					return false;
				}
				if (!this.contact) {
					uni.showToast({
						title: '请填写联系方式',
						icon: 'none'
					});
					return false;
				}
				if (this.contact && !/^1[3-9]\d{9}$/.test(this.contact)) {
					uni.showToast({
						title: '联系方式格式不正确',
						icon: 'none'
					});
					return false;
				}
				if (!this.idCard) {
					uni.showToast({
						title: '请填写身份证号',
						icon: 'none'
					});
					return false;
				}
				if (this.idCard && !/(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/.test(this.idCard)) {
					uni.showToast({
						title: '身份证号格式不正确',
						icon: 'none'
					});
					return false;
				}
				if (!this.idCardFront) {
					uni.showToast({
						title: '上传身份证正面',
						icon: 'none'
					});
					return false;
				}
				if (!this.idCardBack) {
					uni.showToast({
						title: '上传身份证反面',
						icon: 'none'
					});
					return false;
				}
				let data = {
					name: this.name,
					contact: this.contact,
					idCard: this.idCard,
					idCardFront: this.idCardFront,
					idCardBack: this.idCardBack
				}
				let url = '';
				if (this.id) {
					url = '/app/userAuthentication/update';
					data.id = this.id
					data.status = this.auditStatus == 3 ? 1 : 2
				} else {
					url = '/app/userAuthentication/save'
				}
				this.$Request.postJson(url, data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '提交成功',
							icon: 'none'
						})
						setTimeout(() => {
							uni.navigateBack()
						}, 1000)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			upImg(type) {
				let that = this;
				uni.chooseImage({
					count: 1,
					success(res) {
						uni.showLoading({
							title: '上传中...'
						});
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.uploadFile({
								url: config.UPLOADHOST + '/file/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									let url = JSON.parse(uploadFileRes.data);
									if (url.code == 0) {
										switch (type) {
											case 1:
												that.idCardFront = url.data.path;
												break;
											case 2:
												that.idCardBack = url.data.path;
												break;
										}
									} else {
										uni.showToast({
											title: url.msg,
											icon: 'none'
										})
									}
									uni.hideLoading();
								}
							});
						}
					},
					fail() {
						uni.showToast({
							title: '上传失败，请重试',
							icon: 'none'
						})
					}
				})
			},
			getUserAuthenticationfo() {
				this.$Request.get('/app/userAuthentication/myInfo').then(res => {
					if (res.code == 0) {
						if (res.data.id) {
							this.name = res.data.name
							this.id = res.data.id
							this.auditStatus = res.data.status
							this.contact = res.data.contact
							this.idCard = res.data.idCard
							this.idCardFront = res.data.idCardFront
							this.idCardBack = res.data.idCardBack
							this.reason = res.data.reason
						}
					}
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background: #F5F7FA;
	}

	.page-container {
		min-height: 100vh;
		position: relative;
	}

	/* 顶部渐变背景 */
	.header-bg {
		height: 300rpx;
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
		margin-bottom: 12rpx;
		letter-spacing: 2rpx;
	}

	.page-subtitle {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.85);
		font-weight: 400;
		line-height: 1.5;
		margin-bottom: 20rpx;
	}

	/* 状态标签 */
	.status-badge {
		display: inline-flex;
		align-items: center;
		padding: 8rpx 24rpx;
		border-radius: 24rpx;
		font-size: 24rpx;
		font-weight: 600;
	}

	.status-default {
		background: rgba(45, 143, 254, 0.2);
		color: #ffffff;
	}

	.status-pending {
		background: rgba(255, 149, 0, 0.2);
		color: #ffffff;
	}

	.status-success {
		background: rgba(82, 196, 26, 0.2);
		color: #ffffff;
	}

	/* 拒绝提示 */
	.reject-alert {
		margin: -40rpx 30rpx 0;
		position: relative;
		z-index: 10;
		background: #FFF2F0;
		border: 1rpx solid #FFCCC7;
		border-radius: 20rpx;
		padding: 24rpx 30rpx;
		display: flex;
		align-items: flex-start;
		gap: 16rpx;
	}

	.alert-icon {
		flex-shrink: 0;
		margin-top: 4rpx;
	}

	.alert-content {
		display: flex;
		flex-direction: column;
		gap: 8rpx;
	}

	.alert-title {
		font-size: 28rpx;
		font-weight: 600;
		color: #FF4D4F;
	}

	.alert-desc {
		font-size: 26rpx;
		color: #FF7875;
		line-height: 1.5;
	}

	/* 内容区域 */
	.content-wrapper {
		padding: 0 30rpx;
		margin-top: 24rpx;
		position: relative;
		z-index: 2;
	}

	/* 表单卡片 */
	.form-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 24rpx;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.card-header {
		display: flex;
		align-items: center;
		flex-wrap: wrap;
		margin-bottom: 24rpx;
		gap: 8rpx 0;
	}

	.header-icon {
		width: 48rpx;
		height: 48rpx;
		border-radius: 12rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 12rpx;
	}

	.header-icon.blue {
		background: rgba(45, 143, 254, 0.1);
	}

	.header-icon.orange {
		background: rgba(255, 149, 0, 0.1);
	}

	.card-title {
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
		margin-right: 12rpx;
	}

	.card-subtitle {
		font-size: 24rpx;
		color: #999999;
		width: 100%;
		margin-left: 60rpx;
		margin-top: 4rpx;
	}

	/* 表单列表 */
	.form-list {
		display: flex;
		flex-direction: column;
	}

	.form-item {
		padding: 20rpx 0;
	}

	.item-label {
		display: flex;
		align-items: center;
		margin-bottom: 16rpx;
	}

	.item-label .required {
		color: #FF4D4F;
		font-size: 28rpx;
		margin-right: 4rpx;
	}

	.item-label text:last-child {
		font-size: 28rpx;
		color: #333333;
		font-weight: 500;
	}

	::v-deep .u-input {
		background: #F8F9FC;
		border-radius: 16rpx !important;
		padding: 24rpx 28rpx !important;
	}

	::v-deep .u-input__content__field-wrapper__field {
		color: #1a1a2e;
		font-size: 30rpx;
	}

	::v-deep .u-input--disabled {
		background: #F0F2F5 !important;
		opacity: 0.7;
	}

	.form-divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F0F0 20%, #F0F0F0 80%, transparent 100%);
	}

	/* 上传区域 */
	.upload-section {
		margin-bottom: 30rpx;
	}

	.upload-section:last-child {
		margin-bottom: 0;
	}

	.upload-label {
		display: flex;
		align-items: center;
		margin-bottom: 16rpx;
	}

	.upload-label .required {
		color: #FF4D4F;
		font-size: 28rpx;
		margin-right: 4rpx;
	}

	.upload-label text:last-child {
		font-size: 28rpx;
		color: #333333;
		font-weight: 500;
	}

	/* 未上传状态 */
	.upload-area {
		width: 100%;
		height: 280rpx;
		background: linear-gradient(135deg, #F0F7FF 0%, #E8F1FF 100%);
		border: 2rpx dashed #2D8FFE;
		border-radius: 20rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		gap: 16rpx;
		transition: all 0.2s;
	}

	.upload-area:active {
		background: linear-gradient(135deg, #E6F0FF 0%, #DCE8FF 100%);
		transform: scale(0.98);
	}

	.upload-icon {
		width: 88rpx;
		height: 88rpx;
		background: rgba(45, 143, 254, 0.1);
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.upload-text {
		font-size: 28rpx;
		color: #2D8FFE;
		font-weight: 500;
	}

	.upload-hint {
		font-size: 24rpx;
		color: #999999;
	}

	/* 已上传预览 */
	.upload-preview {
		width: 100%;
		height: 280rpx;
		border-radius: 20rpx;
		overflow: hidden;
		position: relative;
		box-shadow: 0 4rpx 20rpx rgba(0, 0, 0, 0.1);
	}

	.upload-preview image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.delete-btn {
		position: absolute;
		top: 12rpx;
		right: 12rpx;
		z-index: 4;
	}

	.preview-overlay {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: rgba(0, 0, 0, 0.3);
		display: flex;
		align-items: center;
		justify-content: center;
		opacity: 0;
		pointer-events: none;
		transition: opacity 0.3s;
	}

	.upload-preview:active .preview-overlay {
		opacity: 1;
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
		background: rgba(255, 255, 255, 0.98);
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
