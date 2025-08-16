<template>
    <div class="login-bg">
        <div class="login">
            <div class="message">东软医疗保险报销平台：医保费用报销</div>
            <div class="darkbannerwrap"></div>
            <form @keyup.enter="userlogin">
                <input type="text" placeholder="用户名" v-model="loginForm.username">
                <hr class="hr15">
                <input type="password" placeholder="密码" v-model="loginForm.password">
                <hr class="hr15">
                
                <!-- 新增：验证码区域 -->
                <div class="captcha-group">
                    <input type="text" placeholder="验证码" v-model="loginForm.captcha">
                    <span class="captcha-exp">{{ captchaExpression }}</span>
                    <button type="button" class="refresh-btn" @click="generateCaptcha">↻</button>
                </div>
                
                <hr class="hr15">
                <input type="button" value="登录" style="width: 100%;" @click="userlogin">
            </form>
        </div>
    </div>
</template>

<script setup>
import { ref, getCurrentInstance, onMounted } from 'vue';
import { login } from '../api/userApi.js';
import { setSessionStorage } from '../utils/common.js';
import { useUserStore } from '../store/index.js';
import { ElMessage } from 'element-plus';

const { proxy } = getCurrentInstance();
const userStore = useUserStore();

// 登录表单数据（新增 captcha 字段）
let loginForm = ref({
    username: '',
    password: '',
    captcha: ''
});

// 验证码相关数据
let captchaExpression = ref(''); // 显示的运算表达式（如 2×1=?）
let captchaAnswer = ref(0);     // 正确答案（如 2）

// 生成验证码（随机乘法运算）
const generateCaptcha = () => {
    const a = Math.floor(Math.random() * 10) + 1; // 1-10 的随机数
    const b = Math.floor(Math.random() * 10) + 1;
    captchaExpression.value = `${a} × ${b} = ?`; // 拼接表达式
    captchaAnswer.value = a * b;                 // 计算正确答案
};

// 组件挂载时初始化验证码
onMounted(() => {
    generateCaptcha();
});

// 登录逻辑（新增验证码校验）
const userlogin = () => {
  // 1. 验证码校验（保持原有逻辑）
  if (!loginForm.value.captcha.trim()) {
    ElMessage.error('请输入验证码');
    return;
  }
  if (Number(loginForm.value.captcha) !== captchaAnswer.value) {
    ElMessage.error('验证码错误，请重新输入');
    generateCaptcha();
    loginForm.value.captcha = '';
    return;
  }

  // 2. 调用登录接口
  login(loginForm.value).then(res => {
    if (res.flag) {
      // 存储 Token 和用户信息（后端返回的用户对象包含 `userId`）
      setSessionStorage('token', res.message);
      setSessionStorage('user', res.data);
      userStore.addMenus(res.data.menuList);

      // 3. 提取 **后端实体类的字段名：userId**（与 `User` 类一致）
      const userId = res.data.userId; 
      let targetPath = '';

      // 4. 根据 userId 跳转不同页面
      switch (userId) {
        case 0:
          targetPath = '/data/ybyp';        // 管理角色
          break;
        case 1:
          targetPath = '/inhospital/inHospital'; // 医院角色（admin1 的 userId 是 1）
          break;
        case 2:
          targetPath = '/bxdata/ypbx';      // 报销角色
          break;
        default:
          ElMessage.error('未知用户类型，请联系管理员');
          return; // 阻止无效跳转
      }

      // 5. 执行跳转
      proxy.$router.push(targetPath);

    } else {
      ElMessage.error(res.message);
      generateCaptcha();
    }
  }).catch(() => {
    ElMessage.error('网络请求失败');
    generateCaptcha();
  });
};
</script>

<style scoped>

/* 登录页整体背景样式 */
.login-bg {
    width: 100vw;
    height: 100vh;
    background: url("../assets/logbg.jpg") no-repeat center;
    background-size: cover;
    overflow: hidden
}

