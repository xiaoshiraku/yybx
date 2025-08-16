import http from '../request/request.js';

// 添加报销
export const addYpbx = (params) => {
    return http.post('/ypbx/addYpbx', params);
}

// 删除报销
export const deleteYpbx = (id) => {
    return http.get(`/ypbx/deleteYpbx/${id}`);
}

// 查询报销_分页
export const listAllYpbx = (params) => {
    return http.post('/ypbx/listAllYpbx', params);
}

// 修改报销
export const updateYpbx = (params) => {
    return http.post('/ypbx/updateYpbx', params);
}