<template>
  <div class="menu">
    <div style="display: inline-block;font-size:18px;margin: 10px;">
      <a href="#" @click="prev" style="text-decoration:none;font-size: 14px;">
        返回
      </a>
      <span style="display: inline-block;margin: 0 15px;color: #D9D9D9;">|</span>
      <span>商户详情</span>
    </div>
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">


      <el-tab-pane label="门店统计" name="first">
        <!-- <div style="display: inline-block;">
          <span>开始时间：</span>
          <el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right" type="date"
            format="YYYY-MM-DD" value-format="YYYY-MM-DD" date-format="MMM DD, YYYY" placeholder="选择开始时间">
          </el-date-picker>&nbsp;&nbsp;&nbsp;
          <span>截止时间：</span>
          <el-date-picker style="width: 160px;margin-left: 10px;" v-model="endTime" align="right" type="date"
            format="YYYY-MM-DD" value-format="YYYY-MM-DD" date-format="MMM DD, YYYY" placeholder="选择截止时间">
          </el-date-picker>
          <el-button style="margin-left:15px;" size="small" type="primary" icon="document"
            @click="timeDate2">查询</el-button>
        </div> -->
        <el-row :gutter="20" style="margin-top: 40px;" v-loading="menuLoading">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeData.totalRevenue ? rechargeData.totalRevenue : 0 }}</div>
                <div class="stat-label">总收益金额</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeData.totalCar ? rechargeData.totalCar : 0 }}</div>
                <div class="stat-label">累计车辆</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeData.orderNum ? rechargeData.orderNum : 0 }}</div>
                <div class="stat-label">累计单量</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeData.userNum ? rechargeData.userNum : 0 }}</div>
                <div class="stat-label">累计用户</div>
              </div>
            </el-card>
          </el-col>
        </el-row>
        <div style="margin: 20px;color: #666;font-size: 18px;font-weight: 600;">收益数据</div>
        <el-row :gutter="20" style="margin-top: 40px;" v-loading="menuLoading">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataSy.totalRevenue ? rechargeDataSy.totalRevenue : 0 }}</div>
                <div class="stat-label">总收益</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataSy.todayRevenue ? rechargeDataSy.todayRevenue : 0 }}</div>
                <div class="stat-label">本日收益</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataSy.monthRevenue ? rechargeDataSy.monthRevenue : 0 }}</div>
                <div class="stat-label">本月收益</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataSy.monthWithdraw ? rechargeDataSy.monthWithdraw : 0 }}</div>
                <div class="stat-label">本月提现</div>
              </div>
            </el-card>
          </el-col>
        </el-row>
        <div style="margin: 20px;color: #666;font-size: 18px;font-weight: 600;">订单统计</div>
        <el-row :gutter="20" style="margin-top: 40px;" v-loading="menuLoading">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataDd.waitPickupCarNum ? rechargeDataDd.waitPickupCarNum : 0 }}
                </div>
                <div class="stat-label">待取车订单</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataDd.towardNum ? rechargeDataDd.towardNum
                  : 0
                  }}
                </div>
                <div class="stat-label">进行中订单</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataDd.returnedCarNum ? rechargeDataDd.returnedCarNum : 0 }}</div>
                <div class="stat-label">已还车订单</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataDd.canceledNum ? rechargeDataDd.canceledNum : 0 }}</div>
                <div class="stat-label">已取消订单</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataDd.updateReturnedCarNum ? rechargeDataDd.updateReturnedCarNum :
                  0 }}</div>
                <div class="stat-label">修改还车地点订单</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataDd.updateTakeCarNum ? rechargeDataDd.updateTakeCarNum : 0 }}
                </div>
                <div class="stat-label">修改取车地点订单</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataDd.updateTakeAndReturnTimeNum ?
                  rechargeDataDd.updateTakeAndReturnTimeNum : 0 }}</div>
                <div class="stat-label">修改取还时间订单</div>
              </div>
            </el-card>
          </el-col>
        </el-row>
        <div style="margin: 20px;color: #666;font-size: 18px;font-weight: 600;">车辆统计</div>
        <el-row :gutter="20" style="margin-top: 40px;" v-loading="menuLoading">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataCl.totalCar ? rechargeDataCl.totalCar : 0 }}</div>
                <div class="stat-label">总车辆</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ rechargeDataCl.totalFreeCar ? rechargeDataCl.totalFreeCar : 0 }}</div>
                <div class="stat-label">空闲车辆</div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </el-tab-pane>
      <!-- <el-tab-pane label="门店收益" name="shouyi">
        <div style="display: inline-block;">
          <span>时间：</span>
          <el-date-picker v-model="endTime" type="month" placeholder="选择时间" format="YYYY-MM" value-format="YYYY-MM" />
          <el-button style="margin-left:15px;" size="small" type="primary" icon="document"
            @click="timeDate3">查询</el-button>
        </div>
        <el-row :gutter="20" style="margin-top: 40px;" v-loading="menuLoading">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiData.balance ? dongtaiData.balance : 0 }}</div>
                <div class="stat-label">总收益</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiData.orderNum ? dongtaiData.orderNum : 0 }}</div>
                <div class="stat-label">订单总数</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiData.completeOrderNum ? dongtaiData.completeOrderNum : 0 }}</div>
                <div class="stat-label">完成订单数</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiData.unfinishedOrderNum ? dongtaiData.unfinishedOrderNum : 0 }}</div>
                <div class="stat-label">未完成订单数</div>
              </div>
            </el-card>
          </el-col>
        </el-row>
        <el-row :gutter="20" style="margin-top: 40px;" v-loading="menuLoading">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiData.cancelOrderNum ? dongtaiData.cancelOrderNum : 0 }}</div>
                <div class="stat-label">取消订单数</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiData.refundOrderNum ? dongtaiData.refundOrderNum : 0 }}</div>
                <div class="stat-label">退款订单数</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiData.cancelOrderAmount ? dongtaiData.cancelOrderAmount : 0 }}</div>
                <div class="stat-label">取消订单总额</div>
              </div>
            </el-card>
          </el-col>
        </el-row> -->
      <!-- <div style="margin: 20px;color: #666;font-size: 18px;font-weight: 600;">结算明细</div>
        <div style="display: inline-block;margin: 5px;">
          <span>订单号 ：</span>
          <el-input v-model="phoneT" placeholder="请输入订单号" style="width: 150px;" />
        </div>
        <div style="display: inline-block;">
          <span>开始时间：</span>
          <el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right" type="date"
            format="YYYY-MM-DD" date-format="MMM DD, YYYY" placeholder="选择开始时间">
          </el-date-picker>&nbsp;&nbsp;&nbsp;
          <span>截止时间：</span>
          <el-date-picker style="width: 160px;margin-left: 10px;" v-model="endTime" align="right" type="date"
            format="YYYY-MM-DD" date-format="MMM DD, YYYY" placeholder="选择截止时间">
          </el-date-picker>
          <el-button style="margin-left:15px;" size="small" type="primary" icon="document"
            @click="timeDate2">查询</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="rechargeData" style="width: 100%">
          <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
          <el-table-column prop="money" label="支付金额"></el-table-column>
          <el-table-column prop="classify" label="支付类型" width="100">
            <template #default="scope">
              <span v-if="scope.row.classify == 1">注册</span>
              <span v-if="scope.row.classify == 2">购买</span>
              <span v-if="scope.row.classify == 3">提现</span>
            </template>
</el-table-column>
<el-table-column prop="state" label="状态" width="100" fixed="right">
  <template #default="scope">
              <span v-if="scope.row.state == 1">待支付</span>
              <span v-if="scope.row.state == 2">支付成功</span>
              <span v-if="scope.row.state == 3">支付失败</span>
            </template>
</el-table-column>
<el-table-column prop="createTime" label="创建时间"></el-table-column>
</el-table>
<el-row class="el-rows">
  <el-col :span="24">
    <div class="topBtn flex align-center justify-end">
      <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="rechargeSelect()" />
    </div>
  </el-col>
