import http from '../request/request.js';

//查询药品_分页
export const listAllYbyp = (params) => {
  return http.post('/ybyp/listAllYbyp',  params );
};

//添加药品
export const addYbyp = (params) => {
  return http.post('/ybyp/addYbyp', params);
};

//删除药品
export const deleteYbyp = (id) => {
  return http.get(`/ybyp/deleteYbyp/${id}`);
};
//根据中文名查询药品
export const findYbypByName = (params) => {
  return http.post(`/ybyp/getYbypByCnName`,  params );
};
//根据ID修改药品
export const updateYbyp = (params) => {
  return http.post('/ybyp/updateYbyp', params);
};