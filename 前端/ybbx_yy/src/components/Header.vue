<template>
    <el-header id="header">
      <div class="logo-name">
      <img src="../assets/logo.png" style="width: 40px;height: 40px;margin: 10px 0 0 -12px;">
      <!-- 动态判断后缀 -->
      <p>东软医保报销：{{ 
        user?.userId === 0 ? '管理' : 
        user?.userId === 1 ? '医院' : 
        '报销' 
      }}</p>
      </div>
      <el-dropdown split-button type="default">
        {{ user?.username||'未登录' }}
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item @click="logout">注销</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>  
    </el-header>
</template>
  
<script setup>
  import { getSessionStorage, setSessionStorage } from '../utils/common.js';
  import { useUserStore } from '../store/index.js';
  import { getCurrentInstance } from 'vue';
  
  const { proxy } = getCurrentInstance();
  const userStore = useUserStore();
  const user = getSessionStorage('user');
  
  const logout = () => {
      setSessionStorage('token', null)
      setSessionStorage('user', null)
      userStore.addMenus([]);
      userStore.clearTabs([]);
      proxy.$router.push('/login');
  };
</script>
  
<style scoped>
/* 1. 清除浏览器默认边距（全局生效，突破 scoped 限制） */
:global(body) {
  margin: 0 !important; /* 移除页面四周默认空隙 */
}

/* 2. 清除 Element UI 容器默认内边距（深度选择器穿透 scoped） */
::v-deep .el-container {
  padding: 0 !important; /* 强制覆盖组件默认内边距 */
}

#header {
  height: 62px; 
  line-height: 60px; 
  display: flex; 
  justify-content: space-between; 
  align-items: center; 
  
  /* 关键修正：强制贴边 */
  padding: 0 20px; /* 上下内边距0，左右20px（可调整数值） */
  margin: 0; /* 去掉外边距 */
  width: 100%; /* 强制占满父容器（冗余保险） */
  
  background-color: #3CA2E0; 
  border-bottom: 1px solid #eee; 
}

/* 左侧 Logo + 文字 容器（保持原有布局） */
#header .logo-name {
  display: flex;
  align-items: center;
  gap: 5px; /* Logo 与文字间距 */
}

#header .logo-name .logo-png {
  width: 40px;
  height: 40px;
}

#header .logo-name p {
  margin: 0;
  font-size: 16px;
  color: #ffffff;
  font-weight: 500;
}

/* 右侧注销按钮（保持原有样式） */
#header .el-dropdown {
  font-size: 14px;
  color: #666;
}
</style>