</el-row> -->
      <!-- </el-tab-pane> -->
      <el-tab-pane label="收益明细" name="nine">
        <el-table v-loading="tableDataLoading" :data="tousuData">
          <el-table-column prop="id" label="编号" width="100"></el-table-column>
          <el-table-column prop="title" label="标题"></el-table-column>
          <el-table-column prop="description" label="内容"></el-table-column>
          <el-table-column prop="amount" label="金额" width="100">
            <template #default="scope">
              <span style="color: #f56c6c;" v-if="scope.row.direction == 2">- {{ scope.row.amount }}</span>
              <span style="color: #006600;" v-if="scope.row.direction == 1">+ {{ scope.row.amount }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="qingqiuSelect()" />
            </div>
          </el-col>
        </el-row>
      </el-tab-pane>
      <!-- <el-tab-pane label="钱包明细" name="second">
        <el-table :data="walletData" v-loading="tableDataLoading" style="width: 100%">
          <el-table-column prop="id" label="编号" width="100"></el-table-column>
          <el-table-column prop="title" label="标题"></el-table-column>
          <el-table-column prop="content" label="内容"></el-table-column>
          <el-table-column prop="money" label="金额" width="100">
            <template #default="scope">
              <span style="color: #f56c6c;" v-if="scope.row.type == 2">- {{ scope.row.money }}</span>
              <span style="color: #006600;" v-if="scope.row.type == 1">+ {{ scope.row.money }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="walletSelect()" />
            </div>
          </el-col>
        </el-row>
      </el-tab-pane> -->
      <el-tab-pane label="提现记录" name="third">
        <el-table v-loading="tableDataLoading" :data="withdrawData">
          <el-table-column fixed prop="id" label="编号" width="80">
          </el-table-column>
          <el-table-column prop="userName" label="用户昵称" width="150">
            <template #default="scope">
              <el-button size="mini" style="color: #008000;background: #fff;border: none;padding: 0;" type="primary"
                :disabled="!isAuth('userList:details')" @click="updates(scope.row)">
                {{ scope.row.userName ? scope.row.userName : '未绑定' }}
              </el-button>
            </template>
          </el-table-column>
          <el-table-column prop="phone" label="手机号" width="150">
          </el-table-column>
          <el-table-column prop="orderNumber" label="订单号" width="150">
          </el-table-column>
          <el-table-column prop="zhifubao" label="支付宝账号" width="150">
          </el-table-column>
          <el-table-column prop="zhifubaoName" label="支付宝名称" width="100">
          </el-table-column>
          <el-table-column prop="wxImg" label="收款二维码" width="150">
            <template #default="scope">
              <div v-if="scope.row.wxImg">
                <img style="width: 50px; height: 50px" :src="scope.row.wxImg" alt="">
              </div>
              <div v-else>-</div>
            </template>
          </el-table-column>
          <el-table-column prop="classify" label="提现方式" width="100">
            <template #default="scope">
              <span v-if="scope.row.classify == 1">支付宝</span>
              <span v-else-if="scope.row.classify == 2">微信</span>
            </template>
          </el-table-column>
          <el-table-column prop="money" label="提现金额" width="100">
          </el-table-column>
          <el-table-column prop="state" label="状态" width="100">
            <template #default="scope">
              <span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 0">待转账</span>
              <span v-if="scope.row.state == 1">已转账</span>
              <span v-if="scope.row.state == 5">已拒绝</span>
            </template>
          </el-table-column>
          <el-table-column prop="refund" label="审核说明" width="220">
          </el-table-column>
          <el-table-column prop="outAt" label="转账/拒绝时间" width="160">
          </el-table-column>
          <el-table-column prop="createAt" label="创建时间" width="160">
          </el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="withdrawSelect()" />
            </div>
          </el-col>
        </el-row>
      </el-tab-pane>
      <el-tab-pane label="车辆管理" name="guanzhu">
        <!-- <div style="display: inline-block;margin: 5px;">
          <span>服务名称 ：</span>
          <el-input v-model="userNameT" placeholder="请输入用户名称" style="width: 150px;" />
        </div> -->
        <div style="text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="primary" @click="addChangeU()"
            :disabled="!isAuth('vehicleList:add')">新增</el-button>
        </div>

        <el-table v-loading="tableDataLoading" :data="friendData">
          <el-table-column prop="id" label="编号" width="80" fixed="left">
          </el-table-column>
          <!-- <el-table-column prop="shopName" label="店铺名称" min-width="170" fixed="left">
          </el-table-column> -->
          <el-table-column prop="brandName" label="车辆品牌">
          </el-table-column>
          <el-table-column prop="modelName" label="车辆型号">
          </el-table-column>
          <el-table-column prop="typeName" label="车辆种类">
          </el-table-column>
          <el-table-column prop="colorName" label="车辆颜色">
          </el-table-column>
          <el-table-column prop="energyName" label="能源类型">
          </el-table-column>
          <el-table-column prop="structureName" label="车辆结构">
          </el-table-column>
          <el-table-column prop="lightTypeName" label="车辆灯光">
          </el-table-column>
          <el-table-column prop="gearbox" label="变速箱">
          </el-table-column>
          <el-table-column prop="licencePlate" label="车牌号码">
          </el-table-column>
          <el-table-column prop="chargingPort" label="充电口">
          </el-table-column>
          <el-table-column prop="fuelOil" label="燃油标号">
          </el-table-column>
          <el-table-column prop="tankCapacity" label="油箱容量">
          </el-table-column>
          <el-table-column prop="seatNum" label="座位数">
          </el-table-column>
          <el-table-column prop="seatName" label="座椅名称">
          </el-table-column>
          <el-table-column prop="price" label="日均价格">
          </el-table-column>
          <el-table-column prop="vipPrice" label="会员价格">
          </el-table-column>
          <el-table-column prop="depositPrice" label="车辆押金">
          </el-table-column>
          <el-table-column prop="violationRuleDepositPrice" label="违章押金">
          </el-table-column>
          <el-table-column prop="cover" label="封面图">
            <template #default="scope">
              <img v-if="scope.row.cover" style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.cover" alt="">
            </template>
          </el-table-column>
          <el-table-column prop="slideshow" label="轮播图" width="200">
            <template #default="scope">
              <div v-if="scope.row.slideshow">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                  v-for="(item, index) in scope.row.slideshow.split(',')" :key="index">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="item" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="bluetooth" label="有无蓝牙">
            <template #default="scope">
              <span v-if="scope.row.bluetooth == 1">有</span>
              <span v-if="scope.row.bluetooth == 2">无</span>
            </template>
          </el-table-column>
          <el-table-column prop="skylight" label="有无天窗">
            <template #default="scope">
              <span v-if="scope.row.skylight == 1">有</span>
              <span v-if="scope.row.skylight == 2">无</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160">
          </el-table-column>
          <el-table-column prop="status" label="状态" fixed="right" width="100">
            <template #default="scope">
              <div v-if="scope.row.status == 1" style="color: #13ce66;">空闲</div>
              <div v-if="scope.row.status == 2" style="color: #ff4949;">禁用</div>
              <div v-if="scope.row.status == 3" style="color: orange;">租赁中</div>
              <el-button size="small" type="primary" plain @click="statusChange(scope.row)" style="margin: 5px;"
                :disabled="!isAuth('vehicleList:update')">修改</el-button>
              <!-- <el-switch v-model="scope.row.status" class="ml-2"
                      style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949"
                      @change="changeBtn(scope.row)" :active-value="1" :inactive-value="2" /> -->
            </template>
          </el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;"
                :disabled="!isAuth('vehicleList:update')">修改</el-button>
              <el-button size="small" type="danger" :disabled="!isAuth('vehicleList:delete')"
                @click="deleteChangeFw(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="haoyouSelect()" />
            </div>
          </el-col>
        </el-row>
      </el-tab-pane>
      <el-tab-pane label="订单管理" name="fensi">
        <div style="display: inline-block;margin: 5px;">
          <span>状态 ：</span>
          <el-select v-model="stateT" class="m-2" placeholder="请选择状态" style="width: 150px;" @change="getUserList">
            <el-option v-for="(item, index) in statusData" :key="index" :label="item.label" :value="item.value" />
          </el-select>
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>用户名称 ：</span>
          <el-input v-model="userNameT" placeholder="请输入用户名称" style="width: 150px;" />
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>订单号 ：</span>
          <el-input v-model="phoneT" placeholder="请输入订单号" style="width: 150px;" />
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>是否到店 ：</span>
          <el-select v-model="visitedT" class="m-2" placeholder="请选择是否到店" style="width: 150px;" @change="getUserList">
            <el-option v-for="(item, index) in visitedData" :key="index" :label="item.label" :value="item.value" />
          </el-select>
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>订单类型 ：</span>
          <el-select v-model="classifyT" class="m-2" placeholder="请选择订单类型" style="width: 150px;" @change="getUserList">
            <el-option v-for="(item, index) in classifyData" :key="index" :label="item.label" :value="item.value" />
          </el-select>
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>开始时间：</span>
          <el-date-picker style="width: 150px;" v-model="startTime" align="right" type="date" format="YYYY-MM-DD"
            date-format="MMM DD, YYYY" placeholder="选择开始时间">
          </el-date-picker>
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>截止时间：</span>
          <el-date-picker style="width: 150px;" v-model="endTime" align="right" type="date" format="YYYY-MM-DD"
            date-format="MMM DD, YYYY" placeholder="选择截止时间">
          </el-date-picker>
        </div>
        <el-button type="primary" size="small" @click="fensiSelect">刷新</el-button>
        <el-button type="warning" size="small" @click="clearBtn">重置</el-button>
        <el-table v-loading="tableDataLoading" :data="friendData">
          <el-table-column prop="id" label="编号" width="60" fixed="left" />
          <el-table-column label="下单用户" fixed="left">
            <template #default="scope">
              <span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">{{ scope.row.userName
                ?
                scope.row.userName : '未绑定' }}</span>
            </template>
          </el-table-column>
          <el-table-column label="用车用户" fixed="left">
            <template #default="scope">
              <span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userInfoId)">{{
                scope.row.renterName
                  ?
                  scope.row.renterName : '未绑定' }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="renterPhone" label="用车人手机号"></el-table-column>
          <el-table-column prop="renterIdentity" label="用车人身份证号"></el-table-column>
          <el-table-column prop="contractUrl" label="合同上传路径" width="200"></el-table-column>
          <el-table-column prop="fineAmount" label="违章金额"></el-table-column>
          <el-table-column prop="fineUrl" label="违章信息图片">
            <template #default="scope">
              <div v-if="scope.row.fineUrl">
                <img style="width: 50px; height: 50px" :src="scope.row.fineUrl" alt="">
              </div>
              <div v-else>-</div>
            </template>
          </el-table-column>

          <el-table-column prop="takeAddress" label="原取车地点" width="300">
            <template #default="scope">
              <div>地址：{{ scope.row.takeAddress }}</div>
              <div>经度：{{ scope.row.takeLng }}</div>
              <div>纬度：{{ scope.row.takeLat }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="backAddress" label="原还车地点" width="300">
            <template #default="scope">
              <div>地址：{{ scope.row.backAddress }}</div>
              <div>经度：{{ scope.row.backLng }}</div>
              <div>纬度：{{ scope.row.backLat }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="updateTakeAddress" label="修改的取车地点" width="300">
            <template #default="scope">
              <div>地址：{{ scope.row.updateTakeAddress }}</div>
              <div>经度：{{ scope.row.updateTakeLng }}</div>
              <div>纬度：{{ scope.row.updateTakeLat }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="updateBackAddress" label="修改的还车地点" width="300">
            <template #default="scope">
              <div>地址：{{ scope.row.updateBackAddress }}</div>
              <div>经度：{{ scope.row.updateBackLng }}</div>
              <div>纬度：{{ scope.row.updateBackLat }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="deductDeposit" label="扣除的押金"></el-table-column>
          <el-table-column prop="rentDays" label="租借天数" width="170"></el-table-column>
          <el-table-column prop="remark" label="审核备注"></el-table-column>
          <el-table-column prop="userEmail" label="用户邮箱"></el-table-column>
          <el-table-column prop="isTake" label="是否上门取送">
            <template #default="scope">
              <div v-if="scope.row.isTake == 1">是</div>
              <div v-else>否</div>
            </template>
          </el-table-column>
          <el-table-column prop="isBack" label="是否异地还车">
            <template #default="scope">
              <div v-if="scope.row.isBack == 1">是</div>
              <div v-else>否</div>
            </template>
          </el-table-column>
          <el-table-column prop="orderIsPay" label="是否已支付">
            <template #default="scope">
              <div v-if="scope.row.orderIsPay == 1">是</div>
              <div v-else>否</div>
            </template>
          </el-table-column>
          <el-table-column prop="isInvoice" label="是否开票">
            <template #default="scope">
              <div v-if="scope.row.isInvoice == 1">未开票</div>
              <div v-if="scope.row.isInvoice == 2">开票中</div>
              <div v-if="scope.row.isInvoice == 3">已开票</div>
            </template>
          </el-table-column>
          <!-- <el-table-column prop="deliveryCompany" label="物流公司(配送方式)"></el-table-column>
          <el-table-column prop="deliverySn" label="物流单号"></el-table-column> -->
          <el-table-column prop="receiverName" label="用户姓名" width="170"></el-table-column>
          <el-table-column prop="receiverPhone" label="用户电话" width="170"></el-table-column>
          <!-- <el-table-column prop="receiverPostCode" label="收货人邮编" width="170"></el-table-column>
          <el-table-column prop="receiverProvince" label="地址" width="200">
            <template #default="scope">
              {{ scope.row.receiverProvince }}{{ scope.row.receiverCity }}{{ scope.row.receiverDistrict }} {{
                scope.row.receiverAddress }}
            </template>
          </el-table-column> -->

          <el-table-column prop="shopName" label="店铺名称"></el-table-column>
          <el-table-column prop="modelName" label="车辆型号"></el-table-column>
          <el-table-column prop="brandName" label="车辆品牌"></el-table-column>
          <el-table-column prop="orderNo" label="订单编号"></el-table-column>
          <el-table-column prop="isCheck" label="是否已上传取车验车单">
            <template #default="scope">
              <div v-if="scope.row.isCheck == 1">是</div>
              <div v-else>否</div>
            </template>
          </el-table-column>
          <el-table-column prop="isCheckBack" label="是否已上传还车验车单">
            <template #default="scope">
              <div v-if="scope.row.isCheckBack == 1">是</div>
              <div v-else>否</div>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column prop="isApproval" label="审核状态" fixed="right">
            <template #default="scope">
              <div v-if="scope.row.isApproval == 1">已通过</div>
              <div v-else-if="scope.row.isApproval == 2">已拒绝</div>
              <div v-else-if="scope.row.isApproval == 3">待审核</div>
              <div v-else>-</div>
            </template>
          </el-table-column>
          <el-table-column prop="isComment" label="是否评论" fixed="right">
            <template #default="scope">
              <div v-if="scope.row.isComment == 1" style="color: red;">是</div>
              <div v-else>否</div>
            </template>
          </el-table-column>
          <el-table-column prop="orderStatus" label="状态" fixed="right">
            <template #default="scope">
              <!-- 1 待支付 2 待取车 3 进行中 4 已还车  7 已取消 -->
              <div v-if="scope.row.orderStatus == 1">待支付</div>
              <div v-if="scope.row.orderStatus == 2">待取车</div>
              <div v-if="scope.row.orderStatus == 3">进行中</div>
              <div v-if="scope.row.orderStatus == 4">已还车</div>
              <div v-if="scope.row.orderStatus == 7">已取消</div>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="shopBtn(scope.row)" style="margin: 5px;">验车单</el-button>
              <el-button size="small" type="danger" plain @click="pinglunBtn(scope.row)"
                style="margin: 5px;">评论列表</el-button>
              <el-button size="small" type="primary" plain @click="xuzuBtn(scope.row)"
                style="margin: 5px;">续租单</el-button>
              <el-button size="small" type="primary" plain @click="xiugaiZqBtn(scope.row)"
                style="margin: 5px;">修改租期列表</el-button>

              <el-button size="small" type="warning" @click="fahuoBtn(scope.row)"
                v-if="scope.row.orderStatus == 2 && scope.row.isCheck == 1 && !scope.row.ontractUrl"
                style="margin: 5px;">发送租车合同</el-button>
              <el-button size="small" type="danger" @click="tuikuanBtn(scope.row)" style="margin: 5px;">取消订单</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="haoyouSelect()" />
            </div>
          </el-col>
        </el-row>
      </el-tab-pane>

      <!-- <el-tab-pane label="保证金管理" name="nineJd">
        <el-table v-loading="tableDataLoading" :data="tousuData">
          <el-table-column prop="id" label="编号" width="100"></el-table-column>
          <el-table-column prop="title" label="标题"></el-table-column>
          <el-table-column prop="description" label="内容"></el-table-column>
          <el-table-column prop="amount" label="保证金金额" width="100">
            <template #default="scope">
              <span style="color: #f56c6c;" v-if="scope.row.direction == 2">- {{ scope.row.amount }}</span>
              <span style="color: #006600;" v-if="scope.row.direction == 1">+ {{ scope.row.amount }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="qingqiuSelect()" />
            </div>
          </el-col>
        </el-row>
      </el-tab-pane> -->
    </el-tabs>
    <!-- 弹框 -->
    <!-- 修改用户信息 弹框 -->
    <el-dialog v-model="dialogFormVisibleU" title="用户信息" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">微信名称：</span>
        <el-input style="width:50%;" v-model="userNameU" type="text" placeholder="请输入微信名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">手机号：</span>
        <el-input style="width:50%;" v-model="phoneU" type="text" placeholder="请输入手机号"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">邀请人邀请码：</span>
        <el-input style="width:50%;" v-model="inviterCodeU" type="text" placeholder="请输入邀请人邀请码"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">邀请码：</span>
        <el-input style="width:50%;" v-model="invitationCodeU" type="text" placeholder="请输入邀请码"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">年龄：</span>
        <el-input style="width:50%;" v-model="ageU" type="number" :min="0" :controls="false"
          placeholder="请输入年龄"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">性别：</span>
        <el-radio-group v-model="sexU" class="ml-4">
          <el-radio :label="1" size="large">男</el-radio>
          <el-radio :label="2" size="large">女</el-radio>
        </el-radio-group>
      </div>
      <!-- <div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">直属佣金比例：</span>
					<el-input style="width:50%;" v-model="zhiRateU" type="number" :min="0" :controls="false"
						placeholder="输入佣金比例"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">非直属佣金比例：</span>
					<el-input style="width:50%;" v-model="feiRateU" type="number" :min="0" :controls="false"
						placeholder="输入佣金比例"></el-input>
				</div> -->
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">个性签名</span>
        <el-input style="width:50%;" v-model="msgU" type="text" placeholder="请输入个性签名"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">图像：</span>
        <div style="display: inline-block;">
          <el-upload class="avatar-uploader" v-model="avatarU"
            action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
            :on-success="handleAvatarSuccess1">
            <img v-if="avatarU" :src="avatarU" class="avatar" style="width: 148px;height: 148px;" />
            <el-icon v-else style="font-size: 28px;color: #D9D9D9">
              <Plus />
            </el-icon>
            <!-- <i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i> -->
          </el-upload>
        </div>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleU = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUser" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 动态评论 弹框 -->
    <el-dialog v-model="dialogTableVisible2" title="动态评论" center width="80%">
      <el-table v-loading="tableDataLoading1" :data="pinglunDatas.records">
        <el-table-column prop="commentId" label="编号" width="80">
        </el-table-column>
        <el-table-column prop="nickName" label="用户昵称">
          <template #default="scope">
            <div style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">
              {{ scope.row.nickName ? scope.row.nickName : '未绑定' }}
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="imageUrl" label="用户头像">
          <template #default="scope">
            <div v-if="scope.row.imageUrl == null || scope.row.imageUrl == ''">
              暂无图片
            </div>
            <div v-else>
              <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                <template #reference>
                  <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.imageUrl" alt="">
                </template>
                <template #default>
                  <img style="width: 400px; height: auto;" :src="scope.row.imageUrl" alt="">
                </template>
              </el-popover>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="content" label="信息内容" width="280">
          <template #default="scope">
            <div>{{ scope.row.content }}</div>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="150">
        </el-table-column>
      </el-table>
    </el-dialog>

    <!-- 修改钱包  -->
    <el-dialog title="修改钱包" v-model="dialogFormVisible1" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
        <el-radio-group v-model="type">
          <el-radio label="incr">添加</el-radio>
          <el-radio label="decr">减少</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">金额：</span>
        <el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
          placeholder="请输入金额"></el-input>
      </div>
      <template #footer>
        <el-button @click="dialogFormVisible1 = false">取 消</el-button>
        <el-button type="primary" @click="StairNoticeTo1()">确 定</el-button>
      </template>
    </el-dialog>
    <!-- 点赞列表 -->
    <el-dialog v-model="dialogFormVisibleDz" title="点赞列表" width="80%" center>
      <el-table :data="tableDataDz" v-loading="loading" style="width: 100%">
        <el-table-column prop="userId" label="编号" width="100"></el-table-column>
        <el-table-column prop="userName" label="点赞用户">
          <template #default="scope">
            <span v-if="scope.row.userName" style="color: #13ce66;cursor: pointer;" @click="updates(scope.row.userId)">
              {{ scope.row.userName ? scope.row.userName : '未绑定' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="avatar" label="用户图头">
          <template #default="scope">
            <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="点赞时间" width="180"></el-table-column>
      </el-table>
    </el-dialog>
    <!-- 评论列表 -->
    <el-dialog v-model="dialogFormVisiblePl" title="评论列表" width="80%" center>
      <el-table :data="tableDataPl" v-loading="loading" style="width: 100%">
        <el-table-column prop="userId" label="编号" width="100"></el-table-column>
        <el-table-column prop="userName" label="评论用户" width="160">
          <template #default="scope">
            <span v-if="scope.row.userName" style="color: #13ce66;cursor: pointer;" @click="updates(scope.row.userId)">
              {{ scope.row.userName ? scope.row.userName : '未绑定' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="avatar" label="用户图头" width="100">
          <template #default="scope">
            <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
          </template>
        </el-table-column>
        <el-table-column prop="content" label="评论内容"></el-table-column>
        <el-table-column prop="createTime" label="评论时间" width="180"></el-table-column>
      </el-table>
    </el-dialog>


    <!-- 发货 弹框 -->
    <el-dialog title="发货" v-model="dialogFormVisible" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">物流公司：</span>
        <el-input style="width:50%;" v-model="deliveryCompany" type="text" placeholder="请输入物流公司"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">物流单号：</span>
        <el-input style="width:50%;" v-model="deliverySn" type="text" placeholder="请输入物流单号"></el-input>
      </div>
      <template #footer>
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="fahuoNoticeTo()">确 定</el-button>
      </template>
    </el-dialog>
    <!-- 关联商品 -->
    <el-dialog title="关联商品" v-model="dialogFormVisibleS" center width="80%">
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="menu-list">
            <el-table :data="shopList" v-loading="menuLoadingS">
              <el-table-column prop="id" label="编号" width="60" fixed="left" />

              <el-table-column prop="productName" label="商品名称"></el-table-column>
              <el-table-column prop="productCover" label="商品封面图" width="170"></el-table-column>
              <el-table-column prop="productCategoryName" label="商品分类名称"></el-table-column>
              <el-table-column prop="productTags" label="商品标签"></el-table-column>
              <el-table-column prop="visited" label="是否到店">
                <template #default="scope">
                  <div v-if="scope.row.visited == 1">到店</div>
                  <div v-else>不到店</div>
                </template>
              </el-table-column>
              <el-table-column prop="productPrice" label="销售价格"></el-table-column>
              <el-table-column prop="productQuantity" label="购买数量"></el-table-column>
              <el-table-column prop="productSku" label="购买商品规格" width="170">
                <template #default="scope">

                  <div v-if="scope.row.visited == 1">到店</div>
                  <div v-else>不到店</div>
                </template>
              </el-table-column>

            </el-table>
          </div>
        </el-col>
      </el-row>
    </el-dialog>
    <!-- 修改状态 弹框-->
    <el-dialog v-model="loadingStatus" title="修改状态" width="60%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">状态 ：</span>
        <el-radio-group v-model="status">
          <el-radio :label="1">空闲</el-radio>
          <el-radio :label="2">禁用</el-radio>
          <el-radio :label="3">租赁中</el-radio>
        </el-radio-group>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="loadingStatus = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUXh" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 发送租车合同 弹框 -->
    <el-dialog title="发送租车合同" v-model="dialogFormVisible" center>

      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">用户邮箱：</span>
        <el-input style="width:50%;" v-model="userEmail" type="text" placeholder="请输入用户邮箱"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">合同：</span>
        <el-input style="width:50%;" v-model="contractUrl" type="text" placeholder="请输入合同"></el-input>
        <el-upload class="avatar-uploader" v-model="contractUrl" style="display: inline-block;"
          action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
          :on-success="handleUploadSuccess1">
          <el-button size="small" type="primary" plain @click="handleSearch()">点击上传</el-button>
        </el-upload>
      </div>
      <template #footer>
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="fahuoNoticeTo()">确 定</el-button>
      </template>
    </el-dialog>
    <!-- 验车单 -->
    <el-dialog title="验车单" v-model="dialogFormVisibleS" center width="80%">
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="menu-list">
            <el-table :data="shopList" v-loading="menuLoadingS">
              <el-table-column prop="id" label="编号" width="60" fixed="left" />
              <el-table-column prop="type" label="类型" width="100">
                <template #default="scope">
                  <div v-if="scope.row.type == 1">取车</div>
                  <div v-else>还车</div>
                </template>
              </el-table-column>
              <el-table-column prop="mileage" label="当前里程"></el-table-column>
              <el-table-column prop="oilNum" label="油量/电量(百分比)"></el-table-column>
              <el-table-column prop="predeterminedTime" label="预定验车时间" width="160"></el-table-column>
              <el-table-column prop="actualTime" label="实际验车时间" width="160"></el-table-column>
              <el-table-column prop="carInfoImg" label="车辆信息图片" width="200">
                <template #default="scope">
                  <div v-if="scope.row.carInfoImg">
                    <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                      v-for="(item, index) in scope.row.carInfoImg.split(',')" :key="index">
                      <template #reference>
                        <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                      </template>
                      <template #default>
                        <img style="width: 400px; height: auto;" :src="item" alt="">
                      </template>
                    </el-popover>
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="verifyImg" label="验车过程图片" width="200">
                <template #default="scope">
                  <div v-if="scope.row.verifyImg">
                    <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                      v-for="(item, index) in scope.row.verifyImg.split(',')" :key="index">
                      <template #reference>
                        <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                      </template>
                      <template #default>
                        <img style="width: 400px; height: auto;" :src="item" alt="">
                      </template>
                    </el-popover>
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>


            </el-table>
          </div>
        </el-col>
      </el-row>
    </el-dialog>
    <!-- 续租单 弹框  -->
    <el-dialog title="续租单" v-model="dialogFormVisibleXz" center width="80%">
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="menu-list">
            <el-table :data="shopList" v-loading="menuLoadingS">
              <el-table-column prop="id" label="编号" width="60" fixed="left" />

              <el-table-column prop="takeTime" label="取车时间"></el-table-column>
              <el-table-column prop="backTime" label="还车时间"></el-table-column>
              <el-table-column prop="renewPrice" label="续租需缴纳金额" width="160"></el-table-column>
              <el-table-column prop="renewDays" label="续租天数" width="160"></el-table-column>
              <el-table-column prop="orderNumber" label="支付订单号" width="160"></el-table-column>
              <el-table-column prop="payTime" label="支付时间" width="160"></el-table-column>
              <el-table-column prop="payType" label="支付方式" width="160">
                <template #default="scope">
                  <div v-if="scope.row.payType == 1">微信APP</div>
                  <div v-if="scope.row.payType == 2">微信H5</div>
                  <div v-if="scope.row.payType == 3">微信小程序</div>
                  <div v-if="scope.row.payType == 4">支付宝APP</div>
                  <div v-if="scope.row.payType == 5">支付宝H5</div>
                  <div v-if="scope.row.payType == 6">paypal支付</div>
                  <div v-if="scope.row.payType == 7">stripe H5支付</div>
                  <div v-if="scope.row.payType == 8">stripe App支付</div>
                  <div v-if="scope.row.payType == 9">余额</div>
                </template>
              </el-table-column>
              <el-table-column prop="isPay" label="支付状态" width="100">
                <template #default="scope">
                  <div v-if="scope.row.isPay == 1">已支付</div>
                  <div v-else>未支付</div>
                </template>
              </el-table-column>
              <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
            </el-table>
          </div>
        </el-col>
      </el-row>
    </el-dialog>
    <!-- 修改租期列表 弹框  -->
    <el-dialog title="修改租期列表" v-model="dialogFormVisibleXgzq" center width="80%">
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="menu-list">
            <el-table :data="shopList" v-loading="menuLoadingS">
              <el-table-column prop="id" label="编号" width="60" fixed="left" />

              <el-table-column prop="leaseTakeTime" label="修改的取车时间"></el-table-column>
              <el-table-column prop="leaseBackTime" label="修改的还车时间"></el-table-column>
              <el-table-column prop="leaseDays" label="修改的租赁费用" width="160"></el-table-column>
              <el-table-column prop="leaseDays" label="修改的租赁天数" width="160"></el-table-column>
              <el-table-column prop="money" label="总原价"></el-table-column>
              <el-table-column prop="actualMoney" label="实际支付费用"></el-table-column>
              <el-table-column prop="leaseOrderSn" label="支付订单号" width="160"></el-table-column>
              <el-table-column prop="payTime" label="支付时间" width="160"></el-table-column>
              <el-table-column prop="leasePayType" label="支付方式" width="160">
                <template #default="scope">
                  <div v-if="scope.row.leasePayType == 1">微信APP</div>
                  <div v-if="scope.row.leasePayType == 2">微信H5</div>
                  <div v-if="scope.row.leasePayType == 3">微信小程序</div>
                  <div v-if="scope.row.leasePayType == 4">支付宝APP</div>
                  <div v-if="scope.row.leasePayType == 5">支付宝H5</div>
                  <div v-if="scope.row.leasePayType == 6">paypal支付</div>
                  <div v-if="scope.row.leasePayType == 7">stripe H5支付</div>
                  <div v-if="scope.row.leasePayType == 8">stripe App支付</div>
                  <div v-if="scope.row.leasePayType == 9">余额</div>
                </template>
              </el-table-column>
              <el-table-column prop="leaseIsPay" label="支付状态" width="100">
                <template #default="scope">
                  <div v-if="scope.row.leaseIsPay == 1">已支付</div>
                  <div v-else>未支付</div>
                </template>
              </el-table-column>
              <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
            </el-table>
          </div>
        </el-col>
      </el-row>
    </el-dialog>
    <!-- 评论列表 弹框  -->
    <el-dialog title="评论列表" v-model="dialogFormVisiblePl" center width="80%">
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="menu-list">
            <el-table :data="shopList" v-loading="menuLoadingS">
              <el-table-column prop="evaluateId" label="编号" width="60" fixed="left" />

              <el-table-column prop="userName" label="用户昵称">
                <template #default="scope">
                  <span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">{{
                    scope.row.userName
                      ?
                      scope.row.userName : '未绑定' }}</span>
                </template>
              </el-table-column>
              <el-table-column prop="avatar" label="头像">
                <template #default="scope">
                  <div v-if="scope.row.avatar">
                    <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                      v-for="(item, index) in scope.row.avatar.split(',')" :key="index">
                      <template #reference>
                        <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                      </template>
                      <template #default>
                        <img style="width: 400px; height: auto;" :src="item" alt="">
                      </template>
                    </el-popover>
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="satisfactionFlag" label="评级" width="160">
                <template #default="scope">
                  <span v-if="scope.row.satisfactionFlag == 5">非常满意</span>
                  <span v-if="scope.row.satisfactionFlag == 1">非常差</span>
                  <span v-if="scope.row.satisfactionFlag == 2">差</span>
                  <span v-if="scope.row.satisfactionFlag == 3">一般</span>
                  <span v-if="scope.row.satisfactionFlag == 4">满意</span>
                </template>
              </el-table-column>
              <el-table-column prop="evaluateMessage" label="评论内容" width="160"></el-table-column>
              <el-table-column prop="evaluateImg" label="评论图片">
                <template #default="scope">
                  <div v-if="scope.row.evaluateImg">
                    <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                      v-for="(item, index) in scope.row.evaluateImg.split(',')" :key="index">
                      <template #reference>
                        <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                      </template>
                      <template #default>
                        <img style="width: 400px; height: auto;" :src="item" alt="">
                      </template>
                    </el-popover>
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="feedbackContent" label="审核内容"></el-table-column>

              <el-table-column prop="feedbackStatus" label="状态" width="100">
                <template #default="scope">
                  <div v-if="scope.row.feedbackStatus == 0">待审核</div>
                  <div v-if="scope.row.feedbackStatus == 1">已通过</div>
                  <div v-if="scope.row.feedbackStatus == 2">已驳回</div>
                  <el-button size="small" type="primary" plain @click="shenheBtn(scope.row)" style="margin: 5px;"
                    v-if="scope.row.feedbackStatus == 0">审核</el-button>
                </template>
              </el-table-column>
              <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
            </el-table>
          </div>
        </el-col>
      </el-row>
    </el-dialog>
    <!-- 评论审核 弹框  -->
    <el-dialog title="评论审核" v-model="dialogFormVisiblePlSh" center width="60%">
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
        <el-radio-group v-model="radio">
          <el-radio :label="1">通过</el-radio>
          <el-radio :label="2">拒绝</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">审核说明：</span>
        <el-input style="width:50%;" v-model="content" type="textarea" rows="4" placeholder="请输入审核说明"></el-input>
      </div>
      <template #footer>
        <el-button @click="dialogFormVisiblePlSh = false">取 消</el-button>
        <el-button type="primary" @click="refuseto()">确 定</el-button>
      </template>
    </el-dialog>

    <!-- 添加/修改 车辆 弹框 -->
    <el-dialog v-model="dialogFormVisibleU" :title="titles" width="80%" center>


      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">车辆品牌 ：</span>
        <el-input style="width:50%;" v-model="brandName" type="text" @click="pinpaiBtn()"
          placeholder="请选择品牌"></el-input>
        <el-button size="small" type="primary" plain @click="pinpaiBtn()" style="margin: 5px;">选择品牌</el-button>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">车辆型号 ：</span>
        <!-- <el-select v-model="modelId" class="m-2" placeholder="请选择车辆型号" style="width: 50%;">
          <el-option v-for="(item, index) in modelList" :key="index" :label="item.label" :value="item.value" />
        </el-select> -->
        <el-input style="width:50%;" v-model="modelName" type="text" @click="chexiBtn()"
          placeholder="请选择车辆型号"></el-input>
        <el-button size="small" type="primary" plain @click="chexiBtn()" style="margin: 5px;">选择型号</el-button>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">车辆种类 ：</span>
        <el-select v-model="typeId" class="m-2" placeholder="请选择车辆种类" style="width: 50%;">
          <el-option v-for="(item, index) in typeList" :key="index" :label="item.typeName" :value="item.id" />
        </el-select>
        <!-- <el-input style="width:50%;" v-model="typeName" type="text" @click="chexingBtn()"
          placeholder="请选择车型"></el-input>
        <el-button size="small" type="primary" plain @click="chexingBtn()" style="margin: 5px;">选择车型</el-button> -->
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">车辆颜色 ：</span>
        <el-select v-model="colorId" class="m-2" placeholder="请选择车辆颜色" style="width: 50%;">
          <el-option v-for="(item, index) in colorList" :key="index" :label="item.colorName" :value="item.id" />
        </el-select>
        <!-- <el-input style="width:50%;" v-model="colorName" type="text" @click="chexingBtn()"
          placeholder="请选择车型"></el-input>
        <el-button size="small" type="primary" plain @click="chexingBtn()" style="margin: 5px;">选择车型</el-button> -->
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">能源类型 ：</span>
        <el-select v-model="energyId" class="m-2" placeholder="请选择能源类型" style="width: 50%;">
          <el-option v-for="(item, index) in energyList" :key="index" :label="item.energyName" :value="item.id" />
        </el-select>
        <!-- <el-input style="width:50%;" v-model="energyName" type="text" @click="chexingBtn()"
          placeholder="请选择车型"></el-input>
        <el-button size="small" type="primary" plain @click="chexingBtn()" style="margin: 5px;">选择车型</el-button> -->
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">车辆结构 ：</span>
        <el-select v-model="structureId" class="m-2" placeholder="请选择车辆结构" style="width: 50%;">
          <el-option v-for="(item, index) in structureList" :key="index" :label="item.structureName" :value="item.id" />
        </el-select>
        <!-- <el-input style="width:50%;" v-model="structureName" type="text" @click="chexingBtn()"
          placeholder="请选择车型"></el-input>
        <el-button size="small" type="primary" plain @click="chexingBtn()" style="margin: 5px;">选择车型</el-button> -->
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">车辆灯光 ：</span>
        <el-select v-model="lightTypeId" class="m-2" placeholder="请选择车辆结构" style="width: 50%;">
          <el-option v-for="(item, index) in lightTypeList" :key="index" :label="item.lightTypeName" :value="item.id" />
        </el-select>
        <!-- <el-input style="width:50%;" v-model="lightTypeName" type="text" @click="chexingBtn()"
          placeholder="请选择车型"></el-input>
        <el-button size="small" type="primary" plain @click="chexingBtn()" style="margin: 5px;">选择车型</el-button> -->
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">变速箱 ：</span>
        <el-input style="width:50%;" v-model="gearbox" type="text" placeholder="请输入变速箱"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">车牌号码 ：</span>
        <el-input style="width:50%;" v-model="licencePlate" type="text" placeholder="请输入车牌号码"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">充电口 ：</span>
        <el-input style="width:50%;" v-model="chargingPort" type="text" placeholder="请输入充电口"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">燃油标号 ：</span>
        <el-input style="width:50%;" v-model="fuelOil" type="text" placeholder="请输入燃油标号"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">油箱容量 ：</span>
        <el-input style="width:50%;" v-model="tankCapacity" type="text" placeholder="请输入油箱容量"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">座位数量 ：</span>
        <el-input style="width:50%;" v-model="seatNum" type="text" placeholder="请输入座位数量"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">座椅名称 ：</span>
        <el-input style="width:50%;" v-model="seatName" type="text" placeholder="请输入座椅名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">日均价格 ：</span>
        <el-input style="width:50%;" v-model="price" type="text" placeholder="请输入日均价格"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">会员价格 ：</span>
        <el-input style="width:50%;" v-model="vipPrice" type="text" placeholder="请输入会员价格"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">车辆押金 ：</span>
        <el-input style="width:50%;" v-model="depositPrice" type="text" placeholder="请输入车辆押金"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">违章押金 ：</span>
        <el-input style="width:50%;" v-model="violationRuleDepositPrice" type="text" placeholder="请输入违章押金"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">有无蓝牙 ：</span>
        <el-radio-group v-model="bluetooth">
          <el-radio :label="1">有</el-radio>
          <el-radio :label="2">无</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">有无天窗 ：</span>
        <el-radio-group v-model="skylight">
          <el-radio :label="1">有</el-radio>
          <el-radio :label="2">无</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">封面图 ：</span>
        <div style="display: inline-block;">
          <el-upload class="avatar-uploader" v-model="cover"
            style="width: 148px;height: 148px;line-height: 148px;text-align: center;"
            action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
            :on-success="handleAvatarSuccess1">
            <img v-if="cover" :src="cover" class="avatar" style="width: 148px;height: 148px;" />
            <el-icon v-else style="font-size: 28px;color: #D9D9D9">
              <Plus />
            </el-icon>
          </el-upload>
        </div>
      </div>
      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">轮播图 ：</span>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <div class="imgs" v-for="(item, index) in slideshow" :key="index">
            <img width="100%" class="images" height="100%" :src="item" alt="">
            <span class="dels">
              <el-icon style="font-size: 28px;color: #D9D9D9;text-align: center;width: 148px;" @click="clear2(index)">
                <delete style="width: 1em; height: 1em; margin-right: 8px" />
              </el-icon>
            </span>
          </div>
          <div class="imgs"
            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
            <el-upload action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
              :on-success="handleUploadSuccess4" :on-progress="onprogress2">
              <el-progress v-if="percentage2 > 0 && percentage2 < 100" type="circle"
                :percentage="percentage2"></el-progress>
              <el-icon v-else style="font-size: 28px;color: #D9D9D9">
                <Plus />
              </el-icon>
            </el-upload>
          </div>
        </div>
      </div>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleU = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 车辆品牌列表 -->
    <el-dialog v-model="loadingPinpai" title="车辆品牌列表" width="70%" center>
      <div class="menu-list">
        <div style="text-align: right;margin: 10px 20px;">
          <el-button type="primary" size="small" @click="pinpaiList">刷新</el-button>
        </div>
        <el-table :data="userData" v-loading="tableDataLoadingU">
          <el-table-column fixed prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="brandName" label="品牌名称"></el-table-column>
          <el-table-column prop="brandImg" label="品牌logo">
            <template #default="scope">
              <div v-if="scope.row.brandImg">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.brandImg" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="scope.row.brandImg" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column fixed="right" label="操作" min-width="120">
            <template #default="scope">
              <el-button link type="primary" size="small" @click="ppbtn(scope.row)">
                选择
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit1" v-model:currentPage="page1" :total="total1" @pageChange="pinpaiSelect()" />
            </div>
          </el-col>
        </el-row>
      </div>
    </el-dialog>
    <!-- 车辆型号列表 -->
    <el-dialog v-model="loadingChexi" title="车辆型号列表" width="70%" center>
      <div class="menu-list">
        <div style="text-align: right;margin: 10px 20px;">
          <el-button type="primary" size="small" @click="chexiList">刷新</el-button>
        </div>
        <el-table :data="userData" v-loading="tableDataLoadingU">
          <el-table-column fixed prop="id" label="编号" width="80"></el-table-column>
          <el-table-column prop="modelName" label="型号名称"></el-table-column>
          <el-table-column prop="modelImg" label="型号图片">
            <template #default="scope">
              <div v-if="scope.row.modelImg">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.modelImg" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="scope.row.modelImg" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column fixed="right" label="操作" min-width="120">
            <template #default="scope">
              <el-button link type="primary" size="small" @click="cxbtn(scope.row)">
                选择
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit1" v-model:currentPage="page1" :total="total1" @pageChange="chexiSelect()" />
            </div>
          </el-col>
        </el-row>
      </div>
    </el-dialog>
    <!-- 车辆种类 列表-->
    <el-dialog v-model="loadingChexing" title="车辆种类列表" width="70%" center>
      <div class="menu-list">
        <div style="text-align: right;margin: 10px 20px;">
          <el-button type="primary" size="small" @click="chexingList">刷新</el-button>
        </div>
        <el-table :data="userData" v-loading="tableDataLoadingU">
          <el-table-column fixed prop="modelId" label="编号" width="80"></el-table-column>
          <el-table-column prop="name" label="车型名称"></el-table-column>
          <el-table-column prop="logo" label="LOGO">
            <template #default="scope">
              <div v-if="scope.row.logo">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.logo" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="scope.row.logo" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="fullName" label="全名"></el-table-column>
          <el-table-column prop="depth" label="深度">
            <template #default="scope">
              <span v-if="scope.row.isEnable == 1">品牌</span>
              <span v-if="scope.row.isEnable == 2">子公司</span>
              <span v-if="scope.row.isEnable == 3">车型</span>
              <span v-if="scope.row.isEnable == 4">具体车型</span>
            </template>
          </el-table-column>
          <el-table-column prop="sort" label="排序"></el-table-column>
          <el-table-column prop="isEnable" label="是否启用">
            <template #default="scope">
              <span v-if="scope.row.isEnable == 1">是</span>
              <span v-else>否</span>
            </template>
          </el-table-column>
          <el-table-column prop="saleState" label="销售状态">
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column fixed="right" label="操作" min-width="120">
            <template #default="scope">
              <el-button link type="primary" size="small" @click="cxbtn1(scope.row)">
                选择
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit1" v-model:currentPage="page1" :total="total1"
                @pageChange="chexingSelect()" />
            </div>
          </el-col>
        </el-row>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import {
  ref,
  reactive,
  getCurrentInstance,
  onMounted
} from 'vue';
import { useRouter, useRoute } from 'vue-router';
import pagination from '@/components/pagination/pagination.vue'
import {
  ElMessageBox,
  ElMessage
} from 'element-plus';
import qrcode from 'qrcode';
const {
  proxy
} = getCurrentInstance();
const route = useRoute();
const router = useRouter();
const activeName = ref('first'); //默认选中
const userList = reactive([]);//列表集合
const tableData = ref({}); //商户详情
const walletData = reactive([]); //钱包明细 集合
const withdrawData = reactive([]); //提现记录 集合
const rechargeData = ref({}); //门店统计 集合
const dongtaiData = reactive([]); //我的动态 集合
const friendData = reactive([]); //我的通讯录 集合
const qunzuData = reactive([]); //我的群组 集合
const tousuData = reactive([]); //好友请求 集合
const liaotianData = reactive([]); //聊天记录 集合
const huihuaData = reactive([]); //聊天内容 集合
const tableDataDz = reactive([]); //点赞 集合
const tableDataPl = reactive([]); //评论 集合
const tableDataCy = reactive([]); //群成员 集合
const tableDataLt = reactive([]); //群聊天 集合
const rechargeDataSy = ref({});
const rechargeDataDd = ref({});
const rechargeDataCl = ref({});

const page = ref(1);//当前页
const limit = ref(10);//每页条数
const total = ref(0);//总条数
const page1 = ref(1);//当前页
const limit1 = ref(10);//每页条数
const total1 = ref(0);//总条数
//列表是否加载中
const menuLoading = ref(false);
const menuLoadingS = ref(false);
//列表是否加载中
const dialogFormVisibleU = ref(false);
const dialogFormVisible4 = ref(false);
const dialogFormVisibleDz = ref(false);
const dialogFormVisiblePl = ref(false);
const dialogFormVisibleCy = ref(false);
const dialogFormVisibleLt = ref(false);
const tableDataLoading = ref(false);
const tableDataLoading1 = ref(false);
const loadingCy = ref(false);
const startTime = ref('');
const endTime = ref('');
const receiverUserId = ref('');
const senderUserId = ref('');
const id = ref('');
const userNameC = ref('');
const phoneC = ref('');
const typeC = ref('');
const contentC = ref('');
const targetId = ref('');
const qrCodeData = ref('');
const loadingerweima = ref(false);
const stas = ref(1);
const userNameT = ref(''); //用户昵称
const phoneT = ref(''); //手机号
const stateT = ref('');
const shopNameT = ref('');
const classifyT = ref('');
const visitedT = ref('');
// classify ：1 服务订单 0 普通订单
const classifyData = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '服务订单',
    value: 1
  },
  {
    label: '普通订单',
    value: 0
  },
]);
//  是否到店 1= 到店 2= 不到店
const visitedData = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '到店',
    value: 1
  },
  {
    label: '不到店',
    value: 2
  },
]);
// 状态类型 ：  1 待支付 2 待取车 3 进行中 4 已还车  7 已取消
const statusData = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '待支付',
    value: 1
  },
  {
    label: '待取车',
    value: 2
  },
  {
    label: '进行中',
    value: 3
  },
  {
    label: '已还车',
    value: 4
  },

  {
    label: '已取消',
    value: 7
  },
]);

