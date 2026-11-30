<div align="center">

# **省钱兄 JAVA 租车项目全套开源系统（JAVA + Uni-app + Vue）**

**服务端 · 管理端 · 用户端（含商家端）**

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)
[![JDK](https://img.shields.io/badge/JDK-1.8-orange.svg)](docs/服务端-功能说明.md)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.11-6DB33F.svg)](docs/服务端-功能说明.md)
[![Vue](https://img.shields.io/badge/Vue-3-42b883.svg)](zuche_admin/package.json)
[![uni-app](https://img.shields.io/badge/uni--app-用户%2F商家端-2b9939.svg)](zuche_user/manifest.json)

八年沉淀，分批次开源由 AI 辅助开发的系统源码。  
开源为生态，服务才是根基。欢迎各位开发者一同交流。

</div>

---
⭐ 如果觉得项目不错，请点击右上角 Star 收藏支持！您的 Star 是我们持续开源迭代的最大动力！

## **1. 项目简介**

**省钱兄 JAVA 租车项目全套开源系统**是一套面向同城 / 连锁租车业务的系统，内置 **选车订车、异地还车、订单与验车、门店与车辆管理、会员与优惠券、积分商城、钱包提现、邀请推广、在线客服与即时通讯**，采用前后端分离架构，服务端、管理端、C 端用户与 B 端商家应用全套代码开源。

服务端基于 **Spring Boot 2.6.11**（**Java 8**）与 **MyBatis-Plus** 构建，负责接口、数据库，以及短信、对象存储、支付、WebSocket 等外部能力。  
管理端基于 **Vue 3 + Element Plus + Vite** 开发，供平台运营在电脑浏览器中维护车辆、门店、订单、会员、营销、财务与系统设置。  
用户端基于 **uni-app（Vue）** 开发，应用名「码兄租车」，覆盖 H5 与微信小程序：选城市与网点、选车型下单、订单全生命周期、实名、发票、投诉与钱包等。  
商家端 **`zuche_shop`** 同为 uni-app，面向加盟门店：接单、车辆上下架、验车交车、结算与招募等。

本仓库为服务端、管理端与用户 / 商家端全套源码。线上 H5 演示见 [https://zcyh.xianmaxiong.com](https://zcyh.xianmaxiong.com)（与仓库 `zuche_user` 构建产物同源）。

- **官方网站开源计划**：[https://www.xiansqx.com](https://www.xiansqx.com)
- **开源计划**：[https://opensource.xiansqx.cn](https://opensource.xiansqx.cn)
- **官方文档**：[功能说明与运行教程](docs/服务端-运行教程.md)
- **Gitee 仓库**：[https://gitee.com/maxiaodong1996/sqx-zuche.git](https://gitee.com/maxiaodong1996/sqx-zuche.git)
- **GitHub 仓库**：[https://github.com/yuyang7816/sqx-zuche.git](https://github.com/yuyang7816/sqx-zuche.git)


## **2. 移动端界面预览**


<div align="center">

<table>
<tr>
<td align="center" style="padding:4px 6px;"><img src="https://tu.mianyazuju.com/2026/11/10/7a8d6c0a-e68c-40ac-9154-8c468eacd8d7.png" width="148" alt="首页" style="display:block;border-radius:6px;" /><br/>首页</td>
<td align="center" style="padding:4px 6px;"><img src="https://tu.mianyazuju.com/2026/11/10/d50544ab-30ad-4e5b-8650-ae3122b8bdb9.png" width="148" alt="我的" style="display:block;border-radius:6px;" /><br/>我的</td>
<td align="center" style="padding:4px 6px;"><img src="https://tu.mianyazuju.com/2026/11/10/01404a0a-1c6c-4a2f-a54d-c5572586d074.png" width="148" alt="选择车型" style="display:block;border-radius:6px;" /><br/>选择车型</td>
<td align="center" style="padding:4px 6px;"><img src="https://tu.mianyazuju.com/2026/11/10/18e8ed3a-88aa-4dad-827b-8104b82eba73.png" width="148" alt="登录" style="display:block;border-radius:6px;" /><br/>登录</td>
</tr>
</table>

</div>

## **3. 开源说明**

> **【省钱兄科技｜开源计划启动】**
>
> 八年沉淀，我们将分批次开源全套由 AI 辅助开发的系统源码。  
> 本项目采用 **Apache 2.0** 许可协议，源码供学习、技术研究、商业使用、二次开发与参考使用。  
> **开源为生态，服务才是根基；** 欢迎各位开发者一同交流。

## **4. 快速开始**

建议顺序：**先服务端，再管理端，最后用户端 / 商家端。** 管理端和移动端都要等服务端已经启动，才能登录和加载数据。

**说明：** 仓库里**不包含** `node_modules`（体积大、随系统生成）。克隆或下载后，在 **`zuche_admin`** 目录下**必须先执行一次** `npm install`，再启动开发命令。用户端与商家端推荐用 HBuilderX 打开；若 uView 等组件样式异常，可在对应目录执行一次 `npm install`。详细步骤见下方与 [docs](docs/管理端-运行教程.md) 中的运行教程。

### **4.1 服务端**

安装 **JDK 8**、**Maven 3.8+**、**MySQL 8**。新建数据库（建议库名 **`zuche`**，与脚本一致），导入 [`zuche_server/db/zuche.sql`](zuche_server/db/zuche.sql)。本地连接信息在 [`application-dev.yml`](zuche_server/sqx-application/src/main/resources/application-dev.yml) 中配置，**JDBC 里的库名须与建库名相同**。

默认配置文件 [`application.yml`](zuche_server/sqx-application/src/main/resources/application.yml) 中 `spring.profiles.active` 为 **`dev`**。请按本机环境修改 `application-dev.yml` 中的数据库账号密码。

在 `zuche_server` 目录执行 Maven 打包后，运行 `sqx-application` 模块下的 `com.sqx.SqxApplication`。默认 **端口 9293**，上下文路径 **`/sqx_fast`**。API 文档：`http://127.0.0.1:9293/sqx_fast/doc.html`（Knife4j）。

Redis 在部分配置中可按需开启（`sqx.redis.open`）。若打开 Redis 缓存，请同步修改 `application.yml` 中的 `spring.redis` / `redisson` 段。

更完整的模块划分与接口约定见 [服务端功能说明](docs/服务端-功能说明.md) 与 [`zuche_server/README.md`](zuche_server/README.md)。

### **4.2 管理端**

安装 **Node.js 20+**（见 `zuche_admin/package.json` 的 `engines`）。进入 `zuche_admin` 目录，**首次运行前**安装依赖并启动：

```bash
cd zuche_admin
npm install
npm run dev
```

`npm install` 会根据 `package.json` / `package-lock.json` 在本机生成 `node_modules`，只需在依赖变更或新克隆后执行。

开发站点默认端口 **8888**。请将接口地址指向本机服务端（`http://127.0.0.1:9293`，路径 `/sqx_fast`），配置文件见 [`zuche_admin/comment/httpUrl.js`](zuche_admin/comment/httpUrl.js)。

演示管理端账号：`admin` / `123456`（以库中数据为准）。登录页名称是「省钱兄租车系统」。

### **4.3 用户端（C 端）**

**HBuilderX（推荐）：** 打开 `zuche_user` 目录，运行到浏览器或微信开发者工具。应用名称是「码兄租车」，底部两个入口：**首页、我的**。

**依赖安装（样式异常时）：**

```bash
cd zuche_user
npm install
```

开发时请确认 [`zuche_user/common/config.js`](zuche_user/common/config.js) 中的接口地址指向本机或已部署的服务端（线上演示为 `https://zcyh.xianmaxiong.com/sqx_fast`）。本地联调可改为 `http://127.0.0.1:9293/sqx_fast`。

演示用户端账号：**`18892020825` / `123456`**（线上 H5 与演示库；本地以导入数据为准）。

### **4.4 商家端（B 端，可选）**

**HBuilderX：** 打开 `zuche_shop` 目录，运行到浏览器或微信开发者工具。底部三个入口：**首页、订单、我的**。

接口地址在 [`zuche_shop/common/config.js`](zuche_shop/common/config.js) 中配置，需与同一套服务端联调。

短信、微信、支付、对象存储、地图等密钥需自行申请，并在管理端相关配置页填写。

## **5. 文档**

| 想做的事 | 打开哪一份 |
|---|---|
| 把服务端跑起来 | [服务端运行教程](docs/服务端-运行教程.md) |
| 看服务端能做什么 | [服务端功能说明](docs/服务端-功能说明.md) |
| 把管理端跑起来 | [管理端运行教程](docs/管理端-运行教程.md) |
| 看管理端能做什么 | [管理端功能说明](docs/管理端-功能说明.md) |
| 把用户端跑起来 | [用户端运行教程](docs/用户端-运行教程.md) |
| 看用户端能做什么 | [用户端功能说明](docs/用户端-功能说明.md) |

## **6. 目录结构**

仓库根目录只放三端代码、说明和协议。编译出来的 `target`、`dist`、`unpackage`、`node_modules` 是运行时生成的，不需要改。

### **6.1 仓库根目录**

| 路径 | 是什么 |
|---|---|
| `zuche_server` | **服务端**。接口、权限、支付、消息、租车业务模块 |
| `zuche_admin` | **管理端**。平台运营在电脑浏览器里打开的后台 |
| `zuche_user` | **用户端（C 端）**。租客选车、下单、订单与钱包 |
| `zuche_shop` | **商家端（B 端）**。门店接单、车辆与订单、结算 |
| `docs` | 功能说明、运行教程与 README 预览截图 |
| `LICENSE` | Apache License 2.0 全文 |

### **6.2 服务端 `zuche_server`**

| 路径 | 是什么 |
|---|---|
| `sqx-application/src/main/java/com/sqx/SqxApplication.java` | 启动入口。启动成功后控制台会打印「租车启动成功」 |
| `sqx-modules/sqx-app/.../order` | 租车订单、状态流转、退款等 |
| `sqx-modules/sqx-app/.../information` | 车辆信息、品牌、车型、库存 |
| `sqx-modules/sqx-app/.../shop` | 门店、商家、收益 |
| `sqx-modules/sqx-app/.../verifySheet` | 取还车验车单 |
| `sqx-modules/sqx-app/.../coupon` / `vip` | 优惠券、会员套餐与权益 |
| `sqx-modules/sqx-app/.../wallet` / `invite` | 钱包、提现、邀请推广 |
| `sqx-modules/sqx-app/.../im` | 即时通讯、客服相关 |
| `sqx-modules/sqx-system` | 管理员、角色、菜单、系统配置 |
| `sqx-application/src/main/resources` | `application.yml`、`application-dev.yml` 等 |
| `db/zuche.sql` | 数据库脚本，导入前请先建库（建议库名 `zuche`） |

### **6.3 管理端 `zuche_admin`**

| 路径 | 是什么 |
|---|---|
| `src/pages/Home` | 数据中心 / 运营看板 |
| `src/pages/vehicleManagement` | 车辆列表、品牌、车型 |
| `src/pages/dynamic` | 门店、商户、认证审核 |
| `src/pages/orderCenter` | 订单中心、维保 |
| `src/pages/vipPrivilege` | 会员、优惠券、秒杀等营销 |
| `src/pages/userList` | C 端用户 |
| `src/pages/financeList` | 财务中心 |
| `src/pages/bannerList` | 首页装修（轮播） |
| `src/pages/allocationList` | 系统配置 |
| `src/pages/message` | 消息、投诉 |
| `src/pages/Users` / `Role` / `Menu` | 管理员、角色、菜单 |
| `comment/httpUrl.js` | 请求封装与接口根地址 |

### **6.4 用户端 `zuche_user`**

| 路径 | 是什么 |
|---|---|
| `pages/index` | 首页：取还车城市网点、租期、订车入口、活动 banner |
| `pages/my` | 我的：会员、订单、钱包、优惠券、积分、工具入口 |
| `pages/public` | 登录、注册、找回密码 |
| `subpackage/model` | 选车型、车辆详情、下单确认 |
| `subpackage/order` | 订单列表、详情、验车单、违章消息、投诉 |
| `my` | 地址、实名、钱包、发票、VIP、消息、设置等子包 |
| `common/config.js` | 接口与 WebSocket 地址 |
| `pages.json` | 页面路由与底部导航（首页 / 我的） |
| `manifest.json` | 应用名称「码兄租车」、小程序与 H5 配置 |

### **6.5 商家端 `zuche_shop`**

| 路径 | 是什么 |
|---|---|
| `pages/index` | 门店首页与经营概览 |
| `pages/order` | 订单列表与处理 |
| `pages/my` | 我的：钱包、车辆、设置、招募等 |
| `my/order` | 订单详情、验车、合同 |
| `my/car` | 车辆录入与维护 |
| `pages.json` | 底部导航（首页 / 订单 / 我的） |

界面组件使用 **uView（用户端）/ uView UI（商家端）**。订车、支付、验车、结算与 IM 均在移动端完成。

## **7. 核心特性与技术栈**

### **7.1 核心特性**

· **首页选城市、网点、租期，支持异地还车与上门送取**  
· **按品牌 / 价格筛选车型，车辆详情与门店信息**  
· **订单全流程：待付款、待取车、进行中、已完成、取消与退款**  
· **取还车验车单、违章消息、订单投诉**  
· **钻石会员、优惠券、积分商城**  
· **钱包余额、提现、邀请好友与推广收益**  
· **实名认证、开具发票、在线客服与聊天**  
· **商家端：门店车辆、接单、结算与招募**  
· **管理端车辆 / 门店 / 订单 / 营销 / 财务 / 系统配置**  
· **短信登录、微信登录（需配置）、地图选点**

业务细节见 [服务端功能说明](docs/服务端-功能说明.md) 与 Knife4j `doc.html`。

版本以仓库里的配置文件为准。没写死版本号的，按上文快速开始安装对应大版本即可。

### **7.2 服务端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 语言 | **Java** | **1.8** | 整个服务端 |
| 框架 | **Spring Boot** | **2.6.11** | 提供网页接口，默认端口 `9293`，路径 `/sqx_fast` |
| 持久化 | **MyBatis-Plus** | **3.5.3.2** | 读写 MySQL |
| 构建 | **Maven** | 3.8 及以上 | 下载依赖、编译、启动 |
| 数据库 | **MySQL** | 8.0 及以上 | 业务数据，脚本 `db/zuche.sql`，建议库名 `zuche` |
| 连接池 | **Druid** | 随工程 | 管理数据库连接 |
| 缓存 | **Redis / Redisson** | 可选 | 登录态、分布式锁等 |
| 接口文档 | **Knife4j / SpringDoc** | 4.x | 浏览器打开 `doc.html` |
| 安全 | **Shiro + JWT** | 随工程 | 管理端与 App 认证 |
| 对象存储 | 本地 / **阿里云 OSS** 等 | 随工程 | 图片、合同等 |
| 支付 | 微信、支付宝等 | 随工程 | 订单、会员。密钥需自行申请 |
| 实时 | **WebSocket** | 随工程 | 客服与聊天 |

### **7.3 管理端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 运行环境 | **Node.js** | **20+** | 安装依赖、启动开发网站 |
| 页面框架 | **Vue** | **3.5** | 后台每一个页面 |
| 构建 | **Vite** | **7.x** | 开发时热更新，默认端口 `8888` |
| 界面组件 | **Element Plus** | **2.x** | 表格、表单、弹窗、菜单 |
| 页面跳转 | **Vue Router** | **4.x** | 登录页、看板和各业务页的地址 |
| 状态 | **Pinia** | **3.x** | 记住登录等信息 |
| 请求 | **Axios** | **1.x** | 把操作发给服务端 |

### **7.4 用户端与商家端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 框架 | **uni-app** | Vue 2/3 语法 | 同一套页面可运行到浏览器、微信小程序、App |
| 开发工具 | **HBuilderX** 或 CLI | 正式版 | 编译并运行 |
| 界面组件 | **uView / uView UI** | 2.x | 按钮、表单、轮播、弹窗等 |
| 地图 | 内置地图模块 | 随配置 | 选网点、导航 |
| 浏览器预览 | H5 | 以控制台为准 | 电脑上看用户端 |
| 微信小程序 | 微信开发者工具 | 可选 | 需自己的小程序 AppId |

## **8. 开源协议**

<div align="center">

本仓库使用 **Apache License 2.0**

全文见 [LICENSE](LICENSE)

</div>

## **9. 社区与支持**

运行、二次开发或商务合作，可以联系 **省钱兄科技**。

使用过程中如果接口起不来、页面打不开，先按本文 **4. 快速开始** 和 `docs` 里的运行教程排查。短信、微信、支付、对象存储等密钥需要自行申请，并在管理端系统配置中填写。仍解决不了时，可通过官方渠道说明你的环境和报错。

当前项目正在测试中，如遇到 BUG，可自行修复或者留言反馈，我们将第一时间进行版本迭代。  
欢迎一起交流学习。开源是把源码开放出来，具体落地、定制和长期维护仍由服务来承接。

<div align="center">

<img src="docs/images/community-qr.jpg" alt="省钱兄科技二维码" width="220" />

**省钱兄科技**

</div>
