import http from '../request/request.js'

// 查询全部项目（分页）
export const listAllProject = (params) => {
    return http.post('/zlxm/getAllZlxm', params)
}

// 模糊查询项目
export const searchProject = (params) => {
    return http.post('/zlxm/getZlxmsByName', params)
}

// 给患者增加诊疗项目医嘱
export const addCustomerProject = (data) => {
    return http.post('/patientzlxm/addPatientzlxm', data)
}