const orderId = ref('');
const deliveryCompany = ref('');
const deliverySn = ref('');
const dialogFormVisible = ref(false);
const dialogFormVisibleS = ref(false);
const shopList = reactive([]);
//聊天类型 集合
const typeData = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '普通消息',
    value: 1
  },
  {
    label: '表情',
    value: 2
  },
  {
    label: '图片',
    value: 3
  },
  {
    label: '视频',
    value: 4
  }
]);

// 修改用户信息
const loading = ref(false);
const userNameU = ref('');
const phoneU = ref('');
const inviterCodeU = ref('');
const invitationCodeU = ref('');
const avatarU = ref('');
const ageU = ref('');
const sexU = ref('');
const zhiRateU = ref('');
const feiRateU = ref('');
const msgU = ref('');
// 修改钱包弹框的
const dialogFormVisible1 = ref(false);
const type = ref('');
const money = ref('');
const typeIndex = ref(1);
const findYear = ref(2025);
const findMonth = ref(12);

const loadingStatus = ref(false);
const status = ref('');

// const dialogFormVisibleS = ref(false);
const dialogFormVisibleXz = ref(false);
const dialogFormVisibleXgzq = ref(false);
// const dialogFormVisiblePl = ref(false);
// const shopList = reactive([]);
const shopId = ref('');
const userId = ref('');
const userEmail = ref('');
const contractUrl = ref('');

