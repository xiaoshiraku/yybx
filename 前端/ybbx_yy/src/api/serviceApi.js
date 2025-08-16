import http from '../request/request.js'

// ======================= 【服务设施主数据维护】 =======================

// 1. 查询全部（分页）
export const listAllServedevice = (params) => {
    return http.post('/ylfwxm/listAllYlfwxm', params)
}

// 2. 模糊查询（分页）
export const searchServedevice = (params) => {
    return http.post('/ylfwxm/getYlfwxmByItemName', params)
}

// 3. 新增服务设施
export const addServedevice = (data) => {
    return http.post('/ylfwxm/addYlfwxm', data)
}

// 4. 修改服务设施
export const updateServedevice = (data) => {
    return http.post('/ylfwxm/updateYlfwxm', data)
}

// 5. 删除服务设施
export const deleteServedevice = (id) => {
    return http.get(`/ylfwxm/deleteYlfwxm/${id}`)
}

// 6. 批量删除服务设施。。。。。。。
// export const batchDeleteServedevice = (data) => {
//     return http.post('/ybbx/servedevice/batchDeleteServeDevice', data)
// }


// ======================= 【患者-服务设施医嘱】 =======================

// 给患者添加医疗服务医嘱
export const addCustomerServedevice = (data) => {
    return http.post('/patientylfwxm/addPatientylfwxm', data)
}

// 根据患者ID查询已添加的医疗服务医嘱。。。。。。
export const selectCustomerServedevice = (customerId) => {
    return http.get(`/patientylfwxm/selectById/${customerId}`)
}
