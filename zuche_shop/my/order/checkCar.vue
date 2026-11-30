<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<view class="header-content">
				<view class="page-title">{{typeText}}验车单</view>
				<view class="page-subtitle">请填写车辆状况信息</view>
			</view>
		</view>

		<!-- 内容区域 -->
		<view class="content-area">
			<!-- 基本信息卡片 -->
			<view class="info-card">
				<view class="card-header">
					<view class="header-icon blue">
						<u-icon name="car-fill" color="#2D8FFE" size="32rpx"></u-icon>
					</view>
					<text class="header-title">{{typeText}}信息</text>
				</view>

				<view class="info-list">
					<view class="info-row">
						<view class="info-label">
							<view class="label-dot blue"></view>
							<text>{{typeText}}里程</text>
						</view>
						<view class="info-value input-value">
							<u--input inputAlign="right" :placeholder="'请填写'+typeText+'里程'" border="none"
								v-model="mileage" fontSize="13" type="number" placeholderClass="inputPlaceholderClass">
							</u--input>
							<text class="value-unit">km</text>
						</view>
					</view>

					<view class="info-divider"></view>

					<view class="info-row">
						<view class="info-label">
							<view class="label-dot blue"></view>
							<text>{{typeText}}油(电)量</text>
						</view>
						<view class="info-value input-value">
							<u--input inputAlign="right" type="number" :placeholder="'请填写'+typeText+'油(电)量'"
								border="none" v-model="oilNum" placeholderClass="inputPlaceholderClass" fontSize="13">
							</u--input>
						</view>
					</view>

					<view class="info-divider"></view>

					<view class="info-row" @click="showPicker = true">
						<view class="info-label">
							<view class="label-dot blue"></view>
							<text>实际{{typeText}}时间</text>
						</view>
						<view class="info-value time-picker">
							<text :class="actualTime ? 'time-text' : 'time-placeholder'">
								{{actualTime ? actualTime : '请选择实际'+typeText+'时间'}}
							</text>
							<u-icon name="arrow-right" color="#CCCCCC" size="13"></u-icon>
						</view>
					</view>
				</view>
			</view>

			<!-- 油表图片 -->
			<view class="image-card">
				<view class="card-header">
					<view class="header-icon orange">
						<u-icon name="photo" color="#FF9500" size="32rpx"></u-icon>
					</view>
					<text class="header-title">车辆油(电)表正面图</text>
					<text class="image-count" v-if="carInfoImg.length > 0">{{carInfoImg.length}}张</text>
				</view>
				<view class="image-grid">
					<view class="image-item" v-for="(item, index) in carInfoImg" :key="index">
						<image :src="item" mode="aspectFill" class="grid-image"></image>
						<view class="delete-btn" @click.stop="delImage('carInfoImg', index)">
							<u-icon name="close-circle-fill" color="#FF4D4F" size="36rpx"></u-icon>
						</view>
					</view>
					<view class="image-item upload-item" @click="addImage('carInfoImg')" v-if="carInfoImg.length <= 11">
						<u-icon name="camera" color="#CCCCCC" size="48rpx"></u-icon>
						<text class="upload-text">添加图片</text>
					</view>
				</view>
			</view>

			<!-- 验车图片 -->
			<view class="image-card">
				<view class="card-header">
					<view class="header-icon green">
						<u-icon name="camera-fill" color="#52C41A" size="32rpx"></u-icon>
					</view>
					<text class="header-title">验车图</text>
					<text class="image-count" v-if="verifyImg.length > 0">{{verifyImg.length}}张</text>
				</view>
				<view class="image-grid">
					<view class="image-item" v-for="(item, index) in verifyImg" :key="index">
						<image :src="item" mode="aspectFill" class="grid-image"></image>
						<view class="delete-btn" @click.stop="delImage('verifyImg', index)">
							<u-icon name="close-circle-fill" color="#FF4D4F" size="36rpx"></u-icon>
						</view>
					</view>
					<view class="image-item upload-item" @click="addImage('verifyImg')" v-if="verifyImg.length <= 11">
						<u-icon name="camera" color="#CCCCCC" size="48rpx"></u-icon>
						<text class="upload-text">添加图片</text>
					</view>
				</view>
			</view>
		</view>

		<!-- 确认按钮 -->
		<view class="btn-footer">
			<view class="btn-box" @click="submitVerifySheet">确认提交</view>
		</view>

		<view class="bottom-safe"></view>

		<u-datetime-picker :show="showPicker" ref="datetimePicker" v-model="value1" mode="datetime"
			@cancel="cancelPicker" @confirm="confirmPicker" :title="'实际'+typeText+'时间'" :formatter="formatter">
		</u-datetime-picker>
	</view>
</template>

