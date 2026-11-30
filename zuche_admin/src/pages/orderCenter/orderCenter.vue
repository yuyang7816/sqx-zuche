<template>
  <div class="menu">
    <div>
      <div style="display: inline-block;margin: 5px;">
        <span>状态 ：</span>
        <el-select v-model="stateT" class="m-2" placeholder="请选择状态" style="width: 150px;" @change="getUserList">
          <el-option v-for="(item, index) in statusData" :key="index" :label="item.label" :value="item.value" />
        </el-select>
      </div>&nbsp;&nbsp;
      <div style="display: inline-block;margin: 5px;">
        <span>用户名称 ：</span>
        <el-input v-model="userNameT" placeholder="请输入用户名称" style="width: 150px;" />
      </div>&nbsp;&nbsp;
      <div style="display: inline-block;margin: 5px;">
        <span>订单号 ：</span>
        <el-input v-model="phoneT" placeholder="请输入订单号" style="width: 150px;" />
      </div>&nbsp;&nbsp;
      <div style="display: inline-block;margin: 5px;">
        <span>店铺名称 ：</span>
        <el-input v-model="shopNameT" placeholder="请输入店铺名称" style="width: 150px;" />
      </div>&nbsp;&nbsp;
      <!-- <div style="display: inline-block;margin: 5px;">
        <span>是否到店 ：</span>
        <el-select v-model="visitedT" class="m-2" placeholder="请选择充值方式" style="width: 150px;" @change="getUserList">
          <el-option v-for="(item, index) in visitedData" :key="index" :label="item.label" :value="item.value" />
        </el-select>
      </div>&nbsp;&nbsp;
      <div style="display: inline-block;margin: 5px;">
        <span>订单类型 ：</span>
        <el-select v-model="classifyT" class="m-2" placeholder="请选择充值方式" style="width: 150px;" @change="getUserList">
          <el-option v-for="(item, index) in classifyData" :key="index" :label="item.label" :value="item.value" />
        </el-select>
      </div>&nbsp;&nbsp; -->
      <div style="display: inline-block;margin: 5px;">
        <span>开始时间：</span>
        <el-date-picker style="width: 150px;" v-model="startTime" align="right" type="date" format="YYYY-MM-DD"
          value-format="YYYY-MM-DD" placeholder="选择开始时间">
        </el-date-picker>
      </div>&nbsp;&nbsp;
      <div style="display: inline-block;margin: 5px;">
        <span>截止时间：</span>
        <el-date-picker style="width: 150px;" v-model="endTime" align="right" type="date" format="YYYY-MM-DD"
          value-format="YYYY-MM-DD" placeholder="选择截止时间">
        </el-date-picker>
      </div>&nbsp;&nbsp;
      <div style="display: inline-block;margin: 5px;">
        <el-button type="primary" size="small" @click="getUserList">查询</el-button>
        <el-button type="warning" size="small" @click="clearBtn">重置</el-button>
      </div>

      <el-row class="el-rows">
        <el-col :span="24">
          <div class="menu-list">
            <el-table :data="userList" v-loading="menuLoading">
              <el-table-column prop="id" label="编号" width="60" fixed="left" />
              <!-- <el-table-column prop="orderType" label="订单类型" fixed="left">
                <template #default="scope">
                  <div v-if="scope.row.orderType == 1">租车订单</div>
                  <div v-else>延时订单</div>
                </template>
</el-table-column>
<el-table-column prop="visited" label="是否到店" fixed="left">
  <template #default="scope">
                  <div v-if="scope.row.visited == 1">到店</div>
                  <div v-else>不到店</div>
                </template>
