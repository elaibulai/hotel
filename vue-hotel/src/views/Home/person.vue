<script setup>
import { 
  House, User, Ticket, Wallet, Setting, Search 
} from '@element-plus/icons-vue'
import { ref } from 'vue'
import { useUserStore } from "@/stores/modules/user";
import { getUser, updateUser } from '@/api/sysUser';
import { useRouter } from 'vue-router';
import { uploadFile } from '@/api/file'
import { editResApi, getResApi } from '@/api/res'
import { getRoomApi } from '@/api/room';
import { getTypeApi } from '@/api/type';
const total = ref()
const pageNum = ref(1)
const pageSize=ref(10)
const userStore = useUserStore()
const router = useRouter()
const dialogVisible = ref(false)
const imageUrl = ref()
// 激活的功能模块
const activeFunc = ref(1)

// 分页数据
const handleSizeChange = (val) => { pageSize.value = val }
const handleCurrentChange = (val) => { currentPage.value = val }

// 个人信息
const userInfo = ref({
  loginName: "",
  email: "",
  avator: "",
  tel: '',
  password: ""
})
const formModel = ref({
  loginName: "",
  email: "",
  avator: "",
  tel: '',
  password: ""
})
const loginName = userStore.userInfo.loginName
const getInfo = async () => {
  const res = await getUser(1, 1, { loginName })
  userInfo.value = res.data.data.records[0]
  formModel.value = res.data.data.records[0]
  imageUrl.value = formModel.value.avator
  delete formModel.value.createTime
  delete formModel.value.updateTime
}
getInfo()

const couponCount = ref(3)
const pointCount = ref(1580)

// 订单数据
const orderList = ref([
  {
   resNum:'',
   resIdcard:'',
   resPay:'',
   resPretime:'',
   resQuittime:'',
   resSta:'',
  }
])
//获取订单数据
const isData=ref(false)
const getOrderList = async () => {
  const res = await getResApi(pageNum.value, pageSize.value, { resName: loginName })
  total.value=res.data.data.total
  orderList.value = res.data.data.records
  orderList.value.forEach(item => {
    item.statusClass = item.resSta === ('待入住'||'已入住') ? 'status-pending' : item.resSta === '已完成' ? 'status-success' : 'status-cancel'
  })
  for(let i=0;i<orderList.value.length;i++){
    const roomRes = await getRoomApi(1, 10, {roomNum: orderList.value[i].resNum })
    orderList.value[i].type = roomRes.data.data.records[0].roomType
    const imgRes = await getTypeApi(1, 10, { typeName: orderList.value[i].type })  
    orderList.value[i].img = imgRes.data.data.records[0].typeImg
    
  }
  isData.value=true
}
getOrderList()

// 钱包数据
const walletBalance = ref("128.00")
const voucherCount = ref(1)

// 设置数据
const notifyStatus = ref(true)

// 功能导航列表
const funcList = ref([
  { id: 1, name: "我的订单", icon: Ticket },
  { id: 2, name: "我的钱包", icon: Wallet },
  { id: 4, name: "个人信息", icon: User }
])

