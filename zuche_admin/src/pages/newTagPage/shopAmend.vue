<template>
  <div class="menu">
    <div style="display: inline-block;font-size:18px;margin: 10px;">
      <a href="#" @click="prev" style="text-decoration:none;font-size: 14px;">
        <Back style="width: 1em; height: 1em; margin-right: 8px" />
        返回
      </a>
      <span style="display: inline-block;margin: 0 15px;color: #D9D9D9;">|</span>
      <span>修改商品</span>
    </div>
    <div class="_div">
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">类型：</span>
        <el-radio-group v-model="types" class="ml-4">
          <el-radio :label="1" size="large">普通商品</el-radio>
          <el-radio :label="2" size="large">服务商品</el-radio>
        </el-radio-group>
      </div>
      <!-- <div style="margin-bottom: 10px;" v-if="types == 2">
        <span style="width: 200px;display: inline-block;text-align: right;">店铺名称：</span>
        <el-select v-model="shopId" class="m-2" placeholder="请选择商品分类" style="width: 50%;">
          <el-option v-for="(item, index) in shopList" :key="index" :label="item.name" :value="item.id" />
        </el-select>
      </div> -->
      <div style="overflow: auto;">
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">商品名称：</span>
          <el-input style="width:50%;" v-model="name" type="text" placeholder="请输入商品名称"></el-input>
        </div>
        <div style="margin-bottom: 10px;" v-if="types == 1">
          <span style="width: 200px;display: inline-block;text-align: right;">商品分类：</span>
          <el-select v-model="categoryId" class="m-2" placeholder="请选择商品分类" style="width: 50%;">
            <el-option v-for="(item, index) in typeList" :key="index" :label="item.name" :value="item.id" />
          </el-select>
        </div>
        <div style="margin-bottom: 10px;" v-if="types == 2">
          <span style="width: 200px;display: inline-block;text-align: right;">服务分类：</span>
          <el-select v-model="shopServiceId" class="m-2" placeholder="请选择商品分类" style="width: 50%;">
            <el-option v-for="(item, index) in shopServiceList" :key="index" :label="item.name" :value="item.id" />
          </el-select>
        </div>

        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">封面图片：</span>
          <div
            style=" display: inline-block;width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
            <el-upload class="avatar-uploader" v-model="coverImg" style="text-align: center;line-height: 148px;"
              action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
              :on-success="handleAvatarSuccess1">
              <img v-if="coverImg" :src="coverImg" class="avatar" style="width: 148px;height: 148px;" />
              <el-icon v-else style="font-size: 28px;color: #D9D9D9">
                <Plus />
              </el-icon>
            </el-upload>
          </div>
        </div>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <span style="width: 200px;display: inline-block;text-align: right;">商品轮播图：</span>
          <div class="imgs" v-for="(item, index) in img" :key="index">
            <img width="100%" class="images" height="100%" :src="item" alt="">
              <span class="dels">
                <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                  @click="clear2(index)" />
              </span>
          </div>
          <div class="imgs"
            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
            <el-upload action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
              style="text-align: center;line-height: 148px;" :on-success="handleUploadSuccess4"
              :on-progress="onprogress2">
              <el-progress v-if="percentage2 > 0 && percentage2 < 100" type="circle"
                :percentage="percentage2"></el-progress>
              <el-icon v-else style="font-size: 28px;color: #D9D9D9">
                <Plus />
              </el-icon>
            </el-upload>
          </div>
        </div>
        <div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;">
          <span style="width: 200px;display: inline-block;text-align: right;">商品详情图：</span>
          <div class="imgs" v-for="(item, index) in detailImage" :key="index">
            <img width="100%" class="images" height="100%" :src="item" alt="">
              <span class="dels">
                <Delete class="el-icon-delete" style="width: 1em; height: 1em; margin-right: 8px"
                  @click="clear3(index)" />
              </span>
          </div>
          <div class="imgs"
            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;">
            <el-upload action="https://zcadmin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
              style="text-align: center;line-height: 148px;" :on-success="handleUploadSuccess3"
              :on-progress="onprogress3">
              <el-progress v-if="percentage3 > 0 && percentage3 < 100" type="circle"
                :percentage="percentage3"></el-progress>
              <el-icon v-else style="font-size: 28px;color: #D9D9D9">
                <Plus />
              </el-icon>
            </el-upload>
          </div>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">可服务汽车品牌 ：</span>
          <el-tag v-for="(item, index) in brandDate" :key="index" class="mx-1" closable :disable-transitions="false"
            @close="ppCloseBq(index)" style="margin: 3px;">
            {{ item }}
          </el-tag>
          <el-button class="button-new-tag ml-1" size="small" @click="ppAdd()" style="margin: 3px;">
            + 添加
          </el-button>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">可服务车系 ：</span>
          <el-tag v-for="(item, index) in modelDate" :key="index" class="mx-1" closable :disable-transitions="false"
            @close="cxCloseBq(index)" style="margin: 3px;">
            {{ item }}
          </el-tag>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">商品售价：</span>
          <el-input style="width:50%;" v-model="price" type="text" placeholder="请输入商品售价"></el-input>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">原价：</span>
          <el-input style="width:50%;" v-model="originalPrice" type="text" placeholder="请输入原价"></el-input>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">销量：</span>
          <el-input style="width:50%;" v-model="sale" type="text" placeholder="请输入销量"></el-input>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
          <el-input style="width:50%;" v-model="sort" type="text" placeholder="请输入排序"></el-input>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">标签：</span>
          <el-tag v-for="(item, index) in tags" :key="index" class="mx-1" closable :disable-transitions="false"
            @close="handleCloseBq(index)" style="margin: 3px;">
            {{ item }}
          </el-tag>
          <el-input v-model="inputValue" class="ml-1 w-20" style="width: 150px;margin: 3px;" />
          <el-button class="button-new-tag ml-1" size="small" @click="handleInputConfirmBq()" style="margin: 3px;">
            + 添加
          </el-button>
        </div>

        <!-- <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">适配品牌:</span>
          <el-input style="width:50%;" v-model="carBrand" type="text" placeholder="请输入适配品牌"></el-input>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">适配车型:</span>
          <el-input style="width:50%;" v-model="carModel" type="text" placeholder="请输入适配车型"></el-input>
        </div> -->
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">适用城市:</span>
          <el-tag v-for="(item, index) in city" :key="index" class="mx-1" closable :disable-transitions="false"
            @close="cityClose(index)" style="margin: 3px;">
            {{ item }}
          </el-tag>
          <el-input v-model="cityValue" style="width: 150px;margin: 3px;" />
          <el-button class="button-new-tag ml-1" size="small" @click="cityInputConfirm()" style="margin: 3px;">
            + 添加
          </el-button>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">商品状态：</span>
          <el-radio-group v-model="status" class="ml-4">
            <el-radio :label="1" size="large">正常</el-radio>
            <el-radio :label="2" size="large">下架</el-radio>
          </el-radio-group>
        </div>
        <!--
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">是否发货：</span>
          <el-select v-model="isExpress" class="margin15" placeholder="请选择商品是否发货" style="width:200px;"
            @change="handleChangeF">
            <el-option v-for="(item, index) in isExpressmain" :key="item.index" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </div> -->
        <div style="margin-bottom: 10px;" v-if="types == 1">
          <span style="width: 200px;display: inline-block;text-align: right;">是否包邮：</span>
          <el-radio-group v-model="positage" @change="agreeChange">
            <el-radio :label="0">是</el-radio>
            <el-radio :label="1">否</el-radio>
            <el-input v-if="priceshow" style="width:200px;margin-left: 10px;" placeholder="请输入邮费" type="number"
              v-model="freightAmount" autosize></el-input>
          </el-radio-group>
        </div>

        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">商品规格：</span>
          <el-radio-group v-model="guige" @change="guigeChange">
            <el-radio :label="1">单规格</el-radio>
            <el-radio :label="2" v-if="isExpress != 2">多规格</el-radio>
          </el-radio-group>
          <div v-if="guigeshow" style="margin-left: 20px;display: inline-block;">
            <el-select v-model="ruleId" placeholder="请选择商品规格" style="width:200px;" @change="selectTrigger(ruleId)">
              <el-option v-for="(item, index) in specifdata" :key="index" :label="item.name" :value="item.id">
              </el-option>
            </el-select>
          </div>
          <div v-if="ruleValue.length > 0" style="margin-left: 70px;" v-loading="tableDataLoading3">
            <div class="ruleitem" v-for="(item, index) in ruleValue" :key="index">
              <div>{{ item.name }} <span @click="deleterule(index)">
                  <icon-svg name="schu" class="ruleicon"></icon-svg>
                </span></div>
              <div>
                <el-tag :key="tag" v-for="(tag, j) in item.value.split(',')" closable :disable-transitions="false"
                  @close="handleClose(tag, j, item)">
                  {{ tag }}
                </el-tag>
                <el-input class="input-new-tag" v-model="inputValues[index]" ref="saveTagInput" style="width:120px;"
                  placeholder="请输入属性名">
                </el-input>
                <el-button class="button-new-tag" size="small" @click="handleInputConfirm(index, item)">添加
                </el-button>
              </div>
            </div>
            <div style="margin-top:20px;" v-if="ruleshow">
              <div v-if="isshow" class="btn_specif">
                <el-button type="primary" size="small" @click="btnToclick()">添加新规格</el-button>
                <el-button type="success" size="small" @click="create()">立即生成</el-button>
              </div>
            </div>
            <div style="margin-top:10px;" v-if="ruleshow">
              <div style="margin-top: 20px;" v-if="!isshow">
                <div style="display: inline-block;">
                  <span style="width:80px;display: inline-block;text-align: right;">规格：</span>
                  <el-input style="width:50%;" v-model="releobject.value" placeholder="例:颜色"></el-input>
                </div>
                <div style="display: inline-block;">
                  <span style="width:80px;display: inline-block;text-align: right;">规格值：</span>
                  <el-input style="width:50%;" v-model="releobject.detail" placeholder="例:黑色"></el-input>
                </div>
                <div style="display: inline-block;">
                  <el-button type="primary" size="small" @click="speciTo()">确 定</el-button>
                  <el-button size="small" @click="speciTotwo()">取 消</el-button>
                </div>
              </div>
            </div>
          </div>

          <div style="display: flex;margin-top: 20px;" v-if="propshow" v-loading="tableDataLoading1">
            <span style="width: 200px;display: inline-block;text-align: right;">商品属性：</span>
            <div class="property_table">
              <table style="width: 100%;">
                <tbody>
                  <tr style="display:flex;">
                    <th style="width:120px;text-align: left;" v-for="(item, index) in headerData" :key="index">{{ item
                      }}
                    </th>
                  </tr>
                </tbody>
              </table>
              <el-table :data="valueData">
                <el-table-column v-if="detailJson.length == 1" prop="value0" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 2" prop="value0" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 2" prop="value1" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 3" prop="value0" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 3" prop="value1" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 3" prop="value2" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 4" prop="value0" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 4" prop="value1" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 4" prop="value2" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 4" prop="value3" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 5" prop="value0" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 5" prop="value1" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 5" prop="value2" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 5" prop="value3" width="120">
                </el-table-column>
                <el-table-column v-if="detailJson.length == 5" prop="value4" width="120">
                </el-table-column>
                <el-table-column prop="pic" width="100">
                  <template #default="scope">
                    <div class="imgWrap"
                      style=" width:60px;height:60px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 60px;">
                      <el-upload style="width: 60px;height: 60px;" class="avatar-uploader" v-model="scope.row.skuImg"
                        action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                        :on-success="handleAvatarSuccess">
                        <img v-if="scope.row.pic" :src="scope.row.pic" class="avatar"
                          style="border-radius: 6px;width:60px;height: 60px;" @click="curRowIndex = scope.$index" />
                        <i v-else class="el-icon-plus avatar-uploader-icon" @click="curRowIndex = scope.$index"></i>
                      </el-upload>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="originalPrice" width="120">
                  <template #default="scope">
                    <div>
                      <el-input type="text" v-model="scope.row.originalPrice" style="width:80px;font-size:14px;">
                      </el-input>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="price" width="120">
                  <template #default="scope">
                    <div>
                      <el-input type="text" v-model="scope.row.price" style="width:80px;font-size:14px;">
                      </el-input>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="stock" width="120">
                  <template #default="scope">
                    <div>
                      <el-input type="text" v-if="isExpress == 2" disabled v-model="scope.row.stock"
                        style="width:60px;font-size:14px;">
                      </el-input>
                      <el-input type="text" v-else v-model="scope.row.stock" style="width:60px;font-size:14px;">
                      </el-input>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column width="120">
                  <template #default="scope">
                    <el-button :disabled="!isAuth('userList:delete')" size="mini" type="danger"
                      @click="deleter(scope.$index)">删除
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
          <div style="display: flex;margin-top: 20px;" v-if="propshow1" v-loading="tableDataLoading2">
            <span style="width: 200px;display: inline-block;text-align: right;">商品属性1：</span>
            <div class="property_table">
              <table style="width: 100%;">
                <tbody>
                  <tr style="display:flex;">
                    <th style="width:150px;text-align: left;" v-for="(item, index) in headerData2" :key="index">{{ item
                      }}
                    </th>
                  </tr>
                </tbody>

              </table>
              <el-table :data="valueData2">
                <el-table-column prop="skuImg" width="150">
                  <template #default="scope">
                    <div class="imgWrap"
                      style=" width:60px;height:60px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 60px;">
                      <el-upload style="width: 60px;height: 60px;" class="avatar-uploader" v-model="scope.row.skuImg"
                        action="https://ly2admin.xianmaxiong.com/sqx_fast/file/upload" :show-file-list="false"
                        :on-success="handleAvatarSuccess3">
                        <img v-if="scope.row.skuImg" :src="scope.row.skuImg" class="avatar"
                          style="border-radius: 6px;width:60px;height: 60px;" @click="curRowIndex = scope.$index" />
                        <i v-else class="el-icon-plus avatar-uploader-icon" @click="curRowIndex = scope.$index"></i>
                      </el-upload>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="skuPrice" width="150">
                  <template #default="scope">
                    <div>
                      <el-input type="text" v-model="scope.row.skuPrice" style="width:80px;font-size:14px;">
                      </el-input>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="skuOriginPrice" width="150">
                  <template #default="scope">
                    <div>
                      <el-input type="text" v-model="scope.row.skuOriginPrice" style="width:80px;font-size:14px;">
                      </el-input>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="stock" width="150">
                  <template #default="scope">
                    <div>

                      <el-input type="text" v-if="isExpress == 2" disabled v-model="scope.row.stock"
                        style="width:60px;font-size:14px;">
                      </el-input>
                      <el-input type="text" v-else v-model="scope.row.stock" style="width:60px;font-size:14px;">
                      </el-input>
                    </div>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
        <div style="margin-bottom: 10px;">
          <span style="width: 200px;display: inline-block;text-align: right;">商品描述:</span>
          <div style="width:50%;margin-left: 200px;">
            <QuillEditor v-model:content="description" contentType="html" :options="editorOptions"
              style="min-height:300px" />
          </div>
        </div>
      </div>
      <div style="text-align: center;margin: 20px;">
        <span class="dialog-footer">
          <el-button @click="prev()" style="margin: 10px;">返回上一页</el-button>
          <el-button type="primary" @click="StairNoticeToU()" style="margin: 10px;">确认</el-button>
        </span>
      </div>
    </div>
    <!-- 品牌列表 -->
    <el-dialog v-model="dialogFormVisible" :title="titles" width="80%" center>
      <div style="margin: 0 20px;text-align: right;">
        <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
      </div>
      <el-table v-loading="tableDataLoading" :data="brandDateList">
        <el-table-column fixed prop="id" label="ID" width="80"></el-table-column>
        <el-table-column fixed prop="brandId" label="编号" width="80"></el-table-column>
        <el-table-column prop="name" label="品牌名称"></el-table-column>
        <el-table-column prop="logo" label="品牌logo">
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
        <el-table-column prop="initial" label="首字母"></el-table-column>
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
        <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
        <el-table-column label="操作" width="160" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="cxChangeU(scope.row)" style="margin: 5px;">选择</el-button>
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
    </el-dialog>
    <!-- 品牌车系 弹框 -->
    <el-dialog v-model="dialogFormVisibleCx" title="品牌车系" width="80%" center>
      <div style="margin: 0 20px;text-align: right;">
        <el-button size="small" type="primary" plain @click="handleSearchCx()">刷新</el-button>
      </div>
      <el-table v-loading="tableDataLoading4" :data="chexiData">
        <el-table-column fixed prop="seriesId" label="编号" width="80"></el-table-column>
        <el-table-column prop="name" label="车系名称"></el-table-column>
        <el-table-column prop="initial" label="首字母"></el-table-column>
        <el-table-column prop="sort" label="排序"></el-table-column>
        <el-table-column prop="isEnable" label="是否启用">
          <template #default="scope">
            <span v-if="scope.row.isEnable == 1">是</span>
            <span v-else>否</span>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
        <el-table-column label="操作" width="160" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="xuanzeCx(scope.row)" style="margin: 5px;">选择</el-button>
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
import {
  ElMessage
} from 'element-plus';
import { useRouter, useRoute } from 'vue-router';
import { QuillEditor } from '@vueup/vue-quill';
import '@vueup/vue-quill/dist/vue-quill.snow.css';
const {
  proxy
} = getCurrentInstance();
const route = useRoute();
const router = useRouter();
// 富文本

