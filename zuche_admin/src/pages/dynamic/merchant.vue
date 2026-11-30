<template>
  <div class="menu">
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
      <el-tab-pane label="商户列表" name="first">
        <div style="margin: 20px;">
          <div style="display: inline-block;margin: 5px;">
            <span>法人名称 ：</span>
            <el-input v-model="userNameT" placeholder="请输入法人名称" style="width: 150px;" />
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>店铺名称 ：</span>
            <el-input v-model="nameT" placeholder="请输入店铺名称" style="width: 150px;" />
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>状态 ：</span>
            <el-select v-model="statusT" class="m-2" placeholder="请选择状态" style="width: 150px;" @change="handleSearch">
              <el-option v-for="(item, index) in statusData" :key="index" :label="item.label" :value="item.value" />
            </el-select>
          </div>&nbsp;&nbsp;
          <div style="display: inline-block;margin: 5px;">
            <span>城市 ：</span>
            <el-input v-model="inviteVerifyT" placeholder="请输入城市" style="width: 150px;" />
          </div>&nbsp;&nbsp;
          <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
          <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
          <!-- <el-button size="small" type="primary" @click="addChangeU()">添加</el-button> -->
        </div>
        <el-table v-loading="tableDataLoading" :data="qunzuData">
          <el-table-column prop="id" label="编号" width="80" fixed="left"></el-table-column>
          <el-table-column prop="isTake" label="是否支持上门送取" fixed="left" width="100">
            <template #default="scope">
              <div>
                <span v-if="scope.row.isTake == 1">支持</span>
                <span v-else>不支持</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="isBack" label="是否支持异地还车" fixed="left" width="100">
            <template #default="scope">
              <div v-if="scope.row.isBack">
                <span v-if="scope.row.isBack == 1">支持</span>
                <span v-else>不支持</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="shopName" label="店铺名称" fixed="left" width="150"></el-table-column>
          <el-table-column prop="shopImg" label="企业图片" width="100">
            <template #default="scope">
              <div v-if="scope.row.shopImg">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.shopImg" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="scope.row.shopImg" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>


          <el-table-column prop="userName" label="法人名称">
            <template #default="scope">
              <span v-if="scope.row.userName" style="color: #13ce66;cursor: pointer;"
                @click="updates(scope.row.userId)">
                {{ scope.row.userName ? scope.row.userName : '未绑定' }}
              </span>
            </template>
          </el-table-column>
          <el-table-column prop="phone" label="联系方式" width="160">
          </el-table-column>
          <el-table-column prop="licenseFront" label="营业执照正面" width="100">
            <template #default="scope">
              <div v-if="scope.row.licenseFront">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.licenseFront" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="scope.row.licenseFront" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="licenseBack" label="营业执照背面" width="100">
            <template #default="scope">
              <div v-if="scope.row.licenseBack">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.licenseBack" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="scope.row.licenseBack" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="businessHours" label="营业时间" width="160"></el-table-column>
          <el-table-column prop="tags" label="标签" width="200"></el-table-column>
          <el-table-column prop="capital" label="注册资金"></el-table-column>
          <el-table-column prop="auditDesc" label="审核理由"></el-table-column>
          <el-table-column prop="registrationTime" label="注册时间" width="160"></el-table-column>
          <el-table-column prop="serviceChargePrice" label="基础服务费"></el-table-column>
          <el-table-column prop="shopCommission" label="分佣比例"></el-table-column>
          <!-- <el-table-column prop="contract" label="商户租车合同" width="200"></el-table-column> -->
          <!-- <el-table-column prop="orderCount" label="订单数"></el-table-column> -->
          <el-table-column prop="province" label="店铺地址" width="200">
            <template #default="scope">
              {{ scope.row.province }}{{ scope.row.city }}{{ scope.row.region }}{{ scope.row.address }}
            </template>
          </el-table-column>
          <!-- <el-table-column prop="introduction" label="简介" width="200"></el-table-column>
          <el-table-column prop="album" label="相册图片" width="200">
            <template #default="scope">
              <div v-if="scope.row.album">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                  v-for="(item, index) in scope.row.album.split(',')" :key="index">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="item" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column> -->

          <el-table-column prop="status" label="状态" width="100" fixed="right">
            <template #default="scope">
              <span v-if="scope.row.status == 1">待审核</span>
              <span v-if="scope.row.status == 2">正常</span>
              <span v-if="scope.row.status == 3">已拒绝</span>
              <span v-if="scope.row.status == 4">禁用</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" plain @click="xqChange(scope.row)"
                style="margin: 5px;">详情</el-button>
              <el-button size="small" type="warning" @click="handleShenhe(scope.row)" v-if="scope.row.status == 1"
                style="margin: 5px;">审核</el-button>
              <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;">修改</el-button>
              <el-button size="small" type="danger" @click="shopDelete(scope.row)" style="margin: 5px;">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit" v-model:currentPage="page" :total="total" @pageChange="qunzuSelect()" />
            </div>
          </el-col>
        </el-row>
      </el-tab-pane>
      <!-- <el-tab-pane label="商户分类" name="second"></el-tab-pane> -->

    </el-tabs>
    <!-- 弹框 -->
    <!-- 添加、修改 店铺弹框 -->
    <el-dialog :title="titles" v-model="dialogFormVisible4" center width="70%">

      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">法人姓名 ：</span>
        <el-input style="width:50%;" v-model="userName" type="text" placeholder="请输入法人姓名"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">商户名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入商户名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">联系方式 ：</span>
        <el-input style="width:50%;" v-model="contactPhone" type="text" placeholder="请输入联系方式"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">注册资金(万) ：</span>
        <el-input style="width:50%;" v-model="capital" type="text" placeholder="请输入注册资金(万)"></el-input>
      </div>

      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">注册时间 ：</span>
        <!-- <el-input style="width:50%;" v-model="registrationTime" type="text" placeholder="请输入注册时间"></el-input> -->
        <el-date-picker style="width: 50%;" v-model="registrationTime" align="right" type="date" format="YYYY-MM-DD"
          date-format="MMM DD, YYYY" placeholder="选择注册时间">
        </el-date-picker>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">基础服务费 ：</span>
        <el-input style="width:50%;" v-model="serviceChargePrice" type="text" placeholder="请输入基础服务费"></el-input>
      </div>
      <!-- <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">商户租车合同 ：</span>
        <el-input style="width:50%;" v-model="contract" type="text" placeholder="请输入商户租车合同"></el-input>
      </div> -->

      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">分佣比例：</span>
        <el-input style="width:50%;" v-model="shopCommission" type="text" placeholder="请输入分佣比例"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">营业时间：</span>
        <el-input style="width:50%;" v-model="businessHours" type="text" placeholder="请输入营业时间"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">标签：</span>
        <el-tag v-for="(item, index) in tags" :key="index" class="mx-1" closable :disable-transitions="false"
          @close="handleClose(index)" style="margin: 3px;">
          {{ item }}
        </el-tag>
        <el-input v-model="inputValue" class="ml-1 w-20" size="small" style="width: 150px;margin: 3px;" />
        <el-button class="button-new-tag ml-1" size="small" @click="handleInputConfirm()" style="margin: 3px;">
          + 添加
        </el-button>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">状态：</span>
        <el-radio-group v-model="status">
          <el-radio :label="1">待审核</el-radio>
          <el-radio :label="2">正常</el-radio>
          <el-radio :label="3">已拒绝 </el-radio>
          <el-radio :label="4">禁用</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">是否支持上门送取 ：</span>
        <el-radio-group v-model="isTake">
          <el-radio :label="1">支持</el-radio>
          <el-radio :label="2">不支持</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">是否支持异地还车 ：</span>
        <el-radio-group v-model="isBack">
          <el-radio :label="1">支持</el-radio>
          <el-radio :label="2">不支持</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">封面图 ：</span>
        <div style="display: inline-block;">
          <el-upload class="avatar-uploader" v-model="shopImg"
            style=" width:148px;height:148px;text-align: center;line-height: 148px;color: #efefef;"
            action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
            :on-success="handleUploadSuccess1">
            <img v-if="shopImg" :src="shopImg" class="avatar" style="width: 148px;height: 148px;" />
            <el-icon v-else style="font-size: 28px;color: #D9D9D9">
              <Plus />
            </el-icon>
          </el-upload>
        </div>
      </div>
      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">营业执照正面 ：</span>
        <div style="display: inline-block;">
          <el-upload class="avatar-uploader" v-model="licenseFront"
            style=" width:148px;height:148px;text-align: center;line-height: 148px;color: #efefef;"
            action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
            :on-success="handleUploadSuccess2">
            <img v-if="licenseFront" :src="licenseFront" class="avatar" style="width: 148px;height: 148px;" />
            <el-icon v-else style="font-size: 28px;color: #D9D9D9">
              <Plus />
            </el-icon>
          </el-upload>
        </div>
      </div>
      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">营业执照背面 ：</span>
        <div style="display: inline-block;">
          <el-upload class="avatar-uploader" v-model="licenseBack"
            style=" width:148px;height:148px;text-align: center;line-height: 148px;color: #efefef;"
            action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
            :on-success="handleUploadSuccess3">
            <img v-if="licenseBack" :src="licenseBack" class="avatar" style="width: 148px;height: 148px;" />
            <el-icon v-else style="font-size: 28px;color: #D9D9D9">
              <Plus />
            </el-icon>
          </el-upload>
        </div>
      </div>
      <!-- <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">相册图片：</span>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <div class="imgs" v-for="(item, index) in album" :key="index">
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
      </div> -->
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">省市区：</span>
        <el-cascader style="width:50%" size="large" :options="options" ref="cascaderAddr" v-model="storeAddress"
          :placeholder="storeAddre" @change="handleChange55" :value="storeAddre">
        </el-cascader>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">详细地址：</span>
        <el-input style="width:50%;" v-model="address" type="text" placeholder="请输入详细地址"></el-input>
        <el-button type="info" size="small" plain @click="selectDz" style="margin-left: 10px;">获取经纬度</el-button>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">纬度：</span>
        <el-input style="width:50%;" v-model="lat" type="text" placeholder="请输入纬度"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">经度：</span>
        <el-input style="width:50%;" v-model="lng" type="text" placeholder="请输入经度"></el-input>
      </div>
      <div>
        <div id="container1" style="width:80%;height:500px;margin-left: 10%;"></div>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisible4 = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeTo" style="margin: 10px;">确认</el-button>
        </span>
      </template>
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
    <!--群成员 弹框 -->
    <el-dialog v-model="dialogFormVisibleCy" title="群成员列表" width="80%" center>
      <div style="margin: 10px;">
        <div style="display: inline-block;margin: 5px;">
          <span>用户昵称：</span>
          <el-input v-model="userNameC" placeholder="请输入用户昵称" style="width: 150px;" />
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>手机号：</span>
          <el-input v-model="phoneC" placeholder="请输入手机号" style="width: 150px;" />
        </div>
        <el-button size="small" type="primary" plain @click="handleSearchCy()">查询</el-button>
        <el-button size="small" type="primary" plain @click="clearSearchCy()">重置</el-button>
      </div>
      <el-table :data="tableDataCy" v-loading="loadingCy" style="width: 100%">
        <el-table-column prop="userId" label="编号" width="100"></el-table-column>
        <el-table-column prop="userName" label="用户昵称">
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
        <el-table-column prop="phone" label="手机号"></el-table-column>
        <el-table-column prop="createTime" label="入群时间" width="180"></el-table-column>
      </el-table>
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="topBtn flex align-center justify-end">
            <pagination :pageSize="limit1" v-model:currentPage="page1" :total="total1" @pageChange="dataSelectCy()" />
          </div>
        </el-col>
      </el-row>
    </el-dialog>
    <!--申请信息 弹框 -->
    <el-dialog v-model="dialogFormVisibleSq" title="申请信息" width="80%" center>
      <div style="margin: 10px;">
        <div style="display: inline-block;margin: 5px;">
          <span>用户昵称：</span>
          <el-input v-model="userNameC" placeholder="请输入用户昵称" style="width: 150px;" />
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>手机号：</span>
          <el-input v-model="phoneC" placeholder="请输入手机号" style="width: 150px;" />
        </div>
        <el-button size="small" type="primary" plain @click="handleSearchSq()">查询</el-button>
        <el-button size="small" type="primary" plain @click="clearSearchSq()">查询</el-button>
      </div>
      <el-table :data="tableDataSp" v-loading="loadingCy" style="width: 100%">
        <el-table-column prop="userId" label="编号" width="100"></el-table-column>
        <el-table-column prop="userName" label="用户昵称">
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
        <el-table-column prop="createTime" label="申请时间" width="180"></el-table-column>
      </el-table>
    </el-dialog>
    <!--聊天记录 弹框 -->
    <el-dialog v-model="dialogFormVisibleLt" title="聊天记录" width="80%" center>
      <div style="margin: 10px;">
        <div style="display: inline-block;margin: 5px;">
          <span>用户昵称：</span>
          <!-- @keydown.enter.native="handleSearchLt" -->
          <el-input v-model="userNameC" placeholder="请输入用户昵称" style="width: 150px;" />
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>手机号：</span>
          <el-input v-model="phoneC" placeholder="请输入手机号" style="width: 150px;" />
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>内容类型：</span>
          <el-select v-model="typeC" class="m-2" placeholder="请选择内容类型" style="width: 150px;" @change="handleSearchLt">
            <el-option v-for="(item, index) in typeData" :key="index" :label="item.label" :value="item.value" />
          </el-select>
        </div>
        <div style="display: inline-block;margin: 5px;">
          <span>聊天内容：</span>
          <el-input v-model="contentC" placeholder="请输入聊天内容" style="width: 150px;" />
        </div>
        <el-button size="small" type="primary" plain @click="handleSearchLt()">查询</el-button>
        <el-button size="small" type="primary" plain @click="clearSearchLt()">查询</el-button>
      </div>
      <el-table :data="tableDataLt" v-loading="loadingCy" style="width: 100%">
        <el-table-column prop="userId" label="编号" width="100"></el-table-column>
        <el-table-column prop="userName" label="用户昵称">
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
        <el-table-column prop="type" label="内容类型">
          <template #default="scope">
            <span v-if="scope.row.type == 1">普通消息</span>
            <span v-if="scope.row.type == 2">表情</span>
            <span v-if="scope.row.type == 3">图片</span>
            <span v-if="scope.row.type == 4">视频</span>
          </template>
        </el-table-column>
        <el-table-column prop="content" label="聊天内容">
          <template #default="scope">
            <span v-if="scope.row.type == 1">{{ scope.row.content }}</span>
            <span v-if="scope.row.type == 2">
              <img style="width: 20px; height: 20px;margin: 3px;"
                :src="'https://im.xianmaxiong.com/emoji/' + scope.row.content" alt="">
              <!-- <el-popover placement="top-start" title="" trigger="hover"  popper-style="width:420px;">
                    <template #reference>
                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content" alt="">
                    </template>
      <template #default style="width: 420px;">
                        <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                    </template>
      </el-popover> -->
            </span>
            <span v-if="scope.row.type == 3">
              <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                <template #reference>
                  <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content" alt="">
                </template>
                <template #default>
                  <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                </template>
              </el-popover>
            </span>
            <span v-if="scope.row.type == 4">
              <video style="width: 180px;height: 100px;" :src="scope.row.content" type="audio/wav"
                controls="controls"></video>
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
      </el-table>
    </el-dialog>
    <!-- 二维码审核 弹框 -->
    <el-dialog v-model="loadingerweima" title="群二维码" width="600px" center>
      <div style="text-align: center;">
        <img :src="qrCodeData" alt="QR Code" style="width: 400px;height: auto;">
      </div>
    </el-dialog>
    <!-- 添加/修改 分类 弹框 -->
    <el-dialog v-model="dialogFormVisibleUF" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入名称"></el-input>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleUF = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 审核 -->
    <el-dialog v-model="loadingshenhe" title="审核" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
        <el-radio-group v-model="auditStatus">
          <el-radio :label="2">通过</el-radio>
          <el-radio :label="3">拒绝</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">审核说明：</span>
        <el-input style="width:50%;" v-model="auditReason" type="textarea" rows="4" placeholder="请输入审核说明"></el-input>
      </div>
      <template #footer>
        <el-button @click="loadingshenhe = false">取 消</el-button>
        <el-button type="primary" @click="StairNoticeTo1()">确 定</el-button>
      </template>
    </el-dialog>
    <!-- 用户列表 -->
    <el-dialog v-model="loadingUser" title="用户列表" width="80%" center>
      <div class="menu-list">
        <div>
          <div style="display: inline-block;margin: 5px;">
            <span>用户名称 ：</span>
            <el-input v-model="userNameU" placeholder="请输入用户名称" style="width: 150px;" />
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>手机号码 ：</span>
            <el-input v-model="phoneU" placeholder="请输入手机号码" style="width: 150px;" />
          </div>
          <el-button type="primary" size="small" @click="getUserList">刷新</el-button>
          <el-button type="primary" size="small" @click="clearBtn">重置</el-button>
        </div>
        <el-table :data="userData" v-loading="tableDataLoading">
          <el-table-column prop="userId" align="center" label="编号" width="60" fixed="left" />
          <el-table-column label="用户名称" align="center" min-width="170" prop="userName" fixed="left" />
          <el-table-column prop="sex" label="性别">
            <template #default="scope">
              <span v-if="scope.row.sex == 1">男</span>
              <span v-else-if="scope.row.sex == 2">女</span>
              <span v-else>未设置</span>
            </template>
          </el-table-column>
          <el-table-column label="图像">
            <template #default="scope">
              <img v-if="scope.row.avatar == null" src="../../assets/logo.png" alt="" width="40" height="40">
              <img v-else :src="scope.row.avatar" alt="" width="40" height="40">
            </template>
          </el-table-column>
          <el-table-column prop="phone" label="手机号">
          </el-table-column>
          <el-table-column prop="platform" label="渠道来源"></el-table-column>
          <el-table-column prop="invitationCode" label="邀请码"></el-table-column>
          <el-table-column label="邀请人邀请码"></el-table-column>
          <el-table-column prop="zhiFuBao" label="支付宝账号">
          </el-table-column>
          <el-table-column prop="wxImg" label="收款二维码" width="150">
            <template #default="scope">
              <div v-if="scope.row.wxImg == null || scope.row.wxImg == ''">
                暂无收款二维码
              </div>
              <div v-else style="display:flex;flex-wrap: wrap;">
                <div style="margin: 2px;">
                  <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                    <template #reference>
                      <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.wxImg" alt="">
                    </template>
                    <template #default>
                      <img style="width: 400px; height: auto;" :src="scope.row.wxImg" alt="">
                    </template>
                  </el-popover>

                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column fixed="right" label="操作" min-width="120">
            <template #default="scope">
              <el-button link type="primary" size="small" @click="xuanzebtn(scope.row)">
                选择
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-row class="el-rows">
          <el-col :span="24">
            <div class="topBtn flex align-center justify-end">
              <pagination :pageSize="limit" v-model:currentPage="page" :total="total1" @pageChange="userSelect()" />
            </div>
          </el-col>
        </el-row>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import {
  jsonp
} from 'vue-jsonp'
import {
  ref,
  reactive,
  getCurrentInstance,
  onMounted
} from 'vue';
import { useRouter } from 'vue-router';
import pagination from '@/components/pagination/pagination.vue'
import qrcode from 'qrcode';
import {
  ElMessage
} from 'element-plus';
import {
  pcaTextArr
} from 'element-china-area-data'
const {
  proxy
} = getCurrentInstance();
let geocoder = reactive([]);
let map = reactive([]);
let markersArray = reactive([]);