const evaluateId = ref('');
const radio = ref('');
const content = ref('');
const dialogFormVisiblePlSh = ref(false);

// 车辆数据

const shopName = ref('');//门店名称
const brandName = ref('');//车辆品牌
const modelName = ref('');//车辆型号
const typeName = ref('');//车辆种类
const colorName = ref('');//车辆颜色
const energyName = ref('');//能源类型
const structureName = ref('');//车辆结构
const lightTypeName = ref('');//车辆灯光
// const shopId = ref('');
const brandId = ref('');
const modelId = ref('');
const typeId = ref('');
const colorId = ref('');
const energyId = ref('');
const structureId = ref('');
const lightTypeId = ref('');
const gearbox = ref('');//变速箱
const licencePlate = ref('');//车牌号
const chargingPort = ref('');//充电口
const fuelOil = ref('');//燃油标号
const tankCapacity = ref('');//油箱容量
const seatNum = ref('');//座位数量
const seatName = ref('');//座椅名称
const skylight = ref(1);//天窗 :1有 2无
const bluetooth = ref(1);//蓝牙 :1有 2无
const price = ref(''); //日均价格
const vipPrice = ref(''); //会员价
const depositPrice = ref(''); //车辆押金
const violationRuleDepositPrice = ref(''); //违章押金
const cover = ref('');//封面图
const slideshow = reactive([]);//轮播图
const percentage2 = ref(0);


