import instance from "@/utils/request";
//获取楼层列表
export const getFloorApi = (pageNum, pageSize) => {
  
  return instance.get('/floor/list', {
    params:{pageNum,pageSize}
  })
}
//更新楼层
export const updateFloorApi = (obj) => {
    return instance.get('/floor/edit', {
      params: {
      ...obj
    }
  })
}
//删除楼层
export const deleteFloorApi = (id) => {
  return instance.post(`/floor/remove/${id}`)
}
//添加楼层
export const addFloorApi = (obj) => {
  return instance.get('/floor/add', {
    params:{...obj}
  })
}