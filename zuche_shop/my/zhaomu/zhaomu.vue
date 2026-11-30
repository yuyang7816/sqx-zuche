<template>
	<view class="page-wrap">
		<!-- 审核状态提示 -->
		<view class="status-bar" v-if="reason && auditStatus == 3">
			<u-icon name="error-circle-fill" color="#FF4D4F" size="32rpx" style="margin-right: 10rpx;"></u-icon>
			<text>拒绝理由：{{reason}}</text>
		</view>

		<!-- 基本信息分组 -->
		<view class="form-card">
			<view class="card-title">
				<view class="title-line"></view>
				<text>基本信息</text>
			</view>

			<view class="form-item">
				<view class="item-label required">店铺名称</view>
				<u-input placeholder="请填写店铺名称" border="none" fontSize="28rpx" color="#333333" v-model="shopName"
					:disabled="!canEdit" disabledColor="#FFFFFF"
					placeholder-class="input-placeholder">
				</u-input>
			</view>

			<view class="form-item">
				<view class="item-label required">联系方式</view>
				<u-input placeholder="请填写手机号" border="none" fontSize="28rpx" color="#333333" type="number" maxlength="11"
					:disabled="!canEdit" disabledColor="#FFFFFF"
					v-model="phone" placeholder-class="input-placeholder">
				</u-input>
			</view>

			<view class="form-item">
				<view class="item-label required">法人姓名</view>
				<u-input placeholder="请填写法人真实姓名" border="none" fontSize="28rpx" color="#333333" type="text"
					:disabled="!canEdit" disabledColor="#FFFFFF"
					v-model="userName" placeholder-class="input-placeholder">
				</u-input>
			</view>

			<view class="form-item" @click="canEdit ? shooseShopAddress() : ''">
				<view class="item-label required">店铺地址</view>
				<view class="item-content" :class="{ 'placeholder': Object.keys(shopAddressInfo).length == 0 }">
					<text v-if="Object.keys(shopAddressInfo).length == 0">请选择店铺地址</text>
					<text v-else>{{shopAddressInfo.province || ''}}{{shopAddressInfo.city || ''}}{{shopAddressInfo.district || ''}}{{shopAddress || ''}}</text>
					<u-icon name="arrow-right" color="#C8CED8" size="28rpx"></u-icon>
				</view>
			</view>

			<view class="form-item" @click="canEdit ? showRegistrationTime = true : ''">
				<view class="item-label required">注册时间</view>
				<view class="item-content" :class="{ 'placeholder': !registrationTime }">
					<text>{{registrationTime ? registrationTime : '请选择注册时间'}}</text>
					<u-icon name="arrow-right" color="#C8CED8" size="28rpx"></u-icon>
				</view>
			</view>

			<view class="form-item">
				<view class="item-label required">注册资金(万)</view>
				<u-input placeholder="请填写注册资金" border="none" fontSize="28rpx" color="#333333" type="digit"
					:disabled="!canEdit" disabledColor="#FFFFFF"
					v-model="capital" placeholder-class="input-placeholder">
				</u-input>
			</view>

			<view class="form-item">
				<view class="item-label required">基础服务费</view>
				<u-input placeholder="请填写基础服务费" border="none" fontSize="28rpx" color="#333333" type="digit"
					:disabled="!canEdit" disabledColor="#FFFFFF"
					v-model="serviceChargePrice" placeholder-class="input-placeholder">
				</u-input>
			</view>

			<view class="form-item">
				<view class="item-label required">营业时间</view>
				<view class="time-picker">
					<view class="time-box" :class="{ 'active': startTime }" @click="canEdit ? showDatetimePicker('开始时间') : ''">
						<text>{{startTime || '开始时间'}}</text>
					</view>
					<view class="time-divider">至</view>
					<view class="time-box" :class="{ 'active': endTime }" @click="canEdit ? showDatetimePicker('结束时间') : ''">
						<text>{{endTime || '结束时间'}}</text>
					</view>
				</view>
			</view>
		</view>

		<!-- 服务设置分组 -->
		<view class="form-card">
			<view class="card-title">
				<view class="title-line"></view>
				<text>服务设置</text>
			</view>

			<view class="radio-item">
				<view class="radio-label">上门送取</view>
				<u-radio-group placement="row" v-model="called" @change="changeRadio"
					:disabled="!canEdit">
					<u-radio label="支持" :name="1" activeColor="#2D8FFE"></u-radio>
					<u-radio label="不支持" :name="2" style="margin-left: 40rpx;" activeColor="#2D8FFE"></u-radio>
				</u-radio-group>
			</view>

			<view class="radio-item">
				<view class="radio-label">异地还车</view>
				<u-radio-group placement="row" v-model="isBack" @change="changeRadioIsBack"
					:disabled="!canEdit">
					<u-radio label="支持" :name="1" activeColor="#2D8FFE"></u-radio>
					<u-radio label="不支持" :name="2" style="margin-left: 40rpx;" activeColor="#2D8FFE"></u-radio>
				</u-radio-group>
			</view>
		</view>

		<!-- 标签分组 -->
		<view class="form-card">
			<view class="card-title">
				<view class="title-line"></view>
				<text>店铺标签</text>
			</view>

			<view class="tag-list">
				<view class="tag-item" v-for="(item, index) in tagsList" :key="index">
					<view class="tag-input-wrap">
						<u-input placeholder="请输入标签内容" border="none" fontSize="28rpx" color="#333333" type="text"
							v-model="tagsList[index]" :disabled="!canEdit"
							disabledColor="#FFFFFF" placeholder-class="input-placeholder">
						</u-input>
					</view>
					<view class="tag-action" v-if="canEdit">
						<view class="tag-btn add" @click="addTagItem()" v-if="index == tagsList.length - 1">
							<u-icon name="plus" color="#2D8FFE" size="24rpx"></u-icon>
						</view>
						<view class="tag-btn del" @click="delTagItem(index)" v-else>
							<u-icon name="minus" color="#FF4D4F" size="24rpx"></u-icon>
						</view>
					</view>
				</view>
			</view>
		</view>

		<!-- 资质认证分组 -->
		<view class="form-card">
			<view class="card-title">
				<view class="title-line"></view>
				<text>资质认证</text>
			</view>

			<!-- 封面图 -->
			<view class="upload-section">
				<view class="upload-label required">店铺封面图</view>
				<view class="upload-wrap" @click="canEdit ? upImg(0) : ''" v-if="!shopImg">
					<u-icon name="photo" color="#C8CED8" size="56rpx"></u-icon>
					<text class="upload-text">点击上传封面图</text>
					<text class="upload-tip">建议尺寸 750×400</text>
				</view>
				<view class="upload-preview" v-else>
					<image :src="shopImg" mode="aspectFill" @click="canEdit ? upImg(0) : ''"></image>
					<view class="upload-del" v-if="canEdit" @click.stop="delImg(0)">
						<u-icon name="close-circle-fill" color="#FF4D4F" size="40rpx"></u-icon>
					</view>
				</view>
			</view>

			<!-- 营业执照正面 -->
			<view class="upload-section">
				<view class="upload-label required">营业执照正面</view>
				<view class="upload-wrap" @click="canEdit ? upImg(1) : ''" v-if="!licenseFront">
					<u-icon name="photo" color="#C8CED8" size="56rpx"></u-icon>
					<text class="upload-text">点击上传营业执照正面</text>
					<text class="upload-tip">证件需清晰完整</text>
				</view>
				<view class="upload-preview" v-else>
					<image :src="licenseFront" mode="aspectFill" @click="canEdit ? upImg(1) : ''"></image>
					<view class="upload-del" v-if="canEdit" @click.stop="delImg(1)">
						<u-icon name="close-circle-fill" color="#FF4D4F" size="40rpx"></u-icon>
					</view>
				</view>
			</view>

			<!-- 营业执照背面 -->
			<view class="upload-section">
				<view class="upload-label required">营业执照背面</view>
				<view class="upload-wrap" @click="canEdit ? upImg(2) : ''" v-if="!licenseBack">
					<u-icon name="photo" color="#C8CED8" size="56rpx"></u-icon>
					<text class="upload-text">点击上传营业执照背面</text>
					<text class="upload-tip">证件需清晰完整</text>
				</view>
				<view class="upload-preview" v-else>
					<image :src="licenseBack" mode="aspectFill" @click="canEdit ? upImg(2) : ''"></image>
					<view class="upload-del" v-if="canEdit" @click.stop="delImg(2)">
						<u-icon name="close-circle-fill" color="#FF4D4F" size="40rpx"></u-icon>
					</view>
				</view>
			</view>
		</view>

		<!-- 底部占位 -->
		<view style="height: 160rpx;"></view>

		<!-- 底部提交按钮 -->
		<view class="footer-bar" v-if="canEdit">
			<view class="submit-btn" @click="userAuthenticationSave">
				<text>{{auditStatus == 2 ? '保存修改' : '提交入驻'}}</text>
			</view>
		</view>

		<!-- 时间选择器 -->
		<u-datetime-picker :show="showRegistrationTime" mode="date" title="注册时间" ref="datetimePicker"
			@cancel="showRegistrationTime = false" :formatter="formatter" @confirm="confirmRegistrationTime"
			:minDate="633841357000"></u-datetime-picker>

		<u-datetime-picker :show="showDatetime" mode="time" :title="titleText" ref="datetimePicker"
			@cancel="showDatetime = false" :formatter="formatter" @confirm="confirmTime"></u-datetime-picker>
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
		onLoad() {
			this.getShopInfo()
		},
		onReady() {
			this.$refs.datetimePicker.setFormatter(this.formatter)
		},
		computed: {
			canEdit() {
				return this.auditStatus != 1 && this.auditStatus != 4
			}
		},
		methods: {
			addTagItem() {
				this.tagsList.push('')
			},
			delTagItem(index) {
				this.tagsList.splice(index, 1);
			},
			openContract() {
				let that = this;
				uni.downloadFile({
					url: that.contract,
					success: function(res) {
						var filePath = res.tempFilePath;
						uni.openDocument({
							filePath: filePath,
							showMenu: true,
							success: function(res) {
								console.log('打开文档成功');
							}
						});
					}
				});
			},
			select(e) {
				let that = this;
				console.log('选择文件：', e)
				uni.showLoading({ title: "上传中..." })
				uni.uploadFile({
					url: config.UPLOADHOST + '/file/upload',
					filePath: e.tempFilePaths[0],
					name: 'file',
					success: (uploadFileRes) => {
						let url = JSON.parse(uploadFileRes.data);
						uni.hideLoading()
						if (url.code == 0) {
							that.contract = url.data.path
						} else {
							uni.showToast({ title: url.msg, icon: 'none' })
						}
						uni.hideLoading();
					}
				});
			},
			progress(e) { console.log('上传进度：', e) },
			success(e) { console.log('上传成功') },
			fail(e) { console.log('上传失败：', e) },
			changeRadio(e) { this.called = e; console.log(e, "eeeeeee") },
			changeRadioIsBack(e) { this.isBack = e; console.log(e, "eeeeeee") },
			confirmTime(e) {
				if (this.titleText == "开始时间") {
					this.startTime = e.value
				} else {
					this.endTime = e.value
				}
				this.showDatetime = false
			},
			confirmRegistrationTime(e) {
				console.log(e, "eeeeee")
				this.convertDateStringToTimestamp(e.value)
				this.showRegistrationTime = false
			},
			convertDateStringToTimestamp(dateString) {
				var time = new Date(dateString);
				console.log(time, "timedsdsads")
				var y = time.getFullYear();
				var M = time.getMonth() < 10 ? '0' + (time.getMonth() + 1) : time.getMonth() + 1;
				var d = time.getDate() < 10 ? '0' + time.getDate() : time.getDate()
				var h = time.getHours() < 10 ? '0' + time.getHours() : time.getHours();
				var m = time.getMinutes() < 10 ? '0' + time.getMinutes() : time.getMinutes();
				var s = time.getSeconds() < 10 ? '0' + time.getSeconds() : time.getSeconds();
				this.registrationTime = y + '-' + M + '-' + d
				return h + ':' + m
			},
			showDatetimePicker(type) {
				this.titleText = type
				this.showDatetime = true
			},
			shooseShopAddress() {
				let that = this;
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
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
						console.log(this.shopAddressInfo, 'this.shopAddressInfo')
						this.shopAddress = this.shopAddressInfo.address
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
				if (type == 0) { this.shopImg = '' }
				else if (type == 1) { this.licenseFront = '' }
				else if (type == 2) { this.licenseBack = '' }
			},
			userAuthenticationSave() {
				if (!this.shopName) { uni.showToast({ title: '请填写店铺名称', icon: 'none' }); return false; }
				if (!this.phone) { uni.showToast({ title: '请填写联系方式', icon: 'none' }); return false; }
				if (this.phone && !/^1[3-9]\d{9}$/.test(this.phone)) { uni.showToast({ title: '联系方式格式不正确', icon: 'none' }); return false; }
				if (!this.userName) { uni.showToast({ title: '请填写法人姓名', icon: 'none' }); return false; }
				if (Object.keys(this.shopAddressInfo).length == 0) { uni.showToast({ title: '请选择店铺地址', icon: 'none' }); return false; }
				if (!this.registrationTime) { uni.showToast({ title: '请选择注册时间', icon: 'none' }); return false; }
				if (!this.capital) { uni.showToast({ title: '请填写注册资金', icon: 'none' }); return false; }
				if (!this.serviceChargePrice || this.serviceChargePrice <= 0) { uni.showToast({ title: '请填写基础服务费', icon: 'none' }); return false; }
				if (!this.startTime || !this.endTime) { uni.showToast({ title: '请选择营业时间', icon: 'none' }); return false; }
				if (!this.called) { uni.showToast({ title: '请选择是否支持上门送取', icon: 'none' }); return false; }
				if (!this.isBack) { uni.showToast({ title: '请选择是否支持异地还车', icon: 'none' }); return false; }
				if (!this.shopImg) { uni.showToast({ title: '请上传封面图', icon: 'none' }); return false; }
				if (!this.licenseFront) { uni.showToast({ title: '请上传营业执照正面', icon: 'none' }); return false; }
				if (!this.licenseBack) { uni.showToast({ title: '请上传营业执照反面', icon: 'none' }); return false; }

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
						setTimeout(() => { uni.navigateBack() }, 1000)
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
									console.log(url)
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
							this.isBack = res.data.isBack
							this.called = res.data.isTake
						}
					} else {}
				})
			},
			formatter(type, value) {
				if (type === 'year') { return `${value}年` }
				if (type === 'month') { return `${value}月` }
				if (type === 'day') { return `${value}日` }
				if (type === 'minute') { return `${value}分` }
				if (type === 'hour') { return `${value}时` }
				return value
			},
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #F5F7FA;
	}

	.page-wrap {
		min-height: 100vh;
	}

	/* 状态提示条 */
	.status-bar {
		display: flex;
		align-items: center;
		background: #FFF2F0;
		border-left: 6rpx solid #FF4D4F;
		padding: 24rpx 30rpx;
		margin: 20rpx 30rpx;
		border-radius: 12rpx;
	}

	.status-bar text {
		font-size: 28rpx;
		color: #FF4D4F;
		font-weight: 500;
	}

	/* 表单卡片 */
	.form-card {
		background: #ffffff;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;
	}

	.card-title {
		display: flex;
		align-items: center;
		margin-bottom: 20rpx;
	}

	.title-line {
		width: 8rpx;
		height: 32rpx;
		background: linear-gradient(180deg, #2D8FFE, #6BB3FF);
		border-radius: 4rpx;
		margin-right: 16rpx;
	}

	.card-title text {
		font-size: 32rpx;
		font-weight: 700;
		color: #1a1a2e;
	}

	/* 表单项 */
	.form-item {
		padding: 24rpx 0;
		border-bottom: 1rpx solid #F0F2F5;
	}

	.form-item:last-child {
		border-bottom: none;
	}

	.item-label {
		font-size: 28rpx;
		color: #333333;
		font-weight: 500;
		margin-bottom: 16rpx;
	}

	.item-label.required::after {
		content: '*';
		color: #FF4D4F;
		margin-left: 4rpx;
	}

	.input-placeholder {
		font-size: 28rpx;
		color: #C0C4CC;
	}

	/* 选择项内容 */
	.item-content {
		display: flex;
		align-items: center;
		justify-content: space-between;
		font-size: 28rpx;
		color: #333333;
		padding: 10rpx 0;
	}

	.item-content.placeholder {
		color: #C0C4CC;
	}

	/* 时间选择器 */
	.time-picker {
		display: flex;
		align-items: center;
		gap: 20rpx;
		padding: 10rpx 0;
	}

	.time-box {
		flex: 1;
		height: 72rpx;
		background: #F5F7FA;
		border-radius: 12rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 28rpx;
		color: #C0C4CC;
		border: 2rpx solid transparent;
		transition: all 0.2s;
	}

	.time-box.active {
		color: #2D8FFE;
		background: #F0F7FF;
		border-color: #2D8FFE;
	}

	.time-divider {
		font-size: 26rpx;
		color: #999999;
	}

	/* 单选区域 */
	.radio-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 24rpx 0;
		border-bottom: 1rpx solid #F0F2F5;
	}

	.radio-item:last-child {
		border-bottom: none;
	}

	.radio-label {
		font-size: 28rpx;
		color: #333333;
		font-weight: 500;
	}

	/* 标签列表 */
	.tag-list {
		display: flex;
		flex-direction: column;
		gap: 16rpx;
	}

	.tag-item {
		display: flex;
		align-items: center;
		gap: 16rpx;
	}

	.tag-input-wrap {
		flex: 1;
		background: #F5F7FA;
		border-radius: 12rpx;
		padding: 0 20rpx;
	}

	.tag-action {
		flex-shrink: 0;
	}

	.tag-btn {
		width: 64rpx;
		height: 64rpx;
		border-radius: 12rpx;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.tag-btn.add {
		background: rgba(45, 143, 254, 0.1);
	}

	.tag-btn.del {
		background: rgba(255, 77, 79, 0.1);
	}

	/* 上传区域 */
	.upload-section {
		margin-bottom: 30rpx;
	}

	.upload-section:last-child {
		margin-bottom: 0;
	}

	.upload-label {
		font-size: 28rpx;
		color: #333333;
		font-weight: 500;
		margin-bottom: 16rpx;
	}

	.upload-label.required::after {
		content: '*';
		color: #FF4D4F;
		margin-left: 4rpx;
	}

	.upload-wrap {
		width: 280rpx;
		height: 200rpx;
		background: #F5F7FA;
		border-radius: 16rpx;
		border: 2rpx dashed #D9D9D9;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		gap: 10rpx;
		transition: all 0.2s;
	}

	.upload-wrap:active {
		background: #EBF3FF;
		border-color: #2D8FFE;
	}

	.upload-text {
		font-size: 26rpx;
		color: #666666;
	}

	.upload-tip {
		font-size: 22rpx;
		color: #999999;
	}

	.upload-preview {
		width: 280rpx;
		height: 200rpx;
		border-radius: 16rpx;
		overflow: hidden;
		position: relative;
	}

	.upload-preview image {
		width: 100%;
		height: 100%;
	}

	.upload-del {
		position: absolute;
		top: -10rpx;
		right: -10rpx;
		width: 48rpx;
		height: 48rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		background: #ffffff;
		border-radius: 50%;
		box-shadow: 0 2rpx 8rpx rgba(0,0,0,0.15);
	}

	/* 底部提交栏 */
	.footer-bar {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		background: #ffffff;
		padding: 20rpx 30rpx calc(20rpx + env(safe-area-inset-bottom));
		box-shadow: 0 -4rpx 20rpx rgba(0, 0, 0, 0.05);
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
	}

	.submit-btn:active {
		transform: scale(0.98);
		opacity: 0.95;
	}

	.submit-btn text {
		font-size: 32rpx;
		font-weight: 600;
		color: #ffffff;
		letter-spacing: 2rpx;
	}

	/* 覆盖uView样式 */
	::v-deep .u-radio-group--row {
		justify-content: flex-end;
	}

	::v-deep .u-radio__icon-wrap--checked {
		border-color: #2D8FFE !important;
		background-color: #2D8FFE !important;
	}
</style>