const url = ''
const formData = ref({
  id: null,
  CONT: null
});
const editorOptions = {
  modules: {
    toolbar: [
      ['bold', 'italic', 'underline', 'strike'], // 加粗 斜体 下划线 删除线
      [{ color: [] }, { background: [] }], // 字体颜色、字体背景颜色
      [{ align: [] }], // 对齐方式
      [{ size: ['small', false, 'large', 'huge'] }], // 字体大小
      [{ font: [] }], // 字体种类
      [{ header: [1, 2, 3, 4, 5, 6, false] }], // 标题
      [{ direction: 'ltl' }], // 文本方向
      [{ direction: 'rtl' }], // 文本方向
      [{ indent: '-1' }, { indent: '+1' }], // 缩进
      [{ list: 'ordered' }, { list: 'bullet' }], // 有序、无序列表
      [{ script: 'sub' }, { script: 'super' }], // 上标/下标
      ['blockquote', 'code-block'], // 引用  代码块
      ['clean'], // 清除文本格式
      ['link', 'image', 'video'], // 链接、图片、视频
    ]
  }
}
const loading = ref(false);
const activeName = ref('first');
const priceshow = ref(false);
const isshow = ref(true);
const inputVisible = ref(true);
const propshow = ref(false);
const guigeshow = ref(true);
const propshow1 = ref(false);
const ruleshow = ref(false);
const tableDataLoading1 = ref(false);
const tableDataLoading2 = ref(false);
const tableDataLoading3 = ref(false);

