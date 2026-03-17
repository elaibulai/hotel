<template>
  <div class="auth-page">
    <div class="auth-card">
      <h2 class="auth-title">用户登录</h2>
      
      <el-form class="auth-form" :model="formModel" :rules="rules" ref="form">
        <!-- 用户名输入框 -->
        <el-form-item prop="loginName">
          <el-input 
          v-model="formModel.loginName"
            placeholder="请输入用户名" 
            maxlength="11"
            class="auth-input"
            prefix-icon="el-icon-phone"
          />
        </el-form-item>
        <!-- 密码输入框 -->
        <el-form-item prop="password"> 
          <el-input 
          v-model="formModel.password"
            placeholder="请输入密码" 
            maxlength="11"
            class="auth-input"
            prefix-icon="el-icon-phone"
          />
        </el-form-item>
        
        <!-- 记住登录选项 -->
        <el-form-item class="remember-item">
          <el-checkbox label="记住登录状态" size="small" />
          <span class="forgot-password">忘记密码？</span>
        </el-form-item>
        
        <!-- 登录按钮 -->
        <el-form-item>
          <el-button 
          @click="login"
            type="primary" 
            class="auth-btn"
          >
            登录
          </el-button>
        </el-form-item>
        
        <!-- 注册跳转 -->
        <div class="auth-link">
          还没有账号？
          <a href="/regist" class="register-btn">立即注册</a>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { loginApi } from '@/api/auth'
import { useUserStore } from '@/stores'
import { ref } from 'vue'
import { useRouter } from 'vue-router'
const router=useRouter()
const userStore=useUserStore()
const form=ref()
const formModel = ref({
  loginName: '',
  password:''
})
const rules = ref({
  loginName: [
    { required: true, message: '用户名不能为空', trigger: 'blur' },
    {pattern:/^\S{2,9}$/,message: '用户名必须为2到9位字符', trigger: 'blur'}
  ],
  password: [
    { required: true, message: '密码不能为空', trigger: 'blur' },
    {pattern:/^[0-9a-zA-Z]{6,13}$/,message: '密码必须为6到13位数字或字母', trigger: 'blur'}
  ]
})
const login =async () => {
  await form.value.validate()
  const res=await loginApi(formModel.value.loginName,formModel.value.password)
  userStore.setUserInfo(res.data.data.token, res.data.data.user.loginName)
    ElMessage({
    message: '登录成功',
    type: 'success',
    })
  router.push('/')
}

</script>

<style scoped>
.auth-page {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #f5f7fa;
  padding: 20px;
  box-sizing: border-box;
}

.auth-card {
  width: 100%;
  max-width: 420px;
  background-color: #fff;
  border-radius: 12px;
  padding: 40px 30px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  box-sizing: border-box;
}

.auth-title {
  text-align: center;
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 35px;
  color: #1d2129;
}

.auth-form {
  width: 100%;
}

.auth-input {
  height: 46px;
  border-radius: 8px;
  font-size: 15px;
}

.el-input__prefix {
  color: #c9cdD4;
}

.code-btn {
  width: 100%;
  height: 46px;
  background-color: #f2f3f5;
  color: #909399;
  border: none;
  border-radius: 8px;
  font-size: 14px;
}

.remember-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 25px;
}

.forgot-password {
  font-size: 14px;
  color: #1677ff;
  cursor: pointer;
}

.auth-btn {
  width: 100%;
  height: 48px;
  font-size: 16px;
  border-radius: 8px;
  background-color: #1677ff;
  border-color: #1677ff;
}

.auth-link {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
  color: #646b7a;
}

.register-btn {
  color: #1677ff;
  margin-left: 4px;
  text-decoration: none;
}

.register-btn:hover {
  text-decoration: underline;
}
</style>