<script>
	import configdata from '@/common/config.js';
	export default {
		data() {
			return {
				dian: '',
				time: '',
				showPicker: false,
				value1: Number(new Date()),
				titlePicker: '取车时间',
				carInfoImg: [], //车辆详情图
				verifyImg: [], //	验车图
				type: 1, //验车单类型 1取车验车单 2还车验车单
				typeText: '',
				oilNum: '', //	油(电)量
				mileage: '', //	里程
				predeterminedTime: '', //	预定时间
				actualTime: '', //	实际时间
				orderInfo: {},
				orderId: ''
			};
		},
		onLoad(option) {
			if (option.type) {
				this.type = option.type == '取车' ? 1 : 2
				this.typeText = option.type
			}
			if (option.orderId) {
				this.orderId = option.orderId
				this.getOrderDetail()
			}
		},
		onReady() {
			// 微信小程序需要用此写法
			this.$refs.datetimePicker.setFormatter(this.formatter)
		},
		methods: {
			submitVerifySheet() {
				if (!this.mileage) {
					uni.showToast({
						title: '请填写' + this.typeText + '里程',
						icon: 'none'
					})
					return
				}
				if (!this.oilNum) {
					uni.showToast({
						title: '请填写' + this.typeText + '油(电)量',
						icon: 'none'
					})
					return
				}
				if (!this.actualTime) {
					uni.showToast({
						title: '请选择实际' + this.typeText + '时间',
						icon: 'none'
					})
					return
				}
				if (this.carInfoImg.length == 0) {
					uni.showToast({
						title: '请上传车辆油（表）正面图',
						icon: 'none'
					})
					return
				}
				if (this.verifyImg.length == 0) {
					uni.showToast({
						title: '请上传验车图',
						icon: 'none'
					})
					return
				}
				if (!this.orderInfo || !this.orderInfo.shopId) {
					uni.showToast({ title: '订单信息加载中，请稍后重试', icon: 'none' })
					return
				}
				const carInfoId = this.orderInfo.carInfoId || (this.orderInfo.carInformation && this.orderInfo.carInformation.id)
				if (!carInfoId) {
					uni.showToast({ title: '车辆信息缺失', icon: 'none' })
					return
				}
				if (!this.orderInfo.userId) {
					uni.showToast({ title: '租车用户信息缺失', icon: 'none' })
					return
				}
				const predeterminedTime = this.type == 1 ? this.orderInfo.takeTime : this.orderInfo.backTime
				let data = {
					orderId: Number(this.orderId),
					shopId: this.orderInfo.shopId || uni.getStorageSync('shopId'),
					carInfoId: carInfoId,
					userId: this.orderInfo.userId,
					mileage: parseInt(this.mileage, 10),
					oilNum: parseInt(this.oilNum, 10),
					predeterminedTime: predeterminedTime || undefined,
					actualTime: this.actualTime,
					carInfoImg: this.carInfoImg.join(','),
					verifyImg: this.verifyImg.join(','),
					type: this.type
				}
				uni.showLoading({ title: '提交中...' })
				this.$Request.postJson('/app/verifySheet/save', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: '提交成功'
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
				}).catch(() => {
					uni.hideLoading()
				})
			},
			getOrderDetail() {
				this.$Request.postJson('/app/order/info', {
					orderId: this.orderId,
					userId: uni.getStorageSync('userId')
				}).then(res => {
					if (res.code == 0) {
						this.orderInfo = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			delImage(type, index) {
				switch (type) {
					case 'carInfoImg':
						this.carInfoImg.splice(index, 1)
						break;
					case 'verifyImg':
						this.verifyImg.splice(index, 1)
						break;
				}
			},
			addImage(type) {
				let that = this;
				uni.chooseImage({
					count: 9,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.uploadFile({ // 上传接口
								url: that.config('UPLOADHOST') + '/file/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									let url = JSON.parse(uploadFileRes.data);
									if (url.code == 0) {
										switch (type) {
											case 'carInfoImg':
												that.carInfoImg.push(url.data.path)
												break;
											case 'verifyImg':
												that.verifyImg.push(url.data.path)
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
					}
				})
			},
			confirmPicker(e) {
				this.actualTime = this.convertDateStringToTimestamp(e.value)
				this.showPicker = false
			},
			// 时间戳转日期+时分
			convertDateStringToTimestamp(dateString) {
				var time = new Date(dateString);
				var y = time.getFullYear();
				var M = (time.getMonth() + 1) < 10 ? '0' + (time.getMonth() + 1) : (time.getMonth() + 1);
				var d = time.getDate() < 10 ? '0' + time.getDate() : time.getDate()
				var h = time.getHours() < 10 ? '0' + time.getHours() : time.getHours();
				var m = time.getMinutes() < 10 ? '0' + time.getMinutes() : time.getMinutes();
				var s = time.getSeconds() < 10 ? '0' + time.getSeconds() : time.getSeconds();
				return y + '-' + M + '-' + d + ' ' + h + ':' + m + ':' + s
			},
			cancelPicker() {
				this.showPicker = false
			},
			formatter(type, value) {
				if (type === 'year') {
					return `${value}年`
				}
				if (type === 'month') {
					return `${value}月`
				}
				if (type === 'day') {
					return `${value}日`
				}
				if (type === 'hour') {
					return `${value}时`
				}
				if (type === 'minute') {
					return `${value}分`
				}
				return value
			},
			config: function(name) {
				var info = null;
				if (name) {
					var name2 = name.split("."); //字符分割
					if (name2.length > 1) {
						info = configdata[name2[0]][name2[1]] || null;
					} else {
						info = configdata[name] || null;
					}
					if (info == null) {
						let web_config = cache.get("web_config");
						if (web_config) {
							if (name2.length > 1) {
								info = web_config[name2[0]][name2[1]] || null;
							} else {
								info = web_config[name] || null;
							}
						}
					}
				}
				return info;
			},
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
		padding-bottom: 160rpx;
	}

	/* 顶部渐变背景 */
	.header-bg {
		height: 240rpx;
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
		width: 220rpx;
		height: 220rpx;
		background: rgba(255, 255, 255, 0.06);
		border-radius: 50%;
	}

	.header-bg::after {
		content: '';
		position: absolute;
		bottom: 30rpx;
		left: -50rpx;
		width: 160rpx;
		height: 160rpx;
		background: rgba(255, 255, 255, 0.04);
		border-radius: 50%;
	}

	.header-content {
		padding: 50rpx 40rpx 30rpx;
		position: relative;
		z-index: 1;
	}

	.page-title {
		font-size: 44rpx;
		font-weight: 700;
		color: #ffffff;
		margin-bottom: 10rpx;
		letter-spacing: 2rpx;
	}

	.page-subtitle {
		font-size: 26rpx;
		color: rgba(255, 255, 255, 0.8);
		font-weight: 400;
	}

	/* 内容区域 */
	.content-area {
		padding: 24rpx 30rpx;
		margin-top: -20rpx;
		position: relative;
		z-index: 10;
	}

	/* 卡片通用样式 */
	.info-card,
	.image-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 24rpx;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.card-header {
		display: flex;
		align-items: center;
		margin-bottom: 24rpx;
	}

	.header-icon {
		width: 56rpx;
		height: 56rpx;
		border-radius: 14rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-right: 16rpx;
	}

	.header-icon.blue {
		background: rgba(45, 143, 254, 0.1);
	}

	.header-icon.orange {
		background: rgba(255, 149, 0, 0.1);
	}

	.header-icon.green {
		background: rgba(82, 196, 26, 0.1);
	}

	.header-title {
		flex: 1;
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	.image-count {
		font-size: 24rpx;
		color: #999999;
		font-weight: 400;
	}

	/* 信息列表 */
	.info-list {
		display: flex;
		flex-direction: column;
	}

	.info-row {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 28rpx 0;
	}

	.info-divider {
		height: 1rpx;
		background: linear-gradient(90deg, transparent 0%, #F0F0F0 20%, #F0F0F0 80%, transparent 100%);
	}

	.info-label {
		display: flex;
		align-items: center;
		gap: 12rpx;
		flex-shrink: 0;
	}

	.label-dot {
		width: 8rpx;
		height: 8rpx;
		border-radius: 50%;
	}

	.label-dot.blue {
		background: #2D8FFE;
	}

	.info-label text {
		font-size: 28rpx;
		color: #666666;
	}

	.info-value {
		display: flex;
		align-items: center;
		justify-content: flex-end;
		flex: 1;
		margin-left: 20rpx;
	}

	.input-value {
		align-items: baseline;
		gap: 4rpx;
	}

	.value-unit {
		font-size: 24rpx;
		color: #999999;
		font-weight: 400;
		flex-shrink: 0;
	}

	.time-picker {
		gap: 8rpx;
	}

	.time-text {
		font-size: 26rpx;
		color: #333333;
		font-weight: 500;
	}

	.time-placeholder {
		font-size: 26rpx;
		color: #999999;
	}

	.inputPlaceholderClass {
		color: #999999 !important;
		font-size: 26rpx;
	}

	/* 图片网格 */
	.image-grid {
		display: flex;
		flex-wrap: wrap;
		gap: 16rpx;
	}

	.image-item {
		width: calc(33.333% - 11rpx);
		height: 200rpx;
		border-radius: 16rpx;
		overflow: hidden;
		position: relative;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.06);
	}

	.grid-image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.delete-btn {
		position: absolute;
		top: -6rpx;
		right: -6rpx;
		z-index: 2;
	}

	.upload-item {
		background: #F5F7FA;
		border: 2rpx dashed #DDDDDD;
		box-shadow: none;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		gap: 8rpx;
	}

	.upload-text {
		font-size: 22rpx;
		color: #999999;
	}

	/* 底部按钮 */
	.btn-footer {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		padding: 20rpx 30rpx;
		padding-bottom: calc(20rpx + env(safe-area-inset-bottom));
		background: #ffffff;
		box-shadow: 0 -4rpx 24rpx rgba(0, 0, 0, 0.06);
		z-index: 100;
	}

	.btn-box {
		height: 96rpx;
		background: linear-gradient(135deg, #2D8FFE 0%, #1A7AE8 100%);
		border-radius: 48rpx;
		color: #FFFFFF;
		font-size: 32rpx;
		font-weight: 600;
		display: flex;
		align-items: center;
		justify-content: center;
		letter-spacing: 2rpx;
	}

	.bottom-safe {
		height: 40rpx;
	}
</style>
