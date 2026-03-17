<script setup>
import { registApi } from '@/api/auth';
import { ref } from 'vue';
import { useRouter } from 'vue-router';
const router = useRouter()
const form=ref()
const formModel = ref({
  loginName: '',
  password: '',
  confirm:'',
  tel: '',
  email: '',
  isAgree:false
})
//确认密码
const confirmAgin = () => {
  if (formModel.value.password !== formModel.value.confirm) {
    return false
  }  
    return true
  }
const rules = ref({
  loginName: [
    {required: true, message: '用户名不能为空', trigger: 'blur' },
    {pattern:/^\S{2,9}$/,message: '用户名必须为2到9位字符', trigger: 'blur'}
  ],
  password: [
    {required: true, message: '密码不能为空', trigger: 'blur' },
    {pattern:/^[0-9a-zA-Z]{6,13}$/,message: '密码必须为6到13位数字或字母', trigger: 'blur'}
  ],
  confirm: [
    {required: true, message: '两次密码不一致', trigger: 'blur' },
    {validator:confirmAgin,message: '两次密码不一致', trigger: 'blur'}
  ],
  tel: [
    { required: true, message: '手机号不能为空', trigger: 'blur' },
    {pattern:/^1[3-9][0-9]{9}$/,message: '手机号格式错误', trigger: 'blur'}
  ],
  email: [
    { required: true, message: '邮箱不能为空', trigger: 'blur' },
    {pattern:/^m1[3-9][0-9]{9}@163.com$/,message: '邮箱格式错误', trigger: 'blur'}
  ]
})

// 仅静态绑定，无实际逻辑

//注册
const regist = async () => {
  console.log(formModel.value);
  await form.value.validate()
  const res = await registApi(formModel.value)
  ElMessageBox.alert('注册成功', '提示', {
    confirmButtonText: 'OK',
  })
  console.log(res.data);
  
  router.push('/login')
}
</script>

<template>
  <div class="auth-page">
    <div class="auth-card">
      <h2 class="auth-title">用户注册</h2>
      
      <el-form ref="form" class="auth-form" :model="formModel" :rules="rules">
        <!-- 用户名输入框 -->
        <el-form-item prop="loginName">
          <el-input 
            placeholder="请输入用户名" 
            maxlength="11"
            class="auth-input"
            prefix-icon="el-icon-phone"
            v-model="formModel.loginName"
          />
        </el-form-item>

        <!-- 密码输入框 -->
        <el-form-item prop="password">
          <el-input 
            placeholder="请设置登录密码（6-18位）" 
            type="password"
            v-model="formModel.password"
            class="auth-input"
            prefix-icon="el-icon-lock"
          />
        </el-form-item>
        
        <!-- 确认密码 -->
        <el-form-item prop="confirm">
          <el-input 
          @change="confirm"
            placeholder="请再次输入密码" 
            type="password"
            class="auth-input"
            v-model="formModel.confirm"
            prefix-icon="el-icon-lock"
          />
        </el-form-item>

        <!-- 手机号输入框 -->
        <el-form-item prop="tel">
          <el-input 
            placeholder="请输入手机号" 
            maxlength="11"
            class="auth-input"
            v-model="formModel.tel"
            prefix-icon="el-icon-phone"
          />
        </el-form-item>

        <!-- 邮箱输入框 -->
        <el-form-item prop="email">
          <el-input 
            placeholder="请输入邮箱" 
            maxlength="20"
            class="auth-input"
            v-model="formModel.email"
            prefix-icon="el-icon-phone"
          />
        </el-form-item>

        
        
        <!-- 协议勾选 -->
        <el-form-item class="agreement-item" prop="isAgree">
          <el-checkbox v-model="formModel.isAgree" size="small">
            我已阅读并同意
            <a href="javascript:;" class="agreement-link">《用户服务协议》</a>
            和
            <a href="javascript:;" class="agreement-link">《隐私政策》</a>
          </el-checkbox>
        </el-form-item>
        
        <!-- 注册按钮 -->
        <el-form-item>
          <el-button 
            type="primary" 
            class="auth-btn"
            :disabled="!formModel.isAgree"
            @click="regist"
          >
            注册
          </el-button>
        </el-form-item>
        
        <!-- 登录跳转 -->
        <div class="auth-link">
          已有账号？
          <a href="/login" class="login-btn">立即登录</a>
        </div>
      </el-form>
    </div>
  </div>
</template>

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

.agreement-item {
  margin-bottom: 25px;
  font-size: 13px;
  color: #646b7a;
}

.agreement-link {
  color: #1677ff;
  text-decoration: none;
}

.agreement-link:hover {
  text-decoration: underline;
}

.auth-btn {
  width: 100%;
  height: 48px;
  font-size: 16px;
  border-radius: 8px;
  background-color: #1677ff;
  border-color: #1677ff;
}

.auth-btn:disabled {
  background-color: #a0cfff;
  border-color: #a0cfff;
}

.auth-link {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
  color: #646b7a;
}

.login-btn {
  color: #1677ff;
  margin-left: 4px;
  text-decoration: none;
}

.login-btn:hover {
  text-decoration: underline;
}
</style>