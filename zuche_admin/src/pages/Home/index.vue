<template>
  <div class="dashboard">

    <el-row :gutter="20" style="margin: 40px 0;" v-loading="menuLoading">
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.userCount ? tableData.userCount : 0 }}</div>
            <div class="stat-label">总用户数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.todayUserCount ? tableData.todayUserCount : 0 }}</div>
            <div class="stat-label">今日新增</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.monthUserCount ? tableData.monthUserCount : 0 }}</div>
            <div class="stat-label">本月新增</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.yearUserCount ? tableData.yearUserCount : 0 }}</div>
            <div class="stat-label">本年新增</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.orderCount ? tableData.orderCount : 0 }}</div>
            <div class="stat-label">总订单数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.dayOrderCount ? tableData.dayOrderCount : 0 }}</div>
            <div class="stat-label">今日订单数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.monthOrderCount ? tableData.monthOrderCount : 0 }}</div>
            <div class="stat-label">本月订单数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.yearOrderCount ? tableData.yearOrderCount : 0 }}</div>
            <div class="stat-label">本年订单数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.amount ? tableData.amount : 0 }}</div>
            <div class="stat-label">总预估交易金额</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.dayAmount ? tableData.dayAmount : 0 }}</div>
            <div class="stat-label">今日预估交易金额</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.monthAmount ? tableData.monthAmount : 0 }}</div>
            <div class="stat-label">本月预估交易金额</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6" class="stat-col">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-number">{{ tableData.yearAmount ? tableData.yearAmount : 0 }}</div>
            <div class="stat-label">本年预估交易金额</div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    <div style="margin-top: 20px;">
      <el-select v-model="flag" style="width:150px;margin-left: 10px;" @change="orderfenxi()">
        <el-option v-for="(item, index) in flags" :key="index" :label="item.label" :value="item.value">
        </el-option>
      </el-select>&nbsp;&nbsp;&nbsp;
      <el-date-picker v-model="info" type="date" placeholder="选择日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD"
        @change="orderfenxi()" />
    </div>
    <el-tabs v-model="activeName" @tab-click="handleClick" style="margin-left: 10px;">

      <el-tab-pane label="用户分析" name="first">
        <el-row :gutter="20" style="margin-top: 20px;" v-loading="menuLoadingUser">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ userStat.userCount ? userStat.userCount : 0 }}</div>
                <div class="stat-label">总用户数</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ userStat.normalUserCount ? userStat.normalUserCount : 0 }}</div>
                <div class="stat-label">普通用户</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ userStat.wasteUserCount ? userStat.wasteUserCount : 0 }}</div>
                <div class="stat-label">企业用户</div>
              </div>
            </el-card>
          </el-col>

        </el-row>
      </el-tab-pane>
      <el-tab-pane label="支付统计" name="sixth">
        <el-row :gutter="20" style="margin-top: 40px;" v-loading="menuLoadingUser">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ zongMoney ? zongMoney : 0 }}</div>
                <div class="stat-label">支付总金额</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col" v-for="(item, index) in withdrawDataZf" :key="index">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ item.amount ? item.amount : '0' }}</div>
                <div class="stat-label" v-if="item.platform == 1">app微信支付金额</div>
                <div class="stat-label" v-if="item.platform == 2">微信公众号支付金额</div>
                <div class="stat-label" v-if="item.platform == 3">微信小程序支付金额</div>
                <div class="stat-label" v-if="item.platform == 4">支付宝app支付金额</div>
                <div class="stat-label" v-if="item.platform == 5">支付宝H5支付金额</div>
                <div class="stat-label" v-if="item.platform == 6">余额支付金额</div>

              </div>
            </el-card>
          </el-col>
        </el-row>
      </el-tab-pane>
      <el-tab-pane label="订单统计" name="four">
        <el-row :gutter="20" style="margin-top: 20px;" v-loading="menuLoadingUser">
          <el-col :span="6" class="stat-col" v-for="(item, index) in ordersStat" :key="index">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ item.count ? item.count : '0' }}</div>
                <div class="stat-label">{{ item.desc }}</div>
              </div>
            </el-card>
          </el-col>

        </el-row>
      </el-tab-pane>
      <el-tab-pane label="优惠券统计" name="five">
        <el-row :gutter="20" style="margin-top: 20px;" v-loading="menuLoadingUser">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ youhuiquanStat.totalCount ? youhuiquanStat.totalCount : 0 }}</div>
                <div class="stat-label">已领取优惠券数量</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ youhuiquanStat.usedCount ? youhuiquanStat.usedCount : 0 }}</div>
                <div class="stat-label">已使用优惠券数量</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ youhuiquanStat.expireCount ? youhuiquanStat.expireCount : 0 }}</div>
                <div class="stat-label">失效优惠券数量</div>
              </div>
            </el-card>
          </el-col>

        </el-row>
        <el-row :gutter="20" style="margin-top: 20px;" v-loading="menuLoadingUser">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ youhuiquanStat.totalAmount ? youhuiquanStat.totalAmount : 0 }}</div>
                <div class="stat-label">已领取优惠券金额</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ youhuiquanStat.usedAmount ? youhuiquanStat.usedAmount : 0 }}</div>
                <div class="stat-label">已使用优惠券金额</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ youhuiquanStat.expireAmount ? youhuiquanStat.expireAmount : 0 }}</div>
                <div class="stat-label">失效优惠券金额</div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </el-tab-pane>

      <el-tab-pane label="商户统计" name="shanghu">
        <el-table v-loading="menuLoadingUser" :data="fuwuStat" style="width: 100%">
          <!-- <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column> -->
          <el-table-column prop="shopName" label="商户名称"></el-table-column>
          <el-table-column prop="amount" label="收益"></el-table-column>

          <el-table-column prop="shopAddress" label="地址">
          </el-table-column>
          <!-- <el-table-column prop="status" label="状态" width="100">
            <template #default="scope">
              <span v-if="scope.row.status == 3">暂停营业</span>
              <span v-if="scope.row.status == 1">正常</span>
              <span v-if="scope.row.status == 2">打烊</span>
            </template>
