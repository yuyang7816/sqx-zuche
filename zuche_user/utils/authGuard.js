/**
 * 用户端 TabBar 页登录鉴权
 */
const LOGIN_PAGE = '/pages/public/login'

export function isLoggedIn() {
	return !!(uni.getStorageSync('token') && uni.getStorageSync('userId'))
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
