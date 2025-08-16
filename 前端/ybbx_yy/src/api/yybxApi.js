import hhtp from '../request/request'

// 新增医院报销比例
export const addYybx = (params) => {
  return hhtp.post(`/yybx/add`, params);
}

// 删除医院报销比例
export const deleteYybx = (id) => {
  return hhtp.get(`/yybx/delete/${id}`);
}

// 查询医院报销比例-分页
export const listAllYybx = (params) => {
  return hhtp.post(`/yybx/select`, params);
}

// 修改医院报销比例
export const updateYybx = (params) => {
  return hhtp.post(`/yybx/update`, params);
}