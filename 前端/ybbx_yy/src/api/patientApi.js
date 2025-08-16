import http from '../request/request.js';

export const addPatient = (data) => {
    return http.post('/patient/addPatient', data);
};

// 1. 分页获取患者列表
export const listAllPatients = (data) => {
    return http.post('/patient/listPatient', data)
}

// 2. 按名称搜索
export const searchPatientsByName = (data) => {
    return http.post('/patient/getPatientByName', data)
}

// 3. 根据ID获取详情
export const getPatientById = (id) => {
    return http.get(`/patient/getPatientByID/${id}`)
}

// 4. 更新患者信息

export const updatePatient = (data) => {
    return http.post('/patient/updatePatient', data)
}


export const findPatient = (params) => {
    return http.post(`/patient/listByPage`, params);
}

export const updatePatient2 = (params) => {
    return http.post(`/patient/update`, params);
}

export const getDrugList = (hospitalId) => {
    return http.get(`/patient/getDrug/${hospitalId}`);
}

export const getZlxmList = (hospitalId) => {
    return http.get(`/patient/getZlxm/${hospitalId}`);
}

export const getDieaseList = (hospitalId) => {
    return http.get(`patient/getDisease/${hospitalId}`);
}

export const getYlfwxmList = (hospitalId) => {
    return http.get(`patient/getYlfwxm/${hospitalId}`)
}

export const getDrug2List = (hospitalId) => {
    return http.get(`/patient/getDrug2/${hospitalId}`);
}