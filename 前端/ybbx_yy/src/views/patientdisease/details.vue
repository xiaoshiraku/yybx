<template>
  <div class="patient-container">
    <div class="title" style="font-size: 25px;">患者选择</div>
    <el-divider></el-divider>
    <div class="title1" style="font-size: 25px;">选中的患者:{{selectedPatient?.brName || '无'}}</div>
    <div class="diagnosis-buttons" style="margin-bottom: 20px;">
      <el-button type="primary" @click="goToDiagnosis('addisease')" :disabled="!selectedPatient">增加入院诊断</el-button>
      <el-button type="primary" @click="goToDiagnosis('maindisease')" :disabled="!selectedPatient">增加主要诊断</el-button>
      <el-button type="primary" @click="goToDiagnosis('otherdisease')" :disabled="!selectedPatient">增加其他诊断</el-button>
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
          <span>{{ scope.row.gender === 1 ? '女' : '男' }}</span>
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
                <el-input :value="selectedPatient.settlementType === 1 ? '医保' : '自费'" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="工作状态">
                <el-input :value="selectedPatient.employmentStatus === 1 ? '在职' : '退休'" disabled />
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
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { listAllPatients, searchPatientsByName, getPatientById, updatePatient } from '../../api/patientApi'
import { useRouter } from 'vue-router'

const patientList = ref([])
const queryName = ref('')
const total = ref(0)
const pageSize = 5
const currentPage = ref(1)
const selectedPatient = ref(null)
const selectedhospitalId = ref(null) // 保存选中患者ID用于跟踪
const patientTable = ref(null) // 表格引用
const router = useRouter()

// 取消选中患者
const cancelSelect = () => {
  selectedPatient.value = null
  selectedhospitalId.value = null
  patientTable.value?.clearCurrentRow()
}

const goToDiagnosis = (type) => {
  if (!selectedPatient.value) {
    ElMessage.warning('请先选中患者')
    return
  }
  router.push({
    path: `/patientdisease/${type}`,
    query: {
      hospitalId: selectedPatient.value.hospitalId,
      brName: selectedPatient.value.brName
    }
  })
}

// 统一处理搜索和分页（isSearch：是否是主动搜索，主动搜索时重置页码为1）
const handleSearch = async (isSearch = false) => {
  if (isSearch) {
    currentPage.value = 1 // 主动搜索/清除时，页码重置为1
  }
  const params = {
    currentPage: currentPage.value,
    pageSize: pageSize
  }
  let res
  // 根据搜索框内容决定调用哪个接口
  if (queryName.value) {
    params.brName = queryName.value
    res = await searchPatientsByName(params)
  } else {
    res = await listAllPatients(params)
  }
  if (res.flag) {
    patientList.value = res.data.records
    total.value = res.data.total
    syncSelectedStatus() // 同步选中状态
  }
}

// 分页切换处理
const handlePageChange = (page) => {
  currentPage.value = page // 分页切换时，直接设置页码
  handleSearch() // 此处isSearch默认是false，不会重置页码
}

// 同步选中状态（核心修复点）
const syncSelectedStatus = () => {
  if (!selectedhospitalId.value) return

  // 检查当前页是否存在选中的患者
  const matchedPatient = patientList.value.find(item => item.hospitalId === selectedhospitalId.value)
  
  if (matchedPatient) {
    // 存在则恢复选中状态和表单数据
    selectedPatient.value = matchedPatient
    patientTable.value?.setCurrentRow(matchedPatient)
  } else {
    // 不存在则彻底清除选中状态
    selectedPatient.value = null
    selectedhospitalId.value = null
    patientTable.value?.clearCurrentRow()
    ElMessage.info('选中的患者不在当前页，请重新选择')
  }
}

const handleSelect = (row) => {
  if (!row) {
    selectedPatient.value = null
    selectedhospitalId.value = null
    return
  }
  // 直接使用表格行数据，减少不必要的API请求
  selectedPatient.value = row
  selectedhospitalId.value = row.id
}

const rowClassName = ({ row }) => {
  return selectedhospitalId.value && selectedhospitalId.value === row.id ? 'row-active' : ''
}

const savePatient = async () => {
  const res = await updatePatient(selectedPatient.value)
  if (res.flag) {
    ElMessage.success('保存成功')
    handleSearch(true) // 保存后刷新数据（主动搜索，重置页码为1）
  } else {
    ElMessage.error('保存失败')
  }
}

// 初始加载：调用handleSearch(false)，不重置页码（保持currentPage=1）
onMounted(() => {
  handleSearch(false)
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