// 退出登录
const logout = () => {
  userStore.removeUserInfo()
  router.push('/login')
}
// 更改个人信息
const changeInfo = () => {
  dialogVisible.value = true
}
const fileImg=ref()
// 上传头像
const uploadImg = (file) => {
  imageUrl.value = URL.createObjectURL(file.raw)
  fileImg.value=file.raw
}
// 提交更改
const submitChange = async () => {
  if (fileImg.value) {
    const res = await uploadFile('img', fileImg.value)
    formModel.value.avator = 'http://127.0.0.1:8080' + res.data.data.url
  }
  const res = await updateUser(formModel.value)
  console.log(res);
  
  ElMessage({
    message: '更改成功',
    type: 'success',
  })
  dialogVisible.value = false
  getInfo()
}
// 取消订单
const cancelOrder = async (id) => {
  await editResApi({
    id: id,
    resSta: '已取消'
  })
  ElMessage({
    message: '取消成功',
    type: 'success',
  })
  getOrderList()
}
//评价订单
const commentOrder = (item) => {
  router.push('/comment?item='+JSON.stringify(item))
}
const changePage = () => {
  getOrderList()
}
</script>
<template>
  <div class="personal-center">
    <!-- 个人信息头部 -->
    <div class="user-header">
      <div class="user-avatar-wrap">
        <el-avatar size="large" :src="userInfo.avator" class="user-avatar">
          <User />
        </el-avatar>
        <div class="user-name">{{ userInfo.loginName }}</div>
        <el-tag type="success" class="user-level">黄金会员</el-tag>
      </div>
      <div class="user-stats">
        <div class="stat-item">
          <div class="stat-value">{{ couponCount }}</div>
          <div class="stat-label">可用优惠券</div>
        </div>
        <div class="stat-item">
          <div class="stat-value">{{ pointCount }}</div>
          <div class="stat-label">会员积分</div>
        </div>
      </div>
    </div>

    <!-- 功能导航栏 -->
    <div class="func-nav">
      <div 
        class="func-item" 
        v-for="item in funcList" 
        :key="item.id"
        @click="activeFunc = item.id"
      >
        <el-icon class="func-icon" :style="{color: activeFunc === item.id ? '#e53935' : '#666'}">
          <component :is="item.icon" />
        </el-icon>
        <div class="func-text" :class="{active: activeFunc === item.id}">{{ item.name }}</div>
      </div>
    </div>

    <!-- 内容区域 -->
    <div class="content-wrap">
      <!-- 我的订单 -->
      <div v-if="activeFunc === 1&&isData" class="content-card">
        <div class="content-header">
          <h3 class="content-title">我的订单</h3>
        </div>
        <div class="order-list">
          <div class="order-item" v-for="item in orderList" :key="item.id">
            <div class="order-img">
              <img :src="item.img" alt="订单酒店">
            </div>
            <div class="order-info">
              <div class="order-name">{{ item.type }}</div>
              <div class="order-date">{{ item.resPretime.slice(0, 10)+' '}}至{{' '+item.resQuittime.slice(0,10) }}</div>
              <div class="order-price">实付: ¥{{ item.resPay }}</div>
            </div>
            <div class="order-status" :class="item.statusClass">
              {{ item.resSta }}
            </div>
            <div class="order-op">
              <el-button @click="cancelOrder(item.id)" type="text" class="op-btn" v-if="item.resSta === '待入住'">取消订单</el-button>
              <el-button @click="commentOrder(item)" v-if="item.resSta === '已完成'" type="text" class="op-btn">去评价</el-button>  
            </div>
          </div>
        </div>
        <el-pagination 
          :page-size="pageSize"
           v-model:current-page="pageNum"
           @current-change="changePage"
          layout="prev, pager, next"
          :total="total"
          class="order-pagination"
        />
      </div>

      <!-- 我的钱包 -->
      <div v-if="activeFunc === 2" class="content-card">
        <div class="content-header">
          <h3 class="content-title">我的钱包</h3>
        </div>
        <div class="wallet-content">
          <div class="balance-card">
            <div class="balance-header">
              <div class="balance-label">账户余额</div>
              <el-button type="text" class="recharge-btn">充值</el-button>
            </div>
            <div class="balance-amount">¥{{ walletBalance }}</div>
          </div>
          <div class="wallet-grid">
            <div class="wallet-item">
              <el-icon class="wallet-icon"><Coupon /></el-icon>
              <div class="wallet-info">
                <div class="wallet-value">{{ couponCount }}</div>
                <div class="wallet-label">可用优惠券</div>
              </div>
            </div>
            <div class="wallet-item">
              <el-icon class="wallet-icon"><Gift /></el-icon>
              <div class="wallet-info">
                <div class="wallet-value">{{ pointCount }}</div>
                <div class="wallet-label">会员积分</div>
              </div>
            </div>
            <div class="wallet-item">
              <el-icon class="wallet-icon"><Ticket /></el-icon>
              <div class="wallet-info">
                <div class="wallet-value">{{ voucherCount }}</div>
                <div class="wallet-label">可用代金券</div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 个人信息 -->
      <div v-if="activeFunc === 4" class="content-card">
        <div class="content-header">
          <h3 class="content-title">个人信息</h3>
        </div>
        <div class="info-content">
          <div class="avatar-section">
          <el-button @click="changeInfo" type="primary" plain class="upload-btn">更改信息</el-button>
          </div>
          <el-form :model="userInfo" label-width="120px" class="info-form">
            <el-form-item label="用户名">
              <el-input :value="userInfo.loginName" readonly />

            </el-form-item>
            <el-form-item label="联系邮箱">
              <el-input :value="userInfo.email" readonly />

            </el-form-item>
                      <el-form-item label="登录密码">
            <el-input placeholder="******" readonly />

          </el-form-item>
          <el-form-item label="绑定手机">
            <el-input :value="userInfo.tel" readonly />
           
          </el-form-item>
          <el-form-item label="消息通知">
            <el-switch v-model="notifyStatus" />
          </el-form-item>
          <el-form-item label="退出登录">
            <el-button @click="logout" type="primary" plain class="edit-btn">退出登录</el-button>
          </el-form-item>
          </el-form>
        </div>
      </div>
    </div>
  </div>
  <!--  更改个人信息弹窗 -->
   <el-dialog
    v-model="dialogVisible"
    title="更改个人信息"
    width="500"
  >
              <el-form :model="formModel" label-width="120px" class="info-form">
            <el-form-item label="头像">
                 <el-upload
                 class="avatar-uploader"
                  :on-change="uploadImg"
                 :auto-upload='false'
                 :show-file-list="false"
                >
                <el-avatar v-if="imageUrl" size="large" :src="imageUrl" class="info-avatar">
                </el-avatar>
                <el-avatar v-else size="large" class="info-avatar">
                  <User />
                </el-avatar>
               </el-upload>

            </el-form-item>
            <el-form-item label="用户名">
              <el-input v-model="formModel.loginName" />

            </el-form-item>
            <el-form-item label="联系邮箱">
              <el-input v-model="formModel.email" />

            </el-form-item>
           <el-form-item label="登录密码">
            <el-input v-model="formModel.password" placeholder="******" />

          </el-form-item>
          <el-form-item label="绑定手机">
            <el-input v-model="formModel.tel"/>
          </el-form-item>
          </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitChange">
          确认
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>



