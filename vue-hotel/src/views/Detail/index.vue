<script setup>
import { getTypeByIdApi } from '@/api/type';
import { ref } from 'vue';
import { useRoute } from 'vue-router';
import { useRouter } from 'vue-router'
import { User } from '@element-plus/icons-vue'
import { getCommentApi } from '@/api/comment';
const router=useRouter()
const data = ref({
  typeName:'',
  typePeople:'',
  typePrice:'',
  typeImg:''
})
const commentList = ref([])
const route = useRoute()
const getData =async () => {
  const res = await getTypeByIdApi(route.query.id)
  data.value = res.data.data
  getComment()
}
getData()

// 激活的标签页
const activeTab = ref('0');
//获取评论
const getComment = async () => {
  console.log(data.value);
  
  const res = await getCommentApi(1,10,{commentType:data.value.typeName})
  commentList.value=res.data.data.records
}
</script>

<template>
  <div class="room-detail-container">
    <!-- 主体内容 -->
    <div class="main-content">
      <!-- 客房图片 -->
      <div class="room-img">
        <img :src="data.typeImg" alt="客房B">
      </div>

      <!-- 客房信息 -->
      <div class="room-info">
        <h2 class="room-title">{{ data.typeName }}</h2>
        <el-descriptions class="info-list" border>
          <el-descriptions-item label="客房类型">{{ data.typeName }}</el-descriptions-item>
          <el-descriptions-item label="可住人数">{{ data.typePeople }}</el-descriptions-item>
          <el-descriptions-item label="客房价格">{{ data.typePrice }}</el-descriptions-item>
          <el-descriptions-item label="客房状态">可预订</el-descriptions-item>
          <el-descriptions-item label="酒店名称">酒店</el-descriptions-item>
          <el-descriptions-item label="类别">豪华酒店</el-descriptions-item>
          <el-descriptions-item label="量级">四星</el-descriptions-item>
          <el-descriptions-item label="酒店地址">酒店地址</el-descriptions-item>
          <el-descriptions-item label="咨询电话">020-89819992</el-descriptions-item>
        </el-descriptions>
        <el-button @click="router.push('/order?id='+route.query.id)" type="primary" class="book-btn" style="background-color: #ff0000; border-color: #ff0000;">
          客房预订
        </el-button>
      </div>
    </div>

    <!-- 标签页（介绍+评论） -->
    <el-tabs class="tab-container" v-model="activeTab">
      <el-tab-pane label="客房介绍">
        <div class="tab-content">{{ data.typeRemark }}</div>
      </el-tab-pane>
      <el-tab-pane label="评论">

  <div class="review-card" v-for="item in commentList" :key="item.id">
    <!-- 头部信息 -->
    <div class="review-header">
      <div style="display: flex; align-items: center;">
          <div class="user-info">
            <span class="username">{{ item.commentName }}</span>
            <el-icon class="heart-icon"><User/></el-icon>
          </div>
          <!-- 星级评分 -->
          <div class="rating">
            <el-rate
              v-model="item.commentRating"
              :max="5"
              disabled
              :icon="fullStar"
              :void-icon="emptyStar"
              size="16px"
              style="margin-left: 28px;"
            />
          </div>
      </div>


      <span class="date">{{ item.commentTime }}</span>
    </div>

    <!-- 评价内容 -->
    <div class="review-content">
      {{ item.commentContent }}
    </div>
  </div>

      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<style scoped>
.room-detail-container {
  max-width: 1000px;
  margin: 20px auto;
  padding: 100px 20px;
  font-family: "Microsoft Yahei", sans-serif;
}

/* 头部导航栏 */
.header-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
.collect-btn {
  color: #ff0000;
}
.collect-btn .el-icon {
  margin-right: 4px;
}

/* 主体内容 */
.main-content {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}
.room-img img {
  width: 400px;
  height: 300px;
  object-fit: cover;
  border-radius: 4px;
}
.room-info {
  flex: 1;
}
.room-title {
  font-size: 22px;
  margin-bottom: 16px;
  color: #333;
}
.info-list {
  margin-bottom: 20px;
}
.el-descriptions__label {
  background-color: #f5f5f5;
  font-weight: 500;
}
.book-btn {
  width: 120px;
}

/* 标签页 */
.tab-container {
  border-top: 1px solid #eee;
  padding-top: 16px;
}
.tab-content {
  padding: 16px;
  color: #666;
  line-height: 1.6;
}
.review-card {
  width: 95%;
  padding: 15px;
  font-family: "微软雅黑", sans-serif;
  border: 1px solid #eee;
  border-radius: 4px;
}

/* 头部样式 */
.review-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 10px;
}
.user-info {
  display: flex;
  align-items: center;
  gap: 5px;
}
.username {
  font-weight: 500;
}
.heart-icon {
  color: #ff4d4f;
}
.rating {
  color: #FFCC33;
}
.date {
  font-size: 12px;
  color: #999;
}

/* 内容样式 */
.review-content {
  line-height: 1.6;
  color: #333;
  margin-bottom: 15px;
}

/* 图片区域 */
.review-imgs {
  display: flex;
  gap: 10px;
  margin-bottom: 10px;
}
.img-item {
  width: 180px;
}
.el-image {
  width: 100%;
  height: 120px;
  border-radius: 4px;
}
.img-label {
  display: block;
  font-size: 12px;
  color: #666;
  margin-top: 5px;
}

/* 底部样式 */
.review-footer {
  text-align: right;
}
.reply-link {
  font-size: 12px;
  color: #409eff;
  text-decoration: none;
}
</style>