<template>
	<view>
		<view class="usermain">
			<view class="usermain-item avatar-row">
				<view>头像</view>
				<view>
					<image src="../../static/logo.png" v-if="avatar==null" mode=""
						style="width: 111rpx;height: 111rpx;border-radius: 50%;" @click="uploadImg()"></image>
					<view v-else>
						<!-- #ifndef MP-WEIXIN -->
						<image :src="avatar" mode="" style="width: 111rpx;height: 111rpx;border-radius: 50%;" @click="uploadImg()">
						</image>
						<!-- #endif -->
						<!-- #ifdef MP-WEIXIN -->
						<button open-type="chooseAvatar" @chooseavatar="onChooseAvatar">
							<image style="width: 111rpx;height: 111rpx;border-radius: 50%;" :src="avatar"></image>
						</button>
						<!-- #endif -->
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>用户名</view>
				<view>
					<view class="cu-form-group">
						<input type="nickname" v-model="userName" placeholder="请输入用户名" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>年龄</view>
				<view>
					<view class="cu-form-group">
						<input v-model="age" />
					</view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>手机</view>
				<view>
					<view class="cu-form-group">
						<input v-model="phone" placeholder="请输入联系电话" :disabled="true" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding gender-row">
				<view>性别</view>
				<view>
					<view class="cu-form-group">
						<u-radio-group v-model="sex" class="gender-group">
							<u-radio shape="circle" active-color="#2D8FFE" :name="1">男</u-radio>
							<u-radio shape="circle" active-color="#2D8FFE" :name="2" style="margin-left:30rpx;">女</u-radio>
						</u-radio-group>
					</view>
				</view>
			</view>

		</view>
		<view class="footer-btn">
			<view class="usermain-btn" @click="messagebtn()">保存</view>
		</view>
	</view>
</template>

<script>
	import config from '@/common/config.js';
	export default {
		data() {
			return {
				phone: '',
				avatar: '../../static/logo.png',
				userName: '',
				nickName: '',
				userId: '',
				realName: '',
				weChatId: "",
				password: '',
				platform: '',
				createTime: '',
				money: '',
				jiFen: '',
				status: '',
				zhiFuBao: '',
				zhiFuBaoName: '',
				sex: 1,
				age: 0,
				bucket: 0
			};
		},
		onLoad(e) {
			this.getUserInfo()
		},
		methods: {
			goMyAddress() {
				uni.navigateTo({
					url: '../jifen/myaddress'
				});
			},
			uploadImg() {
				let token = uni.getStorageSync('token')

				if (!token) {
					this.goLoginInfo();
					return;
				}
				let that = this;
				var url = null;
				uni.showActionSheet({
					itemList: ["查看头像", "从相册选择图片"],
					success(e) {
						var index = e.tapIndex
						if (index === 0) {
							let url = that.avatar;
							let arr = []
							arr.push(url)
							uni.previewImage({
								urls: arr
							})
						} else if (index === 1) {
							uni.chooseImage({
								count: 1,
								sizeType: ['original', 'compressed'],
								sourceType: ['album'],
								success: function(res) {
									uni.showLoading({
										title: '上传中...'
									});
									let token = uni.getStorageSync('token');
									let userId = uni.getStorageSync('userId');
									uni.uploadFile({
										url: config.UPLOADHOST + '/file/upload',
										filePath: res.tempFilePaths[0],
										header: {
											token: token
										},
										name: 'file',
										success: uploadFileRes => {
											url = JSON.parse(uploadFileRes.data);
											that.avatar = url.data.path
											uni.hideLoading();
										}
									});
								}
							});
						}
					}
				})
			},
			onChooseAvatar(e) {
				console.log(e.detail.avatarUrl)
				let that = this;
				let token = uni.getStorageSync('token');
				uni.showLoading({
					title: '上传中...'
				});
				uni.uploadFile({
					url: that.config.UPLOADHOST + '/file/upload',
					filePath: e.detail.avatarUrl,
					header: {
						token: token
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data).data;
						that.$Request.postJson('/app/base/user/update', {
							avatar: url.path
						}).then(res => {
							uni.hideLoading();
							if (res.code === 0) {
								that.$queue.showToast(
									"更新成功");
								that.getUserInfo();
							}
						});
					}
				});

			},
			getUserInfo() {
				let userId = uni.getStorageSync('userId')
				this.$Request.get("/app/base/user/info").then(res => {
					if (res.code == 0) {
						this.$queue.setData('avatar', res.data.avatar);
						this.$queue.setData('userId', res.data.userId);
						this.$queue.setData('userName', res.data.userName);
						this.$queue.setData('phone', res.data.phone);
						this.$queue.setData('age', res.data.age);
						this.sex = res.data.sex
						this.age = res.data.age
						this.phone = res.data.phone;
						this.avatar = res.data.avatar;
						this.userName = res.data.userName;
						this.bucket = res.data.bucket
						if (this.userName == null) {
							this.userName = res.data.nickName;
						} else {
							this.userName = res.data.userName;
						}
					}
					uni.hideLoading();
				});


			},
			messagebtn() {
				let that  = this;
				if (!this.userName) {
					uni.showToast({
						title: "用户名不能为空",
						icon: "none"
					})
				} else if (!this.phone) {
					uni.showToast({
						title: "联系电话不能为空",
						icon: "none"
					})
				} else {
					uni.showModal({
						title: '温馨提示',
						content: '确定保存信息',
						success: e => {
							if (e.confirm) {
								this.$Request.postJson("/app/base/user/update", {
									userName: this.userName,
									avatar: this.avatar,
									phone: this.phone,
									sex: this.sex,
									age: this.age,
									userId: uni.getStorageSync('userId')
								}).then(res => {
									if (res.code === 0) {
										uni.showToast({
											title: '保存成功',
											icon: "none"
										})
										that.$queue.setData('avatar',  that.avatar);
										setTimeout(function() {
											uni.navigateBack()
										}, 1000)
									} else {
										uni.showToast({
											title: res.msg,
											icon: "none"
										})
									}
								})
							}
						}
					});
				}
			}
		}

	};