<style scoped>
/* 全局样式 */
.personal-center {
  max-width: 1200px;
  margin: 0 auto;
  font-family: "Microsoft YaHei", sans-serif;
  color: #333;
  background-color: #f9f9f9;
  padding-top: 80px;
  padding-bottom:30px;
}

/* 顶部导航栏 */
.nav-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 20px;
  background-color: #fff;
  border-bottom: 1px solid #eee;
  box-shadow: 0 2px 4px rgba(0,0,0,0.05);
}
.logo-wrap {
  display: flex;
  align-items: center;
  gap: 8px;
}
.logo-icon {
  color: #e53935;
  font-size: 24px;
}
.logo-text {
  font-size: 20px;
  font-weight: bold;
  color: #333;
}
.nav-links {
  display: flex;
  gap: 25px;
}
.nav-links .active {
  color: #e53935;
  font-weight: 500;
  position: relative;
}
.nav-links .active::after {
  content: "";
  position: absolute;
  bottom: -8px;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: #e53935;
}

/* 个人信息头部 */
.user-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  background: linear-gradient(135deg, #fff 0%, #f8f8f8 100%);
  margin: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.08);
}
.user-avatar-wrap {
  display: flex;
  align-items: center;
  gap: 15px;
}
.user-avatar {
  width: 80px;
  height: 80px;
  border: 3px solid #fff;
  box-shadow: 0 2px 6px rgba(0,0,0,0.1);
}
.user-name {
  font-size: 18px;
  font-weight: bold;
}
.user-level {
  margin-left: 10px;
}
.user-stats {
  display: flex;
  gap: 30px;
}
.stat-item {
  text-align: center;
}
.stat-value {
  font-size: 20px;
  font-weight: bold;
  color: #e53935;
}
.stat-label {
  font-size: 14px;
  color: #666;
}

