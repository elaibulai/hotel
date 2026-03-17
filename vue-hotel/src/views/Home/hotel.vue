<template>
  <div class="hotel-detail-container">
    <!-- 酒店头部信息 -->
    <div class="hotel-header">
      <div class="hotel-title">
        <h1>新加坡史各士皇族酒店(Royal Plaza on Scotts)</h1>
        <div class="hotel-rating">
          <el-rate v-model="rating" disabled show-score score-template="★"></el-rate>
        </div>
        <p class="hotel-address">
          <el-icon><location /></el-icon>
          新加坡25 Scotts Rd, 228220
          <a href="#" class="map-link">显示地图</a>
        </p>
      </div>
    </div>

    <!-- 酒店图片轮播/网格 -->
    <div class="hotel-gallery">
      <div class="main-img">
        <img src="https://picsum.photos/id/1060/600/400" alt="酒店大堂">
      </div>
      <div class="sub-imgs">
        <img src="https://picsum.photos/id/1048/200/150" alt="酒店外观">
        <img src="https://picsum.photos/id/1040/200/150" alt="客房">
        <img src="https://picsum.photos/id/292/200/150" alt="餐饮">
        <img src="https://picsum.photos/id/225/200/150" alt="宴会厅">
        <img src="https://picsum.photos/id/42/200/150" alt="会议室">
        <div class="view-all-photos">
          <el-icon><picture /></el-icon>
          <p>查看所有88张照片</p>
        </div>
      </div>
    </div>

    <!-- 主体内容区域 -->
    <div class="main-content">
      <!-- 左侧内容：设施+简介 -->
      <div class="left-content">
        <!-- 酒店设施 -->
        <div class="hotel-facilities">
          <h2>酒店设施</h2>
          <div class="facilities-list">
            <div class="facility-item">
              <el-icon><user /></el-icon>
              <span>前台服务语言</span>
            </div>
            <div class="facility-item">
              <el-icon><dumbbell /></el-icon>
              <span>健身室</span>
            </div>
            <div class="facility-item">
              <el-icon><restaurant /></el-icon>
              <span>新加坡旋转木马自助餐</span>
            </div>
            <div class="facility-item">
              <el-icon><swimmer /></el-icon>
              <span>室外泳池 <span class="free-tag">免费</span></span>
            </div>
            <div class="facility-item">
              <el-icon><car /></el-icon>
              <span>私人停车场 <span class="free-tag">免费</span></span>
            </div>
            <div class="facility-item">
              <el-icon><wine-glass /></el-icon>
              <span>行政酒廊</span>
            </div>
            <div class="facility-item">
              <el-icon><phone /></el-icon>
              <span>叫车服务</span>
            </div>
            <div class="facility-item">
              <el-icon><coffee-cup /></el-icon>
              <span>咖啡厅</span>
            </div>
          </div>
          <a href="#" class="view-all-facilities">所有设施</a>
        </div>

        <!-- 酒店简介 -->
        <div class="hotel-intro">
          <h2>酒店简介</h2>
          <p class="intro-content">
            皇家广场酒店（Royal Plaza on Scotts）的客房宽敞明亮，均配有空调，并设有个人保险箱、平板电视和带椅子的办公桌。此外，客房还配备茶/咖啡冲泡设施，提供多种有机茶供选择。入住宾客可在房内享受无限次免费本地通话。独立浴室设有雨淋花洒、拖鞋和免费洗浴用品。Carousel 自助餐厅提供丰富的美食选择，包括14个美食档口，供应早餐、午餐和晚餐。此外，客房还提供客房送餐服务。入住Premier Rooms和Suites的宾客可专享皇家行政酒廊（Royal Club Lounge），该高雅空间提供迷人的城市景观，精心挑选的冷热饮品，以及全天候轻食点心。其他设施包括洗衣服务和停车场，酒店内还设有美发沙龙和祈祷室（Surau）。酒店地理位置优越，距离ION Orchard购物中心...
          </p>
          <a href="#" class="view-more">查看更多</a>
        </div>
      </div>

      <!-- 右侧内容：评分+附近 -->
      <div class="right-content">
        <!-- 评分模块 -->
        <div class="rating-card">
          <div class="score">
            <span class="score-num">4.5</span>
            <span class="score-text">很好</span>
          </div>
          <p class="review-desc">
            酒店就在市区，据说是文莱皇室家族的酒店，年代有些久远，但是房间服务以及早餐都保持得还不错。...
          </p>
          <a href="#" class="view-all-reviews">显示所有2,014条点评</a>
        </div>

        <!-- 附近模块 -->
        <div class="nearby-card">
          <h3>附近</h3>
          <ul class="nearby-list">
            <li>
              <el-icon><subway /></el-icon>
              <span>地铁: 乌节地铁站 (670米)</span>
            </li>
            <li>
              <el-icon><subway /></el-icon>
              <span>地铁: 乌节林荫道地铁站 (1.1千米)</span>
            </li>
            <li>
              <el-icon><plane /></el-icon>
              <span>机场: 实里达机场 (16.9千米)</span>
            </li>
            <li>
              <el-icon><plane /></el-icon>
              <span>机场: 新加坡樟宜机场T4航站楼 (23.5千米)</span>
            </li>
            <li>
              <el-icon><train /></el-icon>
              <span>火车站: 兀兰火车关卡 (18.9千米)</span>
            </li>
          </ul>
          <a href="#" class="view-on-map">在地图上查看</a>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';


