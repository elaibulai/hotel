<script setup>
import { addResApi } from '@/api/res'
import { getRoomApi, updateRoomApi } from '@/api/room'
import { getTypeByIdApi } from '@/api/type'
import { ref,watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/stores/modules/user'
const userStore = useUserStore()
const id = useRoute().query.id
const router = useRouter()
const detail = ref({
  typeName: '',
  typeImg:''
})
const getData = async () => {
  const res = await getTypeByIdApi(id)
  detail.value = res.data.data
}
getData()

// 响应式数据
const formModel = ref({
  resName: userStore.userInfo.loginName,
  resNum: '',
  resIdcard: '',
  resTel: '',
  resPretime: '',
  resQuittime: '',
  resSta: '待入住',
})
const countryCode = ref('+86')
const arriveTime = ref('20:30')
const agree = ref(false)
const score = ref(4.8)
const dateRange = ref([])
const nightCount = ref('1晚')
const roomCount = ref('1')
const money = ref()
const roomId=ref('')
//提交订单
const submit = async () => {
  if (!agree.value) {
    ElMessage.error('请同意预订条款和个人信息授权协议')
    return
  }
  //调用新增订单接口
  //分配房间
  const res = await getRoomApi(1, 100, { roomType: detail.value.typeName })
  for (let i = 0;i<res.data.data.records.length;i++){
    if(res.data.data.records[i].roomSta==='可预订'){
      roomId.value=res.data.data.records[i].id
      formModel.value.resNum=res.data.data.records[i].roomNum
      break
    }
  }
  if(formModel.value.resNum===''){
    ElMessage.error('房间已被预订')
    return
  }
  formModel.value.resPay=+money.value
  await addResApi(formModel.value)
  await updateRoomApi({
    id:roomId.value,
    roomSta: '已预订'
  },detail.value.typeName)
  router.push(`/pay?money=${+money.value}`)
}
//监听日期变化
watch(dateRange, (newVal, oldVal) => {
  if (newVal.length === 2) {
    
    nightCount.value = +newVal[1].slice(8,10)-+newVal[0].slice(8,10)+'晚'
    formModel.value.resPretime=newVal[0]
    formModel.value.resQuittime = newVal[1]
    money.value =  (+newVal[1].slice(8,10)-+newVal[0].slice(8,10))* detail.value.typePrice
  }
})
</script>
<template>
  <div class="booking-container">
    <!-- 左侧表单区域 -->
    <div class="left-section">
      <!-- 住客资料 -->
      <div class="form-card">
        <h3 class="card-title">住客资料</h3>
        <p class="card-desc">住客姓名必须与登记入住时使用的有效证件完全一致。①</p>
        <el-form label-width="80px">
          <el-form-item label="住客姓名">
            <el-input :disabled="true" :value="formModel.resName" placeholder="每间只填1人" />
            <el-button type="text" class="add-guest-btn">新增住客（可选）</el-button>
          </el-form-item>
          <el-form-item label="身份证号">
            <el-input v-model="formModel.resIdcard" placeholder="身份证号" />
          </el-form-item>
          <el-form-item label="电话号码">
            <el-select v-model="countryCode" class="code-select">
              <el-option label="+86" value="+86" />
            </el-select>
            <el-input v-model="formModel.resTel" placeholder="请输入手机号" class="phone-input"/>
          </el-form-item>
        </el-form>
      </div>

      <!-- 入住需求 -->
      <div class="form-card mt-20">
        <h3 class="card-title">入住需求</h3>
        <el-form label-width="80px">
          <el-form-item label="到达时间">
            <el-select v-model="arriveTime" placeholder="请选择">
              <el-option label="20:30" value="20:30" />
            </el-select>
            <p class="desc-text">房间整晚保留</p>
          </el-form-item>
        </el-form>

        <div class="special-request">
          <h4>特别要求（选填）</h4>
          <p class="request-desc">我们会将您的需求转达给酒店，但无法确保一定能够满足。</p>
          <el-input type="textarea" placeholder="其他要求" class="mt-10" />
        </div>
      </div>

      <!-- 发票信息 -->
      <div class="form-card mt-20">
        <h3 class="card-title">发票信息</h3>
        <p class="desc-text">下单后在订单页开发票，发票由携程国际旅行社或其分公司开具（可开普票，专票）</p>
      </div>

      <!-- 协议与按钮 -->
      <div class="agreement mt-10">
        <el-checkbox v-model="agree">预订条款，个人信息授权协议，前往下一步即代表已阅读并同意上述条件</el-checkbox>
      </div>
      <el-button @click="submit" type="primary" class="submit-btn mt-10">最后一步</el-button>

      <!-- 底部信息 -->
      <div class="footer-info mt-20">
        <p>©携程旅行 您的授权已保障</p>
        <p>上 海徐家汇中心城际酒店</p>
      </div>
    </div>

    <!-- 右侧信息区域 -->
    <div class="right-section">
      <!-- 酒店信息 -->
      <div class="hotel-card">
        <div class="hotel-header">
          <el-image class="hotel-img" :src="detail.typeImg" fit="cover" />
          <div class="hotel-info">
            <h3>{{ detail.typeName }}</h3>
            <div class="rating">
              <el-rate v-model="score" disabled show-score score-template="{value}" />
              <span class="review-count">超棒 3166条点评</span>
            </div>
          </div>
        </div>
        <div class="hotel-desc">
          <p> Wi-Fi免费, 禁烟, 有窗.</p>
          <p>25-28平方米, 7-10楼</p>
          <p class="gift">送你1份 详情</p>
          <p class="unrefundable">不可取消</p>
        </div>
      </div>

      <!-- 日期选择 -->
      <div class="date-card mt-20">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="——"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          value-format="YYYY年MM月DD日(ddd)"
          class="date-picker"
        />
        <div class="date-info">
          <el-select v-model="nightCount" placeholder="晚数">
          </el-select>
          <el-select v-model="roomCount" placeholder="房间数" class="ml-10">
            <el-option label="1间" value="1" />
          </el-select>
        </div>
      </div>

      <!-- 价格详情 -->
      <div class="price-card mt-20">
        <h4 class="price-title">价格详情</h4>
        <div class="price-item">
          <span>1间 × {{ nightCount }}</span>
          <span>¥{{ +(nightCount.slice(0,-1))*detail.typePrice }}</span>
        </div>
        <div class="price-item">
          <span>{{ dateRange[1] }}</span>
          <span>¥{{ +(nightCount.slice(0,-1))*detail.typePrice }}</span>
        </div>
        <div class="price-item">
          <span>{{ dateRange[0] }}</span>
          <span></span>
        </div>
        <div class="total-price">
          <span>在线支付</span>
          <span class="total-amount">¥{{ +(nightCount.slice(0,-1))*detail.typePrice }}</span>
        </div>
      </div>

      <!-- 取消政策 -->
      <div class="policy-card mt-20">
        <h4 class="policy-title">取消政策</h4>
        <p class="policy-content">不可取消</p>
        <p class="policy-desc">订单预订成功后不可取消。若未入住将收取¥790.28 (组优惠后,积分)以便酒店后续房价销售。订单请等动或房型协商确认后,请以确认后的支付价为准。都请或p修改成功后,如订单不确认将全额退还至您的付款账户。</p>
        <p class="policy-desc">预订服务由上海携程国际旅行社有限公司及其分公司提供, 住客发票由酒店提供。</p>
      </div>

      <!-- 订房必读 -->
      <div class="notice-card mt-20">
        <h4 class="notice-title">订房必读 <el-button type="text" class="more-btn">展开更多</el-button></h4>
        <ul class="notice-list">
          <li>入住时间: 14:00-次日02:00, 退房时间: 12:00以前, 请注意您的抵店和退房时间</li>
        </ul>
      </div>
    </div>
  </div>
</template>



<style scoped>
.booking-container {
  display: flex;
  gap: 20px;
  padding:90px 20px;
  max-width: 1200px;
  margin: 0 auto;
}
.left-section {
  flex: 1;
}
.right-section {
  flex: 1;
  max-width: 400px;
}
.form-card {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}
.card-title {
  font-size: 16px;
  font-weight: 700;
  margin-bottom: 10px;
}
.card-desc, .desc-text {
  font-size: 12px;
  color: #666;
  margin-bottom: 15px;
}
.add-guest-btn {
  margin-left: 10px;
  color: #409EFF;
}
.code-select {
  width: 80px;
  margin-right: 10px;
}
.phone-input {
  width: calc(100% - 90px);
}
.mt-10 {
  margin-top: 10px;
}
.mt-20 {
  margin-top: 20px;
}
.special-request {
  margin-top: 20px;
}
.expand-btn {
  color: #409EFF;
  padding: 0;
}
.agreement {
  font-size: 12px;
}
.submit-btn {
  width: 100%;
  padding: 12px 0;
  font-size: 16px;
}
.footer-info {
  font-size: 12px;
  color: #666;
}

/* 右侧样式 */
.hotel-card {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}
.hotel-header {
  display: flex;
  align-items: center;
  gap: 10px;
}
.hotel-img {
  width: 80px;
  height: 80px;
  border-radius: 4px;
}
.rating {
  display: flex;
  align-items: center;
  gap: 5px;
  margin-top: 5px;
}
.review-count {
  font-size: 12px;
  color: #666;
}
.hotel-desc {
  margin-top: 10px;
  font-size: 13px;
  line-height: 1.6;
}
.gift {
  color: #FF4500;
}
.unrefundable {
  color: #F56C6C;
}
.date-picker {
  width: 100%;
}
.date-info {
  margin-top: 10px;
  display: flex;
  align-items: center;
}
.price-card {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}
.price-title {
  font-weight: 700;
  margin-bottom: 15px;
}
.price-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
  font-size: 13px;
}
.total-price {
  margin-top: 15px;
  padding-top: 15px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: space-between;
  font-weight: 700;
  font-size: 16px;
}
.total-amount {
  color: #F56C6C;
}
.policy-card, .notice-card {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}
.policy-title, .notice-title {
  font-weight: 700;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.policy-content {
  color: #F56C6C;
  margin: 10px 0;
}
.policy-desc, .notice-list {
  font-size: 13px;
  color: #666;
  line-height: 1.6;
}
.notice-list {
  margin-top: 10px;
  padding-left: 20px;
}
</style>