</script>

<style lang="scss">
	page {
		background: linear-gradient(180deg, #eef4ff 0%, #f5f7fa 100%);
		min-height: 100vh;
	}

	/* ================= 表单容器 ================= */
	.usermain {
		background: #ffffff;
		margin: 32upx;
		border-radius: 32upx;
		padding: 16upx 0;
		box-shadow: 0 8upx 32upx rgba(0, 0, 0, 0.04), 0 2upx 8upx rgba(0, 0, 0, 0.02);
	}

	/* ================= 表单项通用 ================= */
	.usermain-item {
		display: flex;
		align-items: center;
		margin: 0 32upx;
		padding: 28upx 0;
		justify-content: space-between;
		border-bottom: 1upx solid #f0f2f5;
		transition: all 0.2s ease;

		&:last-child {
			border-bottom: none;
		}

		> view:first-child {
			font-size: 30upx;
			font-weight: 600;
			color: #1a1a2e;
			flex-shrink: 0;
			min-width: 120upx;
		}

		> view:last-child {
			flex: 1;
			display: flex;
			justify-content: flex-end;
			min-width: 0;
		}
	}

	/* ================= 头像行 ================= */
	.avatar-row {
		padding: 36upx 0;

		image {
			width: 120upx !important;
			height: 120upx !important;
			border-radius: 50%;
			border: 4upx solid #ffffff;
			box-shadow: 0 6upx 20upx rgba(0, 0, 0, 0.1);
			transition: all 0.2s ease;
		}

		button {
			position: relative;
			display: block;
			margin: 0;
			padding: 0;
			box-sizing: border-box;
			text-decoration: none;
			line-height: 1;
			overflow: hidden;
			color: #666666;
			background-color: transparent !important;
			width: auto;
			height: auto;

			&::after {
				border: none;
			}

			image {
				width: 120upx !important;
				height: 120upx !important;
				border-radius: 50%;
				border: 4upx solid #ffffff;
				box-shadow: 0 6upx 20upx rgba(0, 0, 0, 0.1);
			}
		}
	}

	/* ================= 输入框区域 ================= */
	.cu-form-group {
		padding: 0;
		background: transparent;
		text-align: right;
		width: 100%;
		display: flex;
		justify-content: flex-end;

		input {
			background: #f5f7fa;
			font-size: 28upx;
			color: #1a1a2e;
			height: 72upx;
			line-height: 72upx;
			padding: 0 24upx;
			border-radius: 16upx;
			text-align: right;
			caret-color: #2D8FFE;
			transition: all 0.2s ease;
			min-width: 200upx;

			&::placeholder {
				color: #b0b8c8;
				font-size: 26upx;
			}

			&[disabled] {
				background: #f0f2f5;
				color: #b0b8c8;
			}

			&:focus {
				background: #eef4ff;
				box-shadow: 0 0 0 2upx rgba(45, 143, 254, 0.15);
			}
		}
	}

	/* ================= 性别选择 ================= */
	.gender-row {
		.cu-form-group {
			justify-content: flex-end;
		}

		.gender-group {
			width: 100%;
			justify-content: flex-end;
		}
	}

	.u-radio-group {
		display: flex;
		align-items: center;
	}

	/* ================= 底部保存按钮 ================= */
	.footer-btn {
		margin-top: 80upx;
		padding: 0 60upx 60upx;
	}

	.usermain-btn {
		color: #FFFFFF;
		background: linear-gradient(135deg, #2D8FFE 0%, #1a6fd9 100%);
		text-align: center;
		width: 100%;
		height: 92upx;
		font-size: 30upx;
		font-weight: 700;
		line-height: 92upx;
		margin: 0 auto;
		border-radius: 46upx;
		letter-spacing: 4upx;
		box-shadow: 0 8upx 28upx rgba(45, 143, 254, 0.35);
		transition: all 0.2s ease;

		&:active {
			transform: scale(0.98);
			box-shadow: 0 4upx 16upx rgba(45, 143, 254, 0.25);
		}
	}
</style>
