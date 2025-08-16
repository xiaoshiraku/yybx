import http from '../request/request.js';


export const login = (data) => {
    return http.post('/user/login', data);
}