const tableDataLoadingU = ref(false);
const loadingUser = ref(false);
const loadingPinpai = ref(false);
const loadingChexi = ref(false);
const loadingChexing = ref(false);
const usernameU = ref('');
const shopNameU = ref('');
// const phoneU = ref('');
const userData = reactive([]);

// const page1 = ref(1);//当前页
// const limit1 = ref(10);//每页条数
// const total1 = ref(0);//总条数
const titles = ref('添加');
const typeList = reactive([]);
const colorList = reactive([]);
const energyList = reactive([]);
const structureList = reactive([]);
const lightTypeList = reactive([]);
const routeUrl = ref('');




onMounted(() => {
  rechargeSelect();
  getNowTime()
});
// 获取当前时间
const getNowTime = () => {
  const now = new Date();
  const year = now.getFullYear(); //得到年份
  const month = now.getMonth(); //得到月份
  const date = now.getDate(); //得到日期
  // const hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
  // const mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
  // const ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
  console.log(month)
  const month1 = month + 1;
  const month2 = month1.toString().padStart(2, "0");
  const date1 = date.toString().padStart(2, "0");
  var defaultDate = `${year}-${month2}-${date1}`;
  // var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
  findYear.value = year;
  findMonth.value = month2;
  return defaultDate;
}
//跳转用户详情
const updates = (userId) => {
  router.push({
    name: 'userDetail1',
    query: {
      userId: userId,
    },

  });
};
//获取商户详情
const getUserList = () => {
  loading.value = true
  const shopId = route.query.shopId
  userList.splice(0, userList.length)
  proxy.$Request.post('/admin/shop/info', {
    // params: {
    id: shopId,
    // }
  }, {
    type: 'json'
  }).then(res => {
    // console.log(res)
    loading.value = false;
    if (res.code == 0) {
      let returnData = res.data
      tableData.value = returnData
    }
  })
};
// 切换tab 事件
const handleClick = (tab, event) => {
  console.log(event.srcElement.innerText)

  if (event.srcElement.innerText == '商户详情') {
    getUserList();
  }
  if (event.srcElement.innerText == '钱包明细') {
    walletSelect();
  }
  if (event.srcElement.innerText == '提现记录') {
    withdrawSelect();
  }
  if (event.srcElement.innerText == '门店统计') {
    rechargeSelect();
  }
  if (event.srcElement.innerText == '门店收益') {
    dongtaiSelect();
  }
  if (event.srcElement.innerText == '车辆管理') {
    guanzhuSelect();
  }
  if (event.srcElement.innerText == '订单管理') {
    fensiSelect();
  }
  if (event.srcElement.innerText == '服务分类') {
    typeIndex.value = 2
    haoyouSelect();
  }
  if (event.srcElement.innerText == '服务规格') {
    typeIndex.value = 1
    haoyouSelect();
  }
  if (event.srcElement.innerText == '我收藏的线路') {
    typeIndex.value = 3
    haoyouSelect();
  }
  if (event.srcElement.innerText == '我收藏的商户') {
    typeIndex.value = 4
    haoyouSelect();
  }
  if (event.srcElement.innerText == '我的群组') {
    qunzuSelect();
  }

  if (event.srcElement.innerText == '收益明细') {
    typeIndex.value = 1
    qingqiuSelect();
  }
  if (event.srcElement.innerText == '保证金管理') {
    typeIndex.value = 2
    tousuSelect();
  }


  if (event.srcElement.innerText == '聊天记录') {
    liaotianSelect();
  }
  if (event.srcElement.innerText == '我的黑名单') {
    heimingdanSelect();
  }

}
// 钱包明细 列表
const walletSelect = () => {
  tableDataLoading.value = true
  walletData.splice(0, walletData.length)
  let userId = route.query.userId
  proxy.$Request.get('admin/wallet/userMoneyDetails', {
    params: {
      userId: userId,
      page: page.value,
      limit: limit.value,

    }
  }, {}).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    walletData.splice(0, walletData.length, ...res.data.records)
    total.value = res.data.total;
  })
}
// 提现记录 列表
const withdrawSelect = () => {
  tableDataLoading.value = true
  withdrawData.splice(0, withdrawData.length)
  let shopId = route.query.shopId
  proxy.$Request.get('/cash/selectAdminHelpProfit', {
    params: {
      shopId: shopId,
      page: page.value,
      limit: limit.value,
      type: 2,

    }
  }, {
    // type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    withdrawData.splice(0, withdrawData.length, ...res.data.records)
    total.value = res.data.total;
  })
}
// 门店统计 列表
const rechargeSelect = () => {
  tableDataLoading.value = true
  // dongtaiData.splice(0, dongtaiData.length)
  let shopId = route.query.shopId
  let userId = route.query.userId
  // 总统计
  proxy.$Request.post('/admin/shop/indexData', {
    // params: {
    shopId: shopId,
    // startTime: startTime.value,
    // endTime: endTime.value,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    rechargeData.value = res.data;
  })

  // 收益统计
  proxy.$Request.post('/admin/shop/revenue', {
    // params: {
    shopId: shopId,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    rechargeDataSy.value = res.data;
  })
  // 订单统计
  proxy.$Request.post('/admin/order/shopOrderData', {
    // params: {
    shopId: shopId,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    rechargeDataDd.value = res.data;
  })
  // 车辆统计
  proxy.$Request.post('/admin/order/shopHomeData', {
    // params: {
    shopId: shopId,
    userId: userId,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    rechargeDataCl.value = res.data;
  })


}
const timeDate2 = () => {
  // page.value = 1
  rechargeSelect()
}
//
// 门店收益 列表
const dongtaiSelect = () => {
  tableDataLoading.value = true
  // dongtaiData.splice(0, dongtaiData.length)
  let shopId = route.query.shopId
  proxy.$Request.post('/admin/index/shopBalanceData', {
    // params: {
    shopId: shopId,
    findYear: findYear.value,
    findMonth: findMonth.value,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    dongtaiData.value = res.data;
  })
}
// 月份筛选
const timeDate3 = () => {
  console.log(endTime.value.slice(0, 4))
  if (endTime.value != '') {

    findYear.value = endTime.value.slice(0, 4)
    findMonth.value = endTime.value.slice(5, 7)
  }
  dongtaiSelect();
}
/** 点赞用户 弹框 */
const dianzanChange = (row) => {

  tableDataDz.splice(0, tableDataDz.length, ...row.imPostsLikeDataList)
  dialogFormVisibleDz.value = true

}
/** 评论用户 弹框 */
const pinglunChange = (row) => {

  tableDataPl.splice(0, tableDataPl.length, ...row.imPostsCommentDataList)
  dialogFormVisiblePl.value = true
}