</el-table-column> -->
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
              <el-table-column prop="isComment" label="是否评论">
                <template #default="scope">
                  <div v-if="scope.row.isComment == 1">是</div>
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
              <el-table-column prop="deliveryCompany" label="物流公司(配送方式)"></el-table-column>
              <el-table-column prop="deliverySn" label="物流单号"></el-table-column>
              <el-table-column prop="receiverName" label="收货人姓名" width="170"></el-table-column>
              <el-table-column prop="receiverPhone" label="收货人电话" width="170"></el-table-column>
              <el-table-column prop="receiverPostCode" label="收货人邮编" width="170"></el-table-column>
              <el-table-column prop="receiverProvince" label="地址" width="200">
                <template #default="scope">
                  {{ scope.row.receiverProvince }}{{ scope.row.receiverCity }}{{ scope.row.receiverDistrict }} {{
                    scope.row.receiverAddress }}
                </template>
              </el-table-column>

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
              <!-- <el-table-column prop="appointmentStatus" label="预约状态">
                <template #default="scope">
                  <div v-if="scope.row.appointmentStatus == 0">无需预约</div>
                  <div v-if="scope.row.appointmentStatus == 1">待预约</div>
                  <div v-if="scope.row.appointmentStatus == 2">已预约</div>
                  <div v-if="scope.row.appointmentStatus == 3">取消预约</div>
                </template>
              </el-table-column>

              <el-table-column prop="confirmStatus" label="确认收货状态">
                <template #default="scope">
                  <div v-if="scope.row.confirmStatus == 1">已确认</div>
                  <div v-else>未确认</div>
                </template>
              </el-table-column>-->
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
                  <!-- <div v-if="scope.row.orderStatus == 5">已逾期</div>
                  <div v-if="scope.row.orderStatus == 6">已延时</div> -->
                  <div v-if="scope.row.orderStatus == 7">已取消</div>
                  <!-- <div v-if="scope.row.orderStatus == 8">待审核</div>
                  <div v-if="scope.row.orderStatus == 9">审核未通过</div> -->
                </template>
              </el-table-column>
              <el-table-column label="操作" width="160" fixed="right">
                <template #default="scope">
                  <el-button size="small" type="primary" @click="shopBtn(scope.row)"
                    style="margin: 5px;">验车单</el-button>
                  <el-button size="small" type="danger" plain @click="pinglunBtn(scope.row)"
                    style="margin: 5px;">评论列表</el-button>
                  <el-button size="small" type="primary" plain @click="xuzuBtn(scope.row)"
                    style="margin: 5px;">续租单</el-button>
                  <el-button size="small" type="primary" plain @click="xiugaiZqBtn(scope.row)"
                    style="margin: 5px;">修改租期列表</el-button>

                  <el-button size="small" type="warning" @click="fahuoBtn(scope.row)"
                    v-if="scope.row.orderStatus == 2 && scope.row.isCheck == 1 && !scope.row.ontractUrl"
                    style="margin: 5px;">发送租车合同</el-button>
                  <el-button size="small" type="danger" @click="tuikuanBtn(scope.row)"
                    style="margin: 5px;">取消订单</el-button>
                </template>
              </el-table-column>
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
    label: '租车订单',
    value: 1
  },
  {
    label: '延时订单',
    value: 2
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
// 状态类型 ：  订单状态   1 待支付 2 待取车 3 进行中 4 已还车  7 已取消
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
  // {
  //   label: '已逾期',
  //   value: 5
  // },
  // {
  //   label: '已延时',
  //   value: 6
  // },
  {
    label: '已取消',
    value: 7
  },
  // {
  //   label: '待审核',
  //   value: 8
  // },
  // {
  //   label: '审核未通过',
  //   value: 9
  // },
]);

const orderId = ref('');
const deliveryCompany = ref('');
const deliverySn = ref('');
const dialogFormVisible = ref(false);
const dialogFormVisibleS = ref(false);
const dialogFormVisibleXz = ref(false);
const dialogFormVisibleXgzq = ref(false);
const dialogFormVisiblePl = ref(false);
const shopList = reactive([]);
const shopId = ref('');
const userId = ref('');
const userEmail = ref('');
const contractUrl = ref('');

const evaluateId = ref('');
const radio = ref('');
const content = ref('');
const dialogFormVisiblePlSh = ref(false);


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
// 发送 租车合同 弹框
const fahuoBtn = (row) => {
  orderId.value = row.id
  shopId.value = row.shopId
  userId.value = row.userId
  userEmail.value = row.userEmail
  contractUrl.value = ''

  dialogFormVisible.value = true
}
const handleUploadSuccess1 = (file) => {
  contractUrl.value = file.data.path
}
// 确认 发送
const fahuoNoticeTo = () => {
  if (userEmail.value == '' || userEmail.value == null) {
    ElMessage({
      message: '用户邮箱不能为空',
      type: 'warning',
      onClose: () => {
      }
    })

    return
  }
  if (contractUrl.value == '') {
    ElMessage({
      message: '合同不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

  proxy.$Request.post('/admin/order/sendRentalContract', {
    orderId: orderId.value,
    userEmail: userEmail.value,
    contractUrl: contractUrl.value,
    shopId: shopId.value,
    userId: userId.value,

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
            getUserList()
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
