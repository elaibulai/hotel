<script setup>
import { ref } from 'vue'
import { QuestionFilled } from '@element-plus/icons-vue'
import { useRoute,useRouter } from 'vue-router'
import { addCommentApi } from '@/api/comment'
const route = useRoute()
const router = useRouter()
const item = ref(JSON.parse(route.query.item))
// 数据模型（静态结构仅做绑定）
const formModel = ref({
  commentName: item.value.resName,
  commentTime: new Date().toLocaleString(),
  commentContent: '',
  commentRating: null,
  commentType: item.value.type,
})
//提交
const submitComment = async () => {
  console.log(formModel.value)
  await addCommentApi(formModel.value)
  ElMessage({
    message: '点评提交成功',
    type: 'success',
  })
  router.back()
}
</script>
<template>
  <div class="experience-survey">
    <!-- 左侧区域 -->
    <div class="survey-left">
      <h1 class="survey-title">告诉我们，<br>您的体验如何？</h1>
      <div class="survey-img-card">
        <img 
          :src="item.img" 
          alt="泰国铁路市场" 
          class="survey-img"
        >
        <div class="img-card-info">
          <p class="trip-name" style="text-align: center;">{{item.type}}</p>
        </div>
      </div>
    </div>

    <!-- 右侧区域 -->
    <div class="survey-right">
      <!-- 评分 -->
      <div class="form-item">
        <label class="form-label">您会怎样评价此次体验？</label>
        <div class="rating-group">
          <el-radio-group v-model="formModel.commentRating" size="large">
            <el-radio :label="1" border></el-radio>
            <el-radio :label="2" border></el-radio>
            <el-radio :label="3" border></el-radio>
            <el-radio :label="4" border></el-radio>
            <el-radio :label="5" border></el-radio>
          </el-radio-group>
        </div>
      </div>

      <!-- 到访时间 -->
      <div class="form-item">
        <label class="form-label">您的到访时间是？</label>
        <el-input :value="item.resPretime" size="large"></el-input>
      </div>

      <!-- 点评输入 -->
      <div class="form-item">
        <label class="form-label">
          写下您的点评
          <el-tooltip content="点评小贴士" placement="top">
            <el-icon class="tip-icon"><question-filled /></el-icon>
          </el-tooltip>
        </label>
        <el-input
          type="textarea"
          v-model="formModel.commentContent"
          placeholder="分享您的体验......"
          :rows="6"
          class="review-textarea"
        />
      </div>
      <!-- 提交按钮 -->
      <div class="form-item">
        <el-button type="primary" size="large" @click="submitComment">提交</el-button>
      </div>
    </div>
  </div>
</template>



<style scoped>
.experience-survey {
  display: flex;
  gap: 40px;
  padding: 120px 30px;
  max-width: 1200px;
  margin: 0 auto;
  font-family: "微软雅黑", sans-serif;
}

/* 左侧样式 */
.survey-left {
  flex: 1;
}

.survey-title {
  font-size: 36px;
  font-weight: bold;
  color: #222;
  line-height: 1.4;
  margin-bottom: 20px;
}

.survey-img-card {
  border: 1px solid #eee;
  padding: 10px;
  width: 300px;
}

.survey-img {
  width: 100%;
  height: auto;
  margin-bottom: 10px;
}

.img-card-info {
  margin-bottom: 10px;
}

.trip-name {
  font-weight: 500;
  margin-bottom: 5px;
}

.supplier {
  font-size: 12px;
  color: #666;
}

.change-activity {
  font-size: 12px;
  color: #409eff;
  text-decoration: none;
}

/* 右侧样式 */
.survey-right {
  flex: 2;
}

.form-item {
  margin-bottom: 25px;
}

.form-label {
  display: block;
  font-size: 16px;
  font-weight: 500;
  margin-bottom: 10px;
  color: #333;
}

.rating-group {
  display: flex;
  gap: 10px;
}

.el-radio {
  margin-right: 15px;
}

.review-textarea {
  width: 100%;
}

.char-count {
  text-align: right;
  font-size: 12px;
  color: #999;
  margin-top: 5px;
}

.tip-icon {
  margin-left: 5px;
  cursor: pointer;
}
</style>