</el-table-column> -->

        </el-table>
      </el-tab-pane>
      <!-- <el-tab-pane label="动态统计" name="dongtai">
        <el-row :gutter="20" style="margin-top: 20px;" v-loading="menuLoadingUser">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiStat.totalCount ? dongtaiStat.totalCount : 0 }}</div>
                <div class="stat-label">动态总数</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiStat.recommendCount ? dongtaiStat.recommendCount : 0 }}</div>
                <div class="stat-label">推荐动态数</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number">{{ dongtaiStat.unrecommendCount ? dongtaiStat.unrecommendCount : 0 }}</div>
                <div class="stat-label">未推荐动态数</div>
              </div>
            </el-card>
          </el-col>

        </el-row>
      </el-tab-pane>
      <el-tab-pane label="待审核统计" name="diashenhe">
        <el-row :gutter="20" style="margin-top: 40px;" v-loading="menuLoading">
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number" style="color: red;cursor: pointer;" @click="Btns(1)">{{ numberDt ? numberDt : 0
                  }}</div>
                <div class="stat-label">提现待审核</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number" style="color: red;cursor: pointer;" @click="Btns(2)">{{ numberZx ? numberZx : 0
                }}</div>
                <div class="stat-label">注销待审核</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number" style="color: red;cursor: pointer;" @click="Btns(3)">{{ numberSh ? numberSh : 0
                  }}</div>
                <div class="stat-label">动态待审核</div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6" class="stat-col">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-number" style="color: red;cursor: pointer;" @click="Btns(4)">{{ numberFxs ? numberFxs :
                  0 }}</div>
                <div class="stat-label">订单待发货</div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </el-tab-pane> -->
    </el-tabs>

    <!-- 图表 -->
    <el-row type="flex" justify="space-between" style="margin: 30px 0;">
      <el-col :span="12">
        <div style="margin-left: 20px;margin-right: 5px;padding: 0;" class="grid-content bg-purple">
          <el-card class="box-card" shadow="never" :body-style="bodyStyle" style="padding: 20px;">
            <div slot="header" style="height: 15px;display: flex;justify-content: space-between;align-items: center;">
              <div style="height: 100%;display: flex;align-items: center;width: 50%;">订单增长折线图</div>
              <!-- <el-date-picker v-model="selectYear" :picker-options="pickerOptions" type="daterange" range-separator="至"
                start-placeholder="开始日期" @change="selectYears" end-placeholder="结束日期">
              </el-date-picker> -->
              <el-date-picker v-model="selectYear" type="daterange" range-separator="到" start-placeholder="开始时间"
                end-placeholder="结束时间" :size="size" :shortcuts="shortcuts" @change="selectYears" />
            </div>
            <div id="Chart1" class="Chart1" v-loading="tableDataLoading1">
            </div>
          </el-card>
        </div>
      </el-col>
      <el-col :span="12">
        <div style="margin-right: 10px;margin-left: 15px;" class="grid-content bg-purple-light">
          <el-card class="box-card" shadow="never" :body-style="bodyStyle" style="padding: 20px;">
            <div slot="header" style="height: 15px;display: flex;justify-content: space-between;align-items: center;">
              <div style="height: 100%;display: flex;align-items: center;width: 50%;">用户增长折线图</div>
              <!-- <el-date-picker v-model="selectDayDate" :picker-options="pickerOptions" type="daterange"
                range-separator="至" start-placeholder="开始日期" @change="selectTime" end-placeholder="结束日期">
              </el-date-picker> -->
              <el-date-picker v-model="selectDayDate" type="daterange" range-separator="到" start-placeholder="开始时间"
                end-placeholder="结束时间" :size="size" :shortcuts="shortcuts" @change="selectTime" />
            </div>
            <div id="Chart2" class="Chart1" v-loading="tableDataLoading2">
            </div>
          </el-card>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
