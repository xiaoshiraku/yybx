import component from "element-plus/es/components/tree-select/src/tree-select-option.mjs"
import { createRouter, createWebHistory } from "vue-router"

const routes = [
    {
        // 路由重定向
        path: "/",
        redirect: "/login"
    },
    {
        path: "/login",
        component: () => import("../views/Login.vue")
    },
    {
        path: "/home",
        component: () => import("../views/layout/LayOut.vue"),
         children: [
            {
                 path: "/inhospital/inHospital",
                 component: () => import("../views/inhospital/InHospital.vue"),
            },
            {
                 path: "/patientdisease/details",
                 component: () => import("../views/patientdisease/details.vue"),
            },
            {
                 path: "/patientdisease/addisease",
                 component: () => import("../views/patientdisease/addisease.vue")
            },
            {
                 path: "/patientdisease/maindisease",
                 component: () => import("../views/patientdisease/maindisease.vue")
            },
            {
                 path: "/patientdisease/otherdisease",
                 component: () => import("../views/patientdisease/otherdisease.vue")
            },
            {
                 path: "/patientorder/details",
                 component: () => import("../views/order/chosePatient.vue")
            },
            {
                 path: "/patientorder/drug",
                 component: () => import("../views/order/drug.vue")
            },
            {
                 path: "/patientorder/diagnosis",
                 component: () => import("../views/order/project.vue")
            },
            {
                 path: "/patientorder/service",
                 component: () => import("../views/order/service.vue")
            },
            {
                 path: "/data/ybyp",
                 component: () => import("../views/data/Ybyp.vue")
            },
            {
                 path: "/data/ybyp/edit",
                 name: 'YbypEdit',
                 component: () => import("../views/data/YbypEdit.vue")
            },
            {
                 path: "/data/ybyp/add",
                 name: 'YbypAdd',
                 component: () => import("../views/data/YbypAdd.vue")
            },
            {
                 path: "/data/zlxm",
                 name: 'Zlxm',
                 component: () => import("../views/data/Zlxm.vue")
            },
            {
                 path: "/data/zlxm/edit",
                 name: 'ZlxmEdit',
                 component: () => import("../views/data/ZlxmEdit.vue")
            },
            {
                 path: "/data/zlxm/add",
                 name: 'ZlxmAdd',
                 component: () => import("../views/data/ZlxmAdd.vue")
            },
            {
                 path: "/data/ylfwss",
                 name: 'Ylfwss',
                 component: () => import("../views/data/Ylfwss.vue")
            },
            {
                 path: "/data/ylfwss/edit",
                 name: 'YlfwssEdit',
                 component: () => import("../views/data/YlfwssEdit.vue")
            },
            {
                 path: "/data/ylfwss/add",
                 name: 'YlfwssAdd',
                 component: () => import("../views/data/YlfwssAdd.vue")
            },
            {
                 path: "/bxdata/ypbx",
                 component: () => import("../views/bxdata/Ypbx.vue")
            },
            {
                 path: "/bxdata/first",
                 component: () => import("../views/bxdata/First.vue")
            },
            {
                 path: "/bxdata/second",
                 component: () => import("../views/bxdata/Second.vue")
            },
            {
                 path: "/bxdata/third",
                 component: () => import("../views/bxdata/Third.vue")
            },
            {
                 path: "/patient/patientManage",
                 component: () => import("../views/patientManage/PatientManage.vue")
            },
            {
                path: "/patient/costbx",
                component: () => import("../views/costbx/Costbx.vue")
            },
            {
                path: "/patient/patientCost",
                component: () => import("../views/patientCost/PatientCost.vue")
            }
         ]
    },
    {
        path: "/:catchAll(.*)*",
        component: () => import("../views/error/NotFound.vue")
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

export default router