<template>
	<view class="page-container">
		<!-- 顶部渐变背景 -->
		<view class="header-bg">
			<view class="header-content">
				<view class="page-title">{{informationId ? '编辑车辆' : '添加车辆'}}</view>
				<view class="page-subtitle">完善车辆信息，上架后即可开始接单</view>
			</view>
		</view>

		<!-- 内容区域 -->
		<view class="content-wrapper">
			<!-- 基础信息卡片 -->
			<view class="form-card">
				<view class="card-header">
					<view class="header-icon blue">
						<u-icon name="car-fill" color="#2D8FFE" size="28rpx"></u-icon>
					</view>
					<text class="card-title">基础信息</text>
				</view>

				<view class="form-list">
					<!-- 车辆品牌 -->
					<view class="form-item" @click="openPopupType('车辆品牌')">
						<view class="item-label">
							<text class="required">*</text>
							<text>车辆品牌</text>
						</view>
						<view class="item-value" :class="{'placeholder': !brandInfo.brandName}">
							<text class="text-cut">{{brandInfo.brandName || '请选择车辆品牌'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 车辆型号 -->
					<view class="form-item" @click="openPopupType('车辆型号')">
						<view class="item-label">
							<text class="required">*</text>
							<text>车辆型号</text>
						</view>
						<view class="item-value" :class="{'placeholder': !modelInfo.modelName}">
							<text class="text-cut">{{modelInfo.modelName || '请选择车辆型号'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 车辆种类 -->
					<view class="form-item" @click="openPopupType('车辆种类')">
						<view class="item-label">
							<text class="required">*</text>
							<text>车辆种类</text>
						</view>
						<view class="item-value" :class="{'placeholder': !typeInfo.typeName}">
							<text class="text-cut">{{typeInfo.typeName || '请选择车辆种类'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 车辆颜色 -->
					<view class="form-item" @click="openPopupType('车辆颜色')">
						<view class="item-label">
							<text class="required">*</text>
							<text>车辆颜色</text>
						</view>
						<view class="item-value" :class="{'placeholder': !colorInfo.colorName}">
							<view class="color-preview" v-if="colorInfo.colorHex" :style="{backgroundColor: colorInfo.colorHex}"></view>
							<text>{{colorInfo.colorName || '请选择车辆颜色'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 能源类型 -->
					<view class="form-item" @click="openPopupType('能源类型')">
						<view class="item-label">
							<text class="required">*</text>
							<text>能源类型</text>
						</view>
						<view class="item-value" :class="{'placeholder': !energyInfo.energyName}">
							<text>{{energyInfo.energyName || '请选择能源类型'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 车辆结构 -->
					<view class="form-item" @click="openPopupType('结构')">
						<view class="item-label">
							<text class="required">*</text>
							<text>车辆结构</text>
						</view>
						<view class="item-value" :class="{'placeholder': !structureInfo.structureName}">
							<text>{{structureInfo.structureName || '请选择车辆结构'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 远/近光灯 -->
					<view class="form-item" @click="openPopupType('灯光')">
						<view class="item-label">
							<text class="required">*</text>
							<text>远/近光灯</text>
						</view>
						<view class="item-value" :class="{'placeholder': !lightTypeInfo.lightTypeName}">
							<text>{{lightTypeInfo.lightTypeName || '请选择远/近光灯'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>
				</view>
			</view>

			<!-- 车辆配置卡片 -->
			<view class="form-card">
				<view class="card-header">
					<view class="header-icon green">
						<u-icon name="setting-fill" color="#52C41A" size="28rpx"></u-icon>
					</view>
					<text class="card-title">车辆配置</text>
				</view>

				<view class="form-list">
					<!-- 变速箱 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>变速箱</text>
						</view>
						<u-input 
							inputAlign="right" 
							v-model="gearbox" 
							border="none" 
							placeholder="请输入(必填)" 
							fontSize="28rpx"
							placeholderStyle="color: #B8B8C8;"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<!-- 车牌号码 -->
					<view class="form-item" @click="showKeyBoard = true">
						<view class="item-label">
							<text class="required">*</text>
							<text>车牌号码</text>
						</view>
						<view class="item-value" :class="{'placeholder': !licencePlate}">
							<text>{{licencePlate || '请输入车牌号码'}}</text>
							<u-icon name="arrow-right" color="#C8CED8" size="24rpx"></u-icon>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 充电口 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>充电口</text>
						</view>
						<u-input 
							inputAlign="right" 
							v-model="chargingPort" 
							border="none" 
							placeholder="请输入(必填)" 
							fontSize="28rpx"
							placeholderStyle="color: #B8B8C8;"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<!-- 燃油标号 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>燃油标号</text>
						</view>
						<u-input 
							inputAlign="right" 
							v-model="fuelOil" 
							type="number" 
							border="none" 
							placeholder="如92#、95#" 
							fontSize="28rpx"
							placeholderStyle="color: #B8B8C8;"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<!-- 油箱容量 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>油箱容量</text>
						</view>
						<view class="input-with-unit">
							<u-input 
								inputAlign="right" 
								v-model="tankCapacity" 
								type="digit" 
								border="none" 
								placeholder="请输入" 
								fontSize="28rpx"
								placeholderStyle="color: #B8B8C8;"
							></u-input>
							<text class="unit">L</text>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 座位数量 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>座位数量</text>
						</view>
						<view class="input-with-unit">
							<u-input 
								inputAlign="right" 
								v-model="seatNum" 
								type="number" 
								border="none" 
								placeholder="请输入" 
								fontSize="28rpx"
								placeholderStyle="color: #B8B8C8;"
							></u-input>
							<text class="unit">座</text>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 座椅名称 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>座椅名称</text>
						</view>
						<u-input 
							inputAlign="right" 
							v-model="seatName" 
							border="none" 
							placeholder="如真皮座椅" 
							fontSize="28rpx"
							placeholderStyle="color: #B8B8C8;"
						></u-input>
					</view>

					<view class="form-divider"></view>

					<!-- 蓝牙 -->
					<view class="form-item form-item-radio">
						<view class="item-label">
							<text class="required">*</text>
							<text>蓝牙</text>
						</view>
						<u-radio-group v-model="bluetooth" @change="groupChangeBluetooth" placement="row">
							<u-radio label="有" :name="1" activeColor="#2D8FFE"></u-radio>
							<u-radio label="无" :name="2" activeColor="#2D8FFE"></u-radio>
						</u-radio-group>
					</view>

					<view class="form-divider"></view>

					<!-- 天窗 -->
					<view class="form-item form-item-radio">
						<view class="item-label">
							<text class="required">*</text>
							<text>天窗</text>
						</view>
						<u-radio-group v-model="skylight" @change="groupChange" placement="row">
							<u-radio label="有" :name="1" activeColor="#2D8FFE"></u-radio>
							<u-radio label="无" :name="2" activeColor="#2D8FFE"></u-radio>
						</u-radio-group>
					</view>
				</view>
			</view>

			<!-- 价格设置卡片 -->
			<view class="form-card">
				<view class="card-header">
					<view class="header-icon orange">
						<u-icon name="rmb-circle-fill" color="#FF9500" size="28rpx"></u-icon>
					</view>
					<text class="card-title">价格设置</text>
				</view>

				<view class="form-list">
					<!-- 日均价格 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>日均价格</text>
						</view>
						<view class="input-with-unit">
							<u-input 
								inputAlign="right" 
								type="digit" 
								v-model="price" 
								border="none" 
								placeholder="请输入" 
								fontSize="28rpx"
								placeholderStyle="color: #B8B8C8;"
							></u-input>
							<text class="unit">元/天</text>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 会员价格 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>会员价格</text>
						</view>
						<view class="input-with-unit">
							<u-input 
								inputAlign="right" 
								type="digit" 
								v-model="vipPrice" 
								border="none" 
								placeholder="请输入" 
								fontSize="28rpx"
								placeholderStyle="color: #B8B8C8;"
							></u-input>
							<text class="unit">元/天</text>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 车辆押金 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>车辆押金</text>
						</view>
						<view class="input-with-unit">
							<u-input 
								inputAlign="right" 
								type="digit" 
								v-model="depositPrice" 
								border="none" 
								placeholder="请输入" 
								fontSize="28rpx"
								placeholderStyle="color: #B8B8C8;"
							></u-input>
							<text class="unit">元</text>
						</view>
					</view>

					<view class="form-divider"></view>

					<!-- 违章押金 -->
					<view class="form-item">
						<view class="item-label">
							<text class="required">*</text>
							<text>违章押金</text>
						</view>
						<view class="input-with-unit">
							<u-input 
								inputAlign="right" 
								type="digit" 
								v-model="violationRuleDepositPrice" 
								border="none" 
								placeholder="请输入" 
								fontSize="28rpx"
								placeholderStyle="color: #B8B8C8;"
							></u-input>
							<text class="unit">元</text>
						</view>
					</view>
				</view>
			</view>

			<!-- 图片上传卡片 -->
			<view class="form-card">
				<view class="card-header">
					<view class="header-icon purple">
						<u-icon name="photo-fill" color="#722ED1" size="28rpx"></u-icon>
					</view>
					<text class="card-title">车辆图片</text>
				</view>

				<!-- 封面图 -->
				<view class="upload-section">
					<view class="upload-label">
						<text class="required">*</text>
						<text>封面图</text>
					</view>
					<view class="upload-area" @click="addImage('cover')" v-if="!cover">
						<view class="upload-icon">
							<u-icon name="camera-fill" color="#2D8FFE" size="48rpx"></u-icon>
						</view>
						<text class="upload-text">点击上传封面图</text>
						<text class="upload-hint">建议尺寸 750×400</text>
					</view>
					<view class="upload-preview" v-else>
						<image :src="cover" mode="aspectFill"></image>
						<view class="delete-btn" @click.stop="delImage('cover')">
							<u-icon name="close-circle-fill" color="#FF4D4F" size="40rpx"></u-icon>
						</view>
						<view class="preview-overlay">
							<u-icon name="eye-fill" color="#ffffff" size="32rpx"></u-icon>
						</view>
					</view>
				</view>

				<!-- 轮播图 -->
				<view class="upload-section">
					<view class="upload-label">
						<text class="required">*</text>
						<text>轮播图</text>
						<text class="upload-count">{{slideshow.length}}/9</text>
					</view>
					<view class="upload-grid">
						<view class="upload-item" v-for="(img, index) in slideshow" :key="index">
							<image :src="img" mode="aspectFill"></image>
							<view class="delete-btn" @click.stop="delImage('slideshow', index)">
								<u-icon name="close-circle-fill" color="#FF4D4F" size="36rpx"></u-icon>
							</view>
						</view>
						<view class="upload-item upload-add" @click="addImage('slideshow')" v-if="slideshow.length < 9">
							<view class="add-icon">
								<u-icon name="plus" color="#2D8FFE" size="40rpx"></u-icon>
							</view>
							<text class="add-text">添加图片</text>
						</view>
					</view>
				</view>
			</view>

			<!-- 底部安全区域 -->
			<view class="bottom-safe"></view>
		</view>

		<!-- 底部固定提交按钮 -->
		<view class="fixed-footer">
			<view class="submit-btn" @click="saveCarInformation">
				<text>{{informationId ? '保存修改' : '添加车辆'}}</text>
			</view>
		</view>

		<!-- 车牌号键盘 -->
		<u-keyboard 
			ref="uKeyboard" 
			mode="car" 
			:show="showKeyBoard" 
			@cancel="showKeyBoard = false"
			@confirm="confirmKeyBoard" 
			@change="changeKeyBoard"
		></u-keyboard>

		<!-- 类型选择弹框 -->
		<u-popup :show="typePopupShow" @close="typePopupShow = false" round="24">
			<view class="popup-content">
				<view class="popup-header">
					<text class="popup-title">选择{{typeText}}</text>
					<view class="popup-close" @click="typePopupShow = false">
						<u-icon name="close" color="#999999" size="32rpx"></u-icon>
					</view>
				</view>
				<view class="popup-search">
					<u-search 
						placeholder="请输入搜索内容" 
						v-model="popupTypeKeyWord" 
						@search="searchInput" 
						@change="changeInput"
						:showAction="false" 
						@clear="clearInput"
					></u-search>
				</view>
				<scroll-view scroll-y="true" class="popup-scroll" @scrolltolower="scrolltolowerModel">
					<view class="popup-list">
						<view 
							class="popup-item" 
							v-for="(item, index) in popupTypeDataList" 
							:key="index"
							@click="selTypeData(item, index)"
						>
							<view class="item-info">
								<image :src="item.showImg" mode="aspectFill" v-if="item.showImg && typeText != '车辆颜色' && typeText != '车辆种类'"></image>
								<view class="color-block" :style="{backgroundColor: item.colorHex}" v-if="typeText == '车辆颜色'"></view>
								<text class="item-name">{{item.showName}}</text>
							</view>
							<u-icon 
								name="checkmark-circle-fill" 
								color="#2D8FFE" 
								size="40rpx" 
								v-if="item.isSel"
							></u-icon>
							<u-icon 
								name="checkmark-circle" 
								color="#E0E0E0" 
								size="40rpx" 
								v-else
							></u-icon>
						</view>
						<empty v-if="popupTypeDataList.length === 0" contont="暂无数据"></empty>
					</view>
				</scroll-view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	import configdata from '@/common/config.js';
	const TYPE_CONFIG = {
		'车辆品牌': {
			paramKey: 'brandName',
			url: '/app/brand/page',
			infoKey: 'brandInfo',
			displayField: 'brandName',
			imageField: 'brandImg'
		},
		'车辆型号': {
			paramKey: 'modelName',
			url: '/app/model/page',
			infoKey: 'modelInfo',
			displayField: 'modelName',
			imageField: 'modelImg'
		},
		'车辆种类': {
			paramKey: 'typeName',
			url: '/app/type/page',
			infoKey: 'typeInfo',
			displayField: 'typeName',
			imageField: 'typeImg'
		},
		'车辆颜色': {
			paramKey: 'colorName',
			url: '/app/color/page',
			infoKey: 'colorInfo',
			displayField: 'colorName',
			imageField: 'colorImg'
		},
		'能源类型': {
			paramKey: 'energyName',
			url: '/app/energy/page',
			infoKey: 'energyInfo',
			displayField: 'energyName'
		},
		'结构': {
			paramKey: 'structureName',
			url: '/app/structure/page',
			infoKey: 'structureInfo',
			displayField: 'structureName',
		},
		'灯光': {
			paramKey: 'lightTypeName',
			url: '/app/lightType/page',
			infoKey: 'lightTypeInfo',
			displayField: 'lightTypeName',
			imageField: 'img'
		}
	};
	export default {
		data() {
			return {
				gearbox: '',
				skylight: 1,
				showKeyBoard: false,
				page: 1,
				limit: 10,
				totalPage: '',
				slideshow: [],
				cover: '',
				typeText: '车辆品牌',
				seatNum: null,
				fuelOil: '',
				licencePlate: '',
				chargingPort: '',
				seatName: '',
				typePopupShow: false,
				popupTypeKeyWord: '',
				popupTypeDataList: [],
				price: null,
				tankCapacity: null,
				bluetooth: 1,
				brandInfo: {},
				modelInfo: {},
				typeInfo: {},
				colorInfo: {},
				energyInfo: {},
				structureInfo: {},
				lightTypeInfo: {},
				informationId: '',
				depositPrice: null,
				violationRuleDepositPrice: null,
				vipPrice: ''
			};
		},
		onLoad(option) {
			if (option.informationId) {
				this.informationId = option.informationId
				this.getCarInformation()
			}
			this.popupTypeData()
		},
		methods: {
			getCarInformation() {
				uni.showLoading({ title: "加载中..." })
				let data = { informationId: this.informationId }
				this.$Request.postJson('/app/information/info', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.brandInfo.id = res.data.brandId
						this.brandInfo.brandName = res.data.brandName
						this.modelInfo.id = res.data.modelId
						this.modelInfo.modelName = res.data.modelName
						this.typeInfo.id = res.data.typeId
						this.typeInfo.typeName = res.data.typeName
						this.licencePlate = res.data.licencePlate
						this.colorInfo.id = res.data.colorId
						this.colorInfo.colorName = res.data.colorName
						this.energyInfo.id = res.data.energyId
						this.energyInfo.energyName = res.data.energyName
						this.structureInfo.id = res.data.structureId
						this.structureInfo.structureName = res.data.structureName
						this.seatNum = res.data.seatNum
						this.gearbox = res.data.gearbox
						this.lightTypeInfo.id = res.data.lightTypeId
						this.lightTypeInfo.lightTypeName = res.data.lightTypeName
						this.bluetooth = res.data.bluetooth
						this.chargingPort = res.data.chargingPort
						this.fuelOil = res.data.fuelOil
						this.seatName = res.data.seatName
						this.skylight = res.data.skylight
						this.cover = res.data.cover
						this.slideshow = res.data.slideshowList
						this.price = res.data.price
						this.tankCapacity = res.data.tankCapacity
						this.depositPrice = res.data.depositPrice
						this.violationRuleDepositPrice = res.data.violationRuleDepositPrice
						this.vipPrice = res.data.vipPrice
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				})
			},
			saveCarInformation() {
				if (Object.keys(this.brandInfo).length == 0) {
					uni.showToast({ title: '请选择车辆品牌', icon: 'none' })
					return
				}
				if (Object.keys(this.modelInfo).length == 0) {
					uni.showToast({ title: '请选择车辆型号', icon: 'none' })
					return
				}
				if (Object.keys(this.typeInfo).length == 0) {
					uni.showToast({ title: '请选择车辆种类', icon: 'none' })
					return
				}
				if (Object.keys(this.colorInfo).length == 0) {
					uni.showToast({ title: '请选择车辆颜色', icon: 'none' })
					return
				}
				if (Object.keys(this.energyInfo).length == 0) {
					uni.showToast({ title: '请选择能源类型', icon: 'none' })
					return
				}
				if (Object.keys(this.structureInfo).length == 0) {
					uni.showToast({ title: '请选择车辆结构', icon: 'none' })
					return
				}
				if (Object.keys(this.lightTypeInfo).length == 0) {
					uni.showToast({ title: '请选择灯光类型', icon: 'none' })
					return
				}
				if (!this.gearbox) {
					uni.showToast({ title: '请输入变速箱信息', icon: 'none' })
					return
				}
				if (!this.licencePlate) {
					uni.showToast({ title: '请输入车牌号码', icon: 'none' })
					return
				}
				if (!this.chargingPort) {
					uni.showToast({ title: '请填写充电接口信息', icon: 'none' })
					return
				}
				if (!this.fuelOil) {
					uni.showToast({ title: '请输入燃油标号（如92#、95#）', icon: 'none' })
					return
				}
				if (!this.tankCapacity) {
					uni.showToast({ title: '请输入油箱容量', icon: 'none' })
					return
				}
				if (!this.seatNum || this.seatNum <= 0) {
					uni.showToast({ title: '请填写座位数量', icon: 'none' })
					return
				}
				if (!this.seatName) {
					uni.showToast({ title: '请填写座椅名称', icon: 'none' })
					return
				}
				if (!this.bluetooth) {
					uni.showToast({ title: '请选择是否有蓝牙', icon: 'none' })
					return
				}
				if (!this.skylight) {
					uni.showToast({ title: '请选择是否有天窗', icon: 'none' })
					return
				}
				if (!this.price || this.price <= 0) {
					uni.showToast({ title: '请填写日均价格', icon: 'none' })
					return
				}
				if (!this.vipPrice || this.vipPrice <= 0) {
					uni.showToast({ title: '请填写会员日均价格', icon: 'none' })
					return
				}
				if (!this.depositPrice || this.depositPrice <= 0) {
					uni.showToast({ title: '请填写车辆押金', icon: 'none' })
					return
				}
				if (!this.violationRuleDepositPrice || this.violationRuleDepositPrice <= 0) {
					uni.showToast({ title: '请填写违章押金', icon: 'none' })
					return
				}
				if (!this.cover) {
					uni.showToast({ title: '请上传车辆封面图', icon: 'none' })
					return
				}
				if (this.slideshow.length == 0) {
					uni.showToast({ title: '请上传车辆轮播图', icon: 'none' })
					return
				}
				let data = {
					vipPrice: this.vipPrice,
					shopId: uni.getStorageSync('shopId'),
					brandId: this.brandInfo.id,
					modelId: this.modelInfo.id,
					typeId: this.typeInfo.id,
					licencePlate: this.licencePlate,
					colorId: this.colorInfo.id,
					energyId: this.energyInfo.id,
					structureId: this.structureInfo.id,
					seatNum: this.seatNum,
					gearbox: this.gearbox,
					lightTypeId: this.lightTypeInfo.id,
					bluetooth: this.bluetooth,
					chargingPort: this.chargingPort,
					fuelOil: this.fuelOil,
					seatName: this.seatName,
					skylight: this.skylight,
					cover: this.cover,
					slideshow: this.slideshow.toString(),
					price: this.price,
					tankCapacity: this.tankCapacity,
					depositPrice: this.depositPrice,
					violationRuleDepositPrice: this.violationRuleDepositPrice
				}
				let url = "";
				if (this.informationId) {
					url = '/app/information/update'
					data.informationId = this.informationId
				} else {
					url = '/app/information/save'
				}
				uni.showLoading({ title: "提交中..." })
				this.$Request.postJson(url, data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.setStorageSync('shopIndexNeedRefresh', '1')
						uni.showToast({ title: "提交成功", icon: 'none' })
						setTimeout(() => { uni.navigateBack() }, 500)
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				})
			},
			selTypeData(item, index) {
				let nowSelData = TYPE_CONFIG[this.typeText]
				this.popupTypeDataList.map(item => { item.isSel = false })
				this.$set(this.popupTypeDataList[index], 'isSel', !this.popupTypeDataList[index].isSel);
				this.typePopupShow = false
				this.popupTypeKeyWord = ''
				this[nowSelData.infoKey] = this.popupTypeDataList[index]
			},
			openPopupType(type) {
				this.typeText = type
				this.typePopupShow = true
				this.page = 1
				this.popupTypeData()
			},
			confirmKeyBoard(e) {
				this.showKeyBoard = false
			},
			changeKeyBoard(e) {
				this.licencePlate += e
			},
			popupTypeData() {
				let selTypeData = TYPE_CONFIG[this.typeText];
				let data = { page: this.page, limit: this.limit, }
				if (this.typeText == '车辆型号') {
					data.brandId = this.brandInfo.id
				}
				data[selTypeData.paramKey] = this.popupTypeKeyWord;
				uni.showLoading({ title: "加载中..." })
				this.$Request.postJson(selTypeData.url, data).then(res => {
					if (res.code === 0) {
						this.totalPage = res.data.pages
						let selInfo = this[selTypeData.infoKey];
						res.data.records.forEach(item => {
							if (Object.keys(selInfo).length > 0) {
								item.isSel = item.id == selInfo.id;
							} else {
								item.isSel = false;
							}
							item.showName = item[selTypeData.displayField] || '';
							item.showImg = selTypeData.imageField ? item[selTypeData.imageField] : '';
						});
						if (this.page == 1) {
							this.popupTypeDataList = res.data.records
						} else {
							this.popupTypeDataList = [...this.popupTypeDataList, ...res.data.records]
						}
					}
					uni.stopPullDownRefresh();
					uni.hideLoading();
				});
			},
			groupChangeBluetooth(e) { this.bluetooth = e },
			groupChange(e) { this.skylight = e },
			searchInput(e) {
				this.popupTypeKeyWord = e
				this.page = 1
				this.popupTypeData()
			},
			clearInput(e) {
				this.popupTypeKeyWord = ''
				this.page = 1
				this.popupTypeData()
			},
			changeInput(e) {
				if (e.length == 0) {
					this.popupTypeKeyWord = ''
					this.page = 1
					this.popupTypeData()
				}
			},
			scrolltolowerModel() {
				if (this.page < this.totalPage) {
					this.page += 1
					this.status = 'loading';
					this.popupTypeData()
				}
			},
			delImage(type, index) {
				switch (type) {
					case 'cover': this.cover = ''; break;
					case 'slideshow': this.slideshow.splice(index, 1); break;
				}
			},
			addImage(type) {
				let cont = type == 'slideshow' ? 9 - (this.slideshow.length > 0 ? this.slideshow.length : 0) : 1;
				let that = this;
				uni.chooseImage({
					count: cont,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.uploadFile({
								url: that.config('UPLOADHOST') + '/file/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									let url = JSON.parse(uploadFileRes.data);
									if (url.code == 0) {
										switch (type) {
											case 'cover': that.cover = url.data.path; break;
											case 'slideshow': that.slideshow.push(url.data.path); break;
										}
									} else {
										uni.showToast({ title: url.msg, icon: 'none' })
									}
									uni.hideLoading();
								}
							});
						}
					}
				})
			},
			config: function(name) {
				var info = null;
				if (name) {
					var name2 = name.split(".");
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

	.header-content {
		padding: 50rpx 40rpx 40rpx;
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
		color: rgba(255, 255, 255, 0.85);
		font-weight: 400;
	}

	/* 内容区域 */
	.content-wrapper {
		padding: 0 30rpx;
		margin-top: -40rpx;
		position: relative;
		z-index: 2;
	}

	/* 表单卡片 */
	.form-card {
		background: #ffffff;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 24rpx;
		border: 1rpx solid #EEF2F6;
		box-shadow: 0 4rpx 24rpx rgba(45, 143, 254, 0.06);
	}

	.card-header {
		display: flex;
		align-items: center;
		margin-bottom: 24rpx;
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

	.header-icon.blue { background: rgba(45, 143, 254, 0.1); }
	.header-icon.green { background: rgba(82, 196, 26, 0.1); }
	.header-icon.orange { background: rgba(255, 149, 0, 0.1); }
	.header-icon.purple { background: rgba(114, 46, 209, 0.1); }

	.card-title {
		font-size: 30rpx;
		font-weight: 600;
		color: #1a1a2e;
	}

	/* 表单列表 */
	.form-list {
		display: flex;
		flex-direction: column;
	}

	.form-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 24rpx 0;
	}

	.item-label {
		display: flex;
		align-items: center;
		gap: 4rpx;
	}

	.item-label .required {
		color: #FF4D4F;
		font-size: 28rpx;
	}

	.item-label text:last-child {
		font-size: 28rpx;
		color: #333333;
		font-weight: 500;
	}

	.item-value {
		display: flex;
		align-items: center;
		gap: 12rpx;
	}

	.item-value text {
		font-size: 28rpx;
		color: #333333;
	}

	.item-value.placeholder text {
		color: #B8B8C8;
	}

	.color-preview {
		width: 32rpx;
		height: 32rpx;
		border-radius: 50%;
		border: 2rpx solid #E0E0E0;
	}

	/* 输入框 */
	::v-deep .u-input {
		padding: 0 !important;
	}

	::v-deep .u-input__content__field-wrapper__field {
		color: #1a1a2e;
		font-size: 28rpx;
	}

	.input-with-unit {
		display: flex;
		align-items: center;
		gap: 8rpx;
	}

	.unit {
		font-size: 24rpx;
		color: #999999;
		font-weight: 500;
	}

	/* 单选 */
	.form-item-radio .item-label {
		margin-bottom: 0;
	}

	.form-item-radio ::v-deep .u-radio-group {
		flex: 1;
		display: flex;
		justify-content: flex-end;
		gap: 24rpx;
		margin-left: 24rpx;
	}

	::v-deep .u-radio__icon-wrap--checked {
		border-color: #2D8FFE !important;
		background-color: #2D8FFE !important;
	}

	/* 分割线 */
	.form-divider {
		height: 1rpx;
		background: #EEF2F6;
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

	.upload-label text:nth-child(2) {
		font-size: 28rpx;
		color: #333333;
		font-weight: 500;
	}

	.upload-count {
		font-size: 24rpx;
		color: #999999;
		margin-left: 8rpx;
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
		top: 8rpx;
		right: 8rpx;
		z-index: 3;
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
		transition: opacity 0.3s;
	}

	.upload-preview:active .preview-overlay {
		opacity: 1;
	}

	/* 上传网格 */
	.upload-grid {
		display: flex;
		flex-wrap: wrap;
		gap: 16rpx;
	}

	.upload-item {
		width: calc((100% - 32rpx) / 3);
		height: 200rpx;
		border-radius: 16rpx;
		overflow: hidden;
		position: relative;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.06);
	}

	.upload-item image {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.upload-add {
		background: linear-gradient(135deg, #F0F7FF 0%, #E8F1FF 100%);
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

	/* 弹窗样式 */
	.popup-content {
		background: #ffffff;
		border-radius: 24rpx 24rpx 0 0;
		padding-bottom: calc(20rpx + env(safe-area-inset-bottom));
	}

	.popup-header {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 30rpx;
	}

	.popup-title {
		font-size: 32rpx;
		font-weight: 700;
		color: #1a1a2e;
	}

	.popup-close {
		width: 56rpx;
		height: 56rpx;
		background: #F5F7FA;
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.popup-search {
		padding: 0 30rpx 20rpx;
	}

	.popup-scroll {
		height: 50vh;
	}

	.popup-list {
		padding: 0 30rpx;
	}

	.popup-item {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 24rpx 0;
		border-bottom: 1rpx solid #F5F5F5;
	}

	.item-info {
		display: flex;
		align-items: center;
		gap: 16rpx;
	}

	.item-info image {
		width: 48rpx;
		height: 48rpx;
		border-radius: 50%;
		object-fit: cover;
	}

	.color-block {
		width: 48rpx;
		height: 48rpx;
		border-radius: 50%;
		border: 2rpx solid #E0E0E0;
	}

	.item-name {
		font-size: 28rpx;
		color: #333333;
		font-weight: 500;
	}

	/* 文字截断 */
	.text-cut {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
		max-width: 300rpx;
	}
</style>