const router = useRouter();
const activeName = ref('first'); //默认选中
const qunzuData = reactive([]); //我的群组 集合
const tableDataPl = reactive([]); //评论 集合
const tableDataCy = reactive([]); //群成员 集合
const tableDataLt = reactive([]); //群聊天 集合
const fenleiData = reactive([]);
const userData = reactive([]);

const page = ref(1);//当前页
const limit = ref(10);//每页条数
const total = ref(0);//总条数
const page1 = ref(1);//当前页
const limit1 = ref(10);//每页条数
const total1 = ref(0);//总条数

//列表是否加载中
const dialogFormVisible4 = ref(false);
const dialogFormVisiblePl = ref(false);
const dialogFormVisibleCy = ref(false);
const dialogFormVisibleLt = ref(false);
const tableDataLoading = ref(false);
const loadingCy = ref(false);


const id = ref('');
const type = reactive([]); //门店类型 : 1=保养门店 2=轮胎门店 3=美容洗车 4=改装门店
const name = ref(''); //商户名称
const shopImg = ref(''); //封面图
const licenseFront = ref('');
const licenseBack = ref('');
const registrationTime = ref('');
const isTake = ref(1);
const isBack = ref(1);
const serviceChargePrice = ref('');
const album = reactive([]); //相册图片
const tags = reactive([]); //标签, 逗号分隔
const capital = ref(''); //
const businessHours = ref(''); //营业时间 （如: 09:00-22:00 或 24小时）
const contactPhone = ref(''); //联系电话
const introduction = ref(''); //简介
const status = ref(''); //状态 ：1-正常, 2-打烊, 3-暂停营业
const auditStatus = ref(''); //审核状态 ：0-待审核, 1-审核通过, 2-审核拒绝
const auditReason = ref(''); //审核理由
const loadingshenhe = ref(false);
const viewCount = ref(''); //浏览量
const collectCount = ref(''); //收藏数
const commentCount = ref(''); //评论数
const orderCount = ref(''); //订单数
const shopCommission = ref('');
const province = ref(''); //省
const city = ref(''); //市
const region = ref(''); //区
const address = ref('');//详细地址
const lat = ref(''); //纬度
const lng = ref(''); //经度


