<template>
  <div class="menu">
    <div>
      <!-- <div style="display: inline-block;margin: 5px;">
        <span>状态 ：</span>
        <el-select v-model="stateT" class="m-2" placeholder="请选择状态" style="width: 150px;" @change="getUserList">
          <el-option v-for="(item, index) in statusData" :key="index" :label="item.label" :value="item.value" />
        </el-select>
      </div> -->
      <div style="display: inline-block;margin: 5px;">
        <span>用户名称 ：</span>
        <el-input v-model="userNameT" placeholder="请输入用户名称" style="width: 150px;" />
      </div>&nbsp;&nbsp;
      <!-- <div style="display: inline-block;margin: 5px;">
        <span>订单号 ：</span>
        <el-input v-model="phoneT" placeholder="请输入订单号" style="width: 150px;" />
      </div> -->
      <div style="display: inline-block;margin: 5px;">
        <span>服务名称 ：</span>
        <el-input v-model="shopNameT" placeholder="请输入服务名称" style="width: 150px;" />
      </div>&nbsp;&nbsp;
      <!-- <div style="display: inline-block;margin: 5px;">
        <span>是否到店 ：</span>
        <el-select v-model="visitedT" class="m-2" placeholder="请选择充值方式" style="width: 150px;" @change="getUserList">
          <el-option v-for="(item, index) in visitedData" :key="index" :label="item.label" :value="item.value" />
        </el-select>
      </div>
      <div style="display: inline-block;margin: 5px;">
        <span>订单类型 ：</span>
        <el-select v-model="classifyT" class="m-2" placeholder="请选择充值方式" style="width: 150px;" @change="getUserList">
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
      </div> -->
      <div style="display: inline-block;margin: 5px;">
        <el-button type="primary" size="small" @click="getUserList">刷新</el-button>
        <el-button type="warning" size="small" @click="clearBtn">重置</el-button>
      </div>

      <el-row class="el-rows">
        <el-col :span="24">
          <div class="menu-list">
            <el-table :data="userList" v-loading="menuLoading">
              <el-table-column prop="id" label="编号" width="60" fixed="left" />
              <!-- <el-table-column prop="orderType" label="订单类型" fixed="left">
                <template #default="scope">
                  <div v-if="scope.row.orderType == 1">服务订单</div>
                  <div v-else>普通订单</div>
                </template>
</el-table-column>
<el-table-column prop="visited" label="是否到店" fixed="left">
  <template #default="scope">
                  <div v-if="scope.row.visited == 1">到店</div>
                  <div v-else>不到店</div>
                </template>
</el-table-column> -->
              <el-table-column label="用户昵称" prop="userName" width="170">
                <template #default="scope">
                  <span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">{{ scope.row.userName
                    ?
                    scope.row.userName : '未绑定' }}</span>
                </template>
              </el-table-column>
              <el-table-column prop="shopServiceName" label="服务名称" width="170"></el-table-column>
              <el-table-column prop="orderId" label="关联的订单ID" width="170"></el-table-column>
              <el-table-column prop="content" label="养护记录详情"></el-table-column>
              <el-table-column prop="kilometers" label="公里数" width="80"></el-table-column>
              <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
            </el-table>
          </div>
        </el-col>
      </el-row>
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="topBtn flex align-center justify-end">
            <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="getUserList()" />
          </div>
        </el-col>
      </el-row>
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
    </div>
  </div>
</template>

<script setup>
import {
  ref,
  reactive,
  getCurrentInstance,
  onMounted
} from 'vue';
import { useRouter } from 'vue-router';
import pagination from '@/components/pagination/pagination.vue'
import {
  ElMessageBox,
  ElMessage
} from 'element-plus';
const {
  proxy
} = getCurrentInstance();
const router = useRouter();
//用户列表
const userList = reactive([]);
//列表是否加载中
const menuLoading = ref(false);
const menuLoadingS = ref(false);
//是否显示添加/修改弹窗
const userNameT = ref(''); //用户昵称
const phoneT = ref(''); //手机号
const stateT = ref('');
const shopNameT = ref('');
const classifyT = ref('');
const visitedT = ref('');
const startTime = ref('');
const endTime = ref('');
//当前页
const page = ref(1);
//每页条数
const limit = ref(10);
//总条数
const total = ref(0);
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
// 状态类型 ：  0= 待付款 ；1= 待发货 ；2= 已发货 ；3= 已完成 ；4= 已关闭 ；5= 无效订单 , 6= 申请退款 7= 已退款 8= 已收货
const statusData = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '待付款',
    value: 0
  },
  {
    label: '待发货',
    value: 1
  },
  {
    label: '已发货',
    value: 2
  },
  {
    label: '已完成',
    value: 3
  },
  {
    label: '已关闭',
    value: 4
  },
  {
    label: '无效订单',
    value: 5
  },
  {
    label: '申请退款',
    value: 6
  },
  {
    label: '已退款',
    value: 7
  },
  {
    label: '已收货',
    value: 8
  },
]);

