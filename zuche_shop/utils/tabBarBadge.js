/** TabBar 角标：仅在 TabBar 页面调用，避免 setTabBarBadge:fail not TabBar page */
const TAB_BAR_PAGES = ['pages/index/index', 'pages/order/index', 'pages/my/index']
const BADGE_TAB_INDEX = 2

function isTabBarPage() {
	const pages = getCurrentPages()
	const current = pages[pages.length - 1]
	return !!(current && current.route && TAB_BAR_PAGES.includes(current.route))
}

function safeSetTabBarBadge(text) {
	if (!isTabBarPage()) return
	const ret = uni.setTabBarBadge({
		index: BADGE_TAB_INDEX,
		text
	})
	if (ret && typeof ret.catch === 'function') {
		ret.catch(() => {})
	}
}

function safeRemoveTabBarBadge() {
	if (!isTabBarPage()) return
	const ret = uni.removeTabBarBadge({
		index: BADGE_TAB_INDEX
	})
	if (ret && typeof ret.catch === 'function') {
		ret.catch(() => {})
	}
}

export function updateMessageTabBarBadge(totalCount) {
	const count = Number(totalCount) || 0
	if (count > 0) {
		uni.setStorageSync('messageCount', count)
		safeSetTabBarBadge(count > 99 ? '99+' : String(count))
	} else {
		uni.removeStorageSync('messageCount')
		safeRemoveTabBarBadge()
	}
}

export function clearMessageTabBarBadge() {
	uni.removeStorageSync('messageCount')
	safeRemoveTabBarBadge()
}

/** 进入 TabBar 页时，根据缓存同步角标 */
export function syncTabBarBadgeFromStorage() {
	const count = Number(uni.getStorageSync('messageCount') || 0)
	if (count > 0) {
		safeSetTabBarBadge(count > 99 ? '99+' : String(count))
	} else {
		safeRemoveTabBarBadge()
	}
}

export function parseUnreadTotal(data) {
	if (typeof data === 'number') {
		return Number(data) || 0
	}
	if (!data || typeof data !== 'object') {
		return 0
	}
	return Number(data.chatCount || 0) + Number(data.messageCount || 0)
}

export function pollUnreadMessageCount(request, userId) {
	if (!userId) {
		clearMessageTabBarBadge()
		return Promise.resolve()
	}
	return request.postT('/app/messages/readCount', {
		userId
	}).then(res => {
		if (res.code === 0) {
			updateMessageTabBarBadge(parseUnreadTotal(res.data))
		} else {
			clearMessageTabBarBadge()
		}
	}).catch(() => {})
}