const giftProductAttrList = reactive([]); //商品规格
const giftProductSkuList = reactive([]); //商品sku
const typeList = reactive([]);
const specifdata = reactive([]);
const ruleValue = reactive([]);
const attr = reactive([]);
const attrs = reactive([]);
const headerData = reactive([]);
const headerData2 = reactive([]);
const valueData = reactive([]);
const valueData2 = reactive([]);
const detailJson = reactive([]);
const valueArr = reactive([]);
const sku = reactive([]);
const routeUrl = ref('');
// 商品信息---
const name = ref(''); //商品名称
const shopId = ref(''); //店铺Id
const categoryId = ref(''); //分类ID
// const brandId = ref(''); //品牌ID 逗号分割
const description = ref(''); //商品描述
const coverImg = ref(''); //商品封面图片
const img = reactive([]); //商品轮播图
const detailImage = reactive([]); //商品详情图
const price = ref(''); //商品价格(售价)
const memberPrice = ref('');
const originalPrice = ref(''); //原价
const freightAmount = ref(''); //运费金额
const status = ref(''); //商品状态(默认0正常 1下架)
const tags = reactive([]); //标签
const carBrand = ref(''); //适配品牌
const carModel = ref(''); //适配车型
const guige = ref(1); //规格类型(attrType 1= 单规格 2= 多规格) 0 单规格 1 单规格
const pmsProductAttributes = reactive([]); //商品规格
const pmsSkus = reactive([]); //商品sku
const shopServiceId = ref(''); //服务id
const city = reactive([]);  //适用城市，逗号分割

