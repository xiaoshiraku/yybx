<template>
  <div class="clinicitem-page">
    <div class="title" style="font-size: 25px;">增加医疗项目医嘱</div>
    <el-divider/>
    <!-- 修正：显示从路由接收的患者姓名 -->
    <div class="title1" style="font-size: 20px;">医嘱患者: {{ brName }}</div>
    <br />

    <!-- 搜索栏 -->
    <div class="search-bar">
      <el-input
          v-model="queryName"
          placeholder="输入项目名称搜索"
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
    <el-table :data="clinicitemList" border style="margin-top: 20px;">
      <el-table-column prop="itemCode" label="项目编码" />
      <el-table-column prop="nationalStandardCode" label="国家编码" />
      <el-table-column prop="itemName" label="项目名称" />
      <el-table-column prop="financialClassification" label="项目类型" />
      <el-table-column prop="pricingUnit" label="单位" />
      <el-table-column prop="price" label="价格" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button
              type="primary"
              size="small"
              @click="addClinicitem(scope.row)" 
          >
            给患者增加诊疗项目医嘱
          </el-button>
        </template>
      </el-table-column>
    </el-table>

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
  listAllProject as listAllClinicitem,
  searchProject as searchClinicitem,
  addCustomerProject as addCustomerClinicitem
} from '../../api/projectApi.js'

// 1. 统一接收路由参数：hospitalId（患者住院号）、brName（患者姓名）
const route = useRoute()
const hospitalId = ref(route.query.hospitalId) 
const brName = ref(route.query.brName)         

const clinicitemList = ref([])
const queryName = ref('')
const total = ref(0)
const pageSize = 5
const currentPage = ref(1)

// 2. 加载诊疗项目列表（逻辑不变，仅参数名统一）
const loadClinicitem = async () => {
  const params = {
    currentPage: currentPage.value,
    pageSize: pageSize
  }
  if (queryName.value) {
    params.itemName = queryName.value
    const res = await searchClinicitem(params)
    if (res.flag) {
      clinicitemList.value = res.data.records
      total.value = res.data.total
    }
  } else {
    const res = await listAllClinicitem(params)
    if (res.flag) {
      clinicitemList.value = res.data.records
      total.value = res.data.total
    }
  }
}

// 3. 搜索触发（逻辑不变）
const handleSearch = () => {
  currentPage.value = 1
  loadClinicitem()
}

// 4. 分页切换（逻辑不变）
const handlePageChange = (page) => {
  currentPage.value = page
  loadClinicitem()
}

// 5. 添加诊疗项目医嘱（核心修正：传参字段与后端对齐）
const addClinicitem = async (row) => {
  // 校验患者标识是否存在
  if (!hospitalId.value) {
    ElMessage.warning('未选择患者（缺少住院号）');
    return;
  }
  // 提取诊疗项目主键ID（表格行的id对应后端zlxm_id）
  const zlxmId = row.id; 
  if (!zlxmId) {
    ElMessage.warning('诊疗项目ID为空，请检查数据');
    return;
  }
  // 构造请求体：字段名与后端DTO严格对齐
  const payload = {
    hospitalId: hospitalId.value, // 对应后端 hospital_id
    zlxmId: zlxmId               // 对应后端 zlxm_id（诊疗项目主键）
  };
  // 调用接口
  const res = await addCustomerClinicitem(payload);
  if (res.flag) {
    ElMessage.success('诊疗项目医嘱添加成功');
  } else {
    ElMessage.error(`添加失败：${res.msg || '未知错误'}`);
  }
}

onMounted(() => {
  loadClinicitem()
})
</script>

<style scoped>
.clinicitem-page {
  padding: 20px;
}
.search-bar {
  margin-bottom: 20px;
}
.title {
  font-weight: bold;
}
</style>