/* 功能导航栏 */
.func-nav {
  display: flex;
  justify-content: center;
  gap: 50px;
  padding: 10px 0;
  background-color: #fff;
  margin: 0 20px;
  border-radius: 8px;
  box-shadow: 0 2px 6px rgba(0,0,0,0.05);
}
.func-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 5px;
  padding: 10px;
  cursor: pointer;
  transition: all 0.3s;
}
.func-item:hover {
  transform: translateY(-2px);
}
.func-icon {
  font-size: 22px;
}
.func-text.active {
  color: #e53935;
  font-weight: 500;
}

/* 内容区域 */
.content-wrap {
  margin: 20px;
}
.content-card {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.08);
  overflow: hidden;
}
.content-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #f0f0f0;
}
.content-title {
  font-size: 18px;
  font-weight: bold;
  margin: 0;
}

/* 我的订单 */
.order-search {
  width: 200px;
}
.order-list {
  padding: 20px;
}
.order-item {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 15px 0;
  border-bottom: 1px dashed #f0f0f0;
  transition: all 0.3s;
}
.order-item:hover {
  background-color: #f9f9f9;
  padding-left: 5px;
}
.order-img img {
  width: 100px;
  height: 75px;
  object-fit: cover;
  border-radius: 4px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}
.order-info {
  flex: 1;
}
.order-name {
  font-weight: 500;
  margin-bottom: 8px;
}
.order-date, .order-price {
  font-size: 14px;
  color: #666;
  margin-bottom: 4px;
}
.order-price {
  color: #e53935;
  font-weight: 500;
}
.order-status {
  padding: 5px 10px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}
.status-pending {
  background-color: #fff3e0;
  color: #fb8c00;
}
.status-success {
  background-color: #e8f5e9;
  color: #43a047;
}
.status-cancel {
  background-color: #ffebee;
  color: #e53935;
}
.op-btn {
  color: #1e88e5;
  padding: 0;
  margin-bottom: 5px;
}
.order-pagination {
  padding: 20px;
  text-align: right;
}

/* 我的钱包 */
.wallet-content {
  padding: 20px;
  display: flex;
  flex-direction: column;
  gap: 20px;
}
.balance-card {
  padding: 20px;
  background: linear-gradient(135deg, #fff5f5 0%, #fff0f0 100%);
  border-radius: 8px;
}
.balance-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}
.balance-label {
  font-size: 16px;
  color: #666;
}
.recharge-btn {
  border-color: #e53935;
  color: #e53935;
}
.balance-amount {
  font-size: 32px;
  font-weight: bold;
  color: #e53935;
}
.wallet-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}
.wallet-item {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
  transition: all 0.3s;
}
.wallet-item:hover {
  transform: translateY(-2px);
  box-shadow: 0 2px 6px rgba(0,0,0,0.08);
}
.wallet-icon {
  font-size: 24px;
  color: #e53935;
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #fff0f0;
  border-radius: 50%;
}
.wallet-value {
  font-size: 20px;
  font-weight: bold;
}
.wallet-label {
  font-size: 14px;
  color: #666;
}

/* 账户设置 */
.setting-form {
  padding: 20px;
}
.setting-form el-form-item {
  margin-bottom: 20px;
}
.edit-btn {
  margin-left: 15px;
  border-color: #e53935;
  color: #e53935;
}

/* 个人信息 */
.info-content {
  padding: 20px;
}
.avatar-section {
  display: flex;
  align-items: center;
  gap: 20px;
  margin-bottom: 20px;
}
.info-avatar {
  width: 100px;
  height: 100px;
  border: 3px solid #f0f0f0;
  box-shadow: 0 2px 6px rgba(0,0,0,0.1);
}
.upload-btn {
  border-color: #e53935;
  color: #e53935;
}
.info-form {
  width: 100%;
}
.info-form el-form-item {
  margin-bottom: 20px;
}
</style>