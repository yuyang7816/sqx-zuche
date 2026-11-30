<template>
  <div class="menu">
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
      <el-tab-pane label="车辆列表" name="first">
        <div style="text-align:rightz;margin: 5px;">
          <div style="display: inline-block;margin: 5px;">
            <span>状态 ：</span>
            <el-select v-model="statusT" class="m-2" placeholder="请选择状态" style="width: 150px;" @change="handleSearch">
              <el-option v-for="(item, index) in statusData" :key="index" :label="item.label" :value="item.value" />
            </el-select>
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>店铺名称 ：</span>
            <el-input v-model="shopNameT" placeholder="请输入店铺名称" style="width: 150px;" />
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>车辆品牌 ：</span>
            <el-input v-model="brandNameT" placeholder="请输入车辆品牌" style="width: 150px;" />
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>车辆型号 ：</span>
            <el-input v-model="modelNameT" placeholder="请输入车辆型号" style="width: 150px;" />
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>车辆种类 ：</span>
            <el-input v-model="typeNameT" placeholder="请输入车辆种类" style="width: 150px;" />
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>车辆颜色 ：</span>
            <el-input v-model="colorNameT" placeholder="请输入车辆颜色" style="width: 150px;" />
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>座位数 ：</span>
            <el-input v-model="seatNumT" placeholder="请输入座位数" style="width: 150px;" />
          </div>

          <div style="display: inline-block;margin: 5px;">
            <span>有无天窗 ：</span>
            <el-select v-model="skylightT" class="m-2" placeholder="请选择有无天窗" style="width: 150px;"
              @change="handleSearch">
              <el-option v-for="(item, index) in skylightData" :key="index" :label="item.label" :value="item.value" />
            </el-select>
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>车牌号码 ：</span>
            <el-input v-model="licencePlateT" placeholder="请输入车牌号码" style="width: 150px;" />
          </div>

          <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
          <el-button size="small" type="warning" plain @click="handleClear()">重置</el-button>
          <el-button size="small" type="primary" @click="addChangeU()"
            :disabled="!isAuth('vehicleList:add')">新增</el-button>
        </div>
        <el-table :data="liaotianData" v-loading="tableDataLoading" style="width: 100%">
          <el-table-column prop="id" label="编号" width="80" fixed="left">
          </el-table-column>
          <el-table-column prop="shopName" label="店铺名称" min-width="170" fixed="left">
          </el-table-column>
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
              <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;"
                :disabled="!isAuth('vehicleList:delete')">删除</el-button>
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
        <span style="width: 200px;display: inline-block;text-align: right;">店铺名称 ：</span>
        <el-input style="width:50%;" v-model="shopName" type="text" @click="userBtn()" placeholder="请选择用户"></el-input>
        <el-button size="small" type="primary" plain @click="userBtn()" style="margin: 5px;">选择店铺</el-button>
      </div>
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
    <!-- 店铺列表 -->
    <el-dialog v-model="loadingUser" title="店铺列表" width="70%" center>
      <div class="menu-list">
        <div>
          <div style="display: inline-block;margin: 5px;">
            <span>法人姓名 ：</span>
            <el-input v-model="userNameU" placeholder="请输入法人姓名" style="width: 150px;" />
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>店铺名称 ：</span>
            <el-input v-model="shopNameU" placeholder="请输入店铺名称" style="width: 150px;" />
          </div>
          <div style="display: inline-block;margin: 5px;">
            <span>城市 ：</span>
            <el-input v-model="phoneU" placeholder="请输入城市" style="width: 150px;" />
          </div>
          <el-button type="primary" size="small" @click="getUserList">刷新</el-button>
          <el-button type="primary" size="small" @click="clearBtn">重置</el-button>
        </div>
        <el-table :data="userData" v-loading="tableDataLoadingU">
          <el-table-column prop="id" label="编号" width="80" fixed="left"></el-table-column>
          <el-table-column prop="called" label="是否支持上门送取" fixed="left" width="100">
            <template #default="scope">
              <div v-if="scope.row.called">
                <span v-if="scope.row.called == 1">支持</span>
                <span v-else>不支持</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="isBack" label="是否支持异地还车" fixed="left" width="100">
            <template #default="scope">
              <div v-if="scope.row.isBack">
                <span v-if="scope.row.isBack == 1">支持; </span>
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
          <!-- <el-table-column prop="contract" label="商户租车合同" width="200"></el-table-column> -->
          <!-- <el-table-column prop="orderCount" label="订单数"></el-table-column> -->
          <el-table-column prop="province" label="店铺地址" width="200">
            <template #default="scope">
              {{ scope.row.province }}{{ scope.row.city }}{{ scope.row.region }}{{ scope.row.address }}
            </template>
          </el-table-column>
          <el-table-column prop="status" label="状态" width="100" fixed="right">
            <template #default="scope">
              <span v-if="scope.row.status == 1">待审核</span>
              <span v-if="scope.row.status == 2">正常</span>
              <span v-if="scope.row.status == 3">已拒绝</span>
              <span v-if="scope.row.status == 4">禁用</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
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
              <pagination :pageSize="limit1" v-model:currentPage="page1" :total="total1" @pageChange="userSelect()" />
            </div>
          </el-col>
        </el-row>
      </div>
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
import { useRouter, useRoute } from 'vue-router';
import {
  ElMessage
} from 'element-plus';
const {
  proxy
} = getCurrentInstance();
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
const modelList = reactive([]);
const typeList = reactive([]);
const colorList = reactive([]);
const energyList = reactive([]);
const structureList = reactive([]);
const lightTypeList = reactive([]);
// 车辆数据
const id = ref('');
const shopName = ref('');//门店名称
const brandName = ref('');//车辆品牌
const modelName = ref('');//车辆型号
const typeName = ref('');//车辆种类
const colorName = ref('');//车辆颜色
const energyName = ref('');//能源类型
const structureName = ref('');//车辆结构
const lightTypeName = ref('');//车辆灯光
const shopId = ref('');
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
const phoneU = ref('');
const userData = reactive([]);

