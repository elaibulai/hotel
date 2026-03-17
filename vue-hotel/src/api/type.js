import instance from "@/utils/request";
//获取房型列表
export const getTypeApi = (pageNum, pageSize,obj) => {
  return instance.get('/type/list',{
    params:{pageNum, pageSize,...obj}
  })
}
//添加房型
export const addTypeApi = (obj) => {
  return instance.get('/type/add', {
    params:{...obj}
  })
}
//编辑房型
export const editTypeApi = (obj) => {
  return instance.get('/type/edit', {
    params:{...obj}
  })
}
//删除房型
export const deleteTypeApi = (id) => {
  return instance.post(`/type/remove/${id}`)
}
//查询房型
export const getTypeByIdApi = (id) => {
  return instance.get(`/type/get`, {
    params:{id}
  })
}
