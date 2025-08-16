<template>
  <div class="costbx-root">
    <div class="page-title">
      参保人员费用报销详情
      <el-button type="primary" @click="returnPage">返回</el-button>
    </div>
    <div class="user-info">
      <div class="info-item">
        <span class="label">姓名：</span>
        <span class="value">{{patientInfo.brName}}</span>
      </div>
      <div class="info-item">
  <span class="label">性别：</span>
  <span class="value">{{ patientInfo.gender === 0 ? '男' : '女' }}</span>
</div>
      <div class="info-item">
        <span class="label">住院号：</span>
        <span class="value">{{patientInfo.hospitalId}}</span>
      </div>
      <div class="info-item">
        <span class="label">报销费用：</span>
        <span class="value">{{ patientInfo.cost.toFixed(2) }}</span>
      </div>
    </div>
    <div class="diagnosis-info">
      <div class="diagnosis-item">
        <span class="label">入院诊断：</span>
        <span class="value">{{ admission[0]?.diseaseName || '无' }}</span>
      </div>
      <div class="diagnosis-item">
        <span class="label">主要诊断：</span>
        <span class="value">{{ main[0]?.diseaseName || '无' }}</span>
      </div>
      <div class="diagnosis-item">
        <span class="label">其他诊断：</span>
        <span class="value">{{ other[0]?.diseaseName || '无' }}</span>
      </div>
    </div>
    <div class="chart-container">
      <div class="chart-item">
        <div class="chart-title">药品费用占比</div>
        <div class="chart" id="drug-cost-chart"></div>
      </div>
      <div class="chart-item">
        <div class="chart-title">报销类型占比</div>
        <div class="chart" id="reimburse-type-chart"></div>
      </div>
    </div>
  </div> 
</template>
  
 <script setup>
  import { ref,onMounted,computed,onUnmounted } from 'vue';
  import * as echarts from 'echarts';
  import { useRouter } from 'vue-router';
  import { findPatient,getDrug2List,getZlxmList,getDieaseList,getYlfwxmList } from '../../api/patientApi';
  import { listAllYpbx, deleteYpbx, updateYpbx, addYpbx } from '../../api/ypbxApi';
  import { ElMessage } from 'element-plus';
  
// 在组件顶层声明图表实例变量（关键修复）
let drugChartInstance = null; // 药品费用饼图实例
let reimburseChartInstance = null; // 报销类型饼图实例

  const router = useRouter();
  let admission = ref([]); // 入院诊断（dignoseClass=0）
  let main = ref([]);      // 主要诊断（dignoseClass=1）
  let other = ref([]);     // 其他诊断（dignoseClass=2） 

  let diseaseList = ref([]);
  let ylfwxmList = ref([]);
  let zlxmList = ref([]);

  let data1= ref(10);
  let data2 = ref(10);
  let data3 = ref(10);
  let data4 = ref(10);
  let data5 = ref(10);
  let data6 = ref(10);
  let totalCost = ref(10)

  let patientInfo = ref({
       brName:"张三",
       gender: 0,
       hospitalId: router.currentRoute.value.query.hospitalId,
       // hospitalId: "HOSP2025001",
       cost: 8291.59
  })

  const page = ref({
    currentPage: 1,
    pageSize: 10,
    total: 0
});

  let ypbxList = ref([]);
const getYpbxList = () => {
    listAllYpbx(page.value).then(res => { 
        ypbxList.value = res.data.records;
        page.value.total = res.data.total;
    });
}

  let  drugFeeTable = ref([
  ])


  let condition = ref({
    currentPage: 1,
    pageSize: 1,
    hospitalId: router.currentRoute.value.query.hospitalId,
    //hospitalId: "HOSP2025001"
  })

  const getPieChart1Data = () => {
    getDrug2List(condition.value.hospitalId).then(res => {
    drugFeeTable.value = res.data.data || [];
    
    // 初始化累加器为数值类型
    data1.value = 0; // 甲类总金额
    data2.value = 0; // 乙类总金额
    data3.value = 0; // 丙类总金额
    
    console.log("drugFeeTable:", drugFeeTable.value);
    drugFeeTable.value.forEach(item => {
      // 确保paymentStandard是数值类型
      const payment = parseFloat(item.paymentStandard) || 0;
      
      switch (item.drugClass) {
        case "甲类":
          data1.value += payment; // 累加甲类金额
          break;  
        case "乙类":
          data2.value += payment; // 累加乙类金额
          break;
        case "丙类":
          data3.value += payment; // 累加丙类金额
          break;
        default:
          break;
      }
      data4.value=data1.value+data2.value+data3.value;
    });
    initPieChart1();
    patientInfo.value.cost = data4.value+data5.value+data6.value;
  });
};