// 车辆管理 列表
const guanzhuSelect = () => {
  tableDataLoading.value = true
  friendData.splice(0, friendData.length)
  let shopId = route.query.shopId
  proxy.$Request.post('/admin/information/page', {
    // params: {
    shopId: shopId,
    page: page.value,
    limit: limit.value,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    friendData.splice(0, friendData.length, ...res.data.records)
    total.value = res.data.total;
  })

}
// 刷新服务
const handleSearch = () => {
  guanzhuSelect();
}
// 添加/修改 分类 弹框
const addChangeU = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.id
    shopName.value = row.shopName //门店名称
    brandName.value = row.brandName //车辆品牌
    modelName.value = row.modelName //车辆型号
    typeName.value = row.typeName //车辆种类
    colorName.value = row.colorName //车辆颜色
    energyName.value = row.energyName //能源类型
    structureName.value = row.structureName //车辆结构
    lightTypeName.value = row.lightTypeName //车辆灯光
    shopId.value = row.shopId
    brandId.value = row.brandId
    modelId.value = row.modelId
    typeId.value = row.typeId
    colorId.value = row.colorId
    energyId.value = row.energyId
    structureId.value = row.structureId
    lightTypeId.value = row.lightTypeId
    gearbox.value = row.gearbox //变速箱
    licencePlate.value = row.licencePlate //车牌号
    chargingPort.value = row.chargingPort //充电口
    fuelOil.value = row.fuelOil //燃油标号
    tankCapacity.value = row.tankCapacity //油箱容量
    seatNum.value = row.seatNum //座位数量
    seatName.value = row.seatName //座椅名称
    skylight.value = row.skylight //天窗 :1有 2无
    bluetooth.value = row.bluetooth //蓝牙 :1有 2无
    price.value = row.price  //日均价格
    vipPrice.value = row.vipPrice  //会员价
    depositPrice.value = row.depositPrice  //车辆押金
    violationRuleDepositPrice.value = row.violationRuleDepositPrice //违章押金
    cover.value = row.cover //封面图
    if (row.slideshow) { //轮播图
      slideshow.splice(0, slideshow.length, ...row.slideshow.split(','))
    } else {
      slideshow.splice(0, slideshow.length)
    }

    percentage2.value = 0

  } else {
    titles.value = '添加'
    id.value = ''
    shopName.value = '' //门店名称
    brandName.value = '' //车辆品牌
    modelName.value = '' //车辆型号
    typeName.value = '' //车辆种类
    colorName.value = '' //车辆颜色
    energyName.value = '' //能源类型
    structureName.value = '' //车辆结构
    lightTypeName.value = '' //车辆灯光
    shopId.value = ''
    brandId.value = ''
    modelId.value = ''
    typeId.value = ''
    colorId.value = ''
    energyId.value = ''
    structureId.value = ''
    lightTypeId.value = ''
    gearbox.value = '' //变速箱
    licencePlate.value = '' //车牌号
    chargingPort.value = '' //充电口
    fuelOil.value = '' //燃油标号
    tankCapacity.value = '' //油箱容量
    seatNum.value = '' //座位数量
    seatName.value = '' //座椅名称
    skylight.value = 1 //天窗 :1有 2无
    bluetooth.value = 1 //蓝牙 :1有 2无
    price.value = ''  //日均价格
    vipPrice.value = ''  //会员价
    depositPrice.value = ''  //车辆押金
    violationRuleDepositPrice.value = '' //违章押金
    cover.value = '' //封面图
    slideshow.splice(0, slideshow.length)//轮播图
    percentage2.value = 0

  }
  leixingSelect();
  dialogFormVisibleU.value = true
}
const leixingSelect = () => {
  // 车辆种类
  typeList.splice(0, typeList.length)
  proxy.$Request.post('/admin/type/page', {
    // params: {
    page: 1,
    limit: 100,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    typeList.splice(0, typeList.length, ...res.data.records)
  })
  // 车辆颜色
  colorList.splice(0, colorList.length)
  proxy.$Request.post('/admin/color/page', {
    // params: {
    page: 1,
    limit: 100,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    colorList.splice(0, colorList.length, ...res.data.records)
  })

  // 能源类型
  energyList.splice(0, energyList.length)
  proxy.$Request.post('/admin/energy/page', {
    // params: {
    page: 1,
    limit: 100,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    energyList.splice(0, energyList.length, ...res.data.records)
  })

  // 车辆结构
  structureList.splice(0, structureList.length)
  proxy.$Request.post('/admin/structure/page', {
    // params: {
    page: 1,
    limit: 100,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    structureList.splice(0, structureList.length, ...res.data.records)
  })

  // 车辆灯光
  lightTypeList.splice(0, lightTypeList.length)
  proxy.$Request.post('/admin/lightType/page', {
    // params: {
    page: 1,
    limit: 100,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    lightTypeList.splice(0, lightTypeList.length, ...res.data.records)
  })

}

