<template>
  <div class="menu">
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
      <el-tab-pane label="品牌列表" name="first">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeU()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="liaotianData">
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
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="cxChangeU(scope.row)" style="margin: 5px;">车辆型号</el-button>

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
      <el-tab-pane label="车辆种类" name="second">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeUZl()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="zhongleiData">
          <el-table-column fixed prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="typeName" label="种类名称"></el-table-column>
          <el-table-column prop="typeImg" label="种类图片">
            <template #default="scope">
              <div v-if="scope.row.typeImg">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.typeImg" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="scope.row.typeImg" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="addChangeUZl(scope.row)"
                style="margin: 5px;">修改</el-button>
              <el-button size="small" type="danger" @click="handleDeleteZl(scope.row)"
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
      <el-tab-pane label="车辆颜色" name="three">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeUYs()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="colorData">
          <el-table-column fixed prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="colorName" label="颜色名称"></el-table-column>
          <el-table-column prop="colorHex" label="颜色值">
            <template #default="scope">
              <div
                :style="'width: 30px;height: 30px;padding: 8px;border: 1px solid #efefef;border-radius: 5px;background:' + scope.row.colorHex + ';'">
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="colorImg" label="颜色图片">
            <template #default="scope">
              <div v-if="scope.row.colorImg">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.colorImg" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="scope.row.colorImg" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="addChangeUYs(scope.row)"
                style="margin: 5px;">修改</el-button>
              <el-button size="small" type="danger" @click="handleDeleteYs(scope.row)"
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
      <el-tab-pane label="能源类型" name="four">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeUNy()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="nengyuanData">
          <el-table-column fixed prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="energyName" label="类型名称"></el-table-column>
          <!-- <el-table-column prop="brandImg" label="品牌logo">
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
          </el-table-column> -->
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="addChangeUNy(scope.row)"
                style="margin: 5px;">修改</el-button>
              <el-button size="small" type="danger" @click="handleDeleteNy(scope.row)"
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
      <el-tab-pane label="车辆结构" name="five">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeUJg()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="jiegouData">
          <el-table-column fixed prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="structureName" label="结构名称"></el-table-column>

          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="addChangeUJg(scope.row)"
                style="margin: 5px;">修改</el-button>
              <el-button size="small" type="danger" @click="handleDeleteJg(scope.row)"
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
      <el-tab-pane label="车辆灯光" name="six">
        <div style="margin: 0 20px;text-align: right;">
          <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
          <el-button size="small" type="warning" plain @click="addChangeUDg()">添加</el-button>
        </div>
        <el-table v-loading="tableDataLoading" :data="dengguangData">
          <el-table-column fixed prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="lightTypeName" label="灯光类型名称"></el-table-column>
          <el-table-column prop="img" label="灯光类型图片">
            <template #default="scope">
              <div v-if="scope.row.img">
                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                  <template #reference>
                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.img" alt="">
                  </template>
                  <template #default>
                    <img style="width: 400px; height: auto;" :src="scope.row.img" alt="">
                  </template>
                </el-popover>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
          <el-table-column label="操作" width="160" fixed="right">
            <template #default="scope">
              <el-button size="small" type="primary" @click="addChangeUDg(scope.row)"
                style="margin: 5px;">修改</el-button>
              <el-button size="small" type="danger" @click="handleDeleteDg(scope.row)"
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
    </el-tabs>
    <!-- 弹框 -->
    <!-- 添加/修改 品牌列表 弹框 -->
    <el-dialog v-model="dialogFormVisibleU" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">品牌名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入品牌名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">品牌logo ：</span>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <div class="imgs" v-for="(item, index) in img" :key="index">
            <img width="100%" class="images" height="100%" :src="item" alt="">
              <span class="dels">
                <el-icon style="font-size: 28px;color: #D9D9D9;text-align: center;width: 148px;" @click="clear2(index)">
                  <delete style="width: 1em; height: 1em; margin-right: 8px" />
                </el-icon>
              </span>
          </div>
          <div class="imgs" v-if="img.length == 0"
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
    <!-- 车辆型号 弹框 -->
    <el-dialog v-model="dialogFormVisibleCx" title="车辆型号" width="80%" center>
      <div style="margin: 0 20px;text-align: right;">
        <el-button size="small" type="primary" plain @click="handleSearchCx()">刷新</el-button>
        <el-button size="small" type="warning" plain @click="addChangeUCx()">添加</el-button>
      </div>
      <el-table v-loading="tableDataLoading2" :data="chexiData">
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
        <el-table-column label="操作" width="160" fixed="right">
          <template #default="scope">
            <!-- <el-button size="small" type="primary" @click="xhChangeU(scope.row)" style="margin: 5px;">车辆型号</el-button> -->
            <el-button size="small" type="primary" @click="addChangeUCx(scope.row)" style="margin: 5px;">修改</el-button>
            <el-button size="small" type="danger" @click="handleDeleteCx(scope.row)" style="margin: 5px;">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="topBtn flex align-center justify-end">
            <pagination :pageSize="limit2" v-model:currentPage="page2" :total="total2" @pageChange="chexiSelect()" />
          </div>
        </el-col>
      </el-row>
    </el-dialog>
    <!-- 添加/修改 车辆型号 弹框 -->
    <el-dialog v-model="dialogFormVisibleUCx" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">型号名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入型号名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">型号图片 ：</span>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <div class="imgs" v-for="(item, index) in img" :key="index">
            <img width="100%" class="images" height="100%" :src="item" alt="">
              <span class="dels">
                <el-icon style="font-size: 28px;color: #D9D9D9;text-align: center;width: 148px;" @click="clear2(index)">
                  <delete style="width: 1em; height: 1em; margin-right: 8px" />
                </el-icon>
              </span>
          </div>
          <div class="imgs" v-if="img.length == 0"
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
          <el-button @click="dialogFormVisibleUCx = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUCx" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 添加/修改 种类 弹框 -->
    <el-dialog v-model="dialogFormVisibleUZl" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">种类名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入种类名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">种类图片 ：</span>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <div class="imgs" v-for="(item, index) in img" :key="index">
            <img width="100%" class="images" height="100%" :src="item" alt="">
              <span class="dels">
                <el-icon style="font-size: 28px;color: #D9D9D9;text-align: center;width: 148px;" @click="clear2(index)">
                  <delete style="width: 1em; height: 1em; margin-right: 8px" />
                </el-icon>
              </span>
          </div>
          <div class="imgs" v-if="img.length == 0"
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
          <el-button @click="dialogFormVisibleUZl = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUZl" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 添加/修改 颜色 弹框 -->
    <el-dialog v-model="dialogFormVisibleUYs" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">颜色名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入颜色名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">颜色值 ：</span>
        <el-color-picker v-model="colorHex" size="large" />
        <!-- <el-input style="width:50%;" v-model="colorHex" type="text" placeholder="请输入颜色值"></el-input> -->
      </div>

      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">颜色图片 ：</span>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <div class="imgs" v-for="(item, index) in img" :key="index">
            <img width="100%" class="images" height="100%" :src="item" alt="">
              <span class="dels">
                <el-icon style="font-size: 28px;color: #D9D9D9;text-align: center;width: 148px;" @click="clear2(index)">
                  <delete style="width: 1em; height: 1em; margin-right: 8px" />
                </el-icon>
              </span>
          </div>
          <div class="imgs" v-if="img.length == 0"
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
          <el-button @click="dialogFormVisibleUYs = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUYs" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 添加/修改 能源 弹框 -->
    <el-dialog v-model="dialogFormVisibleUNy" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">能源名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入能源名称"></el-input>
      </div>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleUNy = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUNy" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 添加/修改 结构 弹框 -->
    <el-dialog v-model="dialogFormVisibleUJg" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">结构名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入结构名称"></el-input>
      </div>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogFormVisibleUJg = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUJg" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 添加/修改 灯光 弹框 -->
    <el-dialog v-model="dialogFormVisibleUDg" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">灯光类型名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入灯光类型名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">灯光类型图片 ：</span>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <div class="imgs" v-for="(item, index) in img" :key="index">
            <img width="100%" class="images" height="100%" :src="item" alt="">
              <span class="dels">
                <el-icon style="font-size: 28px;color: #D9D9D9;text-align: center;width: 148px;" @click="clear2(index)">
                  <delete style="width: 1em; height: 1em; margin-right: 8px" />
                </el-icon>
              </span>
          </div>
          <div class="imgs" v-if="img.length == 0"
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
          <el-button @click="dialogFormVisibleUDg = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUDg" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog>
    <!-- 车辆型号 弹框 -->
    <!-- <el-dialog v-model="dialogFormVisibleXh" title="车辆型号" width="80%" center>
      <div style="margin: 0 20px;text-align: right;">
        <el-button size="small" type="primary" plain @click="handleSearchXh()">刷新</el-button>
        <el-button size="small" type="warning" plain @click="addChangeUXh()">添加</el-button>
      </div>
      <el-table v-loading="tableDataLoading1" :data="xinghaoData">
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
        <el-table-column label="操作" width="160" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="addChangeUXh(scope.row)" style="margin: 5px;">修改</el-button>
            <el-button size="small" type="danger" @click="handleDeleteXh(scope.row)" style="margin: 5px;">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-row class="el-rows">
        <el-col :span="24">
          <div class="topBtn flex align-center justify-end">
            <pagination :pageSize="limit1" v-model:currentPage="page1" :total="total1" @pageChange="xinghaoSelect()" />
          </div>
        </el-col>
      </el-row>
    </el-dialog>
    添加/修改 型号 弹框
    <el-dialog v-model="dialogFormVisibleUXh" :title="titles" width="80%" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">车型名称 ：</span>
        <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入车型名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">全名 ：</span>
        <el-input style="width:50%;" v-model="fullName" type="text" placeholder="请输入全名"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">是否启用 ：</span>
        <el-radio-group v-model="isEnable">
          <el-radio :label="1">是</el-radio>
          <el-radio :label="0">否</el-radio>

        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;display: flex;align-items: center;">
        <span style="width: 200px;display: inline-block;text-align: right;">LOGO ：</span>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <div class="imgs" v-for="(item, index) in img" :key="index">
            <img width="100%" class="images" height="100%" :src="item" alt="">
              <span class="dels">
                <el-icon style="font-size: 28px;color: #D9D9D9;text-align: center;width: 148px;" @click="clear2(index)">
                  <delete style="width: 1em; height: 1em; margin-right: 8px" />
                </el-icon>
              </span>
          </div>
          <div class="imgs" v-if="img.length == 0"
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
          <el-button @click="dialogFormVisibleUXh = false" style="margin: 10px;">取消</el-button>
          <el-button type="primary" @click="StairNoticeToUXh" style="margin: 10px;">确认</el-button>
        </span>
      </template>
    </el-dialog> -->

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
const zhongleiData = reactive([]); //种类
const colorData = reactive([]);//颜色
const nengyuanData = reactive([]);//能源
const jiegouData = reactive([]);//结构
const dengguangData = reactive([]);//灯光
const page = ref(1);//当前页
const limit = ref(10);//每页条数
const total = ref(0);//总条数

