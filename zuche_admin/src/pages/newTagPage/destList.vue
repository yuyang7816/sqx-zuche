<template>
  <div class="menu">
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
      <el-tab-pane label="规格列表" name="first">
        <div style="text-align:left;margin: 5px;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <!-- <el-button size="small" type="warning" plain @click="handleClear()">重置</el-button> -->
          <el-button size="small" type="primary" @click="addChangeU()"
            :disabled="!isAuth('specification:add')">新增</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="liaotianData">
          <el-table-column prop="id" label="编号" width="80">
          </el-table-column>
          <el-table-column prop="name" label="规格标题">
          </el-table-column>

          <el-table-column prop="description" label="规格值">
            <template #default="scope">
              <div v-for="(item, index) in scope.row.options" :key="index">
                <div>
                  <span>{{ item.name }}:</span>
                  <span>{{ item.value }}</span>
                </div>
              </div>
            </template>
          </el-table-column>

          <el-table-column prop="createTime" label="创建时间" width="160">
          </el-table-column>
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
    <!-- 添加/修改 弹框 -->
    <el-dialog v-model="dialogFormVisibleU" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">规格标题 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入规格标题"></el-input>
      </div>
      <div style="margin:40px 0 0 73px;">
        <div class="ruleitem" v-for="(item, index) in ruleValue" :key="index">
          <div>{{ item.name }} <span @click="deleterule(index)">
            </span></div>
          <div>
            <el-tag :key="tag" v-for="(tag, j) in item.value.split(',')" closable :disable-transitions="false"
              @close="handleClose(tag, j, item)">
              {{ tag }}
            </el-tag>
            <el-input class="input-new-tag" v-model="inputValues[index]" ref="saveTagInput" size="small"
              style="width:120px;" placeholder="请输入属性名">
            </el-input>
            <el-button class="button-new-tag" size="small" @click="handleInputConfirm(index, item)">添加
            </el-button>
          </div>
        </div>
      </div>
      <div style="margin:30px 0 0 83px;">
        <div v-if="isshow" class="btn_specif">
          <el-button type="primary" @click="btnToclick()">添加新规格111</el-button>
        </div>
      </div>
      <div style="margin:10px 0 0 0px;">
        <div v-if="!isshow" style="margin-top: 20px;">
          <div style="display: inline-block;">
            <span style="width: 80px;display: inline-block;text-align: right;">规格：</span>
            <el-input style="width:50%;" v-model="value1" placeholder="例:颜色"></el-input>
          </div>
          <div style="display: inline-block;">
            <span style="width: 80px;display: inline-block;text-align: right;">规格值：</span>
            <el-input style="width:50%;" v-model="detail" placeholder="例:黑色"></el-input>
          </div>
          <div style="display: inline-block;">
            <el-button type="primary" @click="speciTo()">确 定</el-button>
            <el-button @click="speciTotwo()">取 消</el-button>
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
const name = ref('');//规格标题
const options = reactive([]); //规格值
const ruleValue = reactive([]);

const value1 = ref('');
const detail = ref('');
const inputValues = ref({
  inputValue0: '2',
  inputValue1: '3',
  inputValue2: '',
  inputValue3: '',
  inputValue4: '',
  inputValue5: ''
})

const isshow = ref(true);
const inputVisible = ref(false);

const percentage2 = ref(0);



onMounted(() => {
  liaotianSelect();
});

// 切换tab 事件
const handleClick = (tab, event) => {
  if (event.srcElement.innerText == '规格列表') {
    classify.value = 1
    liaotianSelect();
  }
}

//分类数据 列表
const liaotianSelect = () => {
  tableDataLoading.value = true
  liaotianData.splice(0, liaotianData.length)
  proxy.$Request.post('/admin/pmsSpec/page', {
    // params: {
    page: page.value,
    limit: limit.value,
    // popular: popularT.value,
    // choiceness: choicenessT.value,
    // city: cityT.value,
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
    var rowsValue = JSON.parse(JSON.stringify(row));
    id.value = rowsValue.id;
    name.value = rowsValue.name
    if (rowsValue.options) {
      options.splice(0, options.length, ...rowsValue.options)
      ruleValue.splice(0, ruleValue.length, ...rowsValue.options)
    } else {
      options.value = []
      ruleValue.value = []
    }
  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    options.splice(0, options.length)
    ruleValue.splice(0, ruleValue.length)

  }
  percentage2.value = 0
  dialogFormVisibleU.value = true
}

const StairNoticeToU = () => {
  if (titles.value == '添加') {
    routeUrl.value = '/admin/pmsSpec/save'
  } else {
    routeUrl.value = '/admin/pmsSpec/update'
  }
  proxy.$Request.post(routeUrl.value, {
    id: id.value,
    name: name.value,
    options: ruleValue,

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
  proxy.$Request.post('/admin/pmsSpec/delete', {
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

const btnToclick = () => {
  isshow.value = !isshow.value
  value1.value = ''
  detail.value = ''
}
const handleClose = (tag, j, item) => {
  var detailarr = item.value.split(',')
  if (detailarr.length > 1) {
    detailarr.splice(detailarr.indexOf(tag), 1);
    item.value = String(detailarr)
  } else {
    ElMessage({
      message: '规格值至少要有一个',
      type: 'warning',
      onClose: () => {
      }
    })

  }
}

const speciTo = () => {
  // if (name.value == '') {
  //   ElMessage({
  //     message: '请输入标题名称',
  //     type: 'warning',
  //     onClose: () => {
  //     }
  //   })


  //   return
  // }
  if (value1.value == '') {
    ElMessage({
      message: '请输入规格',
      type: 'warning',
      onClose: () => {
      }
    })

    return
  }
  if (detail.value == '') {
    ElMessage({
      message: '请输入规格值',
      type: 'warning',
      onClose: () => {
      }
    })

    return
  }

  ruleValue.push({
    name: value1.value,
    value: detail.value
  });
  isshow.value = true
  value1.value = ''
  detail.value = ''
}

const handleInputConfirm = (index, item) => {

  let inputValue = inputValues._rawValue[index];
  if (inputValue) {
    var detailarr = item.value.split(',')
    detailarr.push(inputValue)
    for (var i = 0; i < detailarr.length; i++) {
      for (var j = 0; j < detailarr.length; j++) {
        if (detailarr[i] == detailarr[j] && i != j) {
          detailarr.splice(j, 1);
        }
      }
    }
    item.value = String(detailarr)
    inputValues._rawValue[index] = '';
  }
  inputVisible.value = false;

}

const speciTotwo = () => {
  isshow.value = true
  value1.value = ''
  detail.value = ''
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
</style>
