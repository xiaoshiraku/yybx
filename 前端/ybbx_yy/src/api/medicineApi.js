import http from '../request/request.js'

// 查询全部药品（分页）
export const listAllMedicine = (params) => {
    return http.post('/ybyp/listAllYbyp', params)
}

// 模糊查询药品
export const searchMedicine = (params) => {
    return http.post('/ybyp/getYbypByCnName', params)
}

// 给患者增加药品医嘱
export const addCustomerMedicine = (data) => {
    return http.post('/patientybyp/addPatientYbyp', data)
}
