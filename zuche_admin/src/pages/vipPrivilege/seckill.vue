<template>
  <div class="menu">
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
      <el-tab-pane label="配置列表" name="first">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeU()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="liaotianData">
          <el-table-column fixed prop="id" label="编号" width="100"></el-table-column>
          <el-table-column prop="title" label="秒杀时间段名称"></el-table-column>
          <!-- <el-table-column prop="memberImg" label="图片">
            <template #default="scope">
              <img :src="scope.row.memberImg" width="60" height="60" />
            </template>
</el-table-column> -->
          <el-table-column prop="startDate" label="开始日期"></el-table-column>
          <el-table-column prop="endDate" label="结束日期"></el-table-column>
          <el-table-column prop="status" label="状态">
            <template #default="scope">
              <el-switch v-model="scope.row.status" class="ml-2"
                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" @change="changeBtn(scope.row)"
                :active-value="1" :inactive-value="2" />
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column label="操作" width="100" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="changciChange(scope.row)"
                style="margin: 5px;">场次管理</el-button>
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
        <span style="width: 200px;display: inline-block;text-align: right;">秒杀时间段名称：</span>
        <el-input style="width:50%;" v-model="title" type="text" placeholder="请输入秒杀时间段名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">开始日期：</span>
        <el-date-picker type="datetime" v-model="startDate" placeholder="开始时间" style="width:50%;" format="YYYY-MM-DD"
          value-format="YYYY-MM-DD" />
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">结束日期：</span>
        <el-date-picker type="datetime" v-model="endDate" placeholder="结束日期" style="width:50%;" format="YYYY-MM-DD"
          value-format="YYYY-MM-DD" />
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleU = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 场次 弹框 -->
    <el-dialog v-model="dialogFormVisibleCc" title="场次列表" width="80%" center>
      <div style="margin: 0 20px;text-align: right;">
        <el-button size="small" type="primary" plain @click="changciSelect()">刷新</el-button>
        <el-button size="small" type="warning" plain @click="addChangeCc()">添加</el-button>
      </div>
      <el-table v-loading="tableDataLoadingCc" :data="changciData">
        <el-table-column fixed prop="id" label="编号" width="100"></el-table-column>
        <el-table-column prop="name" label="场次名称"></el-table-column>
        <!-- <el-table-column prop="memberImg" label="图片">
            <template #default="scope">
              <img :src="scope.row.memberImg" width="60" height="60" />
            </template>
</el-table-column> -->
        <el-table-column prop="startTime" label="开始时间"></el-table-column>
        <el-table-column prop="endTime" label="结束时间"></el-table-column>
        <!-- <el-table-column prop="status" label="状态">
            <template #default="scope">
              <el-switch v-model="scope.row.status" class="ml-2"
                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" @change="changeBtn(scope.row)"
                :active-value="1" :inactive-value="2" />
            </template>
          </el-table-column> -->
        <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
        <el-table-column label="操作" width="100" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="addChangeCc(scope.row)" style="margin: 5px;">修改</el-button>
            <el-button size="small" type="danger" @click="handleDeleteCc(scope.row)" style="margin: 5px;">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
    <!-- 添加/修改 弹框 -->
    <el-dialog v-model="dialogFormVisibleUCc" :title="titles" width="70%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">秒杀时间段名称：</span>
        <el-input style="width:50%;" v-model="title" type="text" placeholder="请输入秒杀时间段名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">开始日期：</span>
        <el-time-picker v-model="startDate" placeholder="开始时间" style="width:50%;" format="HH:mm:ss"
          value-format="HH:mm:ss" />
        <!-- <el-date-picker type="datetime" v-model="startDate" placeholder="开始时间" style="width:50%;"
          format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" /> -->
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">结束日期：</span>
        <el-time-picker v-model="endDate" placeholder="结束日期" style="width:50%;" format="HH:mm:ss"
          value-format="HH:mm:ss" />
        <!-- <el-date-picker type="datetime" v-model="endDate" placeholder="结束日期" style="width:50%;"
          format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" /> -->
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleUCc = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUCc" style="margin: 10px;">确认</el-button>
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
  ElMessage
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
const title = ref('');
const startDate = ref('');
const endDate = ref('');
const status = ref('');
const dialogFormVisibleCc = ref(false);
const tableDataLoadingCc = ref(false);
const dialogFormVisibleUCc = ref(false);
const changciData = reactive([]); //数据 集合
const flashPromotionId = ref('');

