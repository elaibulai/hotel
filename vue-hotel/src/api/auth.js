import instance from "@/utils/request";
//注册接口
export const registApi = (obj) => {
  return instance({
    url: 'SysUser/save',
    method: 'GET',
    params: {
      ...obj
    }
  })
}
//登录接口
export const loginApi = (loginName, password) => {
  console.log(loginName, password);
  
  // return instance({
  //   utl: '/login',
  //   method: 'POST',
  //   params:{}
  // })
  return instance.post('/login', null, {
    params:{loginName, password}
  })
}