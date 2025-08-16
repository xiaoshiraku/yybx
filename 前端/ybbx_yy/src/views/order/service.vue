<template>
  <div class="servedevice-page">
    <div class="title" style="font-size: 25px;">医疗服务医嘱</div>
    <el-divider/>
    <!-- 修正：显示从路由接收的患者姓名 -->
    <div class="title1" style="font-size: 20px;">医嘱患者: {{ brName }}</div>
    <br />

    <!-- 搜索栏 -->
    <div class="search-bar">
      <el-input
          v-model="queryName" 
          placeholder="输入服务设施名称搜索"
          style="width: 300px;"
          @keyup.enter="handleSearch"
          clearable
          @clear="handleSearch"
      >
        <template #append>
          <el-button @click="handleSearch">搜索</el-button>
        </template>
      </el-input>
    </div>

    <!-- 表格 -->
    <el-table :data="serveDeviceList" border style="margin-top: 20px;">
      <el-table-column prop="itemCode" label="项目编码" />
      <el-table-column prop="nationalStandardCode" label="国家编码" />
      <el-table-column prop="itemName" label="项目名称" />
      <el-table-column prop="itemContent" label="项目说明" />
      <el-table-column prop="pricingUnit" label="单位" />
      <el-table-column prop="price" label="价格(元)" />
      <el-table-column prop="explanation" label="备注" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button
              type="primary"
              size="small"
              @click="addServeDevice(scope.row)" 
          >
            增加医嘱
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <br />
    <div class="pagination">
      <el-pagination
          background
          layout="prev, pager, next"
          :total="total"
          :page-size="pageSize"
          :current-page="currentPage"
          @current-change="handlePageChange"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import {
  listAllServedevice,
  searchServedevice,
  addCustomerServedevice
} from '../../api/serviceApi.js'

// 1. 统一接收路由参数：hospitalId（患者住院号）、brName（患者姓名）
const route = useRoute()
const hospitalId = ref(route.query.hospitalId) 
const brName = ref(route.query.brName)         

const serveDeviceList = ref([])
const queryName = ref('')
const total = ref(0)
const pageSize = 5
const currentPage = ref(1)

// 2. 加载医疗服务项目列表（逻辑不变，仅参数名统一）
const loadServeDevice = async () => {
  const params = {
    currentPage: currentPage.value,
    pageSize: pageSize
  }
  if (queryName.value) {
    params.itemName = queryName.value
    const res = await searchServedevice(params)
    if (res.flag) {
      serveDeviceList.value = res.data.records
      total.value = res.data.total
    }
  } else {
    const res = await listAllServedevice(params)
    if (res.flag) {
      serveDeviceList.value = res.data.records
      total.value = res.data.total
    }
  }
}

// 3. 搜索触发（逻辑不变）
const handleSearch = () => {
  currentPage.value = 1
  loadServeDevice()
}

// 4. 分页切换（逻辑不变）
const handlePageChange = (page) => {
  currentPage.value = page
  loadServeDevice()
}

// 5. 添加医疗服务医嘱（核心修正：传参字段与后端对齐）
const addServeDevice = async (row) => {
  // 校验患者标识是否存在
  if (!hospitalId.value) {
    ElMessage.warning('未选择患者（缺少住院号）');
    return;
  }
  // 提取医疗服务项目主键ID（表格行的id对应后端ylfwxm_id）
  const ylfwxmId = row.id; 
  if (!ylfwxmId) {
    ElMessage.warning('医疗服务项目ID为空，请检查数据');
    return;
  }
  // 构造请求体：字段名与后端DTO严格对齐
  const payload = {
    hospitalId: hospitalId.value, // 对应后端 hospital_id
    ylfwxmId: ylfwxmId           // 对应后端 ylfwxm_id（医疗服务项目主键）
  };
  // 调用接口
  const res = await addCustomerServedevice(payload);
  if (res.flag) {
    ElMessage.success('医疗服务医嘱添加成功');
  } else {
    ElMessage.error(`添加失败：${res.msg || '未知错误'}`);
  }
}

onMounted(() => {
  loadServeDevice()
})
</script>

<style scoped>
.servedevice-page {
  padding: 20px;
}
.search-bar {
  margin-bottom: 20px;
}
.title {
  font-weight: bold;
  text-align: left;
}
</style>