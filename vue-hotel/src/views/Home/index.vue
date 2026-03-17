
<script setup>
import { useRouter } from 'vue-router'
const router=useRouter()
</script>
<template>
  <body>
  <header>
  <el-row :gutter="30">
    <el-col :span="2"><div class="grid-content ep-bg-purple"></div></el-col>
    <el-col :span="12"><div class="grid-content ep-bg-purple"><img src="../../assets/phtot/logo.svg" width="142" height="32"></div></el-col>
    <el-col :span="2"><div class="grid-content ep-bg-purple" @click="router.push('/home')">首页</div></el-col>
    <el-col :span="2"><div class="grid-content ep-bg-purple" @click="router.push('/hotel')"> 酒店信息</div></el-col>
    <el-col :span="2"><div class="grid-content ep-bg-purple" @click="router.push('/roomDetail')">客房信息</div></el-col>
    <el-col :span="2"><div class="grid-content ep-bg-purple" @click="router.push('/person')">个人中心</div></el-col>
    <el-col :span="2"><div class="grid-content ep-bg-purple" @click="router.push('/login')">登录</div></el-col>
  </el-row>
  </header>

  <router-view></router-view>




</body>
</template>
<style scoped>
a{
      text-decoration: none;
}

    header {
      position: absolute;
      width: 98%;
      height: 80px;
      background-color: #f4f4f4;
      box-shadow: 0 0 10px rgba(0, 0, 0, 0.3);
    }

    header .one {
      position: absolute;
      left: 300px;
      top: 20px;
      width: 143px;
      height: 42px;
    }

    header .two {
      position: relative;
      top: 0;
      width: 110px;
      height: 40px;
      display: inline-block;
      top: 25px;
      left: 1200px;
      align-items: center;
      line-height: 230%;
    }

    header .r_two {
      position: relative;
      top: 0;
      width: 70px;
      height: 40px;
      display: inline-block;
      top: 25px;
      left: 1200px;
      align-items: center;
      line-height: 230%;
    }

    header .r_two a {
      position: absolute;

      color: red;
      font-size: 14px;
    }

    header .two a {
      position: absolute;
      margin-left: 20px;
      color: red;
      font-size: 14px;
    }

    header .three {
      position: absolute;
      left: 500px;
      top: 0;
      height: 80px;
      display: flex;
      align-items: center;
    }

    header .three a {
      color: red;
      font-size: 16px;
    }

    header .tour {
      position: relative;
      left: 1129px;
      bottom: 43px;
      width: 100px;
      height: 80px;
      display: flex;
      align-items: center;
    }

    header .tour a {
      color: red;
      font-size: 16px;
    }

    header .tour img {
      margin-top: 5px;
      margin-left: 10px;
      width: 26px;
      height: 19px;
    }

    header .five {
      border-radius: 30px;
      width: 113px;
      height: 36px;
      position: relative;
      border: 1px solid black;
      left: 1000px;
      bottom: 100px;
      text-align: center;
      line-height: 36px;
      color: black;
    }

.el-row {
  display: flex;
  align-items: center;
  height: 100%;
  width: 100%;
  margin-bottom: 20px;
}
.el-row:last-child {
  margin-bottom: 0;
}
.el-col {
  border-radius: 4px;
}

.grid-content {
  cursor: pointer;
  display: flex;
  align-items: center;
  border-radius: 4px;
  min-height: 36px;
}
</style>