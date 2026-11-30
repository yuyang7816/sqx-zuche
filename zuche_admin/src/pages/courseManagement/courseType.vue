<template>
  <div class="menu">
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
      <el-tab-pane label="签到配置" name="first">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeU()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="liaotianData">
          <el-table-column fixed prop="id" label="编号" width="100"></el-table-column>
          <el-table-column prop="days" label="签到天数"></el-table-column>
          <el-table-column prop="reward" label="签到奖励数"></el-table-column>
          <el-table-column prop="sort" label="排序"></el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column label="操作" width="100" fixed="right">
            <template #default="scope">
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
      <el-tab-pane label="积分任务配置" name="second">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeRw()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="liaotianData">
          <el-table-column fixed prop="id" label="编号" width="100"></el-table-column>
          <el-table-column prop="type" label="类型">
            <template #default="scope">
              <span v-if="scope.row.type == 1">每日任务</span>
              <span v-if="scope.row.type == 2">一次性任务</span>
            </template>
          </el-table-column>
          <el-table-column prop="name" label="任务名称"></el-table-column>
          <el-table-column prop="description" label="描述"></el-table-column>
          <el-table-column prop="reward" label="积分奖励"></el-table-column>
          <el-table-column prop="status" label="状态">
            <template #default="scope">
              <span v-if="scope.row.status == 1">启动</span>
              <span v-else>禁用</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column label="操作" width="100" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="addChangeRw(scope.row)" style="margin: 5px;">修改</el-button>
              <el-button size="small" type="danger" @click="handleDeleteRw(scope.row)"
                style="margin: 5px;">删除</el-button>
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
      <el-tab-pane label="积分商品" name="three">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeU()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="liaotianData">
          <el-table-column fixed prop="id" label="编号" width="100"></el-table-column>
          <el-table-column prop="labelName" label="标签名称"></el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column label="操作" width="100" fixed="right">
            <template #default="scope">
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
    <!-- 添加/修改 签到配置 弹框 -->
    <el-dialog v-model="dialogFormVisibleU" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">签到天数 ：</span>
        <el-input style="width:50%;" v-model="days" type="number" :mix="0" placeholder="请输入签到天数"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">签到奖励数 ：</span>
        <el-input style="width:50%;" v-model="reward" ype="number" :mix="0" placeholder="请输入签到奖励数"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
        <el-input style="width:50%;" v-model="sort" type="text" placeholder="请输入排序"></el-input>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleU = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 添加/修改 任务 弹框 -->
    <el-dialog v-model="dialogFormVisibleRw" :title="titles" width="80%" center>

      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">类型 ：</span>
        <el-radio-group v-model="type">
          <el-radio :label="1">每日任务</el-radio>
          <el-radio :label="2">一次性任务</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">任务名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入任务名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">描述 ：</span>
        <el-input style="width:50%;" v-model="description" ype="number" :mix="0" placeholder="请输入描述"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">积分奖励 ：</span>
        <el-input style="width:50%;" v-model="reward" type="text" placeholder="请输入积分奖励"></el-input>
      </div>

      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">状态 ：</span>
        <el-radio-group v-model="status">
          <el-radio :label="1">启动</el-radio>
          <el-radio :label="2">禁用</el-radio>
        </el-radio-group>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleRw = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToRw" style="margin: 10px;">确认</el-button>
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
const imageUrl = ref('');
const describes = ref('');
// 配置
const classify = ref(1);
const id = ref('');
const days = ref('');
const reward = ref('');
const sort = ref('');
// 任务
const name = ref('');//任务名称
const description = ref('');//描述
const type = ref('');//类型 1:每日任务 2:一次性任务
const status = ref('');//状态 1:启动 2:禁用
const dialogFormVisibleRw = ref(false);


onMounted(() => {
  liaotianSelect();
});

// 切换tab 事件
const handleClick = (tab, event) => {
  if (event.srcElement.innerText == '签到配置') {
    classify.value = 1
    liaotianSelect();
  }
  if (event.srcElement.innerText == '积分任务配置') {
    classify.value = 2
    liaotianSelect();
  }
  if (event.srcElement.innerText == '积分商品') {
    classify.value = 2
    liaotianSelect();
  }




}

//签到配置 列表
const liaotianSelect = () => {

  tableDataLoading.value = true
  liaotianData.splice(0, liaotianData.length)
  if (classify.value == 1) {
    proxy.$Request.post('/admin/signInConfig/page', {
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
  } else if (classify.value == 2) {
    proxy.$Request.post('/admin/pointsTask/page', {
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
  } else {
    proxy.$Request.get('/courseLabel/selectByCourseLabelList', {
      params: {
        pageNum: page.value,
        pageSize: limit.value,
        meditationName: '',
      }
    }, {
      // type: 'json'
    }).then((res) => {
      console.log(res)
      tableDataLoading.value = false;
      liaotianData.splice(0, liaotianData.length, ...res.data.list)
      total.value = res.data.total;
    })
  }

}
// 刷新 分类
const handleSearch = () => {
  page.value = 1
  liaotianSelect()
}


// 添加/修改 签到配置 弹框
const addChangeU = (row) => {
  Rw
  if (row) {

    titles.value = '修改'
    id.value = row.id
    days.value = row.days
    reward.value = row.reward
    sort.value = row.sort

  } else {
    titles.value = '添加'
    id.value = ''
    days.value = ''
    reward.value = ''
    sort.value = ''
  }
  dialogFormVisibleU.value = true
}
const StairNoticeToU = () => {

  if (titles.value == '添加') {
    routeUrl.value = '/admin/signInConfig/save'
  } else {
    routeUrl.value = '/admin/signInConfig/update'
  }
  proxy.$Request.post(routeUrl.value, {
    id: id.value,
    days: days.value,
    reward: reward.value,
    sort: sort.value,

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
/** 删除 签到配置 */
const handleDelete = (data) => {
  proxy.$Request.post('/admin/signInConfig/delete', {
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
// 添加/修改 签到配置 弹框
const addChangeRw = (row) => {
  if (row) {

    titles.value = '修改'
    id.value = row.id
    name.value = row.name
    description.value = row.description
    type.value = row.type
    status.value = row.status
    reward.value = row.reward

    // const reward = ref('');
    // const name = ref('');//任务名称
    // const description = ref('');//描述
    // const type = ref('');//类型 1:每日任务 2:一次性任务
    // const status = ref('');//状态 1:启动 2:禁用

  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    reward.value = ''
    description.value = ''
    type.value = 1
    status.value = 1
  }
  dialogFormVisibleRw.value = true
}
const StairNoticeToRw = () => {

  if (titles.value == '添加') {
    routeUrl.value = '/admin/pointsTask/save'
  } else {
    routeUrl.value = '/admin/pointsTask/update'
  }
  proxy.$Request.post(routeUrl.value, {
    id: id.value,
    name: name.value,
    description: description.value,
    reward: reward.value,
    type: type.value,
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
          dialogFormVisibleRw.value = false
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
/** 删除 任务 */
const handleDeleteRw = (data) => {
  proxy.$Request.post('/admin/pointsTask/delete', {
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

/** 修改状态*/
const changeState = (data) => {
  proxy.$Request.post('/banner/updateBannerStateById', {
    id: data.id,
  }, {
    // type: 'json'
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
          liaotianSelect()
        }
      })
    }
  })
}
function handleAvatarSuccess1(file) {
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
