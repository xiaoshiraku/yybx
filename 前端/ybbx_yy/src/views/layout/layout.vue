<template>
  <!-- 使用 direction="vertical" 确保垂直布局 -->
  <el-container direction="vertical" class="main-container">
    <!-- 头部区域 -->
    <Header></Header>
    
    <!-- 主体区域：使用 flex 布局 -->
    <el-container class="content-container">
      <el-aside width="200px" class="aside-container">
        <Aside></Aside>
      </el-aside>
      
      <!-- 主内容区域 - 添加弹性布局和滚动 -->
      <el-main class="main-content">
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import Aside from '../../components/Aside.vue';
import Header from '../../components/Header.vue';
</script>

<style scoped>
/* 主容器设置100vh高度 */
.main-container {
  min-height: 100vh;
}

/* 内容容器设置flex和最小高度 */
.content-container {
  flex: 1;
  min-height: calc(100vh - 60px); /* 减去header高度 */
}

/* 侧边栏样式 */
.aside-container {
  background-color: #545c64;
  color: white;
}

/* 主内容区域样式 */
.main-content {
  padding: 20px;
  overflow: auto; /* 允许内容滚动 */
}
</style>

<style>
/* 全局样式 */
body {
  margin: 0;
  font-family: Arial, sans-serif;
}

/* Vue3 深度选择器新语法 */
:deep(.el-container) {
  padding: 0;
}
</style>