<template>
  <div class="patient-container">
    <div class="title" style="font-size: 25px;">患者选择</div>
    <el-divider></el-divider>
    <div class="title1" style="font-size: 25px;">选中的患者: {{ selectedPatient?.brName || '无' }}</div>
    <div class="diagnosis-buttons" style="margin-bottom: 20px;">
      <el-button type="primary" @click="goToOrder('drug')" :disabled="!selectedPatient">增加药品处方医嘱</el-button>
      <el-button type="primary" @click="goToOrder('diagnosis')" :disabled="!selectedPatient">增加医疗项目医嘱</el-button>
      <el-button type="primary" @click="goToOrder('service')" :disabled="!selectedPatient">增加医疗服务医嘱</el-button>
      <el-button type="warning" @click="cancelSelect" :disabled="!selectedPatient">取消选中患者</el-button>
    </div>
    <el-divider></el-divider>
    <div class="header">
      <el-input
        v-model="queryName"
        placeholder="请输入患者姓名搜索"
        style="width: 300px;"
        @keyup.enter="() => handleSearch(true)"
        clearable
        @clear="() => handleSearch(true)"
      >
        <template #append>
          <el-button @click="() => handleSearch(true)">搜索</el-button>
        </template>
      </el-input>
    </div>

    <el-table
      ref="patientTable"
      :data="patientList"
      border
      highlight-current-row
      @current-change="handleSelect"
      :row-class-name="rowClassName"
      style="margin-top: 20px;"
    >
      <el-table-column prop="hospitalId" label="住院号" width="120" />
      <el-table-column prop="brName" label="姓名" width="120" />
      <el-table-column prop="idCard" label="身份证号" width="180" />
      <el-table-column prop="gender" label="性别" width="80">
        <template #default="scope">
          <span>{{ scope.row.gender === 0 ? '男' : '女' }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="employmentStatus" label="工作状态" width="100">
        <template #default="scope">
          <span>{{ scope.row.employmentStatus === 0 ? '在职' : '退休' }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="settlementType" label="结算类别" width="100">
        <template #default="scope">
          <span>{{ scope.row.settlementType === 0 ? '医保' : '自费' }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="admissionTime" label="入院时间" width="150">
        <template #default="scope">
          <span>{{ scope.row.admissionTime }}</span>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination">
      <el-pagination
        background
        layout="prev, pager, next"
        :total="total"
        :page-size="pageSize"
        @current-change="handlePageChange"
      />
    </div>

    <transition name="fade">
      <div v-if="selectedPatient" class="detail-card">
        <h3>选中患者详细信息</h3>
        <el-form :model="selectedPatient" label-width="100px">
          <el-row :gutter="20">
            <el-col :span="8">
              <el-form-item label="住院号">
                <el-input v-model="selectedPatient.hospitalId" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="姓名">
                <el-input v-model="selectedPatient.brName" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="身份证号">
                <el-input v-model="selectedPatient.idCard" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="年龄">
                <el-input-number v-model="selectedPatient.age" :min="0" style="width: 100%;" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="性别">
                <el-radio-group v-model="selectedPatient.gender">
                  <el-radio :label="0">男</el-radio>
                  <el-radio :label="1">女</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="地址">
                <el-input v-model="selectedPatient.address" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="结算类别">
                <el-input :value="selectedPatient.settlementType === 0 ? '医保' : '自费'" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="工作状态">
                <el-input :value="selectedPatient.employmentStatus === 0 ? '在职' : '退休'" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="入院时间">
                <el-input v-model="selectedPatient.admissionTime" disabled />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
        <el-button type="primary" @click="savePatient">保存修改</el-button>
      </div>
    </transition>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { listAllPatients, searchPatientsByName, updatePatient } from '../../api/patientApi'
import { useRouter } from 'vue-router'

const patientList = ref([])
const queryName = ref('')
const total = ref(0)
const pageSize = ref(5)
const currentPage = ref(1)
const selectedPatient = ref(null)
const patientTable = ref(null)
const router = useRouter()

// 取消选中患者
const cancelSelect = () => {
  selectedPatient.value = null
  patientTable.value?.clearCurrentRow()
}

// 跳转医嘱页面（统一传递 hospitalId）
const goToOrder = (type) => {
  if (!selectedPatient.value) {
    ElMessage.warning('请先选中患者')
    return
  }
  const { hospitalId, brName } = selectedPatient.value
  router.push({
    path: `/patientorder/${type}`,
    query: {
      hospitalId: hospitalId, // 业务主键：住院号
      brName: brName
    }
  })
}

// 搜索与分页处理
const handleSearch = async (isSearch = false) => {
  if (isSearch) currentPage.value = 1
  const params = {
    currentPage: currentPage.value,
    pageSize: pageSize.value
  }
  if (queryName.value) params.brName = queryName.value

  const res = queryName.value 
    ? await searchPatientsByName(params) 
    : await listAllPatients(params)
  
  if (res.flag) {
    patientList.value = res.data.records
    total.value = res.data.total
  }
}

// 分页切换
const handlePageChange = (page) => {
  currentPage.value = page
  handleSearch()
}

// 表格行选中事件
const handleSelect = (row) => {
  selectedPatient.value = row // 直接存储整行数据
}

// 行样式：标记选中行
const rowClassName = ({ row }) => {
  return selectedPatient.value && selectedPatient.value.hospitalId === row.hospitalId 
    ? 'row-active' 
    : ''
}

// 保存患者信息（如需同步后端，确保接口参数正确）
const savePatient = async () => {
  const res = await updatePatient(selectedPatient.value)
  if (res.flag) {
    ElMessage.success('保存成功')
    handleSearch(true) // 刷新数据
  } else {
    ElMessage.error('保存失败')
  }
}

// 监听分页变化（可选优化，确保数据加载）
watch([currentPage, queryName], () => {
  handleSearch()
})

onMounted(() => {
  handleSearch() // 初始加载
})
</script>

<style scoped>
.patient-container {
  padding: 20px;
}
.header {
  margin-bottom: 20px;
}
.detail-card {
  margin-top: 20px;
  padding: 20px;
  border: 1px solid #eee;
  border-radius: 6px;
  background: #f9f9f9;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
  transition: all 0.3s ease;
  box-sizing: border-box;
}
.row-active {
  background-color: #f0f9eb !important;
}
.fade-enter-active, .fade-leave-active {
  transition: all 0.3s ease;
}
.fade-enter-from, .fade-leave-to {
  opacity: 0;
  transform: translateY(-10px);
}
.title {
  font-weight: bold;
  font-size: 20px;
  text-align: left;
}
</style>