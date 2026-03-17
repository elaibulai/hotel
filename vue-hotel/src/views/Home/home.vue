<script setup>
import { getTypeApi } from '@/api/type'
import { ref } from 'vue'
const list = ref()
const getList =async () => {
  const res = await getTypeApi(1, 5)
  console.log(res);
  
  list.value=res.data.data.records
}
getList()
</script>
<template lang="">
  <div class="fa">

    <div class="fa1">
      <div class="one">
        <img src="../../assets/phtot/0A7E8EE0DBDA7E917DC1B851D58064FC.jpg" alt="">
      </div>
      <div class="two">
        <p>找到您的理想住宿</p>
      </div>
      <div class="three">
      </div>
      <div class="four">
        <img src="../../assets/phtot/屏幕截图_27-3-2025_20325_www.hotels.cn.jpeg" alt="">
        <a class="a1" href="">去哪里</a>
      </div>
      <div class="four">
        <img src="../../assets/phtot/屏幕截图_27-3-2025_20348_www.hotels.cn.jpeg" alt="">
        <a class="a1" href="">日期</a>
      </div>
      <div class="four">
        <img class="img1" src="../../assets/phtot/屏幕截图_27-3-2025_20358_www.hotels.cn.jpeg" alt="">
        <a class="a1" href="">旅客</a>
      </div>
      <a href="">
        <div class="five">
          <p>搜索</p>
        </div>
      </a>
    </div>

    <div class="fa2">
      <div class="one"></div>
      <img src="../../assets/phtot/mod_hotels.svg" alt="">
      <p class="p1">会员登录后预订全球超过 10 万家酒店可省 10% 或更多</p>
      <a href="">
        <div class="two">
          立即登录
        </div>
      </a>
    </div>

    <div class="fa3">
      <div class="one"></div>
      <h2 style="font-family: '宋体';">找到并预定您的理 <br>想住宿</h2>
      <div class="two">
        每晚住宿都有奖励
      </div>
      <div class="two">
        会员价省更多
      </div>
      <div class="two">
        计划有变可免费取消
      </div>
    </div>

    <h2 class="h_one">发现新的理想住宿</h2>

    <div class="fa4">
      <a href="" v-for="item in list" :key="item.id">
        <div class="one">
          <img :src="item.typeImg" alt="">
          <p>{{ item.typeName }}</p>
        </div>
      </a>
    </div>

    <h2 class="h_two">浏览下面这些独特住宿</h2>
    <h2 class="h_there">显示优惠：4 月 18 日 - 4 月 20 日</h2>

    <div class="fa5">
      <a href="">
        <div class="one">
          <img id="image1" src="../../assets/phtot/2ade943b.webp" alt="">
          <button class="right_button" onclick="changeImg1(event)">></button>
          <button class="left_button" onclick="changeImg12(event)">&lt;</button>
          <div class="two">10</div>
          <p class="p1">绝佳</p>
          <p class="p2">条点评）</p>
          <p class="p3">大连一方城堡豪华精选酒店</p>
          <p class="p4">大连</p>
          <p class="p5">CNY1，098</p>
          <p class="p6">每晚</p>
          <p class="p7">总价CNY2,560</p>
          <p class="p8">包含税费</p>
          <div class="three">提供会员价</div>
        </div>
        <div class="one">
          <img id="image2" src="../../assets/phtot/1c7a88d5.webp" alt="">
          <button class="right_button" onclick="changeImg2(event)">></button>
          <button class="left_button" onclick="changeImg22(event)">&lt;</button>
          <div class="two">10</div>
          <p class="p1">绝佳</p>
          <p class="p2">条点评）</p>
          <p class="p3">美豪丽致酒店</p>
          <p class="p4">广州</p>
          <p class="p5">CNY547</p>
          <p class="p6">每晚</p>
          <p class="p7">总价CNY1,275</p>
          <p class="p8">包含税费</p>
          <div class="three">提供会员价</div>
        </div>
        <div class="one">
          <img id="image3" src="../../assets/phtot/5c436e14.webp" alt="">
          <button class="right_button" onclick="changeImg3(event)">></button>
          <button class="left_button" onclick="changeImg32(event)">&lt;</button>
          <div class="two">9.0</div>
          <p class="p1">非常棒</p>
          <p class="p2" style="left: 85px;">条点评）</p>
          <p class="p3">北京未来科学城万怡酒店</p>
          <p class="p4">北京</p>
          <p class="p5">CNY672</p>
          <p class="p6">每晚</p>
          <p class="p7">总价CNY1,568</p>
          <p class="p8">包含税费</p>
          <div class="three">提供会员价</div>
        </div>
        <div class="one">
          <img id="image4" src="../../assets/phtot/24032847.webp" alt="">
          <button class="right_button" onclick="changeImg4(event)">></button>
          <button class="left_button" onclick="changeImg42(event)">&lt;</button>
          <div class="two">8.8</div>
          <p class="p1">优秀</p>
          <p class="p2">条点评）</p>
          <p class="p3">海南清水湾莱佛士酒店</p>
          <p class="p4">海南</p>
          <p class="p5">CNY479</p>
          <p class="p6">每晚</p>
          <p class="p7">总价CNY1,118</p>
          <p class="p8">包含税费</p>
          <div class="three">提供会员价</div>
        </div>
      </a>
    </div>

    <div class="fa6">
      <img class="img_one" src="../../assets/phtot/HCOM_POOL_Stocksy_300dpi.jpg" alt="">
      <p class="p1">使用 Hotels.com 好订网 App，您 <br>可以：</p>
      <ul class="list">
        <li>预订精选酒店享优惠</li>
        <li>每入住 10 晚即获 1 晚奖励住宿*</li>
        <li>随时随地搜索、预订、享优惠</li>
      </ul>
      <p class="p2">使用设备上的相机扫描二维码，下载我们的 App</p>
      <a href="" style="text-decoration: underline;">*请见Hotels.com好订网奖励计划条款和条件</a>
      <img class="img_two" src="../../assets/phtot/qrcode_Marquee_Footer_-_zh_CN.webp" alt="">
    </div>

    <div class="fa7">
      <a class="a1" href="">expodia group.</a>
      <div class="one">
        <p class="p1" style="right: 5px;">最受欢迎旅游目的地</p>
        <ul class="list1" style="right:33px;">
          <li><a class="a2" href="">上海酒店</a></li>
          <li><a class="a2" href="">北京酒店</a></li>
          <li><a class="a2" href="">广州酒店</a></li>
          <li><a class="a2" href="">东京酒店</a></li>
          <li><a class="a2" href="">香港酒店</a></li>
          <li><a class="a2" href="">曼谷酒店</a></li>
          <li><a class="a2" href="">大版酒店</a></li>
          <li><a class="a2" href="">纽约酒店</a></li>
          <li><a class="a2" href="">台北酒店</a></li>
          <li><a class="a2" href="">巴黎酒店</a></li>
          <li><a class="a2" href="">伦敦酒店</a></li>
          <li><a class="a2" href="">洛杉矶酒店</a></li>
          <li><a class="a2" href="">深圳酒店</a></li>
          <li><a class="a2" href="">首尔酒店</a></li>
          <li><a class="a2" href="">新加坡酒店</a></li>
          <li><a class="a2" href="">京都酒店</a></li>
          <li><a class="a2" href="">旧金山酒店</a></li>
          <li><a class="a2" href="">拉斯维加斯酒店</a></li>
          <li><a class="a2" href="">杭州酒店</a></li>
          <li><a class="a2" href="">九龙酒店</a></li>
          <li><a class="a2" href="">成都酒店</a></li>
          <li><a class="a2" href="">澳门酒店</a></li>
          <li><a class="a2" href="">罗马酒店</a></li>
          <li><a class="a2" href="">清迈酒店</a></li>
        </ul>
      </div>
      <div class="one">
        <p class="p1">热门国家和地区</p>
        <ul class="list1" style="right: 8px;">
          <li><a class="a2" href="">新加坡酒店</a></li>
          <li><a class="a2" href="">香港特别行政区酒店</a></li>
          <li><a class="a2" href="">马尔代夫酒店</a></li>
          <li><a class="a2" href="">澳门特别行政区酒店</a></li>
          <li><a class="a2" href="">泰国酒店</a></li>
          <li><a class="a2" href="">台湾酒店</a></li>
          <li><a class="a2" href="">济州岛的住宿</a></li>
          <li><a class="a2" href="">夏威夷岛的住宿</a></li>
          <li><a class="a2" href="">欧胡岛的住宿</a></li>
          <li><a class="a2" href="">北海道的住宿</a></li>
          <li><a class="a2" href="">茂宜岛的住宿</a></li>
          <li><a class="a2" href="">兰卡威的住宿</a></li>
        </ul>
      </div>
      <div class="one">
        <p class="p1">支持与常见问题</p>
        <ul class="list1" style="right: 75px;">
          <li><a class="a2" href="">您的订单</a></li>
          <li><a class="a2" href="">常见问题</a></li>
          <li><a class="a2" href="">联系我们</a></li>
          <li><a class="a2" href="">点评住宿</a></li>
        </ul>
      </div>
      <div class="one" style="width: 220px;">
        <p class="p1" style="right: 0;">提供商、关联公司和传媒机构</p>
        <ul class="list1" style="right: 115px;">
          <li><a class="a2" href="">联盟计划</a></li>
          <li><a class="a2" href="">新闻中心</a></li>
          <li><a class="a2" href="">广告服务</a></li>
          <li><a class="a2" href="">旅行代理</a></li>
        </ul>
      </div>
      <div class="one">
        <p class="p1" style="right: 90px;">政策</p>
        <ul class="list1" style="right: 0px;">
          <li><a class="a2" href="">条款和条件</a></li>
          <li><a class="a2" href="">隐私</a></li>
          <li><a class="a2" href="">Cookies</a></li>
          <li><a class="a2" href="">内容指南和报告内容</a></li>
        </ul>
      </div>
      <div class="one">
        <p class="p1" style="right: 75px;">其他信息</p>
        <ul class="list1" style="right: 75px;">
          <li><a class="a2" href="">关于我们</a></li>
          <li><a class="a2" href="">工作机会</a></li>
          <li><a class="a2" href="">旅行指南</a></li>
        </ul>
      </div>
    </div>
  </div>
