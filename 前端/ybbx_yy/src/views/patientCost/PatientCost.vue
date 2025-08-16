<template>
    <div class="page-container">
      <!-- 左侧参保人员信息区域 -->
      <div class="left-panel">
        <div class="search-header">
          <h2>参保人员信息管理</h2>
          <div class="search-bar">
            <el-input 
              v-model="condition.brName" 
              placeholder="患者姓名" 
              clearable 
              class="search-input"
            />
            <el-button type="primary" @click="handleSearch">搜索</el-button>
          </div>
        </div>
  
        <el-table 
          :data="tableData" 
          border 
          style="width: 100%; margin-top: 20px;"
          @row-click="handleRowSelect"
        >
          <el-table-column 
            label="序号" 
            type="index" 
            width="60" 
            align="center"
          />
          <el-table-column 
            label="住院号" 
            prop="hospitalId" 
            align="center"
          />
          <el-table-column 
            label="姓名" 
            prop="brName" 
            align="center"
          />
          <el-table-column 
            label="身份证" 
            prop="idCard" 
            align="center"
          />
          <el-table-column 
            label="性别" 
            prop="gender" 
            align="center"
          />
          <el-table-column 
            label="年龄" 
            prop="age" 
            align="center"
          />
        </el-table>
  
        <div style="margin-top:15px" v-if="tableData.length>0">
                  <el-pagination
                    :page-size="page.pageSize"
                    background
                    :current-page="page.currentPage"
                    layout=" prev, pager, next"
                    :total="page.total"
                    @current-change="handleChange"
                  />
       </div>
      </div>
  
      <!-- 右侧费用详情区域 -->
      <div class="right-panel">
        <h2>费用详情</h2>
        <div class="tips">请点击左侧参保人员列表选择</div>
  
        <!-- 费用详情双表格区域 -->
        <div class="fee-tables">
          <div class="table-section">
            <h3>药品费用信息详情</h3>
            <el-table 
              :data="drugFeeTable" 
              border 
              style="width: 100%;"
            >
              <el-table-column 
                label="药品名称" 
                prop="cnName" 
                align="center"
              />
              <el-table-column 
                label="规格" 
                prop="specification" 
                align="center"
              />
              <el-table-column 
                label="单价" 
                prop="unit" 
                align="center"
              />
              <el-table-column 
                label="生产单位" 
                prop="manufacturer" 
                align="center"
              />
              <el-table-column 
                label="标准价格" 
                prop="paymentStandard" 
                align="center"
              />
            </el-table>
          </div>
  
          <div class="table-section">
            <h3>诊疗项目费用信息</h3>
            <el-table 
              :data="treatmentFeeTable" 
              border 
              style="width: 100%;"
            >
              <el-table-column 
                label="项目名称" 
                prop="itemName" 
                align="center"
              />
              <el-table-column 
                label="项目编码" 
                prop="itemCode" 
                align="center"
              />
              <el-table-column 
                label="除外内容" 
                prop="exclusionContent" 
                align="center"
              />
              <el-table-column 
                label="计价单位" 
                prop="pricingUnit" 
                align="center"
              />
              <el-table-column 
                label="价格" 
                prop="price" 
                align="center"
              />
            </el-table>
          </div>
        </div>
  
        <el-button type="primary" class="modify-btn" @click="navigateToCostBx">费用报销</el-button>
      </div>
    </div>
  </template>
  

  <script setup>
  import { ref,onMounted } from 'vue'
  import { findPatient,getDrugList,getZlxmList } from '../../api/patientApi';
  import { useRouter } from 'vue-router'
  import { ElMessage } from 'element-plus';

  const router = useRouter()

  let page = ref({
  total: 0,
  currentPage: 1,
  pageSize: 6,
  pageCount: 0
});

let selectHospitalId = ref();

  let condition = ref({
  brName: '',
  currentPage: 1,
  pageSize: 5
});
  // 模拟表格数据
  let tableData = ref([

  ])
  
  const drugFeeTable = ref([
  ])
  
  const treatmentFeeTable = ref([
    { itemName: '血常规', itemCode: 'T001', price: 35, quantity: 1, totalPrice: 35 },
    { itemName: '心电图', itemCode: 'T002', price: 40, quantity: 1, totalPrice: 40 }
  ])
  
  // 响应式数据
  const searchName = ref('')
  const formData = ref({})
  
  // 模拟方法
  const handleSearch = () => {
    condition.value.currentPage = 1; // 重置为第一页
  fetchPatientData();
  }
  
  const handleRowSelect = (row) => {
    selectHospitalId = row.hospitalId 
    getDrugList(row.hospitalId).then(res => {
      drugFeeTable.value = res.data.data || [];
    });
    getZlxmList(row.hospitalId).then(res => {
      treatmentFeeTable.value = res.data.data || [];
    });
  }
  
  const handleChange = (val) => {
  condition.value.currentPage = val;
  page.currentPage = val;
  fetchPatientData();
}
  
const navigateToCostBx = () => {
    if (selectHospitalId) {
    router.push({
      path: '/patient/costbx',
      query: { hospitalId: selectHospitalId }
    })
  } else {
    ElMessage.warning('请选中表格中的患者')
  }
}

  onMounted(() => {
  fetchPatientData();
});

const fetchPatientData = () => {
  findPatient(condition.value).then(res => {
   tableData.value = res.data.records;
   page.value.total = res.data.total;
   page.value.currentPage = res.data.current;
    page.value.pageSize = res.data.size;
    page.value.pageCount = res.data.pages;
  });}
  </script>



  <style scoped>
  .page-container {
    display: flex;
    padding: 20px;
    gap: 20px;
    min-height: calc(100vh - 64px);
  }
  
  /* 左侧区域样式 */
  .left-panel {
    flex: 1;
    min-width: 500px;
  }
  
  .search-header {
    display: flex;
    flex-direction: column;
    gap: 10px;
  }
  
  .search-bar {
    display: flex;
    align-items: center;
    gap: 10px;
  }
  
  .search-input {
    width: 240px;
  }
  
  /* 表格基础样式 */
  .el-table {
    --el-table-header-text-color: #666;
    --el-table-row-hover-bg: #f8f9fa;
  }
  
  /* 右侧区域样式 */
  .right-panel {
    flex: 1.2;
    min-width: 600px;
    display: flex;
    flex-direction: column;
    gap: 20px;
  }
  
  .info-form {
    background: #fff;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  }
  
  .fee-tables {
    display: flex;
    flex-direction: column;
    gap: 30px;
  }
  
  .table-section {
    background: #fff;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  }
  
  .table-section h3 {
    margin-bottom: 15px;
    font-size: 16px;
    font-weight: 500;
  }
  
  .modify-btn {
    align-self: flex-start;
    margin-top: 10px;
  }
  
  /* 响应式适配 */
  @media (max-width: 1200px) {
    .page-container {
      flex-direction: column;
    }
    .left-panel, .right-panel {
      min-width: auto;
    }
    .fee-tables {
      flex-direction: column;
    }
  }
  </style>
  