const StairNoticeToU = () => {
  if (titles.value == '添加') {
    routeUrl.value = '/admin/information/save'
  } else {
    routeUrl.value = '/admin/information/update'
  }
  let shopId = route.query.shopId
  proxy.$Request.post(routeUrl.value, {
    informationId: id.value,
    shopId: shopId,
    brandId: brandId.value,
    modelId: modelId.value,
    typeId: typeId.value,
    colorId: colorId.value,
    energyId: energyId.value,
    structureId: structureId.value,
    lightTypeId: lightTypeId.value,
    gearbox: gearbox.value,
    licencePlate: licencePlate.value,
    chargingPort: chargingPort.value,
    tankCapacity: tankCapacity.value,
    seatName: seatName.value,
    skylight: skylight.value,
    bluetooth: bluetooth.value,
    price: price.value,
    vipPrice: vipPrice.value,
    depositPrice: depositPrice.value,
    violationRuleDepositPrice: violationRuleDepositPrice.value,
    cover: cover.value,
    slideshow: slideshow.toString(),
    seatNum: seatNum.value,
    fuelOil: fuelOil.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleU.value = false
          guanzhuSelect()
        }
      })
    } else {
      ElMessage({
        message: res.msg,
        type: 'warning',
        onClose: () => {
        }
      })
    }
  })
}
// 删除服务
const deleteChangeFw = (row) => {
  ElMessageBox.confirm(
    '确认要删除服务吗？',
    '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }
  ).then(() => {
    let shopId = route.query.shopId
    proxy.$Request.post('/admin/information/delete', {
      informationId: row.id,
      shopId: shopId,
    }, {
      type: 'json'
    }).then(data => {
      if (res.code == 0) {
        ElMessage({
          message: '操作成功',
          type: 'success',
          onClose: () => {
            guanzhuSelect()
          }
        })
      } else {
        ElMessage({
          message: res.msg,
          type: 'warning',
          onClose: () => {
          }
        })
      }

    })

  })
}
// 修改状态
const statusChange = (row) => {
  id.value = row.id
  status.value = Number(row.status)
  loadingStatus.value = true
}
// 确认修改
const StairNoticeToUXh = () => {
  proxy.$Request.post('/admin/information/updateStatus', {
    informationId: id.value,
    status: status.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          loadingStatus.value = false
          guanzhuSelect()
        }
      })
    } else {
      ElMessage({
        message: res.msg,
        type: 'warning',
        onClose: () => {
        }
      })
    }
  })
}

// 订单管理 列表
const fensiSelect = () => {
  tableDataLoading.value = true
  friendData.splice(0, friendData.length)
  let shopId = route.query.shopId
  proxy.$Request.post('/admin/order/page', {
    // params: {
    page: page.value,
    limit: limit.value,
    userName: userNameT.value,
    orderNo: phoneT.value,
    orderType: classifyT.value,
    visited: visitedT.value,
    shopName: shopNameT.value,
    confirmStatus: '',
    orderStatus: stateT.value,
    startTime: startTime.value,
    endTime: endTime.value,
    shopId: shopId,


    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    friendData.splice(0, friendData.length, ...res.data.records)
    total.value = res.data.total;
  })

}
const clearBtn = () => {
  page.value = 1
  userNameT.value = ''
  phoneT.value = ''
  classifyT.value = ''
  stateT.value = ''
  visitedT.value = ''
  startTime.value = ''
  endTime.value = ''
  getUserList()
}
// 发货弹框
const fahuoBtn = (row) => {
  orderId.value = row.id
  deliveryCompany.value = ''
  deliverySn.value = ''
  dialogFormVisible.value = false
}
// 确认发货
const fahuoNoticeTo = () => {
  if (deliveryCompany.value == '') {
    ElMessage({
      message: '物流公司不能为空',
      type: 'warning',
      onClose: () => {
      }
    })

    return
  }
  if (deliverySn.value == '') {
    ElMessage({
      message: '物流单号不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

  proxy.$Request.post('/admin/omsOrder/ship', {
    orderId: orderId.value,
    deliveryCompany: deliveryCompany.value,
    deliverySn: deliverySn.value
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          getUserList()
          dialogFormVisible.value = false
        }
      })
    } else {
      ElMessage({
        message: res.msg,
        type: 'warning',
        onClose: () => {
        }
      })
    }
  })
}

// // 退款
// const tuikuanBtn = (row) => {
//   ElMessageBox.confirm(
//     '确认要退款吗？',
//     '提示', {
//     confirmButtonText: '确认',
//     cancelButtonText: '取消',
//     type: 'warning',

//   }
//   ).then(() => {
//     getUserList()
//     proxy.$Request.post('/user/deleteUserByUserId/' + row.userId, {
//       // params: {
//       //   userId: rows.userId
//       // }
//     }, {
//       // type: 'json'
//     }).then(data => {

//     })

//   })
// }
// 关联商品 弹框
// const shopBtn = (row) => {
//   orderId.value = row.id
//   getShopList()
//   dialogFormVisibleS.value = true
// }
//获取订单列表
const getShopList = () => {
  menuLoadingS.value = true
  shopList.splice(0, shopList.length)
  proxy.$Request.post('/admin/omsOrderItem/page', {
    // params: {
    page: 1,
    limit: 20,
    orderId: orderId.value,


    // }
  }, {
    type: 'json'
  }).then(res => {
    // console.log(res)
    shopList.splice(0, shopList.length, ...res.data.records)
    if (shopList.length > 0) {
      for (var i in shopList) {
        if (shopList[i].productSku) {
          shopList[i].productSku = JSON.parse(JSON.stringify(shopList[i].productSku))
        }
      }
    }
    total.value = res.data.total;
    menuLoadingS.value = false
  })
};


// 我的收藏 列表
const haoyouSelect = () => {
  tableDataLoading.value = true
  friendData.splice(0, friendData.length)
  let userId = route.query.userId
  proxy.$Request.post('admin/collect/page', {
    // params: {
    userId: userId,
    page: page.value,
    limit: limit.value,
    type: typeIndex.value,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    friendData.splice(0, friendData.length, ...res.data.records)
    total.value = res.data.total;
  })

}
// 我的群组 列表
const qunzuSelect = () => {
  tableDataLoading.value = true
  qunzuData.splice(0, qunzuData.length)
  let userId = route.query.userId
  proxy.$Request.post('admin/groupInfo/page', {
    // params: {
    userId: userId,
    page: page.value,
    limit: limit.value,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    qunzuData.splice(0, qunzuData.length, ...res.data.records)
    total.value = res.data.total;
  })
}
/** 群成员 弹框 */
const cyChange = (row) => {
  id.value = row.id
  userNameC.value = ''
  phoneC.value = ''
  dialogFormVisibleCy.value = true
  dataSelectCy();

}
/** 群成员 数据 */
const dataSelectCy = () => {
  loadingCy.value = true
  tableDataCy.splice(0, tableDataCy.length)
  proxy.$Request.get('admin/group/groupUserList', {
    params: {
      groupId: id.value,
      userName: userNameC.value,
      phone: phoneC.value,

    }
  }, {}).then((res) => {
    console.log(res)
    loadingCy.value = false;
    tableDataCy.splice(0, tableDataCy.length, ...res.data)
    total1.value = res.data.total;
  })
}

const clearSearchCy = () => {
  userNameC.value = ''
  phoneC.value = ''
  dataSelectCy();
}
// 我的黑名单 列表
const heimingdanSelect = () => {
  tableDataLoading.value = true
  friendData.splice(0, friendData.length)
  let userId = route.query.userId
  proxy.$Request.post('/admin/blackList/page', {
    // params: {
    userId: userId,
    page: page.value,
    limit: limit.value,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    friendData.splice(0, friendData.length, ...res.data.records)
    total.value = res.data.total;
  })

}
/** 聊天记录 弹框 */
const ltChange = (row) => {
  id.value = row.id
  page1.value = 1
  userNameC.value = ''
  phoneC.value = ''
  typeC.value = ''
  contentC.value = ''
  dataSelectLt()
  dialogFormVisibleLt.value = true
}
/** 聊天记录 数据 */
const dataSelectLt = () => {
  loadingCy.value = true
  tableDataLt.splice(0, tableDataLt.length)
  proxy.$Request.get('admin/history/page', {
    params: {
      page: page1.value,
      limit: limit1.value,
      groupId: id.value,
      userName: userNameC.value,
      phone: phoneC.value,
      targetType: 2,
      type: typeC.value,
      content: contentC.value,

    }
  }, {}).then((res) => {
    console.log(res)
    loadingCy.value = false;
    tableDataLt.splice(0, tableDataLt.length, ...res.data)
    total1.value = res.data.total;
  })




}
const erweimaChange = (row) => {
  targetId.value = row.id
  var qrCodeDatas = targetId.value + '-getQrCode';
  qrcode.toDataURL(qrCodeDatas, (err, url) => {
    if (err) {
      console.error(err);
    } else {
      qrCodeData.value = url;
    }
  });
  loadingerweima.value = true;
}




// 保证金管理 列表
const tousuSelect = () => {
  tableDataLoading.value = true
  tousuData.splice(0, tousuData.length)
  let shopId = route.query.shopId

  proxy.$Request.post('/admin/shopDepositTransaction/page', {
    shopId: shopId,
    page: page.value,
    limit: limit.value,

  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    tousuData.splice(0, tousuData.length, ...res.data.records)
    total.value = res.data.total;
  })


}
// 收益明细 列表
const qingqiuSelect = () => {
  tableDataLoading.value = true
  tousuData.splice(0, tousuData.length)
  let shopId = route.query.shopId
  let userId = route.query.userId
  proxy.$Request.post('/admin/userWalletTransaction/page', {
    // params: {
    shopId: shopId,
    page: page.value,
    limit: limit.value,
    type: 2,
    userId: userId,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    tousuData.splice(0, tousuData.length, ...res.data.records)
    total.value = res.data.total;
  })
}
// 聊天记录 列表
const liaotianSelect = () => {
  tableDataLoading.value = true
  liaotianData.splice(0, tousuData.length)
  let userId = route.query.userId
  proxy.$Request.post('/admin/history/chatHistory', {
    userId: userId,
    page: page.value,
    limit: limit.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    liaotianData.splice(0, liaotianData.length, ...res.data.records)
    total.value = res.data.total;
  })
}
//         /**  聊天内容*/
const complainDetails = (row) => {


  page1.value = 1
  dialogFormVisible4.value = true
  receiverUserId.value = row.receiverUserId
  senderUserId.value = row.senderUserId
  neirongSelect()
}
/**  获取聊天内容列表*/
const neirongSelect = () => {
  tableDataLoading1.value = true
  huihuaData.splice(0, tousuData.length)
  proxy.$Request.post('/admin/history/chatHistory', {
    receiverUserId: receiverUserId.value,
    senderUserId: senderUserId.value,
    page: page.value,
    limit: limit.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading1.value = false;
    huihuaData.splice(0, huihuaData.length, ...res.data.records)
    total1.value = res.data.total;
  })




}

