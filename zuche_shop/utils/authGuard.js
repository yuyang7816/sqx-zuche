/**
 * 商户端 TabBar 页鉴权（登录 + 入驻状态）
 * 状态：1待审核 2正常 3已拒绝 4禁用
 */
const LOGIN_PAGE = '/pages/public/login'
const ONBOARD_PAGE = '/my/zhaomu/zhaomu'

/** 需入驻通过(status=2)才可进入的路径前缀 */
export const SHOP_REQUIRED_PREFIXES = [
	'/my/car/',
	'/my/wallet/',
	'/my/order/'
]

export function isLoggedIn() {
	return !!uni.getStorageSync('token')
}

export function requireLogin(options = {}) {
	const { useModal = true } = options
	if (isLoggedIn()) {
		return true
	}
	if (useModal) {
		uni.showModal({
			title: '提示',
			content: '您还未登录，请先登录',
			success(res) {
				if (res.confirm) {
					uni.navigateTo({ url: LOGIN_PAGE })
				}
			}
		})
	} else {
		uni.navigateTo({ url: LOGIN_PAGE })
	}
	return false
}

export function needsShopReady(url) {
	return SHOP_REQUIRED_PREFIXES.some(prefix => (url || '').indexOf(prefix) === 0)
}

export function checkShopReady(shopStatus) {
	if (!uni.getStorageSync('shopId')) {
		uni.showModal({
			title: '提示',
			content: '您还未入驻店铺，请入驻后使用功能',
			confirmText: '前往入驻',
			success(res) {
				if (res.confirm) {
					uni.navigateTo({ url: ONBOARD_PAGE })
				}
			}
		})
		return false
	}
	if (shopStatus == 1) {
		uni.showToast({ title: '入驻信息正在审核中...', icon: 'none' })
		return false
	}
	if (shopStatus == 3) {
		uni.showModal({
			title: '提示',
			content: '商户入驻未通过，请核对信息后重新提交',
			showCancel: false,
			success(res) {
				if (res.confirm) {
					uni.navigateTo({ url: ONBOARD_PAGE })
				}
			}
		})
		return false
	}
	if (shopStatus == 4) {
		uni.showModal({
			title: '提示',
			content: '商户已禁用，请联系平台客服',
			showCancel: false
		})
		return false
	}
	if (shopStatus != 2) {
		uni.showToast({ title: '请先完成门店入驻', icon: 'none' })
		return false
	}
	return true
}

export function guardNav(url, shopStatus) {
	if (!requireLogin()) {
		return false
	}
	if (needsShopReady(url) && !checkShopReady(shopStatus)) {
		return false
	}
	return true
}