//按需加载echarts
import * as echarts from 'echarts/core';
import {
  ToolboxComponent,
  TooltipComponent,
  GridComponent,
  LegendComponent
} from 'echarts/components';
import {
  LineChart
} from 'echarts/charts';
import {
  UniversalTransition
} from 'echarts/features';
import {
  CanvasRenderer
} from 'echarts/renderers';

import {
  reactive,
  ref,
  getCurrentInstance,
  onMounted
} from 'vue';
import {
  ElMessageBox,
  ElMessage
} from 'element-plus';
import { useRouter } from 'vue-router';
const {
  proxy
} = getCurrentInstance();
//数据是否加载中
const menuLoading = ref(false);
const menuLoadingUser = ref(false);
const router = useRouter();
// 用户统计
const tableData = ref({});
// 用户分析
const userStat = ref({});
// 支付统计
const zongMoney = ref(0);
// 支付统计合集
const withdrawDataZf = reactive([])
// 绑定当前时间
const info = ref(null);
// 首次选择的绑定值
const activeName = ref('first');
// 时间类型
const flag = ref('day');
// 时间类型集合
const flags = reactive([
  {
    value: 'day',
    label: '按天查询'
  }, {
    value: 'month',
    label: '按月查询'
  }, {
    value: 'year',
    label: '按年查询'
  }
]);
const numberDt = ref(0);//提现
const numberZx = ref(0);//注销
const numberSh = ref(0);//商户
const numberFxs = ref(0);//发型师
const youhuiquanStat = ref({});//优惠券
const ordersStat = reactive([]);//订单统计
const fuwuStat = reactive([]);//服务统计
const dongtaiStat = ref({});//动态


