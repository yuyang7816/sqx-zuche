<template>
  <div class="menu">
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
      <el-tab-pane label="商品列表" name="first">
        <div style="text-align:rightz;margin: 5px;">
          <div style="display: inline-block;margin: 5px;">
            <span>状态 ：</span>
            <el-select v-model="statusT" class="m-2" placeholder="请选择状态" style="width: 150px;" @change="handleSearch">
              <el-option v-for="(item, index) in statesnum" :key="index" :label="item.label" :value="item.value" />
            </el-select>
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>分类名称 ：</span>
            <el-select v-model="categoryIdT" class="m-2" placeholder="请选择分类名称" style="width: 150px;"
              @change="handleSearch">
              <el-option v-for="(item, index) in typeList" :key="index" :label="item.name" :value="item.id" />
            </el-select>
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>店铺名称 ：</span>
            <el-select v-model="shopId" class="m-2" placeholder="请选择店铺名称" style="width: 150px;" @change="handleSearch">
              <el-option v-for="(item, index) in shopList" :key="index" :label="item.name" :value="item.id" />
            </el-select>
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>商品名称 ：</span>
            <el-input v-model="nameT" placeholder="请输入商品名称" style="width: 150px;" />
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>适配品牌 ：</span>
            <el-input v-model="carBrandT" placeholder="请输入适配品牌" style="width: 150px;" />
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>适配车型 ：</span>
            <el-input v-model="modelT" placeholder="请输入适配车型" style="width: 150px;" />
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>适用城市 ：</span>
            <el-input v-model="cityT" placeholder="请输入适用城市" style="width: 150px;" />
          </div>&nbsp;&nbsp;
          <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
          <el-button size="small" type="warning" plain @click="handleClear()">重置</el-button>
          <el-button size="small" type="primary" @click="addChangeU()"
            :disabled="!isAuth('vipPrivilege:add')">新增</el-button>
        </div>
        <el-table :data="liaotianData" v-loading="tableDataLoading" style="width: 100%">
          <el-table-column prop="id" label="编号" width="80" fixed="left">
          </el-table-column>
          <el-table-column prop="shopName" label="店铺名称" fixed="left">
          </el-table-column>
          <el-table-column prop="categoryName" label="分类名称">
          </el-table-column>
          <el-table-column prop="shopServiceName" label="服务名称">
          </el-table-column>
          <el-table-column prop="name" label="商品名称" width="200" fixed="left">
          </el-table-column>
          <el-table-column prop="cover" label="封面图">
            <template #default="scope">
              <img v-if="scope.row.cover" style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.cover" alt="">
            </template>
          </el-table-column>
          <el-table-column prop="slideshow" label="轮播图" width="300">
            <template #default="scope">
              <div v-if="scope.row.slideshow == null || scope.row.slideshow == ''">
                暂无图片
              </div>
              <div v-if="scope.row.slideshow" style="display:flex;flex-wrap: wrap;">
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
          <el-table-column prop="detailImage" label="商品详情图" width="300">
            <template #default="scope">
              <div v-if="scope.row.detailImage == null || scope.row.detailImage == ''">
                暂无图片
              </div>
              <div v-if="scope.row.detailImage" style="display:flex;flex-wrap: wrap;">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                  v-for="(item, index) in scope.row.detailImage.split(',')" :key="index">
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
          <el-table-column prop="description" label="商品描述" width="300">
          </el-table-column>
          <!-- <el-table-column prop="visited" label="是否到店">
            <template #default="scope">
              <span v-if="scope.row.visited == 1">到店</span>
              <span v-if="scope.row.visited == 2">不到店</span>
            </template>
          </el-table-column> -->


          <!-- <el-table-column prop="browseCount" label="浏览次数">
          </el-table-column> -->
          <el-table-column prop="price" label="销售价(元)">
          </el-table-column>
          <el-table-column prop="originalPrice" label="市场价/原价(元)">
          </el-table-column>
          <el-table-column prop="freightAmount" label="运费金额">
          </el-table-column>
          <el-table-column prop="tags" label="标签" width="200">
          </el-table-column>
          <el-table-column prop="sale" label="销量">
          </el-table-column>
          <el-table-column prop="carBrand" label="适配品牌" width="200">
          </el-table-column>
          <el-table-column prop="carModel" label="适配车型" width="200">
          </el-table-column>
          <el-table-column prop="city" label="适用城市">
          </el-table-column>
          <el-table-column prop="sort" label="排序">
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160">
          </el-table-column>
          <el-table-column prop="status" label="状态" fixed="right">
            <template #default="scope">
              <span v-if="scope.row.status == 1">上架</span>
              <span v-else>下架</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">

              <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;"
                :disabled="!isAuth('vipPrivilege:update')">修改</el-button>
              <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;"
                :disabled="!isAuth('vipPrivilege:delete')">删除</el-button>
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
        <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">图片 ：</span>
        <div style="display: inline-block;">
          <el-upload class="avatar-uploader" v-model="imageUrl"
            style="width: 148px;height: 148px;line-height: 148px;text-align: center;"
            action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
            :on-success="handleAvatarSuccess1">
            <img v-if="imageUrl" :src="imageUrl" class="avatar" style="width: 148px;height: 148px;" />
            <el-icon v-else style="font-size: 28px;color: #D9D9D9">
              <Plus />
            </el-icon>
          </el-upload>
        </div>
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
import { useRouter, useRoute } from 'vue-router';
const {
  proxy
} = getCurrentInstance();
const route = useRoute();
const router = useRouter();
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
const imageUrl = ref('');
const sort = ref('');
const shopList = reactive([]);
const typeList = reactive([]);
const shopId = ref('');
const cityT = ref('');
const statusT = ref('');
const categoryIdT = ref('');
const nameT = ref('');
const carBrandT = ref('');
const modelT = ref('');
const statesnum = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '下架',
    value: 0
  },
  {
    label: '上架',
    value: 1
  },
]);
onMounted(() => {
  liaotianSelect();
  dataSelect();
});

