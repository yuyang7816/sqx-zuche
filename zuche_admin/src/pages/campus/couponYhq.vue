<template>
  <div class="menu">
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
      <el-tab-pane label="优惠券列表" name="first">
        <div style="margin: 0 20px;">
          <div style="display: inline-block;margin: 5px;">
            <span>状态 ：</span>
            <el-select v-model="statusT" class="m-2" placeholder="请选择状态" style="width: 150px;" @change="handleSearch">
              <el-option v-for="(item, index) in statusData" :key="index" :label="item.label" :value="item.value" />
            </el-select>
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>领取方式 ：</span>
            <el-select v-model="inviteVerifyT" class="m-2" placeholder="请选择领取方式" style="width: 150px;"
              @change="handleSearch">
              <el-option v-for="(item, index) in inviteVerifyData" :key="index" :label="item.label"
                :value="item.value" />
            </el-select>
          </div>&nbsp;&nbsp;
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" @click="clearSearch()">重置</el-button>
          <el-button size="small" type="warning" plain @click="addChangeU()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="liaotianData">
          <el-table-column fixed prop="id" label="编号" width="80"></el-table-column>
          <el-table-column fixed prop="issueType" label="领取方式">
            <template #default="scope">
              <div v-if="scope.row.issueType == 1">注册赠送</div>
              <div v-if="scope.row.issueType == 2">积分兑换</div>
              <div v-if="scope.row.issueType == 3">活动赠送</div>
              <div v-if="scope.row.issueType == 4">邀请奖励</div>
              <div v-if="scope.row.issueType == 5">会员专享</div>
              <div v-if="scope.row.issueType == 0">直接领取</div>
            </template>
          </el-table-column>
          <el-table-column fixed prop="name" label="优惠券名称" width="150"></el-table-column>
          <el-table-column prop="pic" label="优惠券图片" width="100">
            <template #default="scope">
              <img :src="scope.row.pic" width="60" height="60" />
            </template>
          </el-table-column>
          <el-table-column prop="description" label="优惠券描述" width="200"></el-table-column>
          <el-table-column prop="amount" label="优惠券金额"></el-table-column>
          <el-table-column prop="minAmount" label="最低使用金额"></el-table-column>
          <el-table-column prop="requiredPoints" label="所需积分"></el-table-column>
          <el-table-column prop="limitCount" label="发行总数量"></el-table-column>
          <el-table-column prop="perUserLimit" label="每人限领张数"></el-table-column>
          <el-table-column prop="expireDay" label="领取后有效天数"></el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column fixed="right" prop="status" label="状态">
            <template #default="scope">
              <div v-if="scope.row.status == 1" style="color: #4f9dec;">启用</div>
              <div v-if="scope.row.status == -1" style="color: #999;">已过期</div>
              <div v-if="scope.row.status == 0" style="color: red;">禁用</div>
              <el-button size="small" type="primary" plain @click="updateChangeU(scope.row)">修改</el-button>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="120" fixed="right">
            <template #default="scope">
              <el-button size="small" type="warning" @click="zengsongChangeU(scope.row)"
                style="margin: 5px;">赠送优惠券</el-button>
              <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;">修改</el-button>
              <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="liaotianSelect()" />
            </div>
          </el-col>
        </el-row>
      </el-tab-pane>
    </el-tabs>
    <!-- 弹框 -->
    <!-- 添加/修改 弹框 -->
    <el-dialog v-model="dialogFormVisibleU" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">会员类型：</span>
        <el-radio-group v-model="issueType" class="ml-4">
          <el-radio :label="0">直接领取</el-radio>
          <el-radio :label="1">注册赠送</el-radio>
          <el-radio :label="2">积分兑换</el-radio>
          <el-radio :label="3">活动赠送</el-radio>
          <el-radio :label="4">邀请奖励</el-radio>
          <el-radio :label="5">会员专享</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">优惠券名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入优惠券名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">优惠券图片 ：</span>
        <div style="display: inline-block;">
          <el-upload class="avatar-uploader" v-model="imageUrl"
            style="width: 148px;height: 148px;line-height: 148px;text-align: center;"
            action="https://lfdadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
            :on-success="handleAvatarSuccess1">
            <img v-if="imageUrl" :src="imageUrl" class="avatar" style="width: 148px;height: 148px;" />
            <el-icon v-else style="font-size: 28px;color: #D9D9D9">
              <Plus />
            </el-icon>
          </el-upload>
        </div>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">优惠券描述 ：</span>
        <el-input style="width:50%;" v-model="description" type="text" placeholder="请输入优惠券描述"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">发行总数量(0为不限) ：</span>
        <el-input style="width:50%;" v-model="limitCount" type="text" placeholder="请输入发行总数量(0为不限)"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">每人限领张数 ：</span>
        <el-input style="width:50%;" v-model="perUserLimit" type="text" placeholder="请输入每人限领张数"></el-input>
      </div>
      <div style="margin-bottom: 10px;" v-if="issueType == 2">
        <span style="width: 200px;display: inline-block;text-align: right;">所需积分 ：</span>
        <el-input style="width:50%;" v-model="requiredPoints" type="text" placeholder="请输入所需积分"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">优惠券金额 ：</span>
        <el-input style="width:50%;" v-model="amount" type="number" :min="0" placeholder="请输入优惠券金额"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">最低使用金额 ：</span>
        <el-input style="width:50%;" v-model="minAmount" type="number" :min="0" placeholder="请输入最低使用金额"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">领取后有效天数 ：</span>
        <el-input style="width:50%;" v-model="expireDay" type="number" :min="0" placeholder="请输入领取后有效天数"></el-input>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleU = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 赠送 弹框 -->
    <el-dialog v-model="dialogFormVisibleZs" title="赠送优惠券" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">选择用户：</span>
        <el-input style="width:50%;" v-model="userName" type="text" @click="couponIdBtn1()"
          placeholder="请选择用户昵称"></el-input>
        <!-- <el-tag :key="j" v-for="(tag, j) in userNameList" closable :disable-transitions="false" style="margin: 5px;"
          @close="couponIdClose1(tag, j)">
          {{ tag }}
        </el-tag>
        <el-button class="button-new-tag" size="small" @click="couponIdBtn1()">添加</el-button> -->
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">赠送数量：</span>
        <el-input style="width:50%;" v-model="zsNumber" type="text" placeholder="请输入赠送数量"></el-input>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleZs = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="shenheNoticeToU" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <el-dialog v-model="dialogFormVisible" title="用户列表" width="70%" center>
      <div style="margin:2% 0;display: inline-block;">
        <span>手机号:</span>
        <el-input style="width: 150px;" clearable placeholder="请输入手机号" v-model="phoneU"></el-input>
      </div>
      <div style="margin:2% 0;display: inline-block;">
        <span>昵称:</span>
        <el-input style="width: 150px;" clearable placeholder="请输入昵称" v-model="campus"></el-input>
      </div>
      <div style="display: inline-block;">
        <el-button style="margin-left:15px;" size="small" type="primary" icon="document" @click="selectU">查询
        </el-button>
        <el-button style="margin-left:15px;" size="small" type="primary" icon="document" @click="cleansU">重置
        </el-button>
      </div>
      <el-table :data="userData" v-loading="tableDataLoadingU" style="width: 100%">
        <el-table-column prop="userId" label="编号" width="80">
        </el-table-column>
        <el-table-column prop="userName" label="用户昵称" width="120">
          <template #default="scope">
            <span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">{{
              scope.row.userName ? scope.row.userName : '未绑定' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="avatar" label="用户头像" width="100">
          <template #default="scope">
            <img :src="scope.row.avatar" width="60" height="60" />
          </template>
        </el-table-column>
        <el-table-column prop="phone" label="手机号">
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180">
        </el-table-column>
        <el-table-column label="操作" prop="id" width="100" fixed='right' align="center">
          <template #default="scope">
            <el-button size="small" type="primary" @click="userBtns(scope.row)">确定
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="topBtn flex align-center justify-end">
            <pagination :pageSize="limit1" v-model:currentPage="page1" :total="total1" @pageChange="dataSelectUser()" />
          </div>
        </el-col>
      </el-row>
    </el-dialog>
    <!-- 修改状态 弹框 -->
    <el-dialog v-model="dialogFormVisibleStatus" title="修改状态" width="60%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">状态：</span>
        <el-radio-group v-model="status" class="ml-4">
          <el-radio :label="0">禁用</el-radio>
          <el-radio :label="1">启用</el-radio>
          <el-radio :label="-1">已过期</el-radio>
        </el-radio-group>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleStatus = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToSt" style="margin: 10px;">确认</el-button>
        </span>
      </template>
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
import pagination from '@/components/pagination/pagination.vue'
import {
  ElMessage,
  ElNotification
} from 'element-plus';
const {
  proxy
} = getCurrentInstance();
const activeName = ref('first'); //默认选中
const liaotianData = reactive([]); //数据 集合
const page = ref(1);//当前页
const limit = ref(10);//每页条数
const total = ref(0);//总条数

