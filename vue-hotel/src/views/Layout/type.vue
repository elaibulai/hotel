<script setup>
import '@/assets/css/table.css'
import { ref } from 'vue'
import {Delete,Edit,Plus} from '@element-plus/icons-vue'
import { addTypeApi, deleteTypeApi, editTypeApi, getTypeApi } from '@/api/type'
import { uploadFile } from '@/api/file'
import { addRoomApi, getRoomApi, deleteRoomApi } from '@/api/room'
const typeData = ref()
const imageUrl = ref()
const total = ref()
const pageNum = ref(1)
const pageSize=ref(3)
const formModel = ref({
  typeName: '',
  typePrice: '',
  typePeople: '',
  typeNum: '',
  typeAble: '',
  typeRemark: '',
  typeImg:''
})
//重置表单
const resert = () => {
  for (let key in formModel.value) {
    formModel.value[key]=''
  }
}
//获取房型列表
const getTypeList =async () => {
  const res = await getTypeApi(pageNum.value, pageSize.value)
  total.value=res.data.data.total
  typeData.value=res.data.data.records
}
getTypeList()

const mode = ref()
const title=ref()
const drawer = ref(false)
//新增
const addType = () => {
  resert()
  imageUrl.value=''
  mode.value = 'add'
  title.value='新增房型'
  drawer.value = true
}
//编辑
const editType = (row) => {
  formModel.value = row
  imageUrl.value=formModel.value.typeImg
  mode.value = 'edit'
  title.value = '编辑房型'
  drawer.value=true
}
//取消
const cancelClick = () => {
  drawer.value = false
}
//确认
const confirmClick = async () => {
  if (mode.value === 'add') {
    //新增业务   
    const res = await uploadFile('img',formModel.value.typeImg)
    formModel.value.typeImg='http://127.0.0.1:8080'+res.data.data.url
    await addTypeApi(formModel.value)
    ElMessage({
    message: '新增成功',
    type: 'success',
    })
    //新增房型后，要增加房间
    //新增房间
    const id = await getTypeApi(pageNum.value, pageSize.value,{typeName:formModel.value.typeName})
    const typeId=id.data.data.records[0].id
    for (let i = 0; i < formModel.value.typeNum; i++) {
      const room = {
        roomNum: typeId+'0'+(i+1),
        roomType: formModel.value.typeName,
        roomSta: '可预订',
        roomFloor:typeId+'楼',
        roomRemark:'无'
      }
      const res= await addRoomApi(room)
      
    }
  } else {
    if (formModel.value.typeImg.slice(0, 4) !== 'http') {     
          const res = await uploadFile('img',formModel.value.typeImg)
          formModel.value.typeImg='http://127.0.0.1:8080'+res.data.data.url
    }
    await editTypeApi(formModel.value)
    ElMessage({
    message: '编辑成功',
    type: 'success',
    })
  }
  drawer.value = false
  getTypeList()
}
//删除
const delType =async (row) => {
  await deleteTypeApi(row.id)
    ElMessage({
    message: '删除成功',
    type: 'success',
    })
  getTypeList()
  //删除房型要删除对应的房间
  const res=await getRoomApi(pageNum.value, 100,{roomType:row.typeName})
  for (let i = 0; i < res.data.data.records.length; i++) {
    await deleteRoomApi(res.data.data.records[i].id)
  }
}
//图片选择成功
const uploadImg = (file) => {
  imageUrl.value = URL.createObjectURL(file.raw)
  formModel.value.typeImg=file.raw
}
//分页
const changePage = () => {
  getTypeList(pageNum,pageSize)

}
</script>
<template>
  <div class="table-header">
    <button @click="addType" style="margin-left: 10px;">新增</button>
  </div>
  <el-table :data="typeData" style="width: 100%">
    <el-table-column type="index" label="序号" width="180" />
    <el-table-column prop="typeName" label="房型" width="180" />
    <el-table-column prop="typeImg" label="图片" width="180">
      <template #default="{row}">
        <el-image style="width: 150px; height: 150px" :src="row.typeImg" />
      </template>
    </el-table-column>
    <el-table-column prop="typePrice" label="价格" />
    <el-table-column prop="typePeople" label="可住人数" />
    <el-table-column prop="typeNum" label="房间数" />
    <el-table-column prop="typeAble" label="可住房间数" />
    <el-table-column prop="typeRemark" label="备注" width="180" class-name="remark-column"/>
    <el-table-column label="操作">
      <template #default="{row}">
        <div>
          <el-button @click="editType(row)" circle plain type="primary" :icon="Edit" ></el-button>
          <el-button @click="delType(row)" circle plain type="success" :icon="Delete"></el-button>
        </div>
      </template>
    </el-table-column>
  </el-table>
  <!-- 分页器 -->
  <el-pagination
    :page-size="pageSize"
     v-model:current-page="pageNum"
     @current-change="changePage"
    layout="prev, pager, next"
    :total="total"
  />
  <el-drawer v-model="drawer" size="40%">
    <template #header>
      <h1>{{ title }}</h1>
    </template>
    <template #default>
      <div>
        <el-form :model="formModel" label-position="top" label-width="50px" size="large">
          <el-form-item label="房型">
            <el-input v-model="formModel.typeName"></el-input>
          </el-form-item>
          <el-form-item label="图片">
              <el-upload
                 class="avatar-uploader"
                  :on-change="uploadImg"
                 :auto-upload='false'
                 :show-file-list="false"
               >
                 <img v-if="imageUrl" :src="imageUrl" class="avatar" />
                 <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
               </el-upload>
          </el-form-item>
          <el-form-item label="价格">
            <el-input v-model="formModel.typePrice"></el-input>
          </el-form-item>
          <el-form-item label="可住人数">
            <el-input v-model="formModel.typePeople"></el-input>
          </el-form-item>
          <el-form-item label="房间数">
            <el-input v-model="formModel.typeNum"></el-input>
          </el-form-item>
          <el-form-item label="可住房间数">
            <el-input v-model="formModel.typeAble"></el-input>
          </el-form-item>
          <el-form-item label="备注">
            <el-input type="textarea" :rows="8" v-model="formModel.typeRemark"></el-input>
          </el-form-item>
        </el-form>
      </div>
    </template>
    <template #footer>
      <div style="flex: auto">
        <el-button @click="cancelClick">取消</el-button>
        <el-button type="primary" @click="confirmClick">确认</el-button>
      </div>
    </template>
  </el-drawer>
</template>
<style>
  .avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
}
.avatar-uploader .avatar{
  width: 200px;
  height: 200px;
}
.demo-pagination-block + .demo-pagination-block {
  margin-top: 10px;
}
.demo-pagination-block .demonstration {
  margin-bottom: 16px;
}
  .el-pagination{
    margin-top: 10px;
    justify-content: center;
  }
  .remark-column .cell{
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }
</style>