// 切换tab 事件
const handleClick = (tab, event) => {
  if (event.srcElement.innerText == '商品列表') {
    classify.value = 1
    liaotianSelect();
  }
}
// 筛选 列表
const dataSelect = () => {
  // 商品分类
  typeList.splice(0, typeList.length)
  proxy.$Request.post('/admin/pmsCategory/page', {
    // params: {
    page: 1,
    limit: 50,
    name: '',
    visited: '',
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    typeList.splice(0, typeList.length, ...res.data.records)

  })
  //店铺列表
  shopList.splice(0, shopList.length)
  proxy.$Request.post('/admin/shop/page', {
    // params: {
    page: 1,
    limit: 1000,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    shopList.splice(0, shopList.length, ...res.data.records)
  })
}

//商品数据 列表
const liaotianSelect = () => {
  tableDataLoading.value = true
  liaotianData.splice(0, liaotianData.length)
  proxy.$Request.post('/admin/pmsProduct/page', {
    // params: {
    page: page.value,
    limit: limit.value,
    sortField: '',
    sortType: '',
    brand: carBrandT.value,
    brandId: '',
    model: modelT.value,
    categoryId: categoryIdT.value,
    city: cityT.value,
    status: statusT.value,
    shopServiceId: '',
    shopId: shopId.value,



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
// 重置
const handleClear = () => {
  statusT.value = ''
  categoryIdT.value = ''
  nameT.value = ''
  carBrandT.value = ''
  modelT.value = ''
  shopId.value = ''
  cityT.value = ''
  page.value = 1
  liaotianSelect()
}

// 添加/修改 分类 弹框
const addChangeU = (row) => {
  if (row) {
    router.push({
      name: 'shopAmend',
      query: {
        id: row.id,
      },
    });
  } else {
    router.push({
      name: 'shopPublish',
      query: {
        // id: row.id,
      },
    });
  }

  // if (row) {
  //   titles.value = '修改'

  //   // name.value = row.memberName
  //   // imageUrl.value = row.memberImg
  //   // sort.value = row.sort

  // } else {
  //   titles.value = '添加'
  //   // id.value = ''
  //   // name.value = ''
  //   // imageUrl.value = ''
  //   // sort.value = ''
  //   router.push({
  //     name: 'shopPublish',
  //     query: {
  //       // goodsId: row.id,
  //     },

  //   });
  // }
  // dialogFormVisibleU.value = true
}

const StairNoticeToU = () => {
  if (titles.value == '添加') {
    routeUrl.value = '/admin/member/saveMember'
  } else {
    routeUrl.value = '/admin/member/saveMember'
  }
  proxy.$Request.post(routeUrl.value, {
    id: id.value,
    memberName: name.value,
    memberImg: imageUrl.value,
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

/** 删除 */
const handleDelete = (data) => {
  proxy.$Request.post('/admin/pmsProduct/delete', {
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
