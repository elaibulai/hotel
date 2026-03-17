import instance from "@/utils/request";
//获取用户列表
export const getUser = (pageNum, pageSize,obj) => {
  
  return instance.post('/SysUser/getList',null, {
    params:{pageNum,pageSize,...obj}
  })
}
//更新用户
export const updateUser = (obj) => {
    return instance.get('/SysUser/update', {
      params: {
      ...obj
    }
  })
}
//删除用户
export const deleteUser = (id) => {
  return instance.post(`/SysUser/remove/${id}`)
}
