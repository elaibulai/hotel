import { useUserStore } from "@/stores";
import axios from "axios";
import { ElMessage } from "element-plus";
const instance = axios.create({
  baseURL: 'http://127.0.0.1:8080',
  timeout: 1000,
  headers: {'X-Custom-Header': 'foobar'}
});
const userStore=useUserStore()
instance.interceptors.request.use(function (config) {
  const token = userStore.userInfo.token
  if (token) {
    config.headers= {
      token
    }

  }
    // 在发送请求之前做些什么
    return config;
  }, function (error) {
    // 对请求错误做些什么
    return Promise.reject(error);
  });

// 添加响应拦截器
instance.interceptors.response.use(function (response) {
    // 2xx 范围内的状态码都会触发该函数。
  // 对响应数据做点什么
  if (response.data.code !== 200) {
    ElMessage.error(response.data.msg)
  }
    return response;
  }, function (error) {
    // 超出 2xx 范围的状态码都会触发该函数。
    // 对响应错误做点什么
    return Promise.reject(error);
});
  
export default instance