// 图表----------
const choiceDate = ref('')
const tableDataLoading1 = ref(true);
const tableDataLoading2 = ref(true);
const orderEcharts = ref({}); //订单折线图
const increaseEcharts = ref({}); //用户增长折线图
const selectDayDate = ref('');
const pickerOptions = ref({
  onPick: ({
    maxDate,
    minDate
  }) => {
    // 把选择的第一个日期赋值给一个变量。
    choiceDate.value = minDate.getTime()
    // 如何你选择了两个日期了，就把那个变量置空
    if (maxDate) choiceDate.value = ''
  },
  disabledDate: time => {
    // 如何选择了一个日期
    if (choiceDate.value) {
      // 7天的时间戳
      const one = 6 * 24 * 3600 * 1000
      // 当前日期 - one = 7天之前
      const minTime = choiceDate.value - one
      // 当前日期 + one = 7天之后
      const maxTime = choiceDate.value + one
      return (
        time.getTime() < minTime ||
        time.getTime() > maxTime
      )
    } else {
      return false
    }
  }
})
const shortcuts = [
  {
    text: '上周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
      return [start, end]
    },
  },
  {
    text: '上月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
      return [start, end]
    },
  },
  {
    text: '过去3个月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
      return [start, end]
    },
  },
]
const bodyStyle = ref({
  padding: '0'
})
const selectYear = ref('');
const qiehuan_type = ref(1);
const lirunStat = ref({});
// ===========

