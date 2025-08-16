<template>
  <el-aside width="200px" id="asideNav">
      <el-menu active-text-color="#ffd04b" background-color="#3CA2E0" :default-active="currentPath" :router="true"
          unique-opened text-color="#fff">
          <template v-for="menu in menus" :key="menu.id">
              <el-sub-menu :index="menu.menusIndex">
                  <template #title>
                      <el-icon>
                          <!-- 动态获取图标 -->
                          <component :is="menu.icon" />
                      </el-icon>
                      <span>{{ menu.title }}</span>
                  </template>
                  <template v-for="child in menu.children" :key="child.id">
                      <el-menu-item :index="child.path">
                          <el-icon>
                              <component :is="child.icon"></component>
                          </el-icon>
                          {{ child.title }}
                      </el-menu-item>
                  </template>
              </el-sub-menu>
          </template>
      </el-menu>
  </el-aside>
</template>

<script setup>
import { watch, getCurrentInstance, computed } from 'vue';
import { useUserStore } from '../store/index.js';
import { useRoute } from 'vue-router';
const { proxy } = getCurrentInstance();
const userStore = useUserStore();
const route = useRoute();

// 获取菜单数据
const menus = computed(() => userStore.getMenus)

// 获取当前路由
const currentPath = computed(() => route.path);
// 监听浏览器直接输入路由，将此路由添加到tabs
watch(() => route.path, (newVal, oldVal) => {
  // 判断当前tab中是否已存在
  let index = userStore.getTabs.findIndex((tab) => tab.path === newVal);
  if (index !== -1 || newVal === '/login') {
      return; // 如果已存在或是登录页，则不添加
  }
  // 获取菜单名字（需要实现getMenuNameByUrl方法）
  const menuName = userStore.getMenuNameByUrl(newVal);
  // 添加新标签页
  userStore.addTab({
      title: menuName,
      path: newVal
  })
}, { immediate: true });
</script>

<style scoped>
#asideNav {
  display: flex;
  flex-direction: column;
  margin-top: 60px; /* 与头部高度对齐，垂直衔接 */
  
  /*  关键修正：强制贴边 */
  position: fixed; 
  top: 0;    /* 顶部对齐页面顶端 */
  left: 0;   /* 左侧对齐页面左端 */
  bottom: 0; /* 底部对齐页面底端 */
  width: 220px; /* 侧边栏宽度（按需调整） */
  
  background-color: #3CA2E0; 
  z-index: 99; /* 确保层级高于内容 */
}

/* 侧边栏名称文本（保持原有样式） */
#asideNav .logo-name p {
  font-weight: 800;
  height: 50px;
  line-height: 50px;
  text-align: center;
  font-size: 25px;
  margin: 0;
  color: #fff;
}

/* Element UI 菜单（保持原有样式） */
#asideNav .el-menu {
  flex: 1;          /* 填充剩余高度 */
  border-right: none; /* 移除右侧边框 */
  overflow-y: auto;  /* 内容溢出时滚动 */
}
</style>