// 酒店评分
const rating = ref(5);
</script>

<style scoped>
.hotel-detail-container {
  max-width: 1500px;
  margin: 0 auto;
  padding: 20px;
  font-family: "Microsoft Yahei", sans-serif;
}

/* 头部信息 */
.hotel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  margin-top: 100px;
}
.hotel-title h1 {
  font-size: 24px;
  margin: 0 0 8px 0;
}
.hotel-rating {
  margin-bottom: 8px;
}
.hotel-address {
  display: flex;
  align-items: center;
  font-size: 14px;
  color: #666;
}
.hotel-address .el-icon {
  margin-right: 4px;
}
.map-link {
  color: #1989fa;
  margin-left: 8px;
  text-decoration: none;
}
.select-room-btn {
  min-width: 120px;
}

/* 图片区域 */
.hotel-gallery {
  display: flex;
  gap: 8px;
  margin-bottom: 30px;
}
.main-img {
  flex: 3;
}
.main-img img {
  width: 100%;
  height: 400px;
  object-fit: cover;
  border-radius: 8px;
}
.sub-imgs {
  flex: 2;
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}
.sub-imgs img {
  width: calc(33.33% - 5px);
  height: 150px;
  object-fit: cover;
  border-radius: 8px;
}
.view-all-photos {
  width: calc(33.33% - 5px);
  height: 150px;
  background-color: #f5f5f5;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  text-align: center;
  font-size: 14px;
  color: #666;
}
.view-all-photos .el-icon {
  font-size: 24px;
  margin-bottom: 4px;
}

/* 主体内容 */
.main-content {
  display: flex;
  gap: 30px;
}
.left-content {
  flex: 2;
}
.right-content {
  flex: 1;
}

/* 酒店设施 */
.hotel-facilities {
  margin-bottom: 30px;
}
.hotel-facilities h2 {
  font-size: 20px;
  margin-bottom: 16px;
  color: #333;
}
.facilities-list {
  display: flex;
  flex-wrap: wrap;
  gap: 16px 24px;
  margin-bottom: 12px;
}
.facility-item {
  display: flex;
  align-items: center;
  font-size: 14px;
  color: #666;
}
.facility-item .el-icon {
  margin-right: 6px;
  font-size: 16px;
}
.free-tag {
  color: #4CAF50;
  font-size: 12px;
  margin-left: 4px;
}
.view-all-facilities {
  font-size: 14px;
  color: #1989fa;
  text-decoration: none;
}

/* 酒店简介 */
.hotel-intro h2 {
  font-size: 20px;
  margin-bottom: 16px;
  color: #333;
}
.intro-content {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  margin-bottom: 12px;
}
.view-more {
  font-size: 14px;
  color: #1989fa;
  text-decoration: none;
}

/* 右侧评分卡片 */
.rating-card {
  background-color: #f5fafe;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
}
.score {
  margin-bottom: 12px;
}
.score-num {
  font-size: 28px;
  font-weight: bold;
  color: #1989fa;
  margin-right: 8px;
}
.score-text {
  font-size: 18px;
  color: #333;
}
.review-desc {
  font-size: 14px;
  color: #666;
  margin-bottom: 12px;
  line-height: 1.5;
}
.view-all-reviews {
  font-size: 14px;
  color: #1989fa;
  text-decoration: none;
}

/* 附近卡片 */
.nearby-card {
  background-color: #fff;
  border: 1px solid #eee;
  border-radius: 8px;
  padding: 20px;
}
.nearby-card h3 {
  font-size: 18px;
  margin-bottom: 16px;
  color: #333;
}
.nearby-list {
  list-style: none;
  padding: 0;
  margin-bottom: 12px;
}
.nearby-list li {
  display: flex;
  align-items: center;
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
}
.nearby-list .el-icon {
  margin-right: 8px;
  font-size: 16px;
}
.view-on-map {
  font-size: 14px;
  color: #1989fa;
  text-decoration: none;
}
</style>