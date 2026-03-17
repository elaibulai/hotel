import instance from "@/utils/request";
//获取楼层列表
export const getCommentApi = (pageNum, pageSize,obj) => {
  
  return instance.get('/comment/list', {
    params:{pageNum,pageSize,...obj}
  })
}
//更新楼层
export const updateCommentApi = (obj) => {
    return instance.get('/comment/edit', {
      params: {
      ...obj
    }
  })
}
//删除楼层
export const deleteCommentApi = (id) => {
  return instance.post(`/comment/remove/${id}`)
}
//添加楼层
export const addCommentApi = (obj) => {
  return instance.get('/comment/add', {
    params:{...obj}
  })
}