const tableDataLoading = ref(false);//列表是否加载中

const dialogFormVisibleU = ref(false);
const dialogFormVisibleUZl = ref(false);
const dialogFormVisibleUYs = ref(false);
const dialogFormVisibleUNy = ref(false);
const dialogFormVisibleUJg = ref(false);
const dialogFormVisibleUDg = ref(false);
const routeUrl = ref('');
const titles = ref('添加');

const classify = ref(1);
const id = ref('');
const brandId = ref('');
const seriesId = ref('');
const initial = ref('');//首字母
const isEnable = ref('');//是否启用0否 1是
const name = ref('');//品牌名称
const img = reactive([]); //品牌logo
const depth = ref('');//深度 1品牌 2子公司 3车型 4具体车型
const sort = ref('');//排序
const colorHex = ref('');//色值
const percentage2 = ref(0);
const dialogFormVisibleXh = ref(false);
const tableDataLoading1 = ref(false);
const xinghaoData = reactive([]); //数据 集合
const page1 = ref(1);//当前页
const limit1 = ref(10);//每页条数
const total1 = ref(0);//总条数
const dialogFormVisibleUXh = ref(false);
const fullName = ref('');//全名
const saleState = ref('');//销售状态

const dialogFormVisibleCx = ref(false);
const tableDataLoading2 = ref(false);
const chexiData = reactive([]); //数据 集合
const page2 = ref(1);//当前页
const limit2 = ref(10);//每页条数
const total2 = ref(0);//总条数
const dialogFormVisibleUCx = ref(false);




