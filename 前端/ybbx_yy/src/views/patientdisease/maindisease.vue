<template>
  <div class="diagnosis-page">

    <div class="title" style="font-size: 25px;">主要诊断</div>
    <el-divider></el-divider>
    <!-- 修改：使用brName作为患者名称 -->
    <div class="title1" style="font-size: 25px;">选中的患者: {{ brName }}</div>
    <br>

    <div class="search-bar">
      <el-input
          v-model="queryName"
          placeholder="输入疾病名称搜索"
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

    <el-table
        :data="diagnosisList"
        border
        style="margin-top: 20px;"
    >
      <el-table-column prop="diseaseCode" label="疾病编码"  />
      <el-table-column prop="diseaseName" label="疾病名称"  />
      <el-table-column prop="icdCode" label="国际ICD编码"  />
      <el-table-column prop="diseaseType" label="疾病类型"  />
      <el-table-column label="操作" >
        <template #default="scope">
          <el-button
              type="primary"
              size="small"
              @click="addDiagnosis(scope.row)" 
          >
            增加诊断
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <br>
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
import { listAllDiagnosis, searchDiagnosisByName, addCustomerDiagnosis } from '../../api/diagnosisApi'

const route = useRoute()
const hospitalId = ref(route.query.hospitalId)
const brName = ref(route.query.brName)
const dignoseClass = '主要诊断'

const diagnosisList = ref([])
const queryName = ref('')
const total = ref(0)
const pageSize = 5
const currentPage = ref(1)

// 公用加载
const loadDiagnosis = async () => {
  const params = {
    currentPage: currentPage.value,
    pageSize: pageSize
  }
  let res
  if (queryName.value) {
    params.diseaseName = queryName.value
    res = await searchDiagnosisByName(params)
  } else {
    res = await listAllDiagnosis(params)
  }

  if (res.flag) {
    diagnosisList.value = res.data.records
    total.value = res.data.total
  }
}

// 只有点搜索按钮，才强制回第一页
const handleSearch = () => {
  currentPage.value = 1
  loadDiagnosis()
}

// 翻页
const handlePageChange = (page) => {
  currentPage.value = page
  loadDiagnosis()
}

// 添加诊断
// diagnosisType 先从路由或写死
const dignoseClassText = '主要诊断'

// 对应映射表
const dignoseClassMap = {
  '入院诊断': 0,
  '主要诊断': 1,
  '其他诊断': 2
}

// 调接口时
const addDiagnosis = async (row) => {
  if (!hospitalId.value) {
    ElMessage.warning('未选择患者,医院ID为空')
    return;
  }

  const icdCode = row.icdCode;
  if (!icdCode) {
    ElMessage.warning('疾病的ICD编码为空，请检查数据');
    return;
  }

  const payload = {
    hospitalId: hospitalId.value,
    icdCode: icdCode,
    dignoseClass: dignoseClassMap[dignoseClassText]  
  }

  const res = await addCustomerDiagnosis(payload)
  if (res.flag) {
    ElMessage.success('添加成功')
  } else {
    ElMessage.error('添加失败'+res.msg)
  }
}

onMounted(loadDiagnosis)
</script>

<style scoped>
.diagnosis-page {
  padding: 20px;
}
.search-bar {
  margin-bottom: 20px;
}
.title {
  font-weight: bold;
  font-size: 20px;
  text-align: left;
}
</style>