<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<view class="header-content">
				<view class="page-title">商家招募</view>
				<view class="page-subtitle">提交门店基础信息和资质材料，审核通过后即可开展租车服务</view>
			<view class="status-badge" :class="statusClass" v-if="!showRejectAlert">
				<u-icon :name="statusIcon" :color="statusColor" size="24rpx" style="margin-right: 8rpx;"></u-icon>
				<text>{{ statusText }}</text>
			</view>
			</view>
		</view>

		<!-- 拒绝原因提示 -->
		<view class="reject-alert" v-if="showRejectAlert">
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
			<!-- 门店资料卡片 -->
			<view class="form-card">
				<view class="card-header">
					<view class="header-icon blue">
						<u-icon name="home-fill" color="#2D8FFE" size="28rpx"></u-icon>
					</view>
					<text class="card-title">门店资料</text>
					<text class="card-subtitle">请完整填写门店经营信息和服务能力</text>
				</view>

				<view class="form-list">
					<!-- 店铺名称 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>店铺名称</text>
						</view>
						<u-input 
							placeholder="请填写店铺名称" 
							border="none" 
							fontSize="28rpx" 
							color="#333333" 
							v-model="shopName"
							:disabled="isDisabled" 
							disabledColor="#F5F7FA"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<!-- 联系方式 -->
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
							:disabled="isDisabled" 
							disabledColor="#F5F7FA" 
							v-model="phone"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<!-- 法人姓名 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>法人姓名</text>
						</view>
						<u-input 
							placeholder="请填写法人姓名" 
							border="none" 
							fontSize="28rpx" 
							color="#333333" 
							type="text"
							:disabled="isDisabled" 
							disabledColor="#F5F7FA"
							v-model="userName"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<!-- 店铺地址 -->
					<view class="form-item form-item-arrow" @click="!isDisabled ? shooseShopAddress() : ''">
						<view class="item-label">
							<text class="required">*</text>
							<text>店铺地址</text>
						</view>
						<view class="item-value" :class="{'placeholder': !shopAddress}">
							<text class="text-cut">{{shopAddress || '请选择店铺地址'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 注册时间 -->
					<view class="form-item form-item-arrow" @click="!isDisabled ? showRegistrationTime = true : ''">
						<view class="item-label">
							<text class="required">*</text>
							<text>注册时间</text>
						</view>
						<view class="item-value" :class="{'placeholder': !registrationTime}">
							<text>{{registrationTime || '请选择注册时间'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 注册资金 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>注册资金</text>
						</view>
						<view class="input-with-unit">
							<u-input 
								placeholder="请填写金额" 
								border="none" 
								fontSize="28rpx" 
								color="#333333" 
								type="digit"
								:disabled="isDisabled" 
								disabledColor="#F5F7FA"
								v-model="capital"
							></u-input>
							<text class="unit">万</text>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 基础服务费 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>基础服务费</text>
						</view>
						<view class="input-with-unit">
							<u-input 
								placeholder="请填写金额" 
								border="none" 
								fontSize="28rpx" 
								color="#333333" 
								type="digit"
								:disabled="isDisabled" 
								disabledColor="#F5F7FA"
								v-model="serviceChargePrice"
							></u-input>
							<text class="unit">元</text>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 营业时间 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>营业时间</text>
						</view>
						<view class="time-range">
							<view class="time-box" :class="{'active': startTime}" @click="!isDisabled ? showDatetimePicker('开始时间') : ''">
								<text>{{startTime || '开始'}}</text>
							</view>
							<text class="time-separator">至</text>
							<view class="time-box" :class="{'active': endTime}" @click="!isDisabled ? showDatetimePicker('结束时间') : ''">
								<text>{{endTime || '结束'}}</text>
							</view>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 标签 -->
					<view class="form-item form-item-tags" v-for="(item, index) in tagsList" :key="index">
						<view class="item-label">
						<text>标签</text>
						<view class="tag-actions">
							<view class="tag-btn add" :class="{'is-disabled': !canAddTag(index)}" @click="canAddTag(index) && addTagItem()" v-if="index == tagsList.length - 1 && !isDisabled">
								<u-icon name="plus" color="#2D8FFE" size="20rpx" style="margin-right: 4rpx;"></u-icon>
								添加
							</view>
								<view class="tag-btn del" @click="delTagItem(index)" v-else-if="index != tagsList.length - 1 && !isDisabled">
									<u-icon name="minus" color="#FF4D4F" size="20rpx" style="margin-right: 4rpx;"></u-icon>
									删除
								</view>
							</view>
						</view>
						<u-input 
							placeholder="请填写标签内容，如：免押金、新车等" 
							border="none" 
							fontSize="28rpx" 
							color="#333333" 
							type="text"
							v-model="tagsList[index]" 
							:disabled="isDisabled" 
							disabledColor="#F5F7FA"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<!-- 上门送取 -->
					<view class="form-item form-item-radio">
						<view class="item-label">
							<text class="required">*</text>
							<text>上门送取</text>
						</view>
						<u-radio-group placement="row" v-model="called" @change="changeRadio" :disabled="isDisabled">
							<u-radio label="支持" :name="1" activeColor="#2D8FFE"></u-radio>
							<u-radio label="不支持" :name="2" activeColor="#2D8FFE" style="margin-left: 40rpx;"></u-radio>
						</u-radio-group>
					</view>

					<view class="form-divider"></view>

					<!-- 异地还车 -->
					<view class="form-item form-item-radio">
						<view class="item-label">
							<text class="required">*</text>
							<text>异地还车</text>
						</view>
						<u-radio-group placement="row" v-model="isBack" @change="changeRadioIsBack" :disabled="isDisabled">
							<u-radio label="支持" :name="1" activeColor="#2D8FFE"></u-radio>
							<u-radio label="不支持" :name="2" activeColor="#2D8FFE" style="margin-left: 40rpx;"></u-radio>
						</u-radio-group>
					</view>
				</view>
			</view>

			<!-- 资质材料卡片 -->
			<view class="form-card">
				<view class="card-header">
					<view class="header-icon orange">
						<u-icon name="photo-fill" color="#FF9500" size="28rpx"></u-icon>
					</view>
					<text class="card-title">资质材料</text>
					<text class="card-subtitle">上传封面图与营业执照，确保画面清晰完整</text>
				</view>

				<!-- 封面图 -->
				<view class="upload-section">
					<view class="upload-label">
						<text class="required">*</text>
						<text>店铺封面图</text>
					</view>
					<view class="upload-area" @click="!isDisabled ? upImg(0) : ''" v-if="!shopImg">
						<view class="upload-main">
							<view class="upload-icon">
								<u-icon name="camera-fill" color="#2D8FFE" size="48rpx"></u-icon>
							</view>
							<text class="upload-text">点击上传封面图</text>
						</view>
						<text class="upload-hint">建议尺寸 750×400</text>
					</view>
					<view class="upload-preview" v-else>
						<image :src="shopImg" mode="aspectFill" @click="!isDisabled ? upImg(0) : ''"></image>
						<view class="delete-btn" v-if="!isDisabled" @click.stop="delImg(0)">
							<u-icon name="close-circle-fill" color="#FF4D4F" size="40rpx"></u-icon>
						</view>
						<view class="preview-overlay">
							<u-icon name="eye-fill" color="#ffffff" size="32rpx"></u-icon>
						</view>
					</view>
				</view>

				<!-- 营业执照正面 -->
				<view class="upload-section">
					<view class="upload-label">
						<text class="required">*</text>
						<text>营业执照正面</text>
					</view>
					<view class="upload-area" @click="!isDisabled ? upImg(1) : ''" v-if="!licenseFront">
						<view class="upload-main">
							<view class="upload-icon">
								<u-icon name="camera-fill" color="#2D8FFE" size="48rpx"></u-icon>
							</view>
							<text class="upload-text">点击上传营业执照正面</text>
						</view>
						<text class="upload-hint">确保文字清晰可见</text>
					</view>
					<view class="upload-preview" v-else>
						<image :src="licenseFront" mode="aspectFill" @click="!isDisabled ? upImg(1) : ''"></image>
						<view class="delete-btn" v-if="!isDisabled" @click.stop="delImg(1)">
							<u-icon name="close-circle-fill" color="#FF4D4F" size="40rpx"></u-icon>
						</view>
						<view class="preview-overlay">
							<u-icon name="eye-fill" color="#ffffff" size="32rpx"></u-icon>
						</view>
					</view>
				</view>

				<!-- 营业执照背面 -->
				<view class="upload-section">
					<view class="upload-label">
						<text class="required">*</text>
						<text>营业执照反面</text>
					</view>
					<view class="upload-area" @click="!isDisabled ? upImg(2) : ''" v-if="!licenseBack">
						<view class="upload-main">
							<view class="upload-icon">
								<u-icon name="camera-fill" color="#2D8FFE" size="48rpx"></u-icon>
							</view>
							<text class="upload-text">点击上传营业执照反面</text>
						</view>
						<text class="upload-hint">确保文字清晰可见</text>
					</view>
					<view class="upload-preview" v-else>
						<image :src="licenseBack" mode="aspectFill" @click="!isDisabled ? upImg(2) : ''"></image>
						<view class="delete-btn" v-if="!isDisabled" @click.stop="delImg(2)">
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
		<view class="fixed-footer" v-if="!isDisabled">
			<view class="submit-btn" @click="userAuthenticationSave">
				<text>提交审核</text>
			</view>
		</view>

		<!-- 时间选择器 -->
		<u-datetime-picker 
			:show="showRegistrationTime" 
			mode="date" 
			title="注册时间" 
			ref="datetimePicker"
			@cancel="showRegistrationTime = false" 
			:formatter="formatter" 
			@confirm="confirmRegistrationTime"
			:minDate="633841357000"
		></u-datetime-picker>

		<u-datetime-picker 
			:show="showDatetime" 
			mode="time" 
			:title="titleText" 
			ref="datetimePicker"
			@cancel="showDatetime = false" 
			:formatter="formatter" 
			@confirm="confirmTime"
		></u-datetime-picker>
	</view>
</template>

<script>
	import config from '@/common/config.js';
	export default {
		data() {
			return {
				phone: '',
				reason: '',
				auditStatus: '',
				shopName: "",
				userName: "",
				capital: null,
				called: 1,
				registrationTime: "",
				businessHours: "",
				licenseFront: "",
				licenseBack: "",
				shopImg: "",
				showRegistrationTime: false,
				shopAddressInfo: {},
				value1: Number(new Date()),
				showDatetime: false,
				titleText: "取车时间",
				startTime: "",
				endTime: "",
				value: 1,
				id: '',
				contract: '',
				shopAddress: '',
				serviceChargePrice: null,
				imageValue: [],
				tagsList: [''],
				isBack: 1
			};
		},
		computed: {
			isDisabled() {
				return this.auditStatus == 2 || this.auditStatus == 4;
			},
			showRejectAlert() {
				return this.auditStatus == 3 && !!this.reason
			},
			statusText() {
				if (this.auditStatus == 2 || this.auditStatus == 4) return '审核通过';
				if (this.auditStatus == 1) return '审核中';
				if (this.auditStatus == 3) return '审核未通过';
				return '待提交';
			},
			statusClass() {
				if (this.auditStatus == 2 || this.auditStatus == 4) return 'status-success';
				if (this.auditStatus == 1) return 'status-pending';
				if (this.auditStatus == 3) return 'status-rejected';
				return 'status-default';
			},
			statusIcon() {
				if (this.auditStatus == 2 || this.auditStatus == 4) return 'checkmark-circle-fill';
				if (this.auditStatus == 1) return 'clock-fill';
				if (this.auditStatus == 3) return 'error-circle-fill';
				return 'edit-pen-fill';
			},
			statusColor() {
				if (this.auditStatus == 2 || this.auditStatus == 4) return '#52C41A';
				if (this.auditStatus == 1) return '#FF9500';
				if (this.auditStatus == 3) return '#FF4D4F';
				return '#2D8FFE';
			}
		},
		onLoad() {
			this.getShopInfo()
		},
		onReady() {
			this.$refs.datetimePicker.setFormatter(this.formatter)
		},
		methods: {
			canAddTag(index) {
				const currentTag = this.tagsList[index]
				return typeof currentTag === 'string' && currentTag.trim() !== ''
			},
			addTagItem() {
				const lastIndex = this.tagsList.length - 1
				if (!this.canAddTag(lastIndex)) {
					return
				}
				this.tagsList.push('')
			},
			delTagItem(index) {
				this.tagsList.splice(index, 1);
			},
			changeRadio(e) {
				this.called = e
			},
			changeRadioIsBack(e) {
				this.isBack = e
			},
			confirmTime(e) {
				if (this.titleText == "开始时间") {
					this.startTime = e.value
				} else {
					this.endTime = e.value
				}
				this.showDatetime = false
			},
			confirmRegistrationTime(e) {
				this.convertDateStringToTimestamp(e.value)
				this.showRegistrationTime = false
			},
			convertDateStringToTimestamp(dateString) {
				var time = new Date(dateString);
				var y = time.getFullYear();
				var M = time.getMonth() < 10 ? '0' + (time.getMonth() + 1) : time.getMonth() + 1;
				var d = time.getDate() < 10 ? '0' + time.getDate() : time.getDate()
				this.registrationTime = y + '-' + M + '-' + d
			},
			showDatetimePicker(type) {
				this.titleText = type
				this.showDatetime = true
			},
			shooseShopAddress() {
				let that = this;
				uni.chooseLocation({
					success: function(res) {
						that.reverseGeocode(res.latitude, res.longitude)
					}
				});
			},
			reverseGeocode(latitude, longitude) {
				let that = this;
				this.$Request.get('/app/map/reverseGeocode', {
					lat: latitude,
					lng: longitude
				}).then(res => {
					if (res.code == 0) {
						this.shopAddressInfo = res.data
						that.shopAddressInfo.lat = latitude
						that.shopAddressInfo.lng = longitude
						this.shopAddress = this.shopAddressInfo.province + this.shopAddressInfo.city + this.shopAddressInfo.district + this.shopAddressInfo.address
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			delImg(type) {
				if (type == 0) {
					this.shopImg = ''
				} else if (type == 1) {
					this.licenseFront = ''
				} else if (type == 2) {
					this.licenseBack = ''
				}
			},
			userAuthenticationSave() {
				if (!this.shopName) {
					uni.showToast({ title: '请填写店铺名称', icon: 'none' });
					return false;
				}
				if (!this.phone) {
					uni.showToast({ title: '请填写联系方式', icon: 'none' });
					return false;
				}
				if (this.phone && !/^1[3-9]\d{9}$/.test(this.phone)) {
					uni.showToast({ title: '联系方式格式不正确', icon: 'none' });
					return false;
				}
				if (!this.userName) {
					uni.showToast({ title: '请填写法人姓名', icon: 'none' });
					return false;
				}
				if (Object.keys(this.shopAddressInfo).length == 0) {
					uni.showToast({ title: '请选择店铺地址', icon: 'none' });
					return false;
				}
				if (!this.registrationTime) {
					uni.showToast({ title: '请选择注册时间', icon: 'none' });
					return false;
				}
				if (!this.capital) {
					uni.showToast({ title: '请填写注册资金', icon: 'none' });
					return false;
				}
				if (!this.serviceChargePrice || this.serviceChargePrice <= 0) {
					uni.showToast({ title: '请填写基础服务费', icon: 'none' });
					return false;
				}
				if (!this.startTime || !this.endTime) {
					uni.showToast({ title: '请选择营业时间', icon: 'none' });
					return false;
				}
				if (!this.called) {
					uni.showToast({ title: '请选择是否支持上门送取', icon: 'none' });
					return false;
				}
				if (!this.isBack) {
					uni.showToast({ title: '请选择是否支持异地还车', icon: 'none' });
					return false;
				}
				if (!this.shopImg) {
					uni.showToast({ title: '请上传封面图', icon: 'none' });
					return false;
				}
				if (!this.licenseFront) {
					uni.showToast({ title: '请上传营业执照正面', icon: 'none' });
					return false;
				}
				if (!this.licenseBack) {
					uni.showToast({ title: '请上传营业执照反面', icon: 'none' });
					return false;
				}
				let tags = this.tagsList.filter(item => item && item.trim() !== '').join(',');
				let data = {
					phone: this.phone,
					shopName: this.shopName,
					shopAddress: this.shopAddress,
					userId: uni.getStorageSync('userId'),
					userName: this.userName,
					capital: this.capital,
					registrationTime: this.registrationTime + ' 00:00:00',
					businessHours: this.startTime + '-' + this.endTime,
					licenseFront: this.licenseFront,
					licenseBack: this.licenseBack,
					shopImg: this.shopImg,
					province: this.shopAddressInfo.province,
					city: this.shopAddressInfo.city,
					district: this.shopAddressInfo.district,
					lng: this.shopAddressInfo.lng,
					lat: this.shopAddressInfo.lat,
					called: this.called,
					tags: tags,
					serviceChargePrice: this.serviceChargePrice,
					isTake: this.called,
					isBack: this.isBack
				}
				let url = '';
				if (this.id) {
					url = '/app/shop/update';
					data.id = this.id
				} else {
					url = '/app/shop/save'
				}
				this.$Request.postJson(url, data).then(res => {
					if (res.code == 0) {
						uni.showToast({ title: '提交成功', icon: 'none' })
						setTimeout(() => {
							uni.navigateBack()
						}, 1000)
					} else {
						uni.showToast({ title: res.msg, icon: 'none', duration: 2000 })
					}
				})
			},
			upImg(type) {
				let that = this;
				uni.chooseImage({
					count: 1,
					success(res) {
						uni.showLoading({ title: '上传中...' });
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.uploadFile({
								url: config.UPLOADHOST + '/file/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									let url = JSON.parse(uploadFileRes.data);
									if (url.code == 0) {
										switch (type) {
											case 0: that.shopImg = url.data.path; break;
											case 1: that.licenseFront = url.data.path; break;
											case 2: that.licenseBack = url.data.path; break;
										}
									} else {
										uni.showToast({ title: url.msg, icon: 'none' })
									}
									uni.hideLoading();
								}
							});
						}
					},
					fail() {
						uni.showToast({ title: '上传失败，请重试', icon: 'none' })
					}
				})
			},
			getShopInfo() {
				this.$Request.postJson('/app/shop/info', {
					shopId: uni.getStorageSync('shopId')
				}).then(res => {
					if (res.code == 0) {
						if (res.data.id) {
							this.phone = res.data.phone
							this.id = res.data.id
							this.shopName = res.data.shopName
							this.userName = res.data.userName
							this.capital = res.data.capital
							this.registrationTime = res.data.registrationTime.slice(0, 10)
							this.licenseFront = res.data.licenseFront
							this.licenseBack = res.data.licenseBack
							this.shopImg = res.data.shopImg
							this.called = res.data.called
							this.shopAddressInfo.province = res.data.province
							this.shopAddressInfo.city = res.data.city
							this.shopAddressInfo.district = res.data.district
							this.shopAddressInfo.lng = res.data.lng
							this.shopAddressInfo.lat = res.data.lat
							let businessHours = res.data.businessHours.split('-');
							this.startTime = businessHours[0]
							this.endTime = businessHours[1]
							this.shopAddress = res.data.shopAddress
							this.contract = res.data.contract
							this.tagsList = res.data.tags.split(',')
							this.serviceChargePrice = res.data.serviceChargePrice
							this.auditStatus = res.data.status
							this.reason = res.data.auditDesc
						}
					}
				})
			},
			formatter(type, value) {
				if (type === 'year') return `${value}年`
				if (type === 'month') return `${value}月`
				if (type === 'day') return `${value}日`
				if (type === 'minute') return `${value}分`
				if (type === 'hour') return `${value}时`
				return value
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

	.status-rejected {
		background: rgba(255, 77, 79, 0.2);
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

	/* 输入框 */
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

	/* 带单位的输入框 */
	.input-with-unit {
		display: flex;
		align-items: center;
		background: #F8F9FC;
		border-radius: 16rpx;
		padding-right: 28rpx;
	}

	.input-with-unit ::v-deep .u-input {
		background: transparent !important;
		flex: 1;
	}

	.unit {
		font-size: 28rpx;
		color: #999999;
		font-weight: 500;
		margin-left: 8rpx;
	}

	/* 箭头选择项 */
	.form-item-arrow {
		cursor: pointer;
	}

	.item-value {
		display: flex;
		align-items: center;
		justify-content: space-between;
		background: #F8F9FC;
		border-radius: 16rpx;
		padding: 24rpx 28rpx;
	}

	.item-value text {
		font-size: 28rpx;
		color: #333333;
		flex: 1;
		margin-right: 12rpx;
	}

	.item-value.placeholder text {
		color: #B8B8C8;
	}

	/* 时间范围 */
	.time-range {
		display: flex;
		align-items: center;
		gap: 20rpx;
	}

	.time-box {
		flex: 1;
		height: 80rpx;
		background: #F8F9FC;
		border-radius: 16rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		border: 2rpx solid transparent;
		transition: all 0.2s;
	}

	.time-box text {
		font-size: 28rpx;
		color: #B8B8C8;
	}

	.time-box.active {
		background: rgba(45, 143, 254, 0.06);
		border-color: #2D8FFE;
	}

	.time-box.active text {
		color: #2D8FFE;
		font-weight: 600;
	}

	.time-separator {
		font-size: 28rpx;
		color: #999999;
		font-weight: 500;
	}

	/* 标签操作 */
	.form-item-tags .item-label {
		justify-content: space-between;
	}

	.tag-actions {
		display: flex;
		align-items: center;
		gap: 16rpx;
	}

	.tag-btn {
		display: inline-flex;
		align-items: center;
		font-size: 24rpx;
		font-weight: 500;
		padding: 6rpx 16rpx;
		border-radius: 8rpx;
		transition: all 0.2s ease;
	}

	.tag-btn.add {
		color: #2D8FFE;
		background: rgba(45, 143, 254, 0.1);
	}

	.tag-btn.is-disabled {
		opacity: 0.45;
		pointer-events: none;
	}

	.tag-btn.del {
		color: #FF4D4F;
		background: rgba(255, 77, 79, 0.1);
	}

	/* 单选 */
	.form-item-radio {
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.form-item-radio .item-label {
		margin-bottom: 0;
	}

	::v-deep .u-radio-group--row {
		justify-content: flex-end;
	}

	::v-deep .u-radio__icon-wrap--checked {
		border-color: #2D8FFE !important;
		background-color: #2D8FFE !important;
	}

	/* 分割线 */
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
		gap: 12rpx;
		padding: 0 32rpx;
		transition: all 0.2s;
	}

	.upload-main {
		display: flex;
		align-items: center;
		justify-content: center;
		gap: 16rpx;
		max-width: 100%;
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
		line-height: 1.4;
	}

	.upload-hint {
		width: 100%;
		font-size: 24rpx;
		color: #999999;
		text-align: center;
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

	/* 文字截断 */
	.text-cut {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}
</style>
