<script setup>
import '@/assets/css/table.css'
import { ref } from 'vue'
import { Delete, Edit } from '@element-plus/icons-vue'
import { addRoomApi, deleteRoomApi, getRoomApi, updateRoomApi } from '@/api/room'
const total = ref()
const pageNum = ref(1)
const pageSize=ref(8)
const formModel = ref({
  roomNum: '',
  roomType: '',
  roomSta: '',
  roomFloor:'',
  roomRemark:''
})
//重置表单
const resert = () => {
  for (let key in formModel.value) {
    formModel.value[key]=''
  }
}
const roomData = ref([
])
const getRoomList = async () => {
  //调用获取列表接口
  const res =await getRoomApi(pageNum.value, pageSize.value)
  total.value=res.data.data.total
  roomData.value=res.data.data.records
}
getRoomList()

const mode = ref()
const title=ref()
const drawer = ref(false)
//新增
const addRoom = () => {
  resert()
  mode.value = 'add'
  title.value='新增房间'
  drawer.value = true
}
//编辑
const editRoom = (row) => {
  formModel.value = row
  mode.value = 'edit'
  title.value = '编辑房间'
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
    await addRoomApi(formModel.value)
    ElMessage({
    message: '新增成功',
    type: 'success',
    })
  } else {
    //编辑接口  
    await updateRoomApi(formModel.value, formModel.value.roomType)
    ElMessage({
    message: '编辑成功',
    type: 'success',
    })
  }
  drawer.value = false
  getRoomList()
}
//删除
const delRoom = async (row) => {
  //删除接口
  await deleteRoomApi(row.id)
    ElMessage({
    message: '删除成功',
    type: 'success',
    })
    getRoomList()
}
//分页
const changePage = () => {
  getRoomList()

}
// 表格行样式函数
const tableRowClassName = ({ row }) => {
  if (row.roomSta==='可预订') {
    return 'can-row'
  }
  return 'occupied-row'
}
</script>
<template>
      <div class="table-header">
        <button @click="addRoom" style="margin-left: 10px;">新增</button>
      </div>
    <el-table :data="roomData" style="width: 100%" :row-class-name="tableRowClassName">
    <el-table-column type="index" label="序号" width="180" />
    <el-table-column prop="roomNum" label="房间号" width="180" />
    <el-table-column prop="roomType" label="房型" />
    <el-table-column prop="roomFloor" label="楼层" />
    <el-table-column prop="roomSta" label="状态" />
    <el-table-column prop="roomRemark" label="备注" />
    <el-table-column label="操作">
      <template #default="{row}">
        <div>
          <el-button @click="editRoom(row)" circle plain type="primary" :icon="Edit" ></el-button>
          <el-button @click="delRoom(row)" circle plain type="success" :icon="Delete"></el-button>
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
          <el-form-item label="房间号">
            <el-input v-model="formModel.roomNum"></el-input>
          </el-form-item>
          <el-form-item label="房型">
            <el-input v-model="formModel.roomType"></el-input>
          </el-form-item>
          <el-form-item label="楼层">
            <el-input v-model="formModel.roomFloor"></el-input>
          </el-form-item>
          <el-form-item label="状态">
            <el-input v-model="formModel.roomSta"></el-input>
          </el-form-item>
          <el-form-item label="备注">
            <el-input v-model="formModel.roomRemark"></el-input>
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
  /* 可预订房间行样式 */
 .main .can-row {
    background-color: #ffffff;
  }
  /* 已占用房间行样式 */
 .main .occupied-row {
    background-color: #d9cbb7;
  }
</style>