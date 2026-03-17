<template>
  <div class="container">

    <!-- 主体内容区域 -->
    <div class="main-content">
      <!-- 标题栏 -->
      <div class="content-header">
        <h2>客房列表</h2>
        <el-divider direction="horizontal"></el-divider>
      </div>
            <!-- 筛选模块 -->
  <div class="filter-container" style="display: flex; justify-content: space-between;"> 
              <el-pagination 
          :page-size="pageSize"
           v-model:current-page="pageNum"
           @current-change="changePage"
          layout="total,prev, pager, next"
          :total="total"
        />
    <!-- 筛选条件栏 -->
    <div class="filter-bar">
      <!-- 客房名称筛选 -->
      <el-form-item  class="filter-item">
      <el-select v-model="filterForm.roomPrice" placeholder="请选择客房价格" class="filter-input">
        <el-option label="所有价格" value="" />
        <el-option label="200以下" value="1" />
        <el-option label="200至400" value="2" />
        <el-option label="400至600" value="3" />
        <el-option label="600以上" value="4" />
      </el-select>
      </el-form-item>

      <!-- 客房类型筛选 -->
      <el-form-item  class="filter-item">
        <el-select
          v-model="filterForm.roomType"
          placeholder="请选择客房类型"
          class="filter-select"
        >
          <el-option label="所有类型" value="" />
          <el-option v-for="item in cardSearchList" :label="item.typeName" :value="item.typeName" />
        </el-select>
      </el-form-item>

      <!-- 搜索按钮 -->
      <el-form-item class="filter-item">
        <el-button @click="search" type="primary" class="search-btn">搜索</el-button>
      </el-form-item>
    </div>
  </div>
      <!-- 卡片列表 -->
      <div class="card-grid">
        <el-card 
          v-for="(card, index) in cardList" 
          :key="index" 
          class="content-card"
          shadow="hover"
        >
          <img 
            :src="card.typeImg" 
            alt="卡片图片" 
            class="card-img"
          >
          <div class="card-body">
            <h3 class="card-title">{{ card.typeName }}</h3>
            <p class="card-desc">{{ card.desc }}</p>
            <div class="card-footer">
              <span class="card-tag">{{ card.typePrice}}￥</span>
              <el-button @click="router.push(`/detail?id=${card.id}`)" type="text" class="card-btn">查看详情</el-button>
            </div>
          </div>
        </el-card>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { getTypeApi } from '@/api/type'
import { useRouter } from 'vue-router';
const router = useRouter()
// 分页数据
const total = ref()
const pageNum = ref(1)
const pageSize=ref(8)
// 筛选表单数据
const filterForm = ref({
  roomPrice: '',   // 客房价格
  roomType: ''  // 客房类型
});
// 卡片数据
const cardList = ref(
  {
    typeName: '',
    typePrice: '',
  }
);
const cardSearchList = ref([])
const getList =async () => {
  const res = await getTypeApi(pageNum.value, pageSize.value)
  total.value=res.data.data.total
  cardList.value = res.data.data.records
  cardSearchList.value = cardList.value.map(item => ({
    typeName: item.typeName,
    typePrice: item.typePrice,
    typeImg: item.typeImg,
    id: item.id,
  }))
}
getList()
//筛选
const search = () => {
  if (filterForm.value.roomPrice&&filterForm.value.roomType) {
    if(filterForm.value.roomPrice==='1'){
      cardList.value = cardSearchList.value.filter(item => item.typePrice <= 200 && item.typeName === filterForm.value.roomType)
      
    }
    if(filterForm.value.roomPrice==='2'){
      cardList.value = cardSearchList.value.filter(item => item.typePrice <= 400 && item.typePrice >= 200 && item.typeName === filterForm.value.roomType)
    }
    if(filterForm.value.roomPrice==='3'){
      cardList.value = cardSearchList.value.filter(item => item.typePrice <= 600 && item.typePrice >= 400 && item.typeName === filterForm.value.roomType)
    }
    if(filterForm.value.roomPrice==='4'){
      cardList.value = cardSearchList.value.filter(item => item.typePrice >= 600 && item.typeName === filterForm.value.roomType)
    }
  }
  if(filterForm.value.roomPrice === ''&&filterForm.value.roomType !== ''){
    cardList.value = cardSearchList.value.filter(item => item.typeName === filterForm.value.roomType)
  }
  if(filterForm.value.roomPrice !== ''&&filterForm.value.roomType === ''){
    if(filterForm.value.roomPrice==='1'){
      cardList.value = cardSearchList.value.filter(item => item.typePrice <= 200)
    }
    if(filterForm.value.roomPrice==='2'){
      cardList.value = cardSearchList.value.filter(item => item.typePrice <= 400 && item.typePrice >= 200)
    }
    if(filterForm.value.roomPrice==='3'){
      cardList.value = cardSearchList.value.filter(item => item.typePrice <= 600 && item.typePrice >= 400)
    }
    if(filterForm.value.roomPrice==='4'){
      cardList.value = cardSearchList.value.filter(item => item.typePrice >= 600)
    }
  }
  if(filterForm.value.roomPrice === ''&&filterForm.value.roomType === ''){
    cardList.value = cardSearchList.value
  }

}
// 分页
const changePage = () => {
  getList()
}
</script>

<style scoped>
.container {
  width: 100%;
  max-width: 1400px;
  margin: 0 auto;
  padding: 85px 20px;
}

.caption-title {
  font-size: 24px;
  margin-bottom: 10px;
  font-weight: 600;
}

.caption-desc {
  font-size: 16px;
  opacity: 0.9;
}

/* 主体内容样式 */
.main-content {
  margin-bottom: 60px;
}

.content-header {
  margin-bottom: 30px;
}

.content-header h2 {
  font-size: 28px;
  font-weight: 600;
  color: #1989fa;
  margin-bottom: 15px;
}

/* 卡片网格样式 */
.card-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 30px;
  margin-bottom: 60px;
}

.content-card {
  border-radius: 12px;
  overflow: hidden;
  transition: transform 0.3s ease;
}

.content-card:hover {
  transform: translateY(-5px);
}

.card-img {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.card-body {
  padding: 20px;
}

.card-title {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 10px;
  color: #333;
}

.card-desc {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  margin-bottom: 20px;
  display: -webkit-box;
  /* -webkit-line-clamp: 2; */
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-tag {
  font-size: 12px;
  padding: 4px 8px;
  background-color: #e8f4f8;
  color: #1989fa;
  border-radius: 12px;
}

.card-btn {
  color: #1989fa !important;
  padding: 0 !important;
}
.filter-container {
  background: #fff;
  padding: 16px;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  display: flex;
  justify-content: flex-end;
}

.filter-bar {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 16px;
}

.filter-item {
  margin-bottom: 0 !important;
}

/* 标签宽度统一 */
.el-form-item__label {
  min-width: 80px;
}

.filter-input,
.filter-select {
  width: 180px;
}

.search-btn {
  min-width: 80px;
}
</style>