const userName = ref(''); //用户昵称
const userId = ref('');
const contactName = ref('');//联系人姓名
const inputValue = ref('');
const percentage2 = ref(0);

const userNameC = ref('');
const phoneC = ref('');
const typeC = ref('');
const contentC = ref('');
const qrCodeData = ref('');
const loadingerweima = ref(false);
const userNameT = ref('');
const inviteVerifyT = ref('');
const statusT = ref('');
const nameT = ref('');
const routeUrl = ref('');
const options = pcaTextArr;
const storeAddress = reactive([]);
const storeAddre = ref('请选择城市')

// 状态类型
const statusData = reactive([ //1 待审核 2 正常 3 已拒绝 4 禁用
  {
    label: '全部',
    value: ''
  },
  {
    label: '待审核',
    value: 1
  },
  {
    label: '正常',
    value: 2
  },
  {
    label: '已拒绝',
    value: 3
  },
  {
    label: '禁用',
    value: 4
  }
]);
const dialogFormVisibleU = ref(false);
const dialogFormVisibleUF = ref(false);
const titles = ref('');
const loadingUser = ref(false);
const usernameU = ref('');
const phoneU = ref('');




onMounted(() => {
  qunzuSelect();
});
//跳转用户详情
const updates = (userId) => {
  router.push({
    name: 'userDetail',
    query: {
      userId: userId,
    },

  });
};

