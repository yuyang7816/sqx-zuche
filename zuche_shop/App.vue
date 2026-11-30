<script>
	import {
		tryWechatMpOAuth
	} from '@/utils/wechatOAuth.js'
	import {
		pollUnreadMessageCount,
		clearMessageTabBarBadge,
		syncTabBarBadgeFromStorage
	} from '@/utils/tabBarBadge.js'

	export default {
		onLaunch: function() {
			setInterval(() => {
				const userId = uni.getStorageSync('userId')
				if (userId) {
					pollUnreadMessageCount(this.$Request, userId)
				} else {
					clearMessageTabBarBadge()
				}
			}, 3000)
			console.log('App Launch')
			//联系客服方式 1，手机号 2，企业微信  3，客服二维码 323
			this.$Request.postJson('/app/config/info', {
				key: 'sys_customer_type'
			}).then(res => { 
				if (res.code == 0) {
					this.$queue.setData('SelKeFu', res.data.value);
				}
			});
			//联系客服方式手机号
			this.$Request.postJson('/app/config/info', {
				key: 'sys_customer_phone'
			}).then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefuPhone', res.data.value);
				}
			});
			//企业微信客服链接
			this.$Request.postJson('/app/config/info', {
				key: 'sys_wx_customer'
			}).then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefuUrl', res.data.value);
				}
			});
			//企业微信客服appid
			this.$Request.postJson('/app/config/info', {
				key: 'sys_wx_customer_appid'
			}).then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefuAppId', res.data.value);
				}
			});
		},
		onShow: function() {
			console.log('App Show')
			syncTabBarBadgeFromStorage()
			// #ifdef H5
			tryWechatMpOAuth(this.$Request, this.$queue)
			// #endif
		},
		onHide: function() {
			console.log('App Hide')
		}
	}
</script>

<style lang="scss">
	/*每个页面公共css */
	/* 注意要写在第一行，同时给style标签加入lang="scss"属性 */
	@import "@/uni_modules/uview-ui/index.scss";
	// 引入公共样式文件
	@import 'components/colorui/main.css';
	@import 'components/colorui/icon.css';
	@import 'static/css/main.css';
	@import "@/style/main.scss";
</style>