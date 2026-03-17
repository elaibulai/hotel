import instance from "@/utils/request";
//文件上传
export const uploadFile = (path, file) => {
  const formData = new FormData()
  formData.append('file',file)
  return instance.post(`pubfile/upload/${path}`,formData)
}