// 切换tab 事件
const handleClick = (tab, event) => {
  console.log(event.srcElement.innerText)
  page.value = 1
  if (event.srcElement.innerText == '商户列表') {
    qunzuSelect();
  }

}

// 群列表 列表
const qunzuSelect = () => {
  tableDataLoading.value = true
  qunzuData.splice(0, qunzuData.length)
  proxy.$Request.post('/admin/shop/page', {
    page: page.value,
    limit: limit.value,
    userName: userNameT.value,
    status: statusT.value,
    shopName: nameT.value,
    province: '',
    city: inviteVerifyT.value,
    region: '',
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    qunzuData.splice(0, qunzuData.length, ...res.data.records)
    total.value = res.data.total;
  })
}
// 刷新
const handleSearch = () => {
  page.value = 1
  qunzuSelect()
}
// 重置
const clearSearch = () => {
  page.value = 1
  userNameT.value = ''
  inviteVerifyT.value = ''
  statusT.value = ''
  nameT.value = ''
  qunzuSelect()
}
// 添加、修改 商铺 弹框
const addChangeU = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.id
    name.value = row.shopName
    shopCommission.value = row.shopCommission
    shopImg.value = row.shopImg
    licenseFront.value = row.licenseFront
    licenseBack.value = row.licenseBack
    capital.value = row.capital
    businessHours.value = row.businessHours
    province.value = row.province
    city.value = row.city
    region.value = row.district
    address.value = row.shopAddress
    lat.value = row.lat
    lng.value = row.lng
    contactPhone.value = row.phone
    // introduction.value = row.introduction
    status.value = row.status
    userName.value = row.userName
    userId.value = row.userId
    storeAddress.splice(0, storeAddress.length)
    storeAddre.value = province.value + '/' + city.value + '/' + region.value
    registrationTime.value = row.registrationTime
    isTake.value = row.isTake
    isBack.value = row.isBack
    serviceChargePrice.value = row.serviceChargePrice

    if (row.tags) {
      tags.splice(0, tags.length, ...row.tags.split(','))
    } else {
      tags.splice(0, tags.length)
    }
    getMyLocation()
  } else {
    titles.value = '添加'
    id.value = ''
    type.splice(0, tags.length)
    name.value = ''
    tags.splice(0, tags.length)
    registrationTime.value = ''
    isTake.value = 1
    isBack.value = 1
    serviceChargePrice.value = ''
    shopImg.value = ''
    licenseFront.value = ''
    licenseBack.value = ''
    capital.value = ''
    businessHours.value = ''
    contactPhone.value = ''
    introduction.value = ''
    status.value = 1
    userName.value = ''
    userId.value = ''
    shopCommission.value = ''
    province.value = ''
    city.value = ''
    region.value = ''
    address.value = ''
    lat.value = ''
    lng.value = ''
    storeAddress.splice(0, storeAddress.length)
    storeAddre.value = '请选择城市'
    let data = {
      key: "IUPBZ-YYY6Z-A7NXB-TXWBO-CZIPE-ICF2P", //申请的密钥
      output: "jsonp",
    };
    let url = "https://apis.map.qq.com/ws/location/v1/ip"
    jsonp(url, data).then(res => {
      console.log('获取Ip定位成功----')
      lng.value = res.result.location.lng
      lat.value = res.result.location.lat
      getMyLocation()
    }).catch(err => {
      console.log('获取Ip定位失败--', err.message)
    })

  }
  inputValue.value = ''
  percentage2.value = 0
  // qunzufenleiSelect()

  dialogFormVisible4.value = true
}
// 确认
const StairNoticeTo = () => {

  if (name.value == '') {
    ElMessage({
      message: '店铺名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (shopImg.value == '') {
    ElMessage({
      message: '封面图不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (contactPhone.value == '') {
    ElMessage({
      message: '联系电话不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (shopCommission.value == '') {
    ElMessage({
      message: '分佣比例不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (businessHours.value == '') {
    ElMessage({
      message: '营业时间不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (status.value == '') {
    ElMessage({
      message: '状态不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (tags.length == 0) {
    ElMessage({
      message: '标签不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (province.value == '') {
    ElMessage({
      message: '省市区不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (address.value == '') {
    ElMessage({
      message: '详细地址不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (titles.value == '添加') {
    routeUrl.value = '/admin/shop/save'
  } else {
    routeUrl.value = '/admin/shop/update'
  }
  proxy.$Request.post(routeUrl.value, {
    id: id.value,
    shopName: name.value,
    // type: type.toString(),
    shopImg: shopImg.value,
    licenseFront: licenseFront.value,
    licenseBack: licenseBack.value,
    capital: capital.value,
    businessHours: businessHours.value,
    province: province.value,
    city: city.value,
    status: status.value,
    shopAddress: address.value,
    lat: lat.value,
    lng: lng.value,
    tags: tags.toString(),
    registrationTime: registrationTime.value,
    phone: contactPhone.value,
    // introduction: introduction.value,
    userId: userId.value,
    userName: userName.value,
    isTake: isTake.value,
    isBack: isBack.value,
    serviceChargePrice: serviceChargePrice.value,
    shopCommission: shopCommission.value,

  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {

        }
      })
      dialogFormVisible4.value = false
      qunzuSelect()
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
// 删除 商铺
const shopDelete = (row) => {
  proxy.$Request.post('/admin/shop/delete', {
    id: row.id,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          qunzuSelect()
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
const handleClose = (index) => {
  tags.splice(index, 1);
}
const handleInputConfirm = () => {
  tags.push(inputValue.value)
  inputValue.value = ''
}
const handleUploadSuccess1 = (file) => {
  shopImg.value = file.data.path
}
const handleUploadSuccess2 = (file) => {
  licenseFront.value = file.data.path
}
const handleUploadSuccess3 = (file) => {
  licenseBack.value = file.data.path
}
const clear2 = (index) => {
  album.splice(index, 1);
}
const handleUploadSuccess4 = (file) => {
  album.push(file.data.path)
}
const onprogress2 = (event,) => {
  console.log('event,', parseInt(event.percent))
  percentage2.value = parseInt(event.percent)
}

// 修改状态
const changeBtn = (row) => {
  proxy.$Request.post('/admin/groupInfo/updateStatus', {

    id: row.id,
    status: row.status,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '修改成功',
        type: 'success',
        onClose: () => {
          qunzuSelect()
        }
      })
    } else {
      ElMessage({
        message: res.msg,
        type: 'warning',
        onClose: () => {
          qunzuSelect()
        }
      })
    }
  })
}

/** 群成员 数据 */
const dataSelectCy = () => {
  loadingCy.value = true
  tableDataCy.splice(0, tableDataCy.length)
  proxy.$Request.post('/admin/groupUser/page', {
    // params: {
    groupInfoId: id.value,
    userName: userNameC.value,
    // phone: phoneC.value,
    page: page1.value,
    limit: limit1.value,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    loadingCy.value = false;
    tableDataCy.splice(0, tableDataCy.length, ...res.data.records)
    total1.value = res.data.total;
  })
}
const handleSearchCy = () => {
  dataSelectCy();
}
const clearSearchCy = () => {
  userNameC.value = ''
  phoneC.value = ''
  dataSelectCy();
}

// 群分类 列表
const qunzufenleiSelect = () => {
  tableDataLoading.value = true
  fenleiData.splice(0, fenleiData.length)
  proxy.$Request.post('/admin/shopType/page', {
    page: page.value,
    limit: limit.value,
    name: nameT.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    fenleiData.splice(0, fenleiData.length, ...res.data.records)
    total.value = res.data.total;
  })
}
// 刷新 分类
const flSearch = () => {
  page.value = 1
  qunzufenleiSelect()
}
// 添加/修改 分类 弹框
const addChangeFl = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.id
    name.value = row.name

  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''

  }
  dialogFormVisibleUF.value = true
}
// 确认
const StairNoticeToU = () => {
  if (name.value == '') {
    ElMessage({
      message: '名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (titles.value == '添加') {
    routeUrl.value = '/admin/shopType/save'
  } else {
    routeUrl.value = '/admin/shopType/update'
  }
  proxy.$Request.post(routeUrl.value, {
    id: id.value,
    name: name.value,

  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {

        }
      })
      dialogFormVisibleUF.value = false
      qunzufenleiSelect()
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
// 删除 分类
const flDelete = (row) => {
  proxy.$Request.post('/admin/shopType/delete', {
    id: row.id,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          qunzufenleiSelect()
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

//定位获得当前位置信息
const getMyLocation = () => {
  var geolocation = new qq.maps.Geolocation("IUPBZ-YYY6Z-A7NXB-TXWBO-CZIPE-ICF2P", "用户端");
  geolocation.getIpLocation(showPosition, showErr);
  // geolocation.getLocation(this.showPosition, this.showErr);//或者用getLocation精确度比较高
}
const showPosition = (position) => {
  console.log(position);
  setMap();
}
const showErr = (e) => {
  console.log("定位失败", e);
  getMyLocation(); //定位失败再请求定位，测试使用
}
//位置信息在地图上展示
const setMap = () => {
  //步骤：定义map变量 调用 qq.maps.Map() 构造函数   获取地图显示容器
  //设置地图中心点
  var myLatlng = new qq.maps.LatLng(lat.value, lng.value);
  //定义工厂模式函数
  var myOptions = {
    zoom: 13, //设置地图缩放级别
    center: myLatlng, //设置中心点样式
    mapTypeId: qq.maps.MapTypeId.ROADMAP //设置地图样式详情参见MapType
  }
  // //获取dom元素添加地图信息
  var map = new qq.maps.Map(document.getElementById("container1"), myOptions);
  //给地图添加点击事件

  //给定位的位置添加图片标注
  var marker = new qq.maps.Marker({
    position: myLatlng,
    map: map
  });
  // `````````````


  if (lat.value == '') {
    var center = new qq.maps.LatLng(34.34281541842994, 108.93970884382725);
  } else {
    var center = new qq.maps.LatLng(lat.value, lng.value);
  }
  var map = new qq.maps.Map(document.getElementById("container1"), {
    center: center,
    zoom: 13
  });
  var marker = new qq.maps.Marker({
    position: center,
    map: map
  });

  var latlngBounds = new qq.maps.LatLngBounds();
  qq.maps.event.addListener(map, "click", function (event) {
    console.log(event, qq.maps);
    lng.value = event.latLng.getLng(); // 经度
    lat.value = event.latLng.getLat(); // 纬度
    jsonp('https://apis.map.qq.com/ws/geocoder/v1/?location=' + event.latLng.getLat() + ',' + event
      .latLng
      .getLng() + '&key=IUPBZ-YYY6Z-A7NXB-TXWBO-CZIPE-ICF2P&get_poi=1&output=jsonp', {
      myCustomUrlParam: 'veryNice'
    }).then(response => {
      console.log('response', response)
      address.value = response.result.formatted_addresses.recommend
      province.value = response.result.ad_info.province
      city.value = response.result.ad_info.city
      region.value = response.result.ad_info.district

    }).catch(error => {
      // handle error
    }).then(() => {
      // always executed
    });
    if (markersArray) {
      for (let i in markersArray) {
        markersArray[i].setMap(null);
      }
    }
    var marker = new qq.maps.Marker({
      map: map,
      position: event.latLng
    });
    markersArray.push(marker);
  });
  geocoder = new qq.maps.Geocoder({
    complete: function (result) {
      console.log(result);
      lng.value = result.detail.location.lng;
      lat.value = result.detail.location.lat;
      map.setCenter(result.detail.location);
      var marker = new qq.maps.Marker({
        map: map,
        position: result.detail.location
      });
      markersArray.push(marker);
    }
  });
}
// 地图定位
const selectDz = () => {

  console.log('搜索地址：', province.value + city.value + region.value + address.value)
  var addr = province.value + city.value + region.value + address.value //

  jsonp('https://apis.map.qq.com/ws/geocoder/v1/?address==' + addr +
    '&key=IUPBZ-YYY6Z-A7NXB-TXWBO-CZIPE-ICF2P&get_poi=1&output=jsonp', {
    myCustomUrlParam: 'veryNice'
  }).then(response => {
    // handle success
    console.log('response', response)
    lng.value = response.result.location.lng; // 经度
    lat.value = response.result.location.lat; // 纬度
    setMap()
  }).catch(error => {
    // handle error
  }).then(() => {
    // always executed
  });
}
const handleChange55 = (value) => {
  console.log('=============', value)

  // value = ref['cascaderAddr'].currentLabels
  province.value = value[0]
  city.value = value[1]
  region.value = value[2]
  if (city.value == '市辖区') {
    city.value = province.value
  }
}

// 审核弹框
const handleShenhe = (row) => {
  id.value = row.id
  auditStatus.value = ''
  auditReason.value = ''
  loadingshenhe.value = true;
}
const StairNoticeTo1 = () => {
  if (auditStatus.value == '') {
    ElMessage({
      message: '请选择审核结果',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (auditStatus.value == 3) {
    if (auditReason.value == '') {
      ElMessage({
        message: '审核原因不能为空',
        type: 'warning',
        onClose: () => {
        }
      })
      return
    }
  }

  proxy.$Request.post('/admin/shop/examine', {
    shopId: id.value,
    status: auditStatus.value,
    reason: auditReason.value
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          qunzuSelect()
          loadingshenhe.value = false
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
// 打开用户列表
const userBtn = () => {
  loadingUser.value = true
  page1.value = 1
  usernameU.value = ''
  phoneU.value = ''
  userSelect()
}
// 用户 列表
const userSelect = () => {
  tableDataLoading.value = true
  userData.splice(0, userData.length)
  proxy.$Request.post('/admin/base/user/list', {
    page: page1.value,
    limit: limit1.value,
    username: usernameU.value,
    phone: phoneU.value,
    status: '',
    userType: '',

  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    userData.splice(0, userData.length, ...res.data.records)
    total1.value = res.data.total;
  })
}
const getUserList = () => {
  page1.value = 1
  userSelect()
}
const clearBtn = () => {
  page1.value = 1
  usernameU.value = ''
  phoneU.value = ''
  userSelect()
}
// 确认选择 按钮
const xuanzebtn = (row) => {
  userName.value = row.userName
  userId.value = row.userId
  loadingUser.value = false
}
// 商户详情
const xqChange = (row) => {
  router.push({
    name: 'shopsDetail',
    query: {
      userId: row.userId,
      shopId: row.id
    },

  });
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