const page1 = ref(1);//当前页
const limit1 = ref(10);//每页条数
const total1 = ref(0);//总条数

const loadingStatus = ref(false);
const status = ref('');
const statusT = ref('');
const shopNameT = ref('');
const brandNameT = ref('');
const modelNameT = ref('');
const typeNameT = ref('');
const colorNameT = ref('');
const seatNumT = ref('');
const skylightT = ref('');
const licencePlateT = ref('');
// 状态类型 ：  1 空闲 2 禁用 3 租赁中
const statusData = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '空闲',
    value: 1
  },
  {
    label: '禁用',
    value: 2
  },
  {
    label: '租赁中',
    value: 3
  },
]);
const skylightData = reactive([
  {
    label: '全部',
    value: ''
  },
  {
    label: '有',
    value: 1
  },
  {
    label: '无',
    value: 2
  },

]);

onMounted(() => {
  liaotianSelect();
});

// 切换tab 事件
const handleClick = (tab, event) => {
  if (event.srcElement.innerText == '车辆列表') {
    classify.value = 1
    liaotianSelect();
  }
}

//商品数据 列表
const liaotianSelect = () => {
  tableDataLoading.value = true
  liaotianData.splice(0, liaotianData.length)
  proxy.$Request.post('/admin/information/page', {
    // params: {
    page: page.value,
    limit: limit.value,
    brandId: '',
    modelId: '',
    typeId: '',
    licencePlate: licencePlateT.value,
    status: statusT.value,
    seatNum: seatNumT.value,
    shopName: shopNameT.value,
    skylight: skylightT.value,
    colorId: '',
    brandName: brandNameT.value,
    modelName: modelNameT.value,
    typeName: typeNameT.value,
    colorName: colorNameT.value,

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
const handleClear = () => {
  page.value = 1
  statusT.value = ''
  shopNameT.value = ''
  brandNameT.value = ''
  modelNameT.value = ''
  typeNameT.value = ''
  colorNameT.value = ''
  seatNumT.value = ''
  skylightT.value = ''
  licencePlateT.value = ''
  liaotianSelect()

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
  proxy.$Request.post(routeUrl.value, {
    informationId: id.value,
    shopId: shopId.value,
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
  proxy.$Request.post('/admin/information/delete', {
    informationId: data.id,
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
//跳转用户详情
const updates = (userId) => {
  router.push({
    name: 'userDetail',
    query: {
      userId: userId,
    },

  });
};
// -------
// 用户弹框
const userBtn = () => {
  loadingUser.value = true
  page1.value = 1
  usernameU.value = ''
  shopNameU.value = ''
  phoneU.value = ''
  userSelect()
}
// 用户 列表
const userSelect = () => {
  tableDataLoadingU.value = true
  userData.splice(0, userData.length)
  proxy.$Request.post('/admin/shop/page', {
    page: page1.value,
    limit: limit1.value,
    userName: usernameU.value,
    city: phoneU.value,
    status: '',
    shopName: shopNameU.value,

  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoadingU.value = false;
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
  shopName.value = row.shopName
  shopId.value = row.id
  loadingUser.value = false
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
// 车型 弹框
const chexingBtn = () => {
  loadingChexing.value = true
  page1.value = 1
  chexingSelect()
}
// 车型 列表
const chexingSelect = () => {
  tableDataLoadingU.value = true
  userData.splice(0, userData.length)
  proxy.$Request.post('/admin/car/model/page', {
    page: page1.value,
    limit: limit1.value,
    seriesId: seriesId.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoadingU.value = false;
    userData.splice(0, userData.length, ...res.data.records)
    total1.value = res.data.total;
  })
}
const chexingList = () => {
  page1.value = 1
  chexingSelect()
}

// 确认选择 车型 按钮
const cxbtn1 = (row) => {
  model.value = row.name
  modelId.value = row.modelId
  loadingChexing.value = false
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
