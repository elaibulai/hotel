<template>
  <div class="alipay-checkout">
    <!-- 顶部导航栏 -->
    <el-header class="header">
      <div class="header-content">
        <img src="https://t.alipayobjects.com/images/T1HHFgXXVeXXXXXXXX.png" alt="支付宝" class="alipay-logo" />
        <span class="title">支付宝收银台</span>
      </div>
    </el-header>

    <!-- 主体内容 -->
    <el-main class="main">
      <div class="checkout-card">
        <!-- 订单信息区域 -->
        <div class="order-info">
          <div class="order-title">
            <el-icon><Ticket /></el-icon>
            <span>订单信息</span>
          </div>
          <div class="order-detail">
            <div class="detail-item">
              <label>商户名称：</label>
              <span>示例商户</span>
            </div>
            <div class="detail-item">
              <label>订单编号：</label>
              <span>20251206161937890123</span>
            </div>
            <div class="detail-item">
              <label>创建时间：</label>
              <span>2025-12-06 16:19:37</span>
            </div>
          </div>
        </div>

        <!-- 金额区域 -->
        <div class="amount-area">
          <div class="amount-label">付款金额</div>
          <div class="amount-value">¥ {{ route.query.money }}</div>
        </div>

        <!-- 支付方式选择 -->
        <div class="pay-method">
          <div class="method-title">
            <el-icon><Wallet /></el-icon>
            <span>选择支付方式</span>
          </div>
          <div class="method-list">
            <el-radio-group v-model="selectedMethod">
              <el-radio label="balance" class="method-item">
                <img src="https://gw.alipayobjects.com/zos/rmsportal/XuVpGqBFxXplzvLjJBZB.svg" alt="余额支付" class="method-icon" />
                <div class="method-desc">
                  <div class="method-name">支付宝余额</div>
                  <div class="method-tip">剩余：¥ 0.00</div>
                </div>
              </el-radio>
              <el-radio label="card" class="method-item">
                <img src="https://gw.alipayobjects.com/zos/rmsportal/JFIptHjqQZuRvXXYrHBI.svg" alt="银行卡支付" class="method-icon" />
                <div class="method-desc">
                  <div class="method-name">银行卡支付</div>
                  <div class="method-tip">支持储蓄卡/信用卡</div>
                </div>
              </el-radio>
              <el-radio label="credit" class="method-item">
                <img src="https://gw.alipayobjects.com/zos/rmsportal/tyMAYvTdjRnhpRUDpJgE.svg" alt="花呗支付" class="method-icon" />
                <div class="method-desc">
                  <div class="method-name">花呗支付</div>
                  <div class="method-tip">本月需还：¥ 0.00</div>
                </div>
              </el-radio>
            </el-radio-group>
          </div>
        </div>

        <!-- 付款按钮 -->
        <div class="pay-btn-area">
          <el-button @click="paySuccess" type="primary" size="large" class="pay-btn">
            确认付款
          </el-button>
        </div>
      </div>

      <!-- 安全提示 -->
      <div class="safety-tip">
        <!-- <el-icon><Shield /></el-icon> -->
        <span>支付宝安全支付 保障你的资金安全</span>
      </div>
    </el-main>

    <!-- 底部版权 -->
    <el-footer class="footer">
      <div class="footer-content">
        <span>© 2025 支付宝 (杭州) 信息技术有限公司</span>
      </div>
    </el-footer>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { 
  Ticket, Wallet, 
} from '@element-plus/icons-vue'
import { useRoute ,useRouter } from 'vue-router'
const router = useRouter()
const route = useRoute()
// 选中的支付方式
const selectedMethod = ref('balance')
const paySuccess = () => {
  ElMessage.success('支付成功')
  router.push('/')
}
</script>

<style scoped>
/* 全局布局样式 */
.alipay-checkout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  background-color: #f5f5f5;
}

/* 头部样式 */
.header {
  background-color: #fff;
  border-bottom: 1px solid #e5e5e5;
  padding: 0 20px;
}

.header-content {
  display: flex;
  align-items: center;
  height: 60px;
}

.alipay-logo {
  width: 100px;
  height: 30px;
  margin-right: 10px;
}

.title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

/* 主体内容 */
.main {
  flex: 1;
  padding: 30px 0;
  max-width: 600px;
  margin: 0 auto;
  width: 100%;
}

.checkout-card {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
  padding: 30px;
  margin-bottom: 20px;
}

/* 订单信息 */
.order-info {
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #f0f0f0;
}

.order-title {
  display: flex;
  align-items: center;
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 15px;
}

.order-title :deep(.el-icon) {
  margin-right: 8px;
  color: #1677ff;
}

.order-detail {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.detail-item {
  display: flex;
  font-size: 14px;
  color: #666;
}

.detail-item label {
  width: 80px;
  color: #999;
}

/* 金额区域 */
.amount-area {
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #f0f0f0;
}

.amount-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
}

.amount-value {
  font-size: 36px;
  font-weight: 700;
  color: #ff4d4f;
}

/* 支付方式 */
.pay-method {
  margin-bottom: 30px;
}

.method-title {
  display: flex;
  align-items: center;
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 15px;
}

.method-title :deep(.el-icon) {
  margin-right: 8px;
  color: #1677ff;
}

.method-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.method-item {
  display: flex;
  align-items: center;
  padding: 15px;
  border: 1px solid #e5e5e5;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.2s;
}

.method-item:hover {
  border-color: #1677ff;
}

.method-item :deep(.el-radio__input) {
  margin-right: 15px;
}

.method-icon {
  width: 40px;
  height: 40px;
  margin-right: 15px;
}

.method-desc {
  display: flex;
  flex-direction: column;
}

.method-name {
  font-size: 15px;
  color: #333;
  margin-bottom: 4px;
}

.method-tip {
  font-size: 12px;
  color: #999;
}

/* 付款按钮 */
.pay-btn-area {
  text-align: center;
}

.pay-btn {
  width: 100%;
  height: 50px;
  font-size: 18px;
  background-color: #ff4d4f;
  border-color: #ff4d4f;
}

.pay-btn:hover {
  background-color: #ff7875;
  border-color: #ff7875;
}

/* 安全提示 */
.safety-tip {
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  color: #999;
}

.safety-tip :deep(.el-icon) {
  margin-right: 6px;
  color: #52c41a;
}

/* 底部样式 */
.footer {
  background-color: #fff;
  padding: 20px 0;
  border-top: 1px solid #e5e5e5;
}

.footer-content {
  text-align: center;
  font-size: 12px;
  color: #999;
}

/* 响应式适配 */
@media (max-width: 768px) {
  .main {
    padding: 15px;
  }
  .checkout-card {
    padding: 20px;
  }
  .amount-value {
    font-size: 28px;
  }
}
</style>