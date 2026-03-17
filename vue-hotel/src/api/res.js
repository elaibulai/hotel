import instance from "@/utils/request";
import { getRoomApi, updateRoomApi } from "@/api/room";
//获取订单列表
export const getResApi = (pageNum, pageSize,obj) => {
  return instance.get('/res/list',{
    params:{pageNum, pageSize,...obj}
  })
}
//添加订单
export const addResApi = (obj) => {
  return instance.get('/res/add', {
    params:{...obj}
  })
}
//编辑订单
export const editResApi =async (obj) => {
     if(obj.resSta==='已取消'||obj.resSta==='已完成'){
      const res = await getRoomApi(1, 10, { roomNum: obj.resNum })
      const id = res.data.data.records[0].id
       await updateRoomApi({
         id,
         roomSta:'可预订'
       }, res.data.data.records[0].roomType)
    }
  return instance.get('/res/edit', {
    params:{...obj}
  })
}
//删除订单
export const deleteResApi = (id) => {
  return instance.post(`/res/remove/${id}`)
}
//查询订单
export const getResByIdApi = (id) => {
  return instance.get(`/res/get`, {
    params:{id}
  })
}