const orderId = ref('');
const deliveryCompany = ref('');
const deliverySn = ref('');
const dialogFormVisible = ref(false);
const dialogFormVisibleS = ref(false);
const shopList = reactive([]);
onMounted(() => {
  getUserList();
});
//跳转用户详情
const updates = (userId) => {
  router.push({
    name: 'userDetail',
    query: {
      userId: userId,
    },

  });
  // userId.value = item.userId
  // isShowEditData.value = true
};
// 修改用户状态
const changeBtn = (rows) => {
  proxy.$Request.get('/user/updateUserStatusByUserId', {
    params: {
      userId: rows.userId,
      // status: rows.status
    }
  }, {
    type: 'json'
  }).then(res => {
    if (res.code == 0) {
      ElMessage({
        type: 'success',
        message: '操作成功'
      });
      getUserList();
    } else {
      ElMessage({
        type: 'warning',
        message: res.msg
      });
      getUserList();
    }
  })
}
//删除用户
const deleteMenu = (rows) => {
  ElMessageBox.confirm(
    '确认删除此用户吗？',
    '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
    beforeClose: (action, instance, done) => {
      if (action === 'confirm') {
        instance.confirmButtonLoading = true
        instance.confirmButtonText = '删除中...';
        proxy.$Request.post('/user/deleteUserByUserId/' + rows.userId, {
          // params: {
          //   userId: rows.userId
          // }
        }, {
          // type: 'json'
        }).then(res => {
          if (res.code == 0) {
            done()
            instance.confirmButtonLoading = false
          } else {
            instance.confirmButtonText = '确认'
            instance.confirmButtonLoading = false
            ElMessageBox.alert(res.msg, '提示', {
              confirmButtonText: '确认',
            })
          }
        })
      } else {
        done()
      }
    },
  }
  ).then(() => {
    getUserList()
    ElMessage({
      type: 'success',
      message: '已删除'
    });

  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '已取消',
    })
  })
};
//获取订单列表
const getUserList = () => {
  menuLoading.value = true
  userList.splice(0, userList.length)
  proxy.$Request.post('/admin/maintenance/page', {
    // params: {
    page: page.value,
    limit: limit.value,
    userName: userNameT.value,
    // orderNo: phoneT.value,
    // orderType: classifyT.value,
    // visited: visitedT.value,
    shopServiceName: shopNameT.value,
    // confirmStatus: '',
    // status: stateT.value,
    // startTime: startTime.value,
    // endTime: endTime.value,




    // }
  }, {
    type: 'json'
  }).then(res => {
    // console.log(res)
    userList.splice(0, userList.length, ...res.data.records)
    total.value = res.data.total;
    menuLoading.value = false
  })
};
const clearBtn = () => {
  page.value = 1
  userNameT.value = ''
  phoneT.value = ''
  shopNameT.value = ''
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

// 退款
const tuikuanBtn = (row) => {
  ElMessageBox.confirm(
    '确认要退款吗？',
    '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',

  }
  ).then(() => {
    getUserList()
    proxy.$Request.post('/user/deleteUserByUserId/' + row.userId, {
      // params: {
      //   userId: rows.userId
      // }
    }, {
      // type: 'json'
    }).then(data => {

    })

  })
}
// 关联商品 弹框
const shopBtn = (row) => {
  orderId.value = row.id
  getShopList()
  dialogFormVisibleS.value = true
}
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

.topBtn {
  width: 100%;
}

.menu-list {
  width: 100%;
}

.el-rows {
  margin-top: 20px;
}

span {
  font-size: 14px;
  color: #303133;
}
</style>
