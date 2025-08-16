import http from '../request/request.js'

// 查询所有诊断
export const listAllDiagnosis = (data) => {
    return http.post('/disease/getAllDiseases', data)
}

// 模糊搜索诊断
export const searchDiagnosisByName = (data) => {
    return http.post('/disease/getDiseasesByName', data)
}

// 给患者添加诊断
export const addCustomerDiagnosis = (data) => {
    return http.post('/patientdisease/addPatientDiagnosis', data)
}
