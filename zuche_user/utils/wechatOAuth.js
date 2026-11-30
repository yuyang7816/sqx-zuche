/**
 * H5 微信内置浏览器 — 公众号 OAuth 登录与 mpOpenId 绑定
 * 受系统配置 sys_wechat_mp_login_open 控制，默认关闭
 */

const MP_LOGIN_CONFIG_KEY = 'sys_wechat_mp_login_open'

function isConfigYes(val) {
	if (val == null || val === '') {
		return false
	}
	const v = String(val).trim()
	return v === '是' || v === '1' || v === 'true'
}

export function isWeixinBrowser() {
	return /micromessenger/i.test((typeof navigator !== 'undefined' && navigator.userAgent) || '')
}

/** 是否开启公众号登录（未配置时默认 false） */
export function fetchMpLoginEnabled(Request) {
	return Request.postJson('/app/config/info', {
		key: MP_LOGIN_CONFIG_KEY
	}).then(res => {
		if (res.code === 0 && res.data) {
			return isConfigYes(res.data.value)
		}
		return false
	}).catch(() => false)
}

function parseOAuthCode() {
	if (typeof window === 'undefined') {
		return ''
	}
	const href = window.location.href
	const query = href.split('?')[1] || ''
	const hashQuery = (href.split('#')[1] || '').split('?')[1] || ''
	const merged = query ? query + '&' + hashQuery : hashQuery
	const params = new URLSearchParams(merged)
	return params.get('code') || ''
}

function stripOAuthParamsFromUrl() {
	if (typeof window === 'undefined') {
		return
	}
	try {
		const url = new URL(window.location.href)
		url.searchParams.delete('code')
		url.searchParams.delete('state')
		const hash = url.hash || ''
		if (hash.indexOf('?') !== -1) {
			const [hashPath, hashSearch] = hash.split('?')
			const hp = new URLSearchParams(hashSearch || '')
			hp.delete('code')
			hp.delete('state')
			const rest = hp.toString()
			url.hash = rest ? hashPath + '?' + rest : hashPath
		}
		window.history.replaceState({}, document.title, url.toString())
	} catch (e) {
		// ignore
	}
}

function saveLoginResult(resData, queue) {
	uni.setStorageSync('token', resData.token)
	uni.setStorageSync('userId', resData.user.userId)
	uni.setStorageSync('phone', resData.user.phone)
	uni.setStorageSync('userName', resData.user.userName)
	uni.setStorageSync('myInvitationCode', resData.user.invitationCode)
	uni.setStorageSync('avatar', resData.user.avatar ? resData.user.avatar : '/static/logo.png')
	if (resData.user.mpOpenId) {
		uni.setStorageSync('mpOpenId', resData.user.mpOpenId)
	}
	if (queue) {
		queue.setData('token', resData.token)
		queue.setData('userId', resData.user.userId)
	}
}

function bindMpOpenIdIfNeeded(Request) {
	const token = uni.getStorageSync('token')
	const mpOpenId = uni.getStorageSync('mpOpenId')
	if (!token || !mpOpenId) {
		return Promise.resolve()
	}
	return Request.postJson('/app/base/auth/bindMpOpenId', {
		mpOpenId: mpOpenId
	}).catch(() => {})
}

function redirectWechatOAuth(appId) {
	if (!appId || typeof window === 'undefined') {
		return
	}
	const redirectUri = encodeURIComponent(window.location.href.split('#')[0])
	const scope = 'snsapi_userinfo'
	window.location.href = 'https://open.weixin.qq.com/connect/oauth2/authorize?appid=' + appId +
		'&redirect_uri=' + redirectUri +
		'&response_type=code&scope=' + scope + '&state=mp_oauth#wechat_redirect'
}

/**
 * App.vue onShow 调用
 */
export function tryWechatMpOAuth(Request, queue) {
	// #ifndef H5
	return Promise.resolve()
	// #endif
	// #ifdef H5
	if (!isWeixinBrowser()) {
		return Promise.resolve()
	}

	const token = uni.getStorageSync('token')
	const code = parseOAuthCode()

	return fetchMpLoginEnabled(Request).then(enabled => {
		if (!enabled) {
			if (code) {
				stripOAuthParamsFromUrl()
			}
			if (token) {
				return bindMpOpenIdIfNeeded(Request)
			}
			return
		}

		if (code) {
			return Request.get('/app/base/auth/wxMpLogin', {
				code: code
			}).then(res => {
				stripOAuthParamsFromUrl()
				if (res.code !== 0 || !res.data) {
					return
				}
				uni.setStorageSync('mpOpenId', res.data.openid)
				uni.setStorageSync('openId', res.data.openid)
				if (res.data.bindPhone && res.data.loginVO) {
					saveLoginResult(res.data.loginVO, queue)
				}
			}).catch(() => {}).then(() => {
				if (token) {
					return bindMpOpenIdIfNeeded(Request)
				}
			})
		}

		if (token) {
			return bindMpOpenIdIfNeeded(Request)
		}

		return Request.postJson('/app/config/info', {
			key: 'sys_wechat_h5_appid'
		}).then(appRes => {
			let appId = (appRes.code === 0 && appRes.data && appRes.data.value) ? appRes.data.value : ''
			if (!appId && queue && queue.getWxAppid) {
				appId = queue.getWxAppid()
			}
			if (appId && !parseOAuthCode()) {
				redirectWechatOAuth(appId)
			}
		})
	})
	// #endif
}

/**
 * 手机号登录成功后绑定 mpOpenId
 */
export function bindMpOpenIdAfterLogin(Request) {
	const mpOpenId = uni.getStorageSync('mpOpenId')
	if (!mpOpenId || !uni.getStorageSync('token')) {
		return Promise.resolve()
	}
	return fetchMpLoginEnabled(Request).then(enabled => {
		if (!enabled) {
			return
		}
		return Request.postJson('/app/base/auth/bindMpOpenId', {
			mpOpenId: mpOpenId
		}).catch(() => {})
	})
}

export default {
	tryWechatMpOAuth,
	bindMpOpenIdAfterLogin,
	fetchMpLoginEnabled,
	isWeixinBrowser
}