onMounted(() => {
  liaotianSelect();
});

// 切换tab 事件
const handleClick = (tab, event) => {
  if (event.srcElement.innerText == '配置列表') {
    classify.value = 1
    liaotianSelect();
  }
}

//配置数据 列表
const liaotianSelect = () => {

  tableDataLoading.value = true
  liaotianData.splice(0, liaotianData.length)
  proxy.$Request.post('/admin/smsFlashPromotion/page', {
    // params: {
    page: page.value,
    limit: limit.value,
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
// 刷新 分类
const handleSearch = () => {
  page.value = 1
  liaotianSelect()
}


// 添加/修改 分类 弹框
const addChangeU = (row) => {
  if (row) {

    titles.value = '修改'
    id.value = row.id

    title.value = row.title
    startDate.value = row.startDate
    endDate.value = row.endDate
    status.value = row.status


  } else {
    titles.value = '添加'
    id.value = ''
    title.value = ''
    startDate.value = ''
    endDate.value = ''
    status.value = 2

  }
  dialogFormVisibleU.value = true
}
const StairNoticeToU = () => {
  if (titles.value == '添加') {
    routeUrl.value = '/admin/smsFlashPromotion/save'
  } else {
    routeUrl.value = '/admin/smsFlashPromotion/update'
  }
  proxy.$Request.post(routeUrl.value, {
    id: id.value,
    title: title.value,
    startDate: startDate.value,
    endDate: endDate.value,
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
  proxy.$Request.post('/admin/smsFlashPromotion/delete', {
    id: data.id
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
// 修改状态
const changeBtn = (rows) => {
  proxy.$Request.post('/admin/smsFlashPromotion/update', rows, {
    type: 'json'
  }).then(res => {
    if (res.code == 0) {
      ElMessage({
        type: 'success',
        message: '操作成功'
      });
      liaotianSelect();
    } else {
      ElMessage({
        type: 'warning',
        message: res.msg
      });
      liaotianSelect();
    }
  })
}
// 场次列表 弹框
const changciChange = (row) => {
  dialogFormVisibleCc.value = true
  flashPromotionId.value = row.id
  // const tableDataLoadingCc = ref(false);
  // const changciData = reactive([]); //数据 集合
  changciSelect()
}
//配置数据 列表
const changciSelect = () => {

  tableDataLoadingCc.value = true
  changciData.splice(0, changciData.length)
  proxy.$Request.post('/admin/smsFlashPromotionSession/page', {
    // params: {
    page: 1,
    limit: 20,
    flashPromotionId: flashPromotionId.value
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoadingCc.value = false;
    changciData.splice(0, changciData.length, ...res.data.records)
  })
}
// 添加/修改 场次 弹框
const addChangeCc = (row) => {
  if (row) {

    titles.value = '修改'
    id.value = row.id

    title.value = row.name
    startDate.value = row.startTime
    endDate.value = row.endTime
    status.value = row.status


  } else {
    titles.value = '添加'
    id.value = ''
    title.value = ''
    startDate.value = ''
    endDate.value = ''
    status.value = 2

  }
  dialogFormVisibleUCc.value = true
}
const StairNoticeToUCc = () => {
  if (titles.value == '添加') {
    routeUrl.value = '/admin/smsFlashPromotionSession/save'
  } else {
    routeUrl.value = '/admin/smsFlashPromotionSession/update'
  }
  proxy.$Request.post(routeUrl.value, {
    id: id.value,
    name: title.value,
    startTime: startDate.value,
    endTime: endDate.value,
    flashPromotionId: flashPromotionId.value
    // status: status.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleUCc.value = false
          changciSelect()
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
const handleDeleteCc = (data) => {
  proxy.$Request.post('/admin/smsFlashPromotionSession/delete', {
    id: data.id
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          changciSelect()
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
</style>