// 修改钱包
const rechargenone = () => {
  type.value = ''
  money.value = ''
  dialogFormVisible1.value = true
}
const StairNoticeTo1 = () => {
  let userId = route.query.userId
  if (type.value == '') {
    ElMessage({
      message: '请选择修改类型',
      type: 'warning',
      onClose: () => {
      }
    })

    return
  }
  if (money.value == '') {
    ElMessage({
      message: '请输入金额',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  proxy.$Request.get('/admin/wallet/updateUserMoney', {
    params: {
      userId: userId,
      amount: money.value,
      opt: type.value
    }
  }, {}).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          getUserList()
          dialogFormVisible1.value = false
        }
      })
    } else {
      ElMessage({
        message: res.msg,
        type: 'warning',
        onClose: () => {
        }
      })
    }
  })
}
/** 修改信息弹框 */
const ageChangeU = () => {
  userNameU.value = tableData.value.userName
  phoneU.value = tableData.value.phone
  inviterCodeU.value = tableData.value.inviterCode
  invitationCodeU.value = tableData.value.invitationCode
  avatarU.value = tableData.value.avatar
  ageU.value = tableData.value.age
  sexU.value = tableData.value.sex
  zhiRateU.value = tableData.value.zhiRate
  feiRateU.value = tableData.value.feiRate
  msgU.value = tableData.value.signature
  dialogFormVisibleU.value = true
  console.log(avatarU.value)
}
/** 修改用户信息 */
const StairNoticeToUser = () => {
  let userId = route.query.userId
  proxy.$Request.post('admin/base/user/update', {
    userId: userId,
    inviterCode: inviterCodeU.value,
    avatar: avatarU.value,
    userName: userNameU.value,
    phone: phoneU.value,
    invitationCode: invitationCodeU.value,
    age: ageU.value,
    sex: sexU.value,
    zhiRate: zhiRateU.value,
    feiRate: feiRateU.value,
    signature: msgU.value,
  }, { type: 'json' }).then((res) => {
    console.log(res)
    loading.value = false;
    if (res.code == 0) {
      ElMessage({
        message: '修改成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleU.value = false
          getUserList()
        }
      })
    } else {
      ElMessage({
        message: res.msg,
        type: 'warning',
        onClose: () => {
          getUserList()
        }
      })
    }
  })
}
/** 更改状态 */
const stateChange = (val) => {

  if (val.status == 1) {
    stas.value = 2

  } else {
    stas.value = 1

  }
  ElMessageBox.confirm(`确定要更改用户状态吗?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    proxy.$Request.post('/admin/base/user/update', {
      userId: val.userId,
      status: stas.value,
    }, {
      type: 'json'
    }).then((res) => {
      if (res.code == 0) {
        ElMessage({
          message: '修改成功',
          type: 'success',
          onClose: () => {
            getUserList()
          }
        })
      } else {
        ElMessage({
          message: res.msg,
          type: 'warning',
          onClose: () => {
            getUserList()
          }
        })
      }
    })

  })
}

// 验车单 弹框
const shopBtn = (row) => {
  if (row.verifySheetList && row.verifySheetList.length > 0) {
    shopList.splice(0, shopList.length, ...row.verifySheetList)
    dialogFormVisibleS.value = true
  } else {
    ElMessage({
      message: '暂无验车单',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

}
// 续租单 弹框
const xuzuBtn = (row) => {
  if (row.renewInfoList && row.renewInfoList.length > 0) {
    shopList.splice(0, shopList.length, ...row.renewInfoList)
    dialogFormVisibleXz.value = true
  } else {
    ElMessage({
      message: '暂无续租单',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

}
// 修改租期列表 弹框
const xiugaiZqBtn = (row) => {
  if (row.modifyLeaseList && row.modifyLeaseList.length > 0) {
    shopList.splice(0, shopList.length, ...row.modifyLeaseList)
    dialogFormVisibleXgzq.value = true
  } else {
    ElMessage({
      message: '暂无修改租期数据',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

}
// 评论列表 弹框
const pinglunBtn = (row) => {
  orderId.value = row.id
  getPlList()
  dialogFormVisiblePl.value = true
}
//获取评论列表
const getPlList = () => {
  menuLoadingS.value = true
  shopList.splice(0, shopList.length)
  proxy.$Request.get('/admin/evaluate/getEvaluateList', {
    params: {
      page: 1,
      limit: 20,
      userName: '',
      orderId: orderId.value,
      type: 1,
    }
  }, {
    // type: 'json'
  }).then(res => {
    // console.log(res)
    shopList.splice(0, shopList.length, ...res.data.records)
    menuLoadingS.value = false
  })
};
// 审核评论
const shenheBtn = (row) => {
  evaluateId.value = row.evaluateId
  radio.value = ''
  content.value = ''
  dialogFormVisiblePlSh.value = true
}
const refuseto = () => {
  if (radio.value == '') {
    ElMessage({
      message: '请选择审核结果',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (radio.value == 2) {
    if (content.value == '') {
      ElMessage({
        message: '审核原因不能为空',
        type: 'warning',
        onClose: () => {
        }
      })
      return
    }
  }

  proxy.$Request.post('/admin/evaluate/updateEvaluateState', {
    evaluateId: evaluateId.value,
    feedbackStatus: radio.value,
    feedbackContent: content.value
  }, {
    type: 'form-data'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          getPlList()
          dialogFormVisiblePlSh.value = false
        }
      })
    } else {
      ElMessage({
        message: res.msg,
        type: 'warning',
        onClose: () => {
        }
      })
    }
  })
}
// 取消订单
const tuikuanBtn = (row) => {
  ElMessageBox.confirm(
    '确认要取消订单那吗？',
    '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',

  }
  ).then(() => {
    proxy.$Request.post('/admin/order/cancelOrder', {
      // params: {
      userId: row.userId,
      id: row.id
      // }
    }, {
      type: 'json'
    }).then(data => {
      if (data.code == 0) {
        ElMessage({
          message: '操作成功',
          type: 'success',
          onClose: () => {
            fensiSelect()
          }
        })
      } else {
        ElMessage({
          message: data.msg,
          type: 'warning',
          onClose: () => {
          }
        })
      }
    })

  })
}

// 品牌 弹框
const pinpaiBtn = () => {
  loadingPinpai.value = true
  page1.value = 1
  pinpaiSelect()
}
// 品牌 列表
const pinpaiSelect = () => {
  tableDataLoadingU.value = true
  userData.splice(0, userData.length)
  proxy.$Request.post('/admin/brand/page', {
    page: page1.value,
    limit: limit1.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoadingU.value = false;
    userData.splice(0, userData.length, ...res.data.records)
    total1.value = res.data.total;
  })
}
const pinpaiList = () => {
  page1.value = 1
  pinpaiSelect()
}

// 确认选择 品牌 按钮
const ppbtn = (row) => {
  brandName.value = row.brandName
  brandId.value = row.id
  loadingPinpai.value = false
}
// 车型 弹框
const chexiBtn = () => {
  loadingChexi.value = true
  page1.value = 1
  chexiSelect()
}
// 车型 列表
const chexiSelect = () => {
  tableDataLoadingU.value = true
  userData.splice(0, userData.length)
  proxy.$Request.post('/admin/model/page', {
    page: page1.value,
    limit: limit1.value,
    brandId: brandId.value
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoadingU.value = false;
    userData.splice(0, userData.length, ...res.data.records)
    total1.value = res.data.total;
  })
}
const chexiList = () => {
  page1.value = 1
  chexiSelect()
}

// 确认选择 车系 按钮
const cxbtn = (row) => {
  modelName.value = row.modelName
  modelId.value = row.id
  loadingChexi.value = false
}
function handleAvatarSuccess1(file) {
  cover.value = file.data.path
}
const clear2 = (index) => {
  slideshow.splice(index, 1);
}
const handleUploadSuccess4 = (file) => {
  slideshow.push(file.data.path)
}
const onprogress2 = (event,) => {
  console.log('event,', parseInt(event.percent))
  percentage2.value = parseInt(event.percent)
}

// 返回上一页
const prev = () => {
  router.back()
}
</script>

<style lang="scss" scoped>
.menu {
  width: 100%;
  // height: 100%;
  background-color: #ffffff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: var(--el-box-shadow-light);
  display: flow-root; // 创建块格式化上下文，防止外部浮动影响
}

.el-rows {
  margin-top: 20px;
}

.main-view {
  display: flex;
  flex-direction: column;
  width: 100%;

  .container {
    // background-color: white;
    width: 100%;
    // min-height: 800px;
    height: fit-content;
    border-radius: 5px;
    padding: 30px;
    box-sizing: border-box;

    >* {
      margin: 0 0 30px 0;

      &:last-child {
        margin: 0;
      }
    }
  }
}

.detailtabel h2 {
  margin-top: 0;
}

.detailtabel .table_main table {
  width: 100%;
}

.detailtabel .table_main {
  border: 1px solid #e8e8e8;
}

.detailtabel table tr {
  border-bottom: 1px solid #e8e8e8;
}

.detailtabel table tr th {
  background-color: #fafafa;
  padding: 16px 24px;
  border-right: 1px solid #e8e8e8;
  border-bottom: 1px solid #e8e8e8;
}

.detailtabel table tr td {
  padding: 16px 24px;
  border-right: 1px solid #e8e8e8;
  border-bottom: 1px solid #e8e8e8;
}

.detailtabel table th {
  color: rgba(0, 0, 0, 0.85);
  font-weight: 400;
  font-size: 14px;
  line-height: 1.5;
}

.border-rt {
  border-right: none !important;
}

.border-bt {
  border-bottom: none !important;
}

.el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.avatar-uploader {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  border-color: #409EFF;
  width: 148px;
  height: 148px;
}

.el-upload:hover {
  border-color: #409EFF;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 148px;
  height: 148px;
  line-height: 148px;
  text-align: center;
}

.avatar {
  width: 148px;
  height: 148px;
  display: block;
}


.welcome-card {
  .content {
    p {
      font-size: 16px;
      color: #666;
    }
  }
}

.stat-col {
  margin-bottom: 20px;
}

.stat-card {
  text-align: center;

  .stat-content {
    padding: 30px 0;

    .stat-number {
      font-size: 24px;
      font-weight: bold;
      color: #409eff;
    }

    .stat-label {
      margin-top: 10px;
      color: #666;
    }
  }
}

.imgs {
  position: relative;
  border-radius: 6px;
  width: 148px;
  height: 148px;
  margin-right: 10px;
  display: inline-block;
}

.dels {
  position: absolute;
  top: 0;
  left: 0;
  display: none;
}

.dels .el-icon-delete {
  line-height: 148px;
  padding-left: 58px;
  font-size: 25px;
  color: #fff;

}

.imgs:hover .dels {
  width: 100%;
  height: 100%;
  background: #000;
  display: block;
  opacity: 0.5;
  line-height: 148px;
}

span {
  font-size: 14px;
  color: #303133;
}
</style>