const inputValue = ref('');
const cityValue = ref('');


const discountRatio = ref(''); //折扣比例 0.1表示10%1折
const typeId = ref(''); //商品类型id

const sales = ref('');//库存
const descrition = ref('');//商品详情
const commissionPrice = ref('');//佣金比例
const buyReason = ref('');

const percentage2 = ref(0);


const ruleId = ref('');


const inputValues = reactive({
  inputValue0: '',
  inputValue1: '',
  inputValue2: '',
  inputValue3: '',
  inputValue4: '',
  inputValue5: ''
});

const releobject = reactive({
  value: '',
  detail: ''
});
const skuImg = ref('');
const curRowIndex = ref(0);
const positage = ref(0);
const isExpress = ref('');
const postagePrice = ref('');
const isExpressmain = reactive([{
  value: 1,
  label: '普通商品需要发货'
},
{
  value: 2,
  label: '虚拟商品无需发货'
},
{
  value: 3,
  label: '门店核销无需发货'
},
{
  value: 4,
  label: '充值商品无需发货'
}
]);


const props = reactive({
  value: 'id',
  label: 'name',
});
const id = ref('');
const goodsId = ref('');

const circleShow = ref('');
const createAt = ref('');
const groupPlanId = ref('');
const isJiFenGoods = ref('');
const virtualCount = ref('');
const virtualSum = ref('');
const attrValue = ref('');
const attrName = ref('');