/* 登录框主体样式 */
.login {
    margin: 180px auto 0 auto;     /* 向下移动180px */
    min-height: 400px;             /* 高度增加 */
    max-width: 500px;              /* 宽度增加 */
    padding: 30px;                 /* 内边距增加 */
    background-color: #fff;        /* 背景颜色为白色 */
    border-radius: 6px;            /* 边框圆角增加 */
    box-sizing: border-box;        /* 盒模型计算方式：宽度包含内边距和边框 */
}

/* 登录框标题样式 */
.login .message {
    margin: 0px 5px 25px 5px;      /* 增加底部间距 */
    padding: 15px 15px 15px 15px;  /* 增加内边距 */
    background: #44aff0;
    position: relative;
    color: #fff;
    font-size: 24px;               /* 增大字体 */
    text-align: center;            /* 标题居中 */
}

/* 输入框通用样式 */
.login input[type=password],
.login input[type=text],
select {
    border: 1px solid #DCDEE0;
    vertical-align: middle;
    border-radius: 4px;            /* 增加圆角 */
    height: 56px;                  /* 增加高度 */
    padding: 0 20px;               /* 增加左右内边距 */
    font-size: 16px;               /* 增大字体 */
    color: #555;
    outline: 0;
    width: 100%;
    box-sizing: border-box
}

/* 输入框聚焦状态样式 */
.login input[type=email]:focus,
.login input[type=file]:focus,
.login input[type=password]:focus,
.login input[type=text]:focus,
select:focus {
    border: 1px solid #44aff0
}

/* 按钮通用样式 */
.login input[type=button],
.login input[type=submit] {
    display: inline-block;
    vertical-align: middle;
    padding: 14px 24px;            /* 增加内边距 */
    margin: 0;
    font-size: 20px;               /* 增大字体 */
    line-height: 28px;             /* 增加行高 */
    text-align: center;
    white-space: nowrap;
    vertical-align: middle;
    cursor: pointer;
    color: #fff;
    background-color: #44aff0;
    border-radius: 4px;            /* 增加圆角 */
    border: none;
    -webkit-appearance: none;
    outline: 0;
    width: 100%;
    transition: all 0.3s;          /* 添加过渡效果 */
}

/* 按钮悬停效果 */
.login input[type=button]:hover,
.login input[type=submit]:hover {
    background-color: #2a94d4;     /* 悬停时颜色加深 */
    transform: translateY(-2px);   /* 轻微上浮 */
    box-shadow: 0 4px 12px rgba(0,0,0,0.1); /* 添加阴影 */
}

/* 分隔线样式 - 用于创建垂直间距 */
.login hr {
    background: #fff;
}

.login hr.hr15 {
    height: 20px;                  /* 增加高度 */
    border: none;
    margin: 0;
    padding: 0;
    width: 100%
}

.login hr.hr20 {
    height: 25px;                  /* 增加高度 */
    border: none;
    margin: 0;
    padding: 0;
    width: 100%
}

/* 验证码区域样式 */
.captcha-group {
    display: flex;          /* 使用Flex布局实现水平排列 */
    align-items: center;    /* 垂直居中对齐 */
    justify-content: space-between; /* 均匀分布子元素 */
}

/* 验证码表达式显示样式 */
.captcha-exp {
    margin: 0 15px;         /* 增加左右间距 */
    font-size: 18px;        /* 增大字体 */
    color: #333;            /* 深灰色文本 */
}

/* 刷新验证码按钮样式 */
.refresh-btn {
    padding: 8px 12px;      /* 增加内边距 */
    cursor: pointer;        /* 鼠标指针样式 */
    border: 1px solid #DCDEE0; /* 边框 */
    background-color: #fff; /* 白色背景 */
    border-radius: 4px;     /* 增加圆角 */
    font-size: 18px;        /* 增大字体 */
    transition: all 0.3s;   /* 过渡动画效果 */
}

/* 刷新按钮悬停状态样式 */
.refresh-btn:hover {
    border-color: #44aff0;  /* 边框颜色变化 */
    color: #44aff0;         /* 文本颜色变化 */
    background-color: #f5f9fd; /* 背景色变化 */
}
</style>