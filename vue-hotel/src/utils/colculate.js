import { editTypeApi, getTypeApi } from '@/api/type'
import { getRoomApi } from '@/api/room'
//更新房型可用房间数
export const calculateRoomCount =async (typeName) => {
  //获取房型信息
  const res = await getRoomApi(1, 100, { roomType: typeName })
  const availableCount = res.data.data.records.filter(item => item.roomSta === '可预订').length
  //获取房型id
  const resId = await getTypeApi(1, 10, { typeName })
  const id = resId.data.data.records[0].id
  const res2= await editTypeApi({
    id,
    typeAble: availableCount
  })
  
}