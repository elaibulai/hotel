<script setup>
import '@/assets/css/table.css'
import { ref } from 'vue'
import { Delete, Edit } from '@element-plus/icons-vue'
import { addFloorApi, deleteFloorApi, getFloorApi, updateFloorApi } from '@/api/floor'
const total = ref()
const pageNum = ref(1)
const pageSize=ref(8)
const formModel = ref({
  floorName: '',
  floorRemark:''
})
//重置表单
const resert = () => {
  for (let key in formModel.value) {
    formModel.value[key]=''
  }
}
const floorData = ref([
])
const getFloorList = async () => {
  //调用获取列表接口
  const res =await getFloorApi(pageNum.value, pageSize.value)
  total.value=res.data.data.total
  floorData.value=res.data.data.records
}
getFloorList()

const mode = ref()
const title=ref()
const drawer = ref(false)
//新增
const addFloor = () => {
  resert()
  mode.value = 'add'
  title.value='新增楼层'
  drawer.value = true
}
//编辑
const editFloor = (row) => {
  formModel.value = row
  console.log(formModel.value);
  
  mode.value = 'edit'
  title.value = '编辑楼层'
  drawer.value=true
}
//取消
const cancelClick = () => {
  drawer.value = false
}
//确认
const confirmClick =async () => {
  if (mode.value === 'add') {
    //添加接口
    await addFloorApi(formModel.value)
    ElMessage({
    message: '新增成功',
    type: 'success',
    })
  } else {
    //编辑接口
    console.log(formModel.value);
    
    await updateFloorApi(formModel.value)
    ElMessage({
    message: '编辑成功',
    type: 'success',
    })
  }
  drawer.value = false
  getFloorList()
}
//删除
const delFloor = async (row) => {
  //删除接口
  await deleteFloorApi(row.id)
    ElMessage({
    message: '删除成功',
    type: 'success',
    })
    getFloorList()
}
//分页
const changePage = () => {
  getFloorList(pageNum,pageSize)

}
</script>
<template>
      <div class="table-header">
        <button @click="addFloor" style="margin-left: 10px;">新增</button>
      </div>
    <el-table :data="floorData" style="width: 100%">
    <el-table-column type="index" label="序号" width="180" />
    <el-table-column prop="floorName" label="楼层" width="180" />
    <el-table-column prop="floorRemark" label="备注" />
    <el-table-column label="操作">
      <template #default="{row}">
        <div>
          <el-button @click="editFloor(row)" circle plain type="primary" :icon="Edit" ></el-button>
          <el-button @click="delFloor(row)" circle plain type="success" :icon="Delete"></el-button>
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
          <el-form-item label="楼层">
            <el-input v-model="formModel.floorName"></el-input>
          </el-form-item>
          <el-form-item label="备注">
            <el-input v-model="formModel.floorRemark"></el-input>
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
  .el-pagination{
    margin-top: 10px;
    justify-content: center;
  }
</style>