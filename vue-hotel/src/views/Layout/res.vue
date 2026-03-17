<script setup>
import '@/assets/css/table.css'
import { ref } from 'vue'
import { Delete, Edit } from '@element-plus/icons-vue'
import { addResApi, deleteResApi, editResApi, getResApi } from '@/api/res'
import { updateRoomApi, getRoomApi } from '@/api/room'
const total = ref()
const pageNum = ref(1)
const pageSize=ref(10)
const formModel = ref({
  roomNum:'',
  resNum:'',   	  
  resName:'', 
  resIdcard:'', 	   
  resTel:'',   	  	  
  resPretime:'',	  
  resOuittime:'',    
  resSta:'',         	  
})
//重置表单
const resert = () => {
  for (let key in formModel.value) {
    formModel.value[key]=''
  }
}
const resData = ref([
])
const getResList = async () => {
  //调用接口，获取列表
  const res = await getResApi(pageNum.value, pageSize.value)
  resData.value=res.data.data.records
  total.value=res.data.data.total
}
getResList()

const mode = ref()
const title=ref()
const drawer = ref(false)
//新增
const addRes = () => {
  resert()
  mode.value = 'add'
  title.value='新增订单'
  drawer.value = true
}
//编辑
const editRes = (row) => {
  formModel.value = row
  mode.value = 'edit'
  title.value = '编辑订单'
  drawer.value=true
}
//取消
const cancelClick = () => {
  drawer.value = false
}
//确认
const confirmClick =async () => {
  if (mode.value === 'add') {
    //调用添加接口
    await addResApi(formModel.value)
    ElMessage({
    message: '新增成功',
    type: 'success',
    })
  } else {
    //调用编辑接口
    await editResApi(formModel.value)
    ElMessage({
    message: '编辑成功',
    type: 'success',
    })
  }
  drawer.value = false
  getResList()
}
//删除
const delRes = async (row) => {
  //调用删除接口
  await deleteResApi(row.id)
    ElMessage({
    message: '删除成功',
    type: 'success',
    })
  const res = await getRoomApi(1, 10, {roomNum: row.resNum })
  
  const id = res.data.data.records[0].id
  
  await updateRoomApi({
    id,
    roomSta:'可预订'
  }, res.data.data.records[0].roomType)
  
  getResList()
}
//分页
const changePage = () => {
  getResList()

}
// 表格行样式函数
const tableRowClassName = ({ row }) => {
  if (row.resSta==='已取消') {
    return 'cancel-row'
  }else if (row.resSta==='已完成') {
    return 'success-row'
  }
  return 'wait-row'
}
</script>

<template>
      <div class="table-header">
        <button disabled @click="addRes" style="margin-left: 10px;">新增</button>
      </div>
    <el-table :data="resData" style="width: 100%" :row-class-name="tableRowClassName">
    <el-table-column type="index" label="序号" width="100" />
    <el-table-column prop="resName" label="入住人" width="130" />
    <el-table-column prop="resNum" label="房间号" width="100"/>
    <el-table-column prop="resTel" label="电话号码" />
    <el-table-column prop="resIdcard" label="身份证号" width="200"/>
    <el-table-column prop="resPay" label="支付金额"/>
    <el-table-column prop="resPretime" label="入住时间" />
    <el-table-column prop="resQuittime" label="离店时间" />
    <el-table-column prop="resSta" label="入住状态" width="100"/>
    <el-table-column label="操作">
      <template #default="{row}">
        <div>
          <el-button @click="editRes(row)" circle plain type="primary" :icon="Edit" ></el-button>
          <el-button @click="delRes(row)" circle plain type="success" :icon="Delete"></el-button>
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
          <el-form-item label="入住人">
            <el-input v-model="formModel.resName"></el-input>
          </el-form-item>
          <el-form-item label="房间号">
            <el-input v-model="formModel.resNum"></el-input>
          </el-form-item>
          <el-form-item label="电话号码">
            <el-input v-model="formModel.resTel"></el-input>
          </el-form-item>
          <el-form-item label="身份证号">
            <el-input v-model="formModel.resIdcard"></el-input>
          </el-form-item>
          <el-form-item label="支付金额">
            <el-input v-model="formModel.resPay"></el-input>
          </el-form-item>
          <el-form-item label="入住时间">
            <el-input v-model="formModel.resPretime"></el-input>
          </el-form-item>
          <el-form-item label="离店时间">
            <el-input v-model="formModel.resQuittime"></el-input>
          </el-form-item>

          <el-form-item label="入住状态">
             <el-select v-model="formModel.resSta">
                <el-option label="待入住" value="待入住" />
                <el-option label="已入住" value="已入住" />
                <el-option label="已取消" value="已取消" />
                <el-option label="已完成" value="已完成" />
              </el-select>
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
  .main .cancel-row {
    background-color: #e6bf40;
  }
  .main .success-row {
    background-color: #b9bea4;
  }
  .main .wait-row {
    background-color: #fff;
  }
</style>