</template>
<style scoped>
      .fa {
      position: absolute;
      top: 96px;
      right: 300px;
      width: 1346px;
      height: 3138px;
    }

    .fa .one {
      position: absolute;
      top: 20px;
      width: 1346px;
      height: 432px;
    }

    .fa .one img {
      width: 1200px;
      height: 400px;
      position: relative;
      left: 300px;
      border-radius: 10px;
      display: inline-block;
    }

    .fa .three {
      position: absolute;
      left: 450px;
      top: 200px;
      background-color: white;
      width: 900px;
      height: 100px;
      border-radius: 20px;
      z-index: 1;
    }


    .fa .two p {
      font-family: sans-serif;
      font-size: 40px;
      color: white;
      position: absolute;
      right: 270px;
      top: 100px;
    }

    .fa .four {
      border: 1px solid black;
      width: 250px;
      height: 50px;
      z-index: 2;
      border-radius: 10px;
      display: inline-block;
      position: relative;
      left: 470px;
      top: 225px;
      vertical-align: top;
    }

    .fa .four .a1 {
      font-size: 20px;
      color: black;
      position: absolute;
      top: 20%;
      left: 35%;
    }

    .fa .four img {
      position: absolute;
      top: 20%;
      left: 10%;
    }

    .fa .four .img1 {
      position: absolute;
      top: 13px;
    }

    .fa .five {
      z-index: 3;
      background-color: blueviolet;
      border-radius: 30px;
      position: absolute;
      width: 72px;
      height: 48px;
      right: 20px;
      top: 225px;
      line-height: 1;
    }

    .fa .five p {
      position: absolute;
      color: white;
      right: 21px;
      bottom: 0.1px;
    }

    .fa .fa1 {
      width: 1346px;
      height: 432px;
    }

    .fa .fa2 {
      width: 1224px;
      height: 108px;
      margin: 0 auto;
    }

    .fa2 .one {
      width: 1196px;
      height: 72px;
      background-color: #2b0d3f;
      border-radius: 10px;
      top: 450px;
      left: 300px;
    }

    .fa2 img {
      width: 48px;
      height: 48px;
      position: absolute;
      top: 461px;
      left: 310px;
    }

    .fa2 .p1 {
      position: absolute;
      top: 458px;
      left: 375px;
      color: rgb(243, 250, 250);
    }

    .fa2 .two {
      width: 80px;
      height: 32px;
      border-radius: 20px;
      background-color: blueviolet;
      position: absolute;
      top: 467px;
      left: 1400px;
      display: flex;
      justify-content: center;
      align-items: center;
      color: white;
    }

    .fa3 {
      width: 1248px;
      height: 176px;
      margin: 0 auto;
    }

    .fa3 .one {
      width: 1200px;
      height: 144px;
      background-color: rgb(199, 48, 48);
      border-radius: 10px;
      top: 550px;
      left: 300px;
      z-index: 0;
    }

    .fa3 h2 {
      color: white;

      font-size: 28px;
      font-weight: 200;
      left: 350px;
      top: 560px;
      z-index: 1;
      position: absolute;
    }

    .fa3 .two {
      width: 280px;
      height: 120px;
      border-radius: 10px;
      background-color: rgb(145, 32, 32);
      margin: 10px;
      position: relative;
      display: inline-block;
      left: 530px;
      top: 10px;
      text-align: center;
      line-height: 100px;
      color: white;
      font-size: 16px;
    }

    .h_one {
      font-size: 30px;
      font-weight: 400;
      left: 22.3%;
      bottom: 0.5%;
      position: relative;
    }

    .fa4 {
      width: 1224px;
      height: 320px;
      margin: 0 auto;
      position: relative;
      bottom: 1%;
      left: 17%;
      background-color: rgb(255, 255, 255);
    }

    .fa4 .one {
      width: 228px;
      height: 320px;
      background-color: black;
      position: relative;
      display: inline-block;
      margin: 5PX;
      border-radius: 10PX;
    }

    .fa4 .one img {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      object-fit: cover;
    }

    .fa4 .one p {
      position: absolute;
      color: white;
      font-weight: 700;
      top: 85%;
      left: 3%;
    }

    .h_two {
      font-size: 30px;
      font-weight: 400;
      left: 22.3%;
      top: 0;
      position: relative;
    }

    .h_there {
      font-size: 15px;
      font-weight: 600;
      left: 22.3%;
      bottom: 0.5%;
      position: relative;
    }

    .fa5 .one {
      width: 280px;
      height: 423px;
      background-color: rgb(255, 255, 255);
      position: relative;
      display: inline-block;
      margin: 10PX;
      border-radius: 10PX;
      left: 21%;
      bottom: 1%;
    }

    .fa5 .one img {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 50%;
      object-fit: cover;
    }

    .fa5 .one .right_button {
      position: absolute;
      height: 30px;
      width: 30PX;
      border-radius: 15PX;
      color: white;
      background-color: black;
      opacity: 0.5;
      transition: opacity 0.5s ease;
      right: 0;
      top: 90px;
    }

    .fa5 .one .right_button:hover {
      opacity: 0.7;
    }

    .fa5 .one .left_button {
      position: absolute;
      height: 30px;
      width: 30PX;
      border-radius: 15PX;
      color: white;
      background-color: black;
      opacity: 0.5;
      transition: opacity 0.5s ease;
      left: 0;
      top: 90px;
    }

    .fa5 .one .left_button:hover {
      opacity: 0.7;
    }

    .fa5 .one .two {
      height: 25px;
      width: 30px;
      border-radius: 5px;
      background-color: #21610a;
      position: absolute;
      left: 0;
      top: 53%;
      text-align: center;
      color: white;
      font-size: 16px;
    }

    .fa5 .one p {
      color: black;
      position: absolute;
    }

    .fa5 .one .p1 {
      font-size: 15px;
      top: 49.8%;
      left: 35px;
    }

    .fa5 .one .p2 {
      font-size: 13px;
      top: 50.5%;
      left: 70px;
    }

    .fa5 .one .p3 {
      font-size: 18px;
      top: 57%;
      left: 0px;
    }

    .fa5 .one .p4 {
      font-size: 15px;
      top: 64%;
      left: 0px;
    }

    .fa5 .one .p5 {
      font-size: 20px;
      top: 70%;
      left: 0px;
      font-weight: 800;
    }

    .fa5 .one .p5 {
      font-size: 20px;
      top: 70%;
      left: 0px;
      font-weight: 800;
    }

    .fa5 .one .p6 {
      font-size: 13px;
      top: 78%;
      left: 0px;
    }

    .fa5 .one .p7 {
      font-size: 13px;
      top: 82%;
      left: 0px;
    }

    .fa5 .one .p8 {
      font-size: 13px;
      top: 86%;
      left: 0px;
    }

    .fa5 .one .three {
      position: absolute;
      background-color: rgb(94, 27, 156);
      align-items: center;
      border-radius: 5px;
      height: 25px;
      width: 90px;
      font-size: 14px;
      color: white;
      text-align: center;
      line-height: 23px;
      top: 94%;
      left: 0%;
    }

    .fa6 {
      left: 16%;
      top: 3%;
      width: 1150px;
      height: 336px;
      position: relative;
      margin: 0 auto;
      background-color: rgb(255, 255, 255);
      border-radius: 10px;
      box-shadow: 0 0 10px rgba(0, 0, 0, 0.3);
    }

    .fa6 .img_one {
      position: absolute;
      height: 100%;
      width: 33%;
      object-fit: cover;
      border-radius: 10px 0 0 10px;
    }

    .fa6 .p1 {
      position: absolute;
      bottom: 56%;
      right: 18%;
      font-size: 35px;
      color: black;
    }

    .fa6 .list {
      position: absolute;
      bottom: 38%;
      right: 43%;
      font-size: 15px;
      color: black;
      line-height: 1.5;
    }

    .fa6 .p2 {
      position: absolute;
      bottom: 20%;
      right: 30%;
      font-size: 18px;
      color: black;
      font-weight: 600;
    }

    .fa6 a {
      position: absolute;
      bottom: 10%;
      right: 32%;
      font-size: 18px;
    }

    .fa6 .img_two {
      position: absolute;
      width: 150px;
      height: 150px;
      right: 2%;
      top: 5%;
    }

    .fa7 {
      border-radius: 10px;
      top: 5%;
      left: 25px;
      position: relative;
      width: 120%;
      height: 1003px;
      margin: 0 auto;
      background-color: rgba(240, 236, 227, 0.699);

    }

    .fa7 .a1 {
      position: absolute;
      color: #551e7a;
      font-size: 25px;
      font-family: 'Franklin Gothic Medium', 'Arial Narrow', Arial, sans-serif;
      left: 16%;
      top: 2%;
      font-weight: 600;

    }

    .fa7 .one {
      position: relative;
      width: 170px;
      height: 800px;

      top: 8%;
      left: 13.5%;
      display: inline-block;
      margin-left: 0px;
    }

    .fa7 .p1 {
      position: absolute;
      font-size: 13px;
      color: black;
      right: 20%;
      top: 0%;
    }

    .fa7 .list1 {
      position: absolute;
      font-size: 13px;
      color: rgb(105, 51, 136);
      right: 10px;
      top: 6%;
      list-style: none;
      line-height: 30px;
    }

    .fa7 .a2:hover {
      text-decoration: underline;
    }
</style>