onMounted(() => {
  liaotianSelect();
});

// 切换tab 事件
const handleClick = (tab, event) => {
  if (event.srcElement.innerText == '品牌列表') {
    classify.value = 1
    liaotianSelect();
  }
  if (event.srcElement.innerText == '车辆种类') {
    classify.value = 2
    liaotianSelect();
  }
  if (event.srcElement.innerText == '车辆颜色') {
    classify.value = 3
    liaotianSelect();
  }
  if (event.srcElement.innerText == '能源类型') {
    classify.value = 4
    liaotianSelect();
  }
  if (event.srcElement.innerText == '车辆结构') {
    classify.value = 5
    liaotianSelect();
  }
  if (event.srcElement.innerText == '车辆灯光') {
    classify.value = 6
    liaotianSelect();
  }
}

//数据 列表
const liaotianSelect = () => {
  tableDataLoading.value = true
  // 品牌列表
  if (classify.value == 1) {
    liaotianData.splice(0, liaotianData.length)
    proxy.$Request.post('/admin/brand/page', {
      // params: {
      page: page.value,
      limit: limit.value,
      brandName: '',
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


  // 车辆种类
  if (classify.value == 2) {
    zhongleiData.splice(0, zhongleiData.length)
    proxy.$Request.post('/admin/type/page', {
      // params: {
      page: page.value,
      limit: limit.value,
      // }
    }, {
      type: 'json'
    }).then((res) => {
      console.log(res)
      tableDataLoading.value = false;
      zhongleiData.splice(0, zhongleiData.length, ...res.data.records)
      total.value = res.data.total;
    })
  }
  // 车辆颜色
  if (classify.value == 3) {
    colorData.splice(0, colorData.length)
    proxy.$Request.post('/admin/color/page', {
      // params: {
      page: page.value,
      limit: limit.value,
      // }
    }, {
      type: 'json'
    }).then((res) => {
      console.log(res)
      tableDataLoading.value = false;
      colorData.splice(0, colorData.length, ...res.data.records)
      total.value = res.data.total;
    })
  }
  // 能源类型
  if (classify.value == 4) {
    nengyuanData.splice(0, nengyuanData.length)
    proxy.$Request.post('/admin/energy/page', {
      // params: {
      page: page.value,
      limit: limit.value,
      // }
    }, {
      type: 'json'
    }).then((res) => {
      console.log(res)
      tableDataLoading.value = false;
      nengyuanData.splice(0, nengyuanData.length, ...res.data.records)
      total.value = res.data.total;
    })
  }
  // 车辆结构
  if (classify.value == 5) {
    jiegouData.splice(0, jiegouData.length)
    proxy.$Request.post('/admin/structure/page', {
      // params: {
      page: page.value,
      limit: limit.value,
      // }
    }, {
      type: 'json'
    }).then((res) => {
      console.log(res)
      tableDataLoading.value = false;
      jiegouData.splice(0, jiegouData.length, ...res.data.records)
      total.value = res.data.total;
    })
  }
  // 车辆灯光
  if (classify.value == 6) {
    dengguangData.splice(0, dengguangData.length)
    proxy.$Request.post('/admin/lightType/page', {
      // params: {
      page: page.value,
      limit: limit.value,
      // }
    }, {
      type: 'json'
    }).then((res) => {
      console.log(res)
      tableDataLoading.value = false;
      dengguangData.splice(0, dengguangData.length, ...res.data.records)
      total.value = res.data.total;
    })
  }

}

// 刷新 分类
const handleSearch = () => {
  page.value = 1
  liaotianSelect()
}

// 添加/修改 品牌 弹框
const addChangeU = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.id
    name.value = row.brandName
    if (row.brandImg) {
      img.splice(0, img.length, ...row.brandImg.split(','))
    } else {
      img.splice(0, img.length)
    }
  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    img.splice(0, img.length)

  }
  percentage2.value = 0
  dialogFormVisibleU.value = true
}

const StairNoticeToU = () => {

  if (name.value == '') {
    ElMessage({
      message: '品牌名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (img.length == 0) {
    ElMessage({
      message: '图片不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

  if (titles.value == '添加') {
    routeUrl.value = '/admin/brand/save'
  } else {
    routeUrl.value = '/admin/brand/update'
  }
  proxy.$Request.post(routeUrl.value, {
    brandId: id.value,
    brandName: name.value,
    brandImg: img.toString(),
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
  proxy.$Request.post('/admin/brand/delete', {
    brandId: data.id,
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

const clear2 = (index) => {
  img.splice(index, 1);
}
const handleUploadSuccess4 = (file) => {
  img.push(file.data.path)
}
const onprogress2 = (event,) => {
  console.log('event,', parseInt(event.percent))
  percentage2.value = parseInt(event.percent)
}
// 车辆型号 弹框
const cxChangeU = (row) => {
  brandId.value = row.brandId
  page2.value = 1
  chexiSelect();
  dialogFormVisibleCx.value = true

}
const chexiSelect = () => {
  tableDataLoading2.value = true
  chexiData.splice(0, chexiData.length)
  proxy.$Request.post('/admin/model/page', {
    // params: {
    page: page1.value,
    limit: limit1.value,
    brandId: brandId.value,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading2.value = false;
    chexiData.splice(0, chexiData.length, ...res.data.records)
    total2.value = res.data.total;
  })
}
// 刷新 车辆型号
const handleSearchCx = () => {
  page2.value = 1
  chexiSelect()
}

// 添加/修改 车辆型号 弹框
const addChangeUCx = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.modelId
    name.value = row.modelName
    if (row.modelImg) {
      img.splice(0, img.length, ...row.modelImg.split(','))
    } else {
      img.splice(0, img.length)
    }

  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    img.splice(0, img.length)
  }
  dialogFormVisibleUCx.value = true
}

const StairNoticeToUCx = () => {

  if (name.value == '') {
    ElMessage({
      message: '车型名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (initial.value == '') {
    ElMessage({
      message: '首字母不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }


  if (titles.value == '添加') {
    routeUrl.value = '/admin/car/series/save'
  } else {
    routeUrl.value = '/admin/car/series/update'
  }
  proxy.$Request.post(routeUrl.value, {
    seriesId: id.value,
    modelName: name.value,
    modelImg: img.toString(),
    initial: initial.value,
    sort: sort.value,
    brandId: brandId.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleUCx.value = false
          chexiSelect()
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
const handleDeleteCx = (data) => {
  proxy.$Request.post('/admin/car/series/delete', {
    seriesId: data.seriesId,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          chexiSelect()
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
// 车辆型号 弹框
const xhChangeU = (row) => {
  seriesId.value = row.seriesId
  page1.value = 1
  xinghaoSelect();
  dialogFormVisibleXh.value = true

}
const xinghaoSelect = () => {
  tableDataLoading1.value = true
  xinghaoData.splice(0, xinghaoData.length)
  proxy.$Request.post('/admin/car/model/page', {
    // params: {
    page: page1.value,
    limit: limit1.value,
    seriesId: seriesId.value,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading1.value = false;
    xinghaoData.splice(0, xinghaoData.length, ...res.data.records)
    total1.value = res.data.total;
  })
}
// 刷新 车型
const handleSearchXh = () => {
  page.value = 1
  xinghaoSelect()
}

// 添加/修改 车型 弹框
const addChangeUXh = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.modelId
    name.value = row.name
    if (row.logo) {
      img.splice(0, img.length, ...row.logo.split(','))
    } else {
      img.splice(0, img.length)
    }
    initial.value = row.initial
    isEnable.value = row.isEnable
    sort.value = row.sort
    depth.value = row.depth
    fullName.value = row.fullName
    saleState.value = row.saleState

  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    initial.value = ''
    depth.value = 3
    sort.value = ''
    isEnable.value = 1
    fullName.value = ''
    saleState.value = '未上市'
    img.splice(0, img.length)

  }
  percentage2.value = 0
  dialogFormVisibleUXh.value = true
}

const StairNoticeToUXh = () => {

  if (name.value == '') {
    ElMessage({
      message: '车型名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (fullName.value == '') {
    ElMessage({
      message: '全名不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (img.length == 0) {
    ElMessage({
      message: '图片不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

  if (titles.value == '添加') {
    routeUrl.value = '/admin/car/model/save'
  } else {
    routeUrl.value = '/admin/car/model/update'
  }
  proxy.$Request.post(routeUrl.value, {
    brandId: brandId.value,
    modelId: id.value,
    seriesId: seriesId.value,
    name: name.value,
    logo: img.toString(),
    isEnable: isEnable.value,
    initial: initial.value,
    sort: sort.value,
    depth: depth.value,
    fullName: fullName.value,
    saleState: saleState.value,

  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleUXh.value = false
          xinghaoSelect()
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
const handleDeleteXh = (data) => {
  proxy.$Request.post('/admin/car/model/delete', {
    modelId: data.modelId,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          xinghaoSelect()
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

// ----------------
// 添加/修改 种类 弹框
const addChangeUZl = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.id
    name.value = row.typeName
    if (row.typeImg) {
      img.splice(0, img.length, ...row.typeImg.split(','))
    } else {
      img.splice(0, img.length)
    }
  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    img.splice(0, img.length)

  }
  percentage2.value = 0
  dialogFormVisibleUZl.value = true
}

const StairNoticeToUZl = () => {

  if (name.value == '') {
    ElMessage({
      message: '种类名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (img.length == 0) {
    ElMessage({
      message: '图片不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

  if (titles.value == '添加') {
    routeUrl.value = '/admin/type/save'
  } else {
    routeUrl.value = '/admin/type/update'
  }
  proxy.$Request.post(routeUrl.value, {
    typeId: id.value,
    typeName: name.value,
    typeImg: img.toString(),
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleUZl.value = false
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
const handleDeleteZl = (data) => {
  proxy.$Request.post('/admin/type/delete', {
    typeId: data.id,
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
// 添加/修改 颜色 弹框
const addChangeUYs = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.id
    name.value = row.typeName
    colorHex.value = row.colorHex
    if (row.typeImg) {
      img.splice(0, img.length, ...row.typeImg.split(','))
    } else {
      img.splice(0, img.length)
    }
  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    colorHex.value = ''
    img.splice(0, img.length)

  }
  percentage2.value = 0
  dialogFormVisibleUYs.value = true
}

const StairNoticeToUYs = () => {

  if (name.value == '') {
    ElMessage({
      message: '颜色名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (img.length == 0) {
    ElMessage({
      message: '图片不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

  if (titles.value == '添加') {
    routeUrl.value = '/admin/color/save'
  } else {
    routeUrl.value = '/admin/color/update'
  }
  proxy.$Request.post(routeUrl.value, {
    colorId: id.value,
    colorName: name.value,
    colorImg: img.toString(),
    colorHex: colorHex.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleUYs.value = false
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
const handleDeleteYs = (data) => {
  proxy.$Request.post('/admin/color/delete', {
    colorId: data.id,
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

// 添加/修改 能源 弹框
const addChangeUNy = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.id
    name.value = row.energyName

  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''

  }
  percentage2.value = 0
  dialogFormVisibleUNy.value = true
}

const StairNoticeToUNy = () => {

  if (name.value == '') {
    ElMessage({
      message: '品牌名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

  if (titles.value == '添加') {
    routeUrl.value = '/admin/energy/save'
  } else {
    routeUrl.value = '/admin/energy/update'
  }
  proxy.$Request.post(routeUrl.value, {
    energyId: id.value,
    energyName: name.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleUNy.value = false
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
const handleDeleteNy = (data) => {
  proxy.$Request.post('/admin/energy/delete', {
    energyId: data.id,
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
// 添加/修改 结构 弹框
const addChangeUJg = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.id
    name.value = row.structureName
    if (row.typeImg) {
      img.splice(0, img.length, ...row.typeImg.split(','))
    } else {
      img.splice(0, img.length)
    }
  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    img.splice(0, img.length)

  }
  percentage2.value = 0
  dialogFormVisibleUJg.value = true
}

const StairNoticeToUJg = () => {

  if (name.value == '') {
    ElMessage({
      message: '结构名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }


  if (titles.value == '添加') {
    routeUrl.value = '/admin/structure/save'
  } else {
    routeUrl.value = '/admin/structure/update'
  }
  proxy.$Request.post(routeUrl.value, {
    structureId: id.value,
    structureName: name.value,
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleUJg.value = false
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
const handleDeleteJg = (data) => {
  proxy.$Request.post('/admin/structure/delete', {
    structureId: data.id,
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
// 添加/修改 灯光 弹框
const addChangeUDg = (row) => {
  if (row) {
    titles.value = '修改'
    id.value = row.id
    name.value = row.lightTypeName
    if (row.img) {
      img.splice(0, img.length, ...row.img.split(','))
    } else {
      img.splice(0, img.length)
    }
  } else {
    titles.value = '添加'
    id.value = ''
    name.value = ''
    img.splice(0, img.length)

  }
  percentage2.value = 0
  dialogFormVisibleUDg.value = true
}

const StairNoticeToUDg = () => {

  if (name.value == '') {
    ElMessage({
      message: '灯光类型名称不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (img.length == 0) {
    ElMessage({
      message: '灯光类型图片不能为空',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }

  if (titles.value == '添加') {
    routeUrl.value = '/admin/lightType/save'
  } else {
    routeUrl.value = '/admin/lightType/update'
  }
  proxy.$Request.post(routeUrl.value, {
    lightTypeId: id.value,
    lightTypeName: name.value,
    img: img.toString(),
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          dialogFormVisibleUDg.value = false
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
const handleDeleteDg = (data) => {
  proxy.$Request.post('/admin/lightType/delete', {
    lightTypeId: data.id,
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