//  初始加载
onMounted(() => {
  info.value = getNowTime()
  getMenuList();
  getNowTime();
  userData();
  getUserOrderEcharts();
  getUserIncreaseEcharts()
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

  return defaultDate;
}
//获取用户统计
const getMenuList = () => {
  menuLoading.value = true
  proxy.$Request.get('/admin/index/indexStatistics').then(res => {
    // console.log(res)
    tableData.value = res.data
    menuLoading.value = false
  })
};
// 获取 用户分析
const userData = () => {
  const datas = {
    findDate: info.value,
    findType: flag.value,
    startTime: '',
    endTime: '',
  }
  menuLoadingUser.value = true
  proxy.$Request.post('/admin/index/userStatistics', {
    findDate: info.value,
    findType: flag.value,
    // startTime: '',
    // endTime: '',
  }, {
    type: 'json'
  }).then(res => {
    if (res.code == 0) {
      userStat.value = res.data;
      console.log(userStat)
    }
    menuLoadingUser.value = false
  })

};
// 获取 支付统计
const rechSelect = () => {
  const datas = {
    findDate: info.value,
    findType: flag.value
  }
  menuLoadingUser.value = true
  withdrawDataZf.splice(0, withdrawDataZf.length)
  proxy.$Request.post('/admin/index/paymentStatistics', datas, {
    type: 'json',
  }
  ).then(res => {
    if (res.code == 0) {
      withdrawDataZf.value = []
      zongMoney.value = 0

      for (const i in res.data.dataInfoList) {
        console.log('Number(withdrawDataZf[i].amount)', Number(res.data.dataInfoList[i].amount));

        if (Number(res.data.dataInfoList[i].amount) > 0) {
          zongMoney.value = zongMoney.value + Number(res.data.dataInfoList[i].amount)
        }
      }

    }
    withdrawDataZf.splice(0, withdrawDataZf.length, ...res.data.dataInfoList)
    menuLoadingUser.value = false
  })


}
// 类型、时间筛选
const orderfenxi = () => {
  userData()
  rechSelect()
  youhuiquanData()
  fuwuData()
  dongtaiData()
}
//tab 切换
const handleClick = (tab, event) => {
  console.log(event.srcElement.innerText)
  if (event.srcElement.innerText == '用户分析') {
    info.value = getNowTime()
    userData()
  }
  if (event.srcElement.innerText == '支付统计') {
    info.value = getNowTime()
    rechSelect()
  }
  if (event.srcElement.innerText == '待审核统计') {
    numberDt.value = sessionStorage.getItem('numberDt')
    numberZx.value = sessionStorage.getItem('numberZx')
    numberSh.value = sessionStorage.getItem('numberSh')
    numberFxs.value = sessionStorage.getItem('numberFxs')
  }
  if (event.srcElement.innerText == '优惠券统计') {
    info.value = getNowTime()
    youhuiquanData()
  }

  if (event.srcElement.innerText == '订单统计') {
    info.value = getNowTime()
    dingdanData()
  }
  if (event.srcElement.innerText == '商户统计') {
    info.value = getNowTime()
    fuwuData()
  }
  if (event.srcElement.innerText == '动态统计') {
    info.value = getNowTime()
    dongtaiData()
  }
};
const Btns = (index) => {
  if (index == 1) {
    router.push({
      name: 'financeList',
      query: {
        state: 0,
      },

    });
  }
  if (index == 2) {
    router.push({
      name: 'messageZx',
      query: {
        status: 1,
      },

    });
  }
  if (index == 3) {
    router.push({
      name: 'shopManage',
      query: {
        status: 2,
      },

    });
  }
  if (index == 4) {
    router.push({
      name: 'orderCenter',
      query: {
        status: 1,
      },

    });
  }
}
// 获取 优惠券
const youhuiquanData = () => {

  menuLoadingUser.value = true
  proxy.$Request.post('/admin/index/couponStatistics', {
    findDate: info.value,
    findType: flag.value
  }, {
    type: 'json',
  }).then(res => {
    if (res.code == 0) {
      youhuiquanStat.value = res.data;
      console.log(userStat)
    }
    menuLoadingUser.value = false
  })

};
// 商户统计
const fuwuData = () => {

  menuLoadingUser.value = true
  proxy.$Request.post('/admin/index/shopStatistics', {
    // params: {
    findDate: info.value,
    findType: flag.value,
    userId: '',
    // }
  }, {
    type: 'json',
  }).then(res => {
    if (res.code == 0) {
      fuwuStat.splice(0, fuwuStat.length)
      fuwuStat.splice(0, fuwuStat.length, ...res.data)
    }
    menuLoadingUser.value = false
  })

};
// 订单统计
const dingdanData = () => {

  menuLoadingUser.value = true

  proxy.$Request.post('/admin/index/orderStatistics', {
    findDate: info.value,
    findType: flag.value
  }, {
    type: 'json',
  }).then(res => {
    if (res.code == 0) {
      ordersStat.splice(0, ordersStat.length)
      ordersStat.splice(0, ordersStat.length, ...res.data.orderStatisticsList)
    }
    menuLoadingUser.value = false
  })

};
// 动态统计
const dongtaiData = () => {

  menuLoadingUser.value = true
  proxy.$Request.post('/admin/index/momentStatistics', {
    findDate: info.value,
    findType: flag.value,
    type: '',
  }, {
    type: 'json',
  }).then(res => {
    if (res.code == 0) {
      dongtaiStat.value = res.data;
    }
    menuLoadingUser.value = false
  })

};



//订单折线图
const getUserOrderEcharts = (startTime, endTime) => {
  tableDataLoading1.value = true
  console.log(info.value);

  // var times = info.stockDate.slice(0, 10)
  var times = info.value
  if (startTime) {
    var startTime = startTime
    var endTime = endTime
  } else {
    // var now = Date.parse(new Date())
    // var oldD = new Date(now)
    // // var year = oldD.getFullYear(); //得到年份
    // var year = this.info2.stockDate
    // // this.selectYear = year
    var now = Date.parse(new Date())
    // var choiceDate = (new Date(now)).getTime() / 1000;
    var choiceDate = Date.parse(new Date())
    var one = 6 * 24 * 3600 * 1000
    // 当前日期 - one = 7天之前
    var minTime = choiceDate - one
    var oldD = new Date(minTime)
    var year = oldD.getFullYear(); //得到年份
    var month = oldD.getMonth(); //得到月份
    var date = oldD.getDate(); //得到日期
    var hh = oldD.getHours() < 10 ? "0" + oldD.getHours() : oldD.getHours();
    var mm = oldD.getMinutes() < 10 ? "0" + oldD.getMinutes() : oldD.getMinutes();
    var ss = oldD.getSeconds() < 10 ? "0" + oldD.getSeconds() : oldD.getSeconds();
    month = month + 1;
    month = month.toString().padStart(2, "0");
    date = date.toString().padStart(2, "0");
    var defaultDate = `${year}-${month}-${date}`;

    var startTime = defaultDate
    var endTime = times
    // selectYear.splice(0, withdrawDataZf.length, ...startTime, ...endTime)
    selectYear.value = [startTime, endTime]
  }

  proxy.$Request.post('/admin/index/orderLine', {
    // params: {
    startTime: startTime ? startTime : '',
    endTime: endTime ? endTime : ''
    // }
  }, {
    type: 'json',
  }).then(res => {
    if (res.code == 0) {
      //使用数据初始化图表
      tableDataLoading1.value = false
      orderEcharts.value = res.data;
      setEcharts()
    }


  })

};
//用户增长折线图
const getUserIncreaseEcharts = (startTime, endTime) => {
  tableDataLoading2.value = true
  // var times = info.stockDate.slice(0, 10)
  var times = info.value
  console.log('times', times)
  if (startTime) {
    var startTime = startTime
    var endTime = endTime
  } else {
    var now = Date.parse(new Date())
    // var choiceDate = (new Date(now)).getTime() / 1000;
    var choiceDate = Date.parse(new Date())
    var one = 6 * 24 * 3600 * 1000
    // 当前日期 - one = 7天之前
    var minTime = choiceDate - one
    var oldD = new Date(minTime)
    var year = oldD.getFullYear(); //得到年份
    var month = oldD.getMonth(); //得到月份
    var date = oldD.getDate(); //得到日期
    var hh = oldD.getHours() < 10 ? "0" + oldD.getHours() : oldD.getHours();
    var mm = oldD.getMinutes() < 10 ? "0" + oldD.getMinutes() : oldD.getMinutes();
    var ss = oldD.getSeconds() < 10 ? "0" + oldD.getSeconds() : oldD.getSeconds();
    month = month + 1;
    month = month.toString().padStart(2, "0");
    date = date.toString().padStart(2, "0");
    var defaultDate = `${year}-${month}-${date}`;

    var startTime = defaultDate
    var endTime = times
    selectDayDate.value = [startTime, endTime]
    // selectDayDate.splice(0, withdrawDataZf.length, ...startTime, ...endTime)
  }


  proxy.$Request.post('/admin/index/userLine', {
    // params: {
    startTime: startTime ? startTime : '',
    endTime: endTime ? endTime : ''
    // }
  }, {
    type: 'json',
  }).then(res => {
    if (res.code == 0) {
      //使用数据初始化图表
      increaseEcharts.value = res.data;
      tableDataLoading2.value = false
      setEcharts2()
    }


  })

};
//使用数据初始化图表
const setEcharts = () => {
  echarts.use([
    ToolboxComponent,
    TooltipComponent,
    GridComponent,
    LegendComponent,
    LineChart,
    CanvasRenderer,
    UniversalTransition
  ]);

  var chartDom = document.getElementById('Chart1');
  var myChart = echarts.init(chartDom);
  var option;

  option = {
    tooltip: {
      trigger: 'axis'
    },
    legend: {
      data: ['订单总量', '未支付订单', '待取车订单', '进行中订单', '已取消订单', '已完成订单'],
      top: '5%'
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    toolbox: {
      top: '3%',
      feature: {
        saveAsImage: {},

      }
    },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: orderEcharts.value.xdates
    },
    yAxis: {
      type: 'value'
    },
    series: [{
      name: '订单总量',
      type: 'line',
      stack: 'Total',
      data: orderEcharts.value.totals
    }, {
      name: '未支付订单',
      type: 'line',
      stack: 'Total',
      data: orderEcharts.value.unpaidCounts
    }, {
      name: '待取车订单',
      type: 'line',
      stack: 'Total',
      data: orderEcharts.value.waitingShipmentCounts
    }, {
      name: '进行中订单',
      type: 'line',
      stack: 'Total',
      data: orderEcharts.value.shippedCounts
    }, {
      name: '已取消订单',
      type: 'line',
      stack: 'Total',
      data: orderEcharts.value.invalidCounts
    }, {
      name: '已完成订单',
      type: 'line',
      stack: 'Total',
      data: orderEcharts.value.completedCounts
    }


    ]
  };

  option && myChart.setOption(option);
};
//使用数据初始化图表
const setEcharts2 = () => {
  echarts.use([
    ToolboxComponent,
    TooltipComponent,
    GridComponent,
    LegendComponent,
    LineChart,
    CanvasRenderer,
    UniversalTransition
  ]);
  var chartDom = document.getElementById('Chart2');
  var myChart = echarts.init(chartDom);
  var option;
  option = {
    tooltip: {
      trigger: 'axis'
    },
    legend: {
      data: ['用户增长量'],
      top: '5%'
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    toolbox: {
      top: '3%',
      feature: {
        saveAsImage: {},

      }
    },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: increaseEcharts.value.xdate
    },
    yAxis: {
      type: 'value'
    },
    series: [{
      name: '用户增长量',
      type: 'line',
      stack: 'Total',
      data: increaseEcharts.value.series
    },]
  };

  option && myChart.setOption(option);
};
//根据年份筛选
const selectYears = (e) => {
  // console.log(e, '`````````', this.info.stockDate)
  if (e == null) {
    getUserOrderEcharts()
  } else {
    // var now = new Date();
    // // var year = now.getFullYear(); //得到年份
    // var year = this.info2.stockDate
    // let startTime = (new Date(e)).getTime() / 1000;
    // this.getUserOrderEcharts(year)
    var now = new Date(e[0]);
    var year = now.getFullYear(); //得到年份
    var month = now.getMonth(); //得到月份
    var date = now.getDate(); //得到日期
    var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
    var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
    var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
    month = month + 1;
    month = month.toString().padStart(2, "0");
    date = date.toString().padStart(2, "0");
    // var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
    var defaultDate = `${year}-${month}-${date}`;

    var now1 = new Date(e[1]);
    var year1 = now1.getFullYear(); //得到年份
    var month1 = now1.getMonth(); //得到月份
    var date1 = now1.getDate(); //得到日期
    var hh1 = now1.getHours() < 10 ? "0" + now1.getHours() : now1.getHours();
    var mm1 = now1.getMinutes() < 10 ? "0" + now1.getMinutes() : now1.getMinutes();
    var ss1 = now1.getSeconds() < 10 ? "0" + now1.getSeconds() : now1.getSeconds();
    month1 = month + 1;
    month1 = month.toString().padStart(2, "0");
    date1 = date1.toString().padStart(2, "0");
    var defaultDate1 = `${year1}-${month1}-${date1}`;

    let startTime = defaultDate
    let endTime = defaultDate1
    console.log(startTime, '`````````', endTime)
    getUserOrderEcharts(startTime, endTime)
  }
};
//根据日期区间筛选
const selectTime = (e) => {
  console.log(e)
  if (e == null) {
    getUserIncreaseEcharts()
  } else {
    var now = new Date(e[0]);
    var year = now.getFullYear(); //得到年份
    var month = now.getMonth(); //得到月份
    var date = now.getDate(); //得到日期
    var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
    var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
    var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
    month = month + 1;
    month = month.toString().padStart(2, "0");
    date = date.toString().padStart(2, "0");
    // var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
    var defaultDate = `${year}-${month}-${date}`;

    var now1 = new Date(e[1]);
    var year1 = now1.getFullYear(); //得到年份
    var month1 = now1.getMonth(); //得到月份
    var date1 = now1.getDate(); //得到日期
    var hh1 = now1.getHours() < 10 ? "0" + now1.getHours() : now1.getHours();
    var mm1 = now1.getMinutes() < 10 ? "0" + now1.getMinutes() : now1.getMinutes();
    var ss1 = now1.getSeconds() < 10 ? "0" + now1.getSeconds() : now1.getSeconds();
    month1 = month + 1;
    month1 = month.toString().padStart(2, "0");
    date1 = date1.toString().padStart(2, "0");
    var defaultDate1 = `${year1}-${month1}-${date1}`;

    let startTime = defaultDate
    let endTime = defaultDate1

    // let startTime = (new Date(e[0])).getTime() / 1000;
    // let endTime = (new Date(e[1])).getTime() / 1000;
    getUserIncreaseEcharts(startTime, endTime)
  }
};
// --------------------------------



</script>

<style lang="scss" scoped>
.Chart1 {
  width: 100%;
  height: 300px;
}

.dashboard {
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
}
</style>
