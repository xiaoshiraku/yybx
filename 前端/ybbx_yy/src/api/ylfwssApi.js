import http from '../request/request.js';
//查询医疗服务项目-分页
export const listAllYlfwxm = (params) => {
  return http.post('/ylfwxm/listAllYlfwxm', params);
}
//新增医疗服务项目
export const addYlfwxm = (params) => {
  return http.post('/ylfwxm/addYlfwxm', params);
}
//根据ID删除项目
export const deleteYlfwxm = (id) => {
  return http.get(`/ylfwxm/deleteYlfwxm/${id}`);
}
//修改项目
export const updateYlfwxm = (params) => {
  return http.post('/ylfwxm/updateYlfwxm', params);
}
//根据项目名称查询项目—分页
export const listYlfwxmByName = (params) => {
  return http.post('/ylfwxm/getYlfwxmByItemName', params);
}