const tableDataLoading = ref(false);//列表是否加载中
const dialogFormVisibleU = ref(false);
const routeUrl = ref('');
const titles = ref('添加');

const classify = ref('');
const id = ref('');
const name = ref('');
const expireDay = ref('');
const minAmount = ref('');
const amount = ref('');
const imageUrl = ref('');
const dialogFormVisibleZs = ref(false);
const zsNumber = ref('');
const dialogFormVisible = ref(false);
const tableDataLoadingU = ref(false);
const userData = reactive([]);
const page1 = ref(1);
const limit1 = ref(10);
const total1 = ref(0);
const campus = ref('');
const phoneU = ref('');
const laundryIdU = ref('');
const userId = ref(''); //用户id
const userName = ref('');

const description = ref('');
const status = ref(1);
const limitCount = ref('');
const perUserLimit = ref('');
const issueType = ref(1);
const requiredPoints = ref('');
const statusT = ref('');
const inviteVerifyT = ref('');
const dialogFormVisibleStatus = ref(false);

const statusData = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '禁用',
    value: 0
  },
  {
    label: '启用',
    value: 1
  },
  {
    label: '已过期',
    value: -1
  }
])
const inviteVerifyData = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '直接领取',
    value: 0
  },
  {
    label: '注册赠送',
    value: 1
  },
  {
    label: '积分兑换',
    value: 2
  },
  {
    label: '活动赠送',
    value: 3
  },
  {
    label: '邀请奖励',
    value: 4
  },
  {
    label: '会员专享',
    value: 5
  },
])
onMounted(() => {
  liaotianSelect();
});

