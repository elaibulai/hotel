<script setup>
import '@/assets/css/table.css'
import { ref } from 'vue'
import { Delete, Edit, User } from '@element-plus/icons-vue'
import { formatTime } from '@/utils/day'
import { deleteUser, getUser, updateUser } from '@/api/sysUser'
import { registApi } from '@/api/auth'
const total = ref()
const pageNum = ref(1)
const pageSize=ref(10)
const formModel = ref({
  loginName: '',
  password: '',
  age: '',
  gender: '',
  tel: '',
  email:''
})
//重置表单
const resert = () => {
  for (let key in formModel.value) {
    formModel.value[key]=''
  }
}
const userData = ref([
])
const getUserList =async () => {
  const res = await getUser(pageNum.value, pageSize.value)
  userData.value=res.data.data.records
  total.value=res.data.data.total
}
getUserList()

const mode = ref()
const title=ref()
const drawer = ref(false)
//新增
const addUser = () => {
  resert()
  mode.value = 'add'
  title.value='新增用户'
  drawer.value = true
}
//编辑
const editUser = (row) => {
  formModel.value = row
  console.log(formModel.value);
  
  mode.value = 'edit'
  title.value = '编辑用户'
  drawer.value=true
}
//取消
const cancelClick = () => {
  drawer.value = false
}
//确认
const confirmClick =async () => {
  if (mode.value === 'add') {
    await registApi(formModel.value)
    ElMessage({
    message: '新增成功',
    type: 'success',
    })
  } else {
    const res = await updateUser(formModel.value)
    console.log(res);
    
    ElMessage({
    message: '编辑成功',
    type: 'success',
    })
  }
  drawer.value = false
  getUserList()
}
//删除
const delUser =async (row) => {
  await deleteUser(row.id)
    ElMessage({
    message: '删除成功',
    type: 'success',
    })
  getUserList()
}
const changePage = () => {
  getUserList()

}
</script>
<template>
      <div class="table-header">
        <button @click="addUser" style="margin-left: 10px;">新增</button>
      </div>
    <el-table :data="userData" style="width: 100%">
    <el-table-column type="index" label="序号" width="180" />
    <el-table-column prop="avator" label="头像">
      <template #default="{row}">
        <el-avatar v-if="row.avator" :src="row.avator" size="large" class="info-avatar">
        </el-avatar>
        <el-avatar v-else size="large" class="info-avatar">
          <el-icon class="info-avatar-icon">
            <User />
          </el-icon>
        </el-avatar>
      </template>
    </el-table-column>
    <el-table-column prop="loginName" label="姓名" />
    <el-table-column prop="password" label="密码" />
    <el-table-column prop="age" label="年龄" />
    <el-table-column prop="gender" label="性别">
      <template #default="{row}">
        <div>
          {{row.gender==='F'?'女':'男'}}
        </div>
      </template>
    </el-table-column>
    <el-table-column prop="tel" label="手机号" />
    <el-table-column prop="email" label="邮箱" width="200"  />
    <el-table-column label="创建时间">
      <template #default="{row}">
        <div>
          {{ formatTime(row.createTime) }}
        </div>
      </template>
    </el-table-column>
    <el-table-column label="操作">
      <template #default="{row}">
        <div>
          <el-button @click="editUser(row)" circle plain type="primary" :icon="Edit" ></el-button>
          <el-button @click="delUser(row)" circle plain type="success" :icon="Delete"></el-button>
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
          <el-form-item label="姓名">
            <el-input v-model="formModel.loginName"></el-input>
          </el-form-item>
          <el-form-item label="密码">
            <el-input v-model="formModel.password"></el-input>
          </el-form-item>
          <el-form-item label="年龄">
            <el-input v-model="formModel.age"></el-input>
          </el-form-item>
          <el-form-item label="性别">
            <el-radio-group v-model="formModel.gender">
              <el-radio value="F">男</el-radio>
              <el-radio value="M">女</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="电话">
            <el-input v-model="formModel.tel"></el-input>
          </el-form-item>
          <el-form-item label="邮箱">
            <el-input v-model="formModel.email"></el-input>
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
  
</style>