/**
 * 单位操作
 */
export const complete_unit = (num) => (/^[0-9]*$/.test(num) ? num + 'px' : num)
export const remove_unit = numUnit => /^[0-9]*$/.test(numUnit) ? numUnit : /[0-9]*/.exec(numUnit)[0]

/**
 * 根据首页「上门送取 / 异地还车」勾选生成车辆/店铺筛选参数。
 *
 * 语义（店铺能力字段 shop.is_take / shop.is_back，1=支持 2=不支持）：
 * - 勾选上门 → 只查支持上门的店 (isTake=1)
 * - 勾选异地 → 只查支持异地的店 (isBack=1)
 * - 未勾选   → 不传该条件（到店取还可用任意店，含「也支持上门/异地」的店）
 * - 两选都勾 → 两条件同时生效 (AND)
 *
 * 注意：未勾选时绝不能传 2。传 isTake=2 表示「只要不支持上门的店」，
 * 会把德友这类 is_take=1 的店整批误筛掉。
 *
 * @returns {{ isTake?: 1, isBack?: 1 }}
 */
export const buildTakeBackFilter = () => {
	const filter = {}
	if (uni.getStorageSync('isDoor') === true) {
		filter.isTake = 1
	}
	if (uni.getStorageSync('isDistance') === true) {
		filter.isBack = 1
	}
	return filter
}

/**
 * uni get DOM
 */
export const getRect = (_this, identification) => new Promise((resolve, reject) => {
  uni.createSelectorQuery().in(_this).select(identification).boundingClientRect(data => resolve(data)).exec()
})