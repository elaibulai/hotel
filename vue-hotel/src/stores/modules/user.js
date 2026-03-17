import { ref, computed } from 'vue'
import { defineStore } from 'pinia'

export const useUserStore = defineStore('user', () => {
  const userInfo = ref({
    token: '',
    loginName:''
  })
  let time=''
  const setUserInfo = (token, loginName) => {
    userInfo.value.token=token
    userInfo.value.loginName = loginName
   time= setTimeout(() => {
      removeUserInfo()
    }, 3000000);
  }
  const removeUserInfo = () => {
    userInfo.value.token=''
    userInfo.value.loginName = ''
    clearTimeout(time)
  }
  return { userInfo,setUserInfo,removeUserInfo }
}, {
  persist:true
})