const shopList = reactive([]);
const page = ref(1);//当前页
const limit = ref(10);//每页条数
const total = ref(0);//总条数
const page1 = ref(1);//当前页
const limit1 = ref(10);//每页条数
const total1 = ref(0);//总条数
const dialogFormVisible = ref(false);
const dialogFormVisibleCx = ref(false);
const tableDataLoading = ref(false);
const tableDataLoading4 = ref(false);
const brandDateList = reactive([]);
const chexiData = reactive([]);
const brandDate = reactive([]);
const brandId = reactive([]); //品牌ID 逗号分割
const modelDate = reactive([]);
const modelId = reactive([]);
const brandIds = ref('');
const percentage3 = ref(0);
const shopServiceList = reactive([]);
const specId = ref('');
const sale = ref('');
const sort = ref('');

const types = ref(1);

onMounted(() => {
  dataSelect()
  init()
});
/** 获取列表数据 */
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
  // 商品规格
  specifdata.splice(0, specifdata.length)
  proxy.$Request.post('/admin/pmsSpec/page', {
    // params: {
    page: 1,
    limit: 50,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    specifdata.splice(0, specifdata.length, ...res.data.records)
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

  // 服务列表
  shopServiceList.splice(0, shopServiceList.length)
  proxy.$Request.post('/admin/shopService/page', {
    // params: {
    page: 1,
    limit: 1000,

    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    shopServiceList.splice(0, shopServiceList.length, ...res.data.records)
  })

}

// 添加车辆品牌 按钮
const ppAdd = () => {
  page.value = 1
  dialogFormVisible.value = true
  liaotianSelect();
}

//车辆品牌 列表
const liaotianSelect = () => {
  tableDataLoading.value = true
  brandDateList.splice(0, brandDateList.length)
  proxy.$Request.post('/admin/car/brand/page', {
    // params: {
    page: page.value,
    limit: limit.value,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading.value = false;
    brandDateList.splice(0, brandDateList.length, ...res.data.records)
    total.value = res.data.total;
  })
}
// 品牌车系 弹框
const cxChangeU = (row) => {
  brandIds.value = row.brandId
  brandId.push(row.brandId)
  brandDate.push(row.name)
  page1.value = 1
  chexiSelect();
  dialogFormVisibleCx.value = true

}
const chexiSelect = () => {
  tableDataLoading4.value = true
  chexiData.splice(0, chexiData.length)
  proxy.$Request.post('/admin/car/series/page', {
    // params: {
    page: page1.value,
    limit: limit1.value,
    brandId: brandIds.value,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    tableDataLoading4.value = false;
    chexiData.splice(0, chexiData.length, ...res.data.records)
    total1.value = res.data.total;
  })
}
// 刷新 车系
const handleSearchCx = () => {
  page1.value = 1
  chexiSelect()
}
// 选择车系
const xuanzeCx = (row) => {
  modelId.push(row.seriesId)
  modelDate.push(row.name)
  ElMessage({
    title: '提示',
    message: '已添加:' + row.name,
    type: 'success',
  })

}
// 删除品牌
const ppCloseBq = (index) => {
  brandId.splice(index, 1);
  brandDate.splice(index, 1);
}
// 删除车系
const cxCloseBq = (index) => {
  modelId.splice(index, 1);
  modelDate.splice(index, 1);
}



// 获取商品信息
const init = () => {
  let goodsId = route.query.id
  proxy.$Request.post('/admin/pmsProduct/info', {
    // params: {
    id: goodsId,
    userId: '',
    lng: '',
    lat: '',
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    let returnData = res.data;
    if (returnData.slideshow) {
      img.splice(0, img.length, ...returnData.slideshow.split(','))
    } else {
      img.splice(0, img.length)
    }
    if (returnData.detailImage) {
      detailImage.splice(0, detailImage.length, ...returnData.detailImage.split(','))
    } else {
      detailImage.splice(0, detailImage.length)
    }
    if (returnData.tags) {
      tags.splice(0, tags.length, ...returnData.tags.split(','))
    } else {
      tags.splice(0, tags.length)
    }
    if (returnData.city) {
      city.splice(0, city.length, ...returnData.city.split(','))
    } else {
      city.splice(0, city.length)
    }
    if (returnData.city) {
      city.splice(0, city.length, ...returnData.city.split(','))
    } else {
      city.splice(0, city.length)
    }
    if (returnData.carBrand) {
      brandDate.splice(0, brandDate.length, ...returnData.carBrand.split(','))
    } else {
      brandDate.splice(0, brandDate.length)
    }
    if (returnData.carModel) {
      modelDate.splice(0, modelDate.length, ...returnData.carModel.split(','))
    } else {
      modelDate.splice(0, modelDate.length)
    }
    name.value = returnData.name //商品名称
    shopId.value = returnData.shopId //店铺Id
    categoryId.value = returnData.categoryId //分类ID
    brandId.value = returnData.brandId //品牌ID 逗号分割
    description.value = returnData.description //商品描述
    coverImg.value = returnData.cover //商品封面图片
    price.value = returnData.price //商品价格(售价)
    originalPrice.value = returnData.originalPrice //原价
    freightAmount.value = returnData.freightAmount //运费金额
    sale.value = returnData.sale
    sort.value = returnData.sort
    if (returnData.freightAmount == null || returnData.freightAmount == '') {
      positage.value = 0
    } else {
      positage.value = 1
    }

    status.value = returnData.status //商品状态(默认0正常 1下架)
    specId.value = returnData.specId
    // carModel.value = returnData.carModel //适配车型
    if (returnData.attrType == 1) {
      guige.value = 1
    } else {
      guige.value = 2
    }
    // guige.value = returnData.attrType; //规格类型(attrType 1= 单规格 2= 多规格) 0 单规格 1 单规格
    shopServiceId.value = returnData.shopServiceId //服务id
    if (returnData.shopServiceId == '' || returnData.shopServiceId == null) {
      types.value = 1
    } else {
      types.value = 2
    }
    inputValue.value = ''
    cityValue.value = ''

    if (returnData.attributeList.length > 0) {
      pmsSkus.splice(0, pmsSkus.length, ...returnData.attributeList)
    }

    if (pmsSkus.length > 0) {
      guige.value = 2
      console.log('returnData.attributeList[0].productId', returnData.attributeList[0].productId)
      attrName.value = returnData.attributeList[0].name
      attrValue.value = returnData.attributeList[0].value
      ruleId.value = returnData.attributeList[0].specId
      // goodsId.value = returnData.attributeList[0].productId
      id.value = returnData.attributeList[0].id
      // Triggerselect()
      // 获取商品 规格详情
      ruleValue.splice(0, ruleValue.length)
      ruleValue.splice(0, ruleValue.length, ...returnData.attributeList)
      ruleshow.value = true






      create2()
      // isshow.value = true
    } else {
      attrValue.value = returnData.attributeList.attrValue
      guige.value = 0
      // echo(id.value)
      ruleId.value = 0
      pmsSkus.splice(0, pmsSkus.length, ...returnData.pmsSkus.split(','))
    }

  })


}
const handleCloseBq = (index) => {
  tags.splice(index, 1);
}
const handleInputConfirmBq = () => {
  tags.push(inputValue.value)
  inputValue.value = ''
}
const cityClose = (index) => {
  city.splice(index, 1);
}
const cityInputConfirm = () => {
  city.push(cityValue.value)
  cityValue.value = ''
}
const Triggerselect = () => {
  let goodsId = route.query.id
  // specifdata.splice(0, specifdata.length)
  proxy.$Request.post('/goods/findAttrValue', {
    // params: {
    goodsId: goodsId
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    // specifdata.splice(0, specifdata.length, ...res.data.records)
    let returnData = res.data
    if (returnData.giftProductRuleValueList.length > 0) {
      for (var i in returnData.giftProductRuleValueList) {
        var datas = {
          detail: returnData.giftProductRuleValueList[i].detail,
          ruleId: returnData.giftProductRuleValueList[i].ruleId,
          value: returnData.giftProductRuleValueList[i].value,
        }
        ruleValue.push(datas)
      }
    }
    // dataContainer.ruleValue = returnData.giftProductRuleValueList
    attrName.value = returnData.ruleName
    ruleshow.value = true
  })


}
// 获取 商品的规格详情
const create2 = () => {
  let goodsId = route.query.id
  headerData.splice(0, headerData.length)
  valueData.splice(0, valueData.length)
  detailJson.splice(0, detailJson.length)
  sku.splice(0, sku.length)
  proxy.$Request.get('/app/pmsSku/formatAttr', {
    params: {
      productId: goodsId
    }
  }, {
    // type: 'json'
  }).then((res) => {
    console.log(res)
    let returnData = res.data
    headerData.splice(0, headerData.length, ...returnData.header)
    valueData.splice(0, valueData.length, ...returnData.value)
    propshow.value = true
    propshow1.value = false
    detailJson.splice(0, detailJson.length, ...returnData.value[0].detailJson.split(','))
    sku.splice(0, sku.length, ...returnData.value)
  })

}




const handleAvatarSuccess1 = (file, fileList) => {
  coverImg.value = file.data.path
}
const handleUploadSuccess3 = (file, fileList) => {
  detailImage.push(file.data.path)
}

const handleUploadSuccess4 = (file, fileList) => {
  img.push(file.data.path)
}
const onprogress2 = (event, file, fileList) => {
  console.log('event, file, fileList', parseInt(event.percent))
  percentage2.value = parseInt(event.percent)
}
const clear2 = (index) => {
  img.splice(index, 1);
}
const clear3 = (index) => {
  detailImage.splice(index, 1);
}
const StairNoticeToU = () => {



  // if (name.value === '') {
  //   ElMessage({
  //     title: '提示',
  //     message: '请输入商品名称',
  //     type: 'warning',
  //   })
  //   return
  // }
  // if (description.value === '') {
  //   ElMessage({
  //     title: '提示',
  //     message: '请输入商品描述',
  //     type: 'warning',
  //   })
  //   return
  // }
  // if (coverImg.value == '') {
  //   ElMessage({
  //     title: '提示',
  //     message: '请上传商品封面图片',
  //     type: 'warning',
  //   })
  //   return
  // }
  // if (img.length == 0) {
  //   ElMessage({
  //     title: '提示',
  //     message: '请上传商品图片',
  //     type: 'warning',
  //   })
  //   return
  // }
  // if (typeId.value === '') {
  //   ElMessage({
  //     title: '提示',
  //     message: '请选择商品类型',
  //     type: 'warning',
  //   })
  //   return
  // }
  // if (carBrand.value === '') {
  //   ElMessage({
  //     title: '提示',
  //     message: '请输入适配品牌',
  //     type: 'warning',
  //   })
  //   return
  // }
  // if (carModel.value === '') {
  //   ElMessage({
  //     title: '提示',
  //     message: '请输入适配车型',
  //     type: 'warning',
  //   })
  //   return
  // }
  let pmsProductAttributess = []
  if (guige.value == 1) {
    pmsProductAttributess = valueData2
  } else {
    pmsProductAttributess = valueData
  }
  for (var i in pmsProductAttributess) {
    if (pmsProductAttributess[i].specText) {
      pmsProductAttributess[i].specText = JSON.stringify(pmsProductAttributess[i].specText)
    }
  }
  let goodsId = route.query.id
  proxy.$Request.post('/admin/pmsProduct/update', {
    // params: {
    id: goodsId,
    name: name.value, //商品名称
    description: description.value, //商品描述
    cover: coverImg.value, //商品封面图片
    slideshow: img.toString(),//轮播图, 逗号分割
    detailImage: detailImage.toString(), //商品图片
    price: price.value, //商品价格(售价)
    status: status.value, //商品状态(默认0正常 1下架)
    originalPrice: originalPrice.value, //原价
    discountRatio: discountRatio.value, //折扣比例 0.1表示10%1折
    categoryId: categoryId.value, //商品类型id
    carModel: modelDate.toString(), //适配车型
    attrType: guige.value, // //规格类型 1=单规格 2=多规格
    pmsProductAttributes: ruleValue,
    pmsSkus: pmsProductAttributess, //商品sku
    specId: specId.value,//规格模板id
    carBrand: brandDate.toString(),//适配品牌
    modelId: modelId.toString(),//车型id列表，逗号分割
    sale: sale.value,//销量
    sort: sort.value,//排序
    tags: tags.toString(),//标签

    shopId: shopId.value,
    brandId: brandId.toString(),//品牌ID, 逗号分割
    freightAmount: freightAmount.value,//运费金额
    shopServiceId: shopServiceId.value,//服务id
    city: city.toString(),//适用城市，逗号分割
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (res.code == 0) {
      ElMessage({
        message: '操作成功',
        type: 'success',
        onClose: () => {
          router.back()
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
// 查询商品规格
const selectTrigger = (val) => {
  tableDataLoading1.value = true
  tableDataLoading3.value = true
  ruleshow.value = true
  isshow.value = true

  proxy.$Request.get('/admin/pmsSpecOption/getBySpecId', {
    params: {
      specId: val,
    }
  }, {
    // type: 'json'
  }).then((res) => {
    console.log(res)
    if (isExpress.value == 2) {
      for (var i in res.data) {
        res.data[i].stock = 0
      }
    }
    // let returnData = res.data;
    ruleValue.splice(0, ruleValue.length)
    // if (returnData.length > 0) {
    //   for (let i in returnData) {
    //     var datas = {
    //       detail: returnData[i].detail,
    //       ruleId: returnData[i].ruleId,
    //       value: returnData[i].value,
    //     }

    //     ruleValue.push(datas)
    //   }
    // }
    ruleValue.splice(0, ruleValue.length, ...res.data)
    console.log('ruleValue', ruleValue)

    for (let j in specifdata) {
      if (val == specifdata[j].id) {
        attrName.value = specifdata[j].name
        ruleId.value = val
      }
    }
    // attrName.value = returnData.ruleName

    // ruleId.value = returnData.id
    tableDataLoading3.value = false
    create()
  })

}
// 是否多规格
const guigeChange = (val) => {
  if (val == 2) {
    ruleId.value = ''
    guigeshow.value = true
    propshow1.value = false
  } else {
    ruleId.value = 0
    guigeshow.value = false
    propshow1.value = true
    propshow.value = false
    ruleshow.value = false
    attr.splice(0, attr.length)
    ruleValue.splice(0, ruleValue.length)
    guigeclect()
  }
}
// 单规格
const guigeclect = () => {
  tableDataLoading2.value = true
  if (originalPrice.value == '') {
    originalPrice.value = '0'
  }
  if (price.value == '') {
    price.value = '0'
  }

  proxy.$Request.post('/admin/pmsSku/genSingleSku', {
    // params: {
    originalPrice: originalPrice.value,
    price: price.value,
    // memberPrice: memberPrice.value,
    coverImg: coverImg.value,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (isExpress.value == 2) {
      for (var i in res.data.value) {
        res.data.value[i].stock = 0
      }
    }
    let returnData = res.data;
    headerData2.splice(0, headerData2.length, ...returnData.header)
    valueData2.splice(0, valueData2.length, ...returnData.value)
    propshow.value = false
    propshow1.value = true
    sku.splice(0, sku.length, ...returnData.value)
    tableDataLoading2.value = false
  })


}
// 是否包邮
const agreeChange = (val) => {
  if (val == 1) {
    priceshow.value = true
    postagePrice.value = ''
  } else {
    priceshow.value = false
    postagePrice.value = 0
  }
}
const handleChangeF = (value) => {
  console.log('value', value)
  if (value == 2) {
    ruleId.value = 0
    guige.value = 0
    guigeshow.value = false
    propshow1.value = true
    propshow.value = false
    attr.splice(0, attr.length)
    ruleValue.splice(0, ruleValue.length)
    guigeclect()
  }
}
// 删除未生成的 规格属性
const deleterule = (index) => {
  ruleValue.splice(index, 1);
}
// 删除 规格属性值
const handleClose = (tag, j, item) => {
  var detailarr = item.detail.split(',')
  detailarr.splice(j, 1);
  if (detailarr.length < 1) {
    ElMessage({
      message: '规格值至少要有一个',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  } else {
    item.detail = String(detailarr)
  }
}
// 添加规格属性值
const handleInputConfirm = (index, item) => {
  let inputValue = inputValues[index];
  if (inputValue) {
    var detailarr = item.detail.split(',')
    detailarr.push(inputValue)
    for (var i = 0; i < detailarr.length; i++) {
      for (var j = 0; j < detailarr.length; j++) {
        if (detailarr[i] == detailarr[j] && i != j) {
          detailarr.splice(j, 1);
        }
      }
    }
    item.detail = String(detailarr)
    inputValues[index] = '';
  }
  inputVisible.value = false;
}
// 生成新规格
const btnToclick = () => {
  isshow.value = false
  releobject.value = ''
  releobject.detail = ''
}
// 立即生产规格
const create = () => {
  tableDataLoading1.value = true
  // attr.splice(0, attr.length)
  // attr.push({
  //   attrName: attrName.value,
  //   giftProductAttrValueList: ruleValue.value,
  //   ruleId: ruleId.value
  // })
  console.log('ruleValue', ruleValue);

  if (originalPrice.value == '') {
    originalPrice.value = '0'
  }
  if (price.value == '') {
    price.value = '0'
  }
  if (memberPrice.value == '') {
    memberPrice.value = '0'
  }

  proxy.$Request.post('/admin/pmsSku/genSku', {
    // params: {
    originalPrice: originalPrice.value,
    price: price.value,
    // memberPrice: memberPrice.value,
    coverImg: coverImg.value,
    productAttributes: ruleValue,
    // }
  }, {
    type: 'json'
  }).then((res) => {
    console.log(res)
    if (isExpress.value == 2) {
      for (var i in res.data.value) {
        res.data.value[i].stock = 0
      }
    }
    let returnData = res.data;
    headerData.splice(0, headerData.length, ...returnData.header)
    valueData.splice(0, valueData.length, ...returnData.value)
    propshow.value = true
    propshow1.value = false
    sku.splice(0, sku.length, ...returnData.value)
    detailJson.splice(0, detailJson.length, ...returnData.value[0].detailJson.split(','))
    tableDataLoading1.value = false
  })


}
// 确定 新增规格
const speciTo = () => {
  if (releobject.value.value == '') {

    ElMessage({
      message: '请输入规格',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  if (releobject.detail.value == '') {
    ElMessage({
      message: '请输入规格值',
      type: 'warning',
      onClose: () => {
      }
    })
    return
  }
  ruleValue.push({
    value: releobject.value.value,
    detail: releobject.detail.value
  });
  isshow.value = true
  releobject.value.value = ''
  releobject.detail.value = ''
}
// 取消 新增规格
const speciTotwo = () => {
  isshow.value = true
  ruleshow.value = true
  releobject.value.value = ''
  releobject.detail.value = ''
}
// 上传图片
const handleAvatarSuccess = (file) => {
  if (curRowIndex.value == 0) {
    skuImg.value = file.data.path;
    valueData[0].pic.value = skuImg.value
    return
  } else {
    skuImg.value = file.data.path;
    valueData[curRowIndex].pic.value = skuImg.value
  }
}
// 图标上传
const handleAvatarSuccess3 = (file) => {
  skuImg.value = file.data.path;
  valueData2[0].skuImg.value = skuImg.value
}
// 删除已生成的 商品属性
const deleter = (index) => {
  let length = valueData.length
  if (length == 1) {
    ElMessage({
      message: '属性至少要有一个',
      type: 'warning',
      onClose: () => {
      }
    })

    return
  } else {
    valueData.splice(index, 1);
  }
}


// 返回上一页
const prev = () => {
  router.back()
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

._div {
  overflow: auto !important;
  height: 90vh;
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

.chesks .el-checkbox__label {
  width: 100% !important;
}

.main-cont {
  max-width: 100%;
  min-width: 80%;
  padding-bottom: 5%;
  background-color: #fff;
}

.tinymce-container {
  position: relative;
  line-height: normal;
}

//   .tinymce-container>>>.mce-fullscreen {
//     z-index: 10000;
//   }

// .tinymce-textarea {
//     visibility: ;
//     z-index: -1;
// }

.hide .el-upload--picture-card {
  display: none;
}

.margin15 {
  margin-right: 15px;
  margin-top: 10px;
}

.ruleitem {
  padding-left: 10px;
  margin-top: 15px;
}

.ruleitem .ruleicon {
  position: relative;
  top: 3px;
  left: 2px;
  width: 1.2em;
  height: 1.2em;
}

.el-tag+.el-tag {
  margin-left: 10px;
}

.button-new-tag {
  height: 32px;
  line-height: 31px;
  padding-top: 0;
  padding-bottom: 0;
  border-radius: 4px;
  border-top-left-radius: 0;
  border-bottom-left-radius: 0;
  background-color: #f5f7fa;
  position: relative;
  left: -5px;
  border-color: #dcdfe6;
  border: 1px solid #dcdfe6;
}

.input-new-tag {
  width: 90px;
  margin-left: 10px;
  vertical-align: bottom;
}

.el-input--small .el-input__inner {
  border-top-right-radius: 0;
  border-bottom-right-radius: 0;
}

.el-table--enable-row-transition .el-table__body td {
  text-align: center;
}

.imgWrap .avatar-uploader .el-upload {
  width: 60px;
}

.el-table .cell {
  text-align: center !important;
}

.el-tag--medium {
  margin-right: 10px;
}

/* ```````````` */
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
}

.bqList {
  padding: 4px 14px;
  margin: 4px;
  border: 1px solid #efefef;
  font-size: 12px;
  color: #999;
  border-radius: 4px;
  margin-right: 15px;
}

.delss {
  display: none;
  position: relative;
}

.delss .el-icon-delete {
  position: absolute;
  top: 0;
}

.bqList:hover .delss {
  display: initial;
  opacity: 0.5;

}

.tj {
  padding: 6px !important;
  margin: 4px;
  font-size: 12px;
  border: 1px solid #ccc;
  border-radius: 4px;
}

.deletesB {
  position: absolute;
  right: -10px;
  top: -10px;
  padding: 5px;
  /* background: #efefef;
		border: 1px solid #999; */
  border-radius: 50%;
  height: 30px;
  width: 30px;
  opacity: 0.8;
}
</style>
