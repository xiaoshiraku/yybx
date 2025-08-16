import http from '../request/request.js';
//查询诊疗项目-分页
export const listAllZlxm = (params) => {
  return http.post('/zlxm/select',  params );
};
//新增诊疗项目
export const addZlxm = (params) => {
  return http.post('/zlxm/add', params);
}
//删除诊疗项目
export const deleteZlxm = (id) => {
  return http.get(`/zlxm/delete/${id}`);
}
//修改诊疗项目
export const updateZlxm = (params) => {
  return http.post('/zlxm/update', params);
}