const getPieChart2Data = async () => {
  try {
    // 等待获取医疗服务项目数据
    const res1 = await getYlfwxmList(condition.value.hospitalId);
    ylfwxmList.value = res1.data.data || [];
    data5.value = 0;
    ylfwxmList.value.forEach(item => {
      const payment = parseFloat(item.price) || 0;
      data5.value += payment;
    });
    console.log("data5", data5.value);

    // 等待获取诊疗项目数据
    const res2 = await getZlxmList(condition.value.hospitalId);
    zlxmList.value = res2.data.data || [];
    data6.value = 0; // 修正拼写错误
    zlxmList.value.forEach(item => {
      const payment = parseFloat(item.price) || 0;
      data6.value += payment;
    });
    console.log("data6", data6.value);
    
    // 数据加载完成后初始化图表
    initPieChart2();
  } catch (error) {
    console.error('获取数据失败:', error);
  }
};

  // 初始化药品费用饼图（带销毁逻辑）
  const initPieChart1 = () => {
  const chartDom = document.getElementById('drug-cost-chart');
  if (!chartDom) return;

  drugChartInstance = echarts.init(chartDom);
  drugChartInstance.setOption({
    series: [
      {
        type: 'pie',
        radius: '50%',
        data: [
          { value: data1.value, name: '甲类药品' },
          { value: data2.value, name: '乙类药品' },
          { value: data3.value, name: '丙类药品' }
        ],
        label: {
          show: true,
          // 自定义格式，保留两位小数
          formatter: (params) => {
            return `${params.name}: ${params.value.toFixed(2)}元，占比${params.percent.toFixed(2)}%`;
          }
        }
      }
    ]
  });
};

  // 初始化报销类型饼图（带销毁逻辑）
  const initPieChart2 = () => {
  const chartDom = document.getElementById('reimburse-type-chart');
  if (!chartDom) return;

  reimburseChartInstance = echarts.init(chartDom);
  reimburseChartInstance.setOption({
    series: [
      {
        type: 'pie',
        radius: ['40%', '70%'],
        data: [
          { value: data4.value, name: '保险药品' },
          { value: data6.value, name: '诊疗项目' },
          { value: data5.value, name: '医疗服务' }
        ],
        label: {
          show: true,
          // 自定义格式，保留两位小数
          formatter: (params) => {
            return `${params.name}: ${params.value.toFixed(2)}元，占比${params.percent.toFixed(2)}%`;
          }
        }
      }
    ]
  });
};

  const returnPage = () => {
    router.push({
      path: '/patient/patientCost',
    })
}

  const fetchPatientData = () => {
  findPatient(condition.value).then(res => {
    console.log("condition.value:", condition.value);
    patientInfo.value.brName = res.data.records[0].brName;
    patientInfo.value.gender = res.data.records[0].gender;
  });}

  const fetchDiseaseData = () => {
  getDieaseList(condition.value.hospitalId).then(res => {
    // 1. 先清空旧数据
    admission.value = [];
    main.value = [];
    other.value = [];
    // 2. 设置疾病列表
    diseaseList.value = res.data.data ;
    
    // 3. 立即处理数据（此时diseaseList已赋值）
    diseaseList.value.forEach(item => {
      switch (item.dignoseClass) {
        case 0:
          admission.value.push(item);
          break;
        case 1:
          main.value.push(item);
          break;
        case 2:
          other.value.push(item);
          break;
        default:
          break;
      }
    });
  })
};




  onMounted(() => {
    fetchPatientData();
    fetchDiseaseData();
    getPieChart1Data();
    getPieChart2Data();
  });
  
  </script>

<style scoped>
/* 标题样式 */
.page-title {
  font-size: 24px; /* 增大标题字号，突出层级 */
  font-weight: 600;
  margin-bottom: 30px;
  color: #333;
  border-left: 5px solid #409eff; /* 加左侧标识线，强化标题感 */
  padding-left: 10px;
}

/* 人员信息样式 */
.user-info {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
  margin-bottom: 20px;
  padding: 15px 20px; /* 增加内边距，让内容不贴边 */
  background-color: #f8f9fa; /* 浅灰背景区分模块 */
  border-radius: 6px;
}
.info-item {
  display: flex;
  align-items: center;
  min-width: 180px; /* 固定最小宽度，让排版更整齐 */
}
.label {
  color: #666;
  margin-right: 8px;
  font-weight: 500; /* 加粗标签，区分与内容 */
}
.value {
  color: #333;
}

/* 诊断信息样式 */
.diagnosis-info {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
  margin-bottom: 20px;
  padding: 15px 20px;
  background-color: #f8f9fa;
  border-radius: 6px;
}
.diagnosis-item {
  display: flex;
  align-items: center;
  min-width: 220px; 
}

/* 图表容器样式 */
.chart-container {
  display: flex;
  gap: 40px;
  padding: 15px 20px;
  background-color: #f8f9fa;
  border-radius: 6px;
}
.chart-item {
  flex: 1;
  background-color: #fff; /* 白色背景凸显图表 */
  padding: 15px;
  border-radius: 6px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.05); /* 加浅阴影 */
}
.chart-title {
  font-size: 16px;
  font-weight: 500;
  margin-bottom: 12px;
  color: #333;
  border-bottom: 1px solid #eee; /* 底部线条分隔 */
  padding-bottom: 8px;
}
.chart {
  width: 100%;
  height: 300px;
}
</style>