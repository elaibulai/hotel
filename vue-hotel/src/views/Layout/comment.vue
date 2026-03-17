<script setup>
import '@/assets/css/table.css'
import { ref } from 'vue'
import { Delete, Edit } from '@element-plus/icons-vue'
import { addCommentApi, deleteCommentApi, getCommentApi, updateCommentApi } from '@/api/comment'

const total = ref()
const pageNum = ref(1)
const pageSize=ref(8)
const formModel = ref({
  commentName: '',
  commentType:'',
  commentContent:'',
  commentTime: '',
  commentRating: null,
})

//重置表单
const resert = () => {
  for (let key in formModel.value) {
    formModel.value[key]=''
  }
}
const commentData = ref([
])
const getCommentList = async () => {
  //调用获取列表接口
  const res =await getCommentApi(pageNum.value, pageSize.value)
  total.value=res.data.data.total
  commentData.value=res.data.data.records
}
getCommentList()

const mode = ref()
const title=ref()
const drawer = ref(false)
//新增
const addComment = () => {
  resert()
  mode.value = 'add'
  title.value = '新增评论'
  formModel.value.commentTime=new Date().toLocaleString()
  drawer.value = true
}
//编辑
const editComment = (row) => {
  formModel.value = row
  console.log(formModel.value);
  
  mode.value = 'edit'
  title.value = '编辑评论'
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
    await addCommentApi(formModel.value)
    ElMessage({
    message: '新增成功',
    type: 'success',
    })
  } else {
    //编辑接口    
    await updateCommentApi(formModel.value)
    ElMessage({
    message: '编辑成功',
    type: 'success',
    })
  }
  drawer.value = false
  getCommentList()
}
//删除
const delComment = async (row) => {
  //删除接口
  await deleteCommentApi(row.id)
    ElMessage({
    message: '删除成功',
    type: 'success',
    })
    getCommentList()
}
//分页
const changePage = () => {
  getCommentList(pageNum,pageSize)

}
</script>
<template>
      <div class="table-header">
        <button @click="addComment" style="margin-left: 10px;">新增</button>
      </div>
    <el-table :data="commentData" style="width: 100%">
    <el-table-column type="index" label="序号" width="180" />
    <el-table-column prop="commentName" label="姓名" width="180" />
    <el-table-column prop="commentRating" label="评论评分" />
    <el-table-column prop="commentType" label="评论房型" />
    <el-table-column prop="commentContent" label="评论内容" />
    <el-table-column prop="commentTime" label="评论时间" />
    <el-table-column label="操作">
      <template #default="{row}">
        <div>
          <el-button @click="editComment(row)" circle plain type="primary" :icon="Edit" ></el-button>
          <el-button @click="delComment(row)" circle plain type="success" :icon="Delete"></el-button>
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
            <el-input v-model="formModel.commentName"></el-input>
          </el-form-item>
          <el-form-item label="评论评分">
            <el-rate v-model="formModel.commentRating" />
          </el-form-item>
          <el-form-item label="评论房型">
            <el-input v-model="formModel.commentType"></el-input>
          </el-form-item>
          <el-form-item label="评论内容">
            <el-input v-model="formModel.commentContent"></el-input>
          </el-form-item>
          <el-form-item label="评论时间">
            <el-input v-model="formModel.commentTime"></el-input>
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
    justify-content: center;
    margin-top: 10px;
  }
</style>