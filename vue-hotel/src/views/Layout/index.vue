<template>
<body>
  <div class="header">
    <div class="header-left">
      <div class="logo">酒店后台管理系统</div>
    </div>
    <div class="header-right">
      <button>全屏</button>
      <button>收藏</button>
      <button>消息</button>
      <button @click="quit" class="exit-btn">退出</button>
      <a href="#">
        <!-- <img src="https://via.placeholder.com/32" alt="用户头像" style="border-radius: 50%;"> -->
      </a>
    </div>
  </div>
  <div class="container">
    <div class="sidebar">
      <router-link to="/layout/floor" class="sidebar-item">楼层</router-link>
      <router-link to="/layout/res" class="sidebar-item">入住</router-link>
      <router-link to="/layout/type" class="sidebar-item">房型</router-link>
      <router-link to="/layout/room" class="sidebar-item">房间</router-link>
      <router-link to="/layout/sysUser" class="sidebar-item active">用户</router-link>
      <router-link to="/layout/comment" class="sidebar-item">评论</router-link>
    </div>
    <div class="main">
      <div class="breadcrumb">首页 > 仪表盘</div>
      <div class="search-bar">
        <label>*栏目</label>
        <select>
          <option>请选择栏目</option>
        </select>
        <label>*日期范围</label>
        <input type="text" value="2022-11-08"> 至 <input type="text" value="2022-12-21">
        <br><br>
        <label>*关键词</label>
        <input type="text" placeholder="请输入关键词" style="width: 300px;">
        <button>查询</button>
        <button>重置</button>
      </div>
      <!-- 数据渲染 -->
      <router-view></router-view>
    </div>
  </div>
</body>
</template>
<script setup>
import { useUserStore } from '@/stores';
import { useRouter } from 'vue-router';
const userStore=useUserStore()
const router=useRouter()
const quit = () => {
  userStore.removeUserInfo()
  router.push('/login')
}
</script>
<style>

.router-link-exact-active{
      border-left: 4px solid #2f5496;
      background-color: #2f4056;
      color: #fff;
}
      * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
      font-family: "微软雅黑", sans-serif;
    }

    body {
      display: flex;
      flex-direction: column;
      height: 100vh;
      background-color: #f0f2f5;
    }

    .header {
      background-color: #2f5496;
      color: #fff;
      padding: 0 20px;
      height: 60px;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .header-left {
      display: flex;
      align-items: center;
    }

    .logo {
      font-size: 20px;
      font-weight: bold;
      margin-right: 20px;
    }

    .nav a {
      color: #fff;
      text-decoration: none;
      margin: 0 10px;
    }

    .header-right {
      display: flex;
      align-items: center;
    }

    .header-right button,
    .header-right a {
      background: none;
      border: none;
      color: #fff;
      margin: 0 8px;
      cursor: pointer;
      text-decoration: none;
    }

    .container {
      display: flex;
      flex: 1;
      overflow: hidden;
    }

    .sidebar {
      width: 200px;
      background-color: #263445;
      color: #bfcbd9;
      display: flex;
      flex-direction: column;
      padding-top: 20px;
    }

    .sidebar-item {
      color: #fefefe;
      text-decoration: none;
      padding: 16px 20px;
      cursor: pointer;
      border-left: 4px solid transparent;
    }

    .main {
      flex: 1;
      padding: 20px;
      overflow: auto;
    }

    .breadcrumb {
      margin-bottom: 20px;
      font-size: 14px;
    }

    .search-bar {
      background-color: #fff;
      padding: 20px;
      border-radius: 4px;
      margin-bottom: 20px;
    }

    .search-bar select,
    .search-bar input,
    .search-bar button {
      padding: 8px 12px;
      margin-right: 10px;
      border: 1px solid #ddd;
      border-radius: 4px;
    }

    .search-bar button {
      background-color: #2f5496;
      color: #fff;
      border: none;
      cursor: pointer;
    }
</style>