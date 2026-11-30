/**
 * 订单/支付页 openWay：1=支付宝 2=微信 3=余额
 */
import {
	fetchMpLoginEnabled,
	isWeixinBrowser
} from '@/utils/wechatOAuth.js'

const WECHAT_ICON = '/my/static/icon_weixin.png'
const ALIPAY_ICON = '/my/static/zhifubao.png'
const BALANCE_ICON = '/my/static/lingqian.png'

function buildH5OpenList() {
	if (isWeixinBrowser()) {
		return {
			openList: [{
				image: WECHAT_ICON,
				text: '微信',
				id: 2
			}, {
				image: BALANCE_ICON,
				text: '零钱',
				id: 3
			}],
			openWay: 2
		}
	}
	return {
		openList: [{
			image: ALIPAY_ICON,
			text: '支付宝',
			id: 1
		}, {
			image: BALANCE_ICON,
			text: '零钱',
			id: 3
		}],
		openWay: 1
	}
}

/**
 * @param {Object} vm 页面实例
 * @param {Object} [Request] H5 微信内置浏览器下读取公众号登录开关
 */
export function applyOrderOpenList(vm, Request) {
	// #ifdef APP-PLUS
	vm.openList = [{
		image: ALIPAY_ICON,
		text: '支付宝',
		id: 1
	}, {
		image: WECHAT_ICON,
		text: '微信',
		id: 2
	}, {
		image: BALANCE_ICON,
		text: '零钱',
		id: 3
	}]
	vm.openWay = 1
	// #endif

	// #ifdef MP-WEIXIN
	vm.openList = [{
		image: WECHAT_ICON,
		text: '微信',
		id: 2
	}, {
		image: BALANCE_ICON,
		text: '零钱',
		id: 3
	}]
	vm.openWay = 2
	// #endif

	// #ifdef H5
	const applyH5 = (mpEnabled) => {
		uni.setStorageSync('_mpLoginEnabled', mpEnabled ? '1' : '0')
		if (isWeixinBrowser() && !mpEnabled) {
			vm.openList = [{
				image: BALANCE_ICON,
				text: '零钱',
				id: 3
			}]
			vm.openWay = 3
			return
		}
		const h5 = buildH5OpenList()
		vm.openList = h5.openList
		vm.openWay = h5.openWay
	}
	if (isWeixinBrowser() && Request) {
		fetchMpLoginEnabled(Request).then(applyH5)
	} else {
		applyH5(true)
	}
	// #endif
}

/** 微信支付前校验（H5 公众号需 mpOpenId；开关关闭时仅余额支付） */
export function ensureWechatPayReady() {
	// #ifdef H5
	if (!isWeixinBrowser()) {
		return true
	}
	if (uni.getStorageSync('_mpLoginEnabled') === '0') {
		return true
	}
	const mpOpenId = uni.getStorageSync('mpOpenId')
	const token = uni.getStorageSync('token')
	if (!token) {
		uni.showToast({
			title: '请先登录',
			icon: 'none'
		})
		setTimeout(() => {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}, 800)
		return false
	}
	if (!mpOpenId) {
		uni.showToast({
			title: '请完成微信授权后再支付',
			icon: 'none'
		})
		return false
	}
	// #endif
	return true
}

export { isWeixinBrowser }

export default {
	isWeixinBrowser,
	applyOrderOpenList,
	ensureWechatPayReady
}
