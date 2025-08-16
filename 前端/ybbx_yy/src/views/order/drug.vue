<template>
  <div class="medicine-page">
    <div class="title" style="font-size: 25px;">增加药品处方医嘱</div>
    <el-divider></el-divider>
    <div class="title1" style="font-size: 20px;">医嘱患者: {{ brName }}</div>
    <br />

    <!-- 搜索栏 -->
    <div class="search-bar">
      <el-input
          v-model="queryName"
          placeholder="输入药品名称搜索"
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

    <!-- 表格  -->
    <el-table :data="medicineList" border style="margin-top: 20px;">
      <el-table-column prop="drugClass" label="药品类型" />
      <el-table-column prop="cnName" label="药品名称" />
      <el-table-column prop="tradeName" label="品名" />
      <el-table-column prop="specification" label="规格" />
      <el-table-column prop="unit" label="单位" />
      <el-table-column prop="paymentStandard" label="价格" />
      <el-table-column prop="manufacturer" label="生产厂家" />
      <el-table-column prop="remarks" label="备注" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button
              type="primary"
              size="small"
              @click="addMedicineOrder(scope.row)"
          >
            给患者增加药品医嘱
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
import { listAllMedicine, searchMedicine, addCustomerMedicine } from '../../api/medicineApi'

// 接收路由参数：hospitalId（患者住院号）、brName（患者姓名）
const route = useRoute()
const hospitalId = ref(route.query.hospitalId) 
const brName = ref(route.query.brName)         

const medicineList = ref([])
const queryName = ref('')
const total = ref(0)
const pageSize = 5
const currentPage = ref(1)

// 加载药品列表
const loadMedicine = async () => {
  const params = {
    currentPage: currentPage.value,
    pageSize: pageSize
  }
  if (queryName.value) {
    params.cnName = queryName.value
    const res = await searchMedicine(params)
    if (res.flag) {
      medicineList.value = res.data.records
      total.value = res.data.total
    }
  } else {
    const res = await listAllMedicine(params)
    if (res.flag) {
      medicineList.value = res.data.records
      total.value = res.data.total
    }
  }
}

// 搜索触发
const handleSearch = () => {
  currentPage.value = 1
  loadMedicine()
}

// 分页切换
const handlePageChange = (page) => {
  currentPage.value = page
  loadMedicine()
}

// 增加药品医嘱（核心修正：传参字段与后端对齐）
const addMedicineOrder = async (row) => {
  // 1. 校验患者标识是否存在
  if (!hospitalId.value) {
    ElMessage.warning('未选择患者（缺少住院号）');
    return;
  }
  // 2. 提取药品主键ID（表格行的id对应后端ybyp_id）
  const ybypId = row.id; 
  if (!ybypId) {
    ElMessage.warning('药品ID为空，请检查数据');
    return;
  }
  // 3. 构造请求体：字段名与后端DTO严格对齐
  const payload = {
    hospitalId: hospitalId.value, // 对应后端 hospital_id
    ybypId: ybypId               // 对应后端 ybyp_id（药品主键）
  };
  // 4. 调用接口
  const res = await addCustomerMedicine(payload);
  if (res.flag) {
    ElMessage.success('药品医嘱添加成功');
  } else {
    ElMessage.error(`添加失败：${res.msg || '未知错误'}`);
  }
}

onMounted(() => {
  loadMedicine()
})
</script>

<style scoped>
.medicine-page {
  padding: 20px;
}
.search-bar {
  margin-bottom: 20px;
}
.title {
  font-weight: bold;
}
</style>