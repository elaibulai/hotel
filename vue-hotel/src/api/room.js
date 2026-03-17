import { calculateRoomCount } from "@/utils/colculate";
import instance from "@/utils/request";
//获取房间列表
export const getRoomApi = (pageNum, pageSize,obj) => {
  return instance.get('/room/list',{
    params:{pageNum, pageSize,...obj}
  })
}
//添加房间
export const addRoomApi = (obj) => {
  return instance.get('/room/add', {
    params:{...obj}
  })
}
//编辑房间
export const updateRoomApi = (obj,roomType) => {
  const res= instance.get('/room/edit', {
    params:{...obj}
  })
  calculateRoomCount(roomType)
  return res
}
//删除房间
export const deleteRoomApi = (id) => {
  return instance.post(`/room/remove/${id}`)
}
//查询房间
export const getRoomByIdApi = (id) => {
  return instance.get(`/room/get`, {
    params:{id}
  })
}