// 切换tab 事件
const handleClick = (tab, event) => {
  if (event.srcElement.innerText == '优惠券列表') {
    classify.value = 1
    liaotianSelect();
  }
}

//优惠券 列表
const liaotianSelect = () => {

  tableDataLoading.value = true
  liaotianData.splice(0, liaotianData.length)
  proxy.$Request.post('/admin/coupon/page', {
    // params: {
    page: page.value,
    limit: limit.value,
    name: '',
    status: statusT.value,
    issueType: inviteVerifyT.value,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    liaotianData.splice(0, liaotianData.length, ...res.data.records)
    total.value = res.data.total;
  })


}
// 刷新 优惠券
const handleSearch = () => {
  page.value = 1
  liaotianSelect()
}
const clearSearch = () => {
  page.value = 1
  statusT.value = ''
  inviteVerifyT.value = ''
  liaotianSelect()
}


// 添加/修改 优惠券 弹框
const addChangeU = (row) => {
  if (row) {

    titles.value = '修改'
    id.value = row.id
    name.value = row.name
    expireDay.value = row.expireDay
    minAmount.value = row.minAmount
    amount.value = row.amount
    imageUrl.value = row.pic
    description.value = row.description
    status.value = row.status
    limitCount.value = row.limitCount
    perUserLimit.value = row.perUserLimit
    issueType.value = row.issueType
    requiredPoints.value = row.requiredPoints




  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    expireDay.value = 1
    minAmount.value = ''
    amount.value = ''
    imageUrl.value = ''
    description.value = ''
    status.value = 1
    limitCount.value = ''
    perUserLimit.value = ''
    issueType.value = 1
    requiredPoints.value = ''




  }
  dialogFormVisibleU.value = true
}
const StairNoticeToU = () => {
  if (name.value == '') {
    ElNotification({
      title: '提示',
      message: '优惠券名称不能为空',
      duration: 3000,
      type: 'warning'
    })
    return
  }
  if (Number(amount.value) === '') {
    ElNotification({
      title: '提示',
      message: '优惠券金额不能为空',
      duration: 3000,
      type: 'warning'
    })
    return
  }
  if (Number(minAmount.value) === '') {
    ElNotification({
      title: '提示',
      message: '最低使用金额不能为空',
      duration: 3000,
      type: 'warning'
    })
    return
  }
  if (Number(minAmount.value) <= Number(amount.value)) {
    ElNotification({
      title: '提示',
      message: '最低使用金额必须大于优惠券金额',
      duration: 3000,
      type: 'warning'
    })
    return
  }

  if (Number(expireDay.value) === '') {
    ElNotification({
      title: '提示',
      message: '有效天数不能为空',
      duration: 3000,
      type: 'warning'
    })
    return
  }
  if (issueType.value == 2) {
    if (Number(requiredPoints.value) === '') {
      ElNotification({
        title: '提示',
        message: '所需积分不能为空',
        duration: 3000,
        type: 'warning'
      })
      return
    }
  }
  if (titles.value == '添加') {
    routeUrl.value = '/admin/coupon/save'
  } else {
    routeUrl.value = '/admin/coupon/update'
  }
  proxy.$Request.post(routeUrl.value, {
    id: id.value,
    name: name.value,
    expireDay: expireDay.value,
    minAmount: minAmount.value,
    amount: amount.value,
    pic: imageUrl.value,
    description: description.value,
    status: status.value,
    limitCount: limitCount.value,
    perUserLimit: perUserLimit.value,
    issueType: issueType.value,
    requiredPoints: requiredPoints.value,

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
          liaotianSelect()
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
/** 删除 */
const handleDelete = (data) => {
  proxy.$Request.post('/admin/coupon/delete', {
    id: data.id,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          liaotianSelect()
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

const handleAvatarSuccess1 = (file) => {
  imageUrl.value = file.data.path
}
// 赠送优惠券
const zengsongChangeU = (row) => {
  id.value = row.id
  zsNumber.value = ''
  userId.value = ''
  userName.value = ''
  dialogFormVisibleZs.value = true
}
const couponIdBtn1 = () => {
  page1.value = 1
  campus.value = ''
  phoneU.value = ''
  laundryIdU.value = ''
  dialogFormVisible.value = true
  dataSelectUser()
}
// 获取 用户列表 数据
const dataSelectUser = () => {

  tableDataLoadingU.value = true
  userData.splice(0, userData.length)
  proxy.$Request.post('/admin/base/user/list', {
    // params: {
    page: page1.value,
    limit: limit1.value,
    username: campus.value,
    phone: phoneU.value,
    userType: '',
    status: '',
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoadingU.value = false;
    userData.splice(0, userData.length, ...res.data.records)
    total1.value = res.data.total;
  })
}
// 查询
const selectU = () => {
  page1.value = 1
  dataSelectUser()
}
// 重置
const cleansU = () => {
  page1.value = 1
  campus.value = ''
  phoneU.value = ''
  laundryIdU.value = ''
  dataSelectUser()
}

// 确认选择
const userBtns = (row) => {
  userId.value = row.userId
  userName.value = row.userName
  dialogFormVisible.value = false
}

const couponIdClose1 = () => {

}
const shenheNoticeToU = () => {

  proxy.$Request.post('/admin/userCoupon/giveUserCoupon', {
    couponId: id.value,
    userIds: userId.value,
    num: zsNumber.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleZs.value = false
          liaotianSelect()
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
// 修改状态 弹框
const updateChangeU = (row) => {
  id.value = row.id
  status.value = row.status
  dialogFormVisibleStatus.value = true
}
const StairNoticeToSt = () => {


  proxy.$Request.post('admin/coupon/updateStatus', {
    id: id.value,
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
          dialogFormVisibleStatus.value = false
          liaotianSelect()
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

span {
  color: #8c939d;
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

span {
  font-size: 14px;
  color: #303133;
}
</style>
