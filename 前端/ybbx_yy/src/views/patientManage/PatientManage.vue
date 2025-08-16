<template>
  <div class="page-container">
    <!-- 左侧参保人员信息管理区域 -->
    <div class="left-panel">
      <!-- 原有左侧内容保持不变 -->
      <h3>参保人员信息管理</h3>
      <el-input
        v-model="condition.brName"
        placeholder="患者姓名"
        style="width: 200px; margin-right: 10px;"
      ></el-input>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-table
        :data="tableData"
        style="width: 100%; margin-top: 20px;"
         @current-change="handleChangePatient"
      >
        <el-table-column
          label="序号"
          type="index"
          width="60"
        ></el-table-column>
        <el-table-column
          label="住院号"
          prop="hospitalId"
        ></el-table-column>
        <el-table-column
          label="姓名"
          prop="brName"
        ></el-table-column>
        <el-table-column
          label="身份证"
          prop="idCard"
        ></el-table-column>
        <el-table-column
          label="性别"
          prop="gender"
          :formatter="formatGender" 
        ></el-table-column>
        <el-table-column
          label="年龄"
          prop="age"
        ></el-table-column>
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
    <!-- 右侧修改信息区域 -->
    <div class="right-panel">
      <!-- 原有右侧内容保持不变 -->
      <h3>修改信息 
        <span style="color: #999; font-size: 14px;">请点击左侧参保人员列表选择</span>
      </h3>
      <el-form label-width="80px" style="margin-top: 20px;">
        <el-form-item label="姓名">
          <el-input v-model="formData.brName" placeholder="姓名"></el-input>
        </el-form-item>
        <el-form-item label="身份证号">
          <el-input v-model="formData.idCard" placeholder="身份证号" disabled></el-input>
        </el-form-item>
        <el-form-item label="年龄">
          <el-input v-model="formData.age" placeholder="年龄" disabled>
      {{ formData.ageType === 0 ? '岁' : '月' }}
          </el-input> 
        </el-form-item>
        <el-form-item label="出生日期">
          <el-input v-model="formData.birthDate" placeholder="出生日期" disabled></el-input>
        </el-form-item>
      <el-form-item label="性别">
  <el-select v-model="formData.gender" placeholder="请选择性别 " disabled>
    <el-option
      v-for="item in genderOptions"
      :key="item.value"
      :label="item.label"
      :value="item.value"
    ></el-option>
  </el-select>
</el-form-item>
        <el-form-item label="家庭住址">
          <el-input v-model="formData.address" placeholder="家庭住址"></el-input>
        </el-form-item>
        <el-form-item label="结算类别">
          <el-select v-model="formData.settlementType" placeholder="请选择">
            <el-option
              v-for="item in settlementTypeOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="工作状态">
          <el-select v-model="formData.employmentStatus" placeholder="请选择">
            <el-option
              v-for="item in workStatusOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSave">保存</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { findPatient ,updatePatient2 } from '../../api/patientApi';
import{ElMessage} from 'element-plus';


const tableData = ref([]);

let formData = ref({
  brName: '',
  idCard: '',
  age: "",
  birthDate: '',
  gender: '',
  address: '',
  settlementType: 0,
  employmentStatus: 0,
  ageType: 0
})


// 格式化性别函数
const formatGender = (row, column, cellValue) => {
  switch (cellValue) {
    case 0:
      return '男';
    case 1:
      return '女';
    case 3:
      return '未知';
    default:
      return cellValue; // 其他值按原内容展示，可选
  }
};

let page = ref({
  total: 0,
  currentPage: 1,
  pageSize: 6,
  pageCount: 0
});


let settlementTypeOptions = ref([
  { label: '医保', value: 0 },
  { label: '自费', value: 1 }
]);

let workStatusOptions = ref([
  { label: '在职', value: 0 },
  { label: '退休', value: 1 }
]);

let genderOptions = ref([
  { label: '男', value: 0 },
  { label: '女', value: 1 }
]);


let condition = ref({
  brName: '',
  currentPage: 1,
  pageSize: 5
});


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

 const  handleChangePatient = (row)=>{
  formData.value = { ...row }; // 将选中行数据赋值给表单
 }

const handleChange = (val) => {
  condition.value.currentPage = val;
  page.currentPage = val;
  fetchPatientData();
}
// 补充搜索和修改方法（原代码缺失，否则点击会报错）
const handleSearch = () => {
  condition.value.currentPage = 1; // 重置为第一页
  fetchPatientData();
};

const handleSave = () => {
  updatePatient2(formData.value).then(res=>{
    if (res.flag) {
        ElMessage.success(res.message)
        fetchPatientData();
        clearFormData();
      } else {
        ElMessage.error(res.message)
      }
  })
};

const clearFormData= ()=>{
    formData.value.brName = '';
    formData.value.idCard = '';
    formData.value.age = '';
    formData.value.birthDate = '';
    formData.value.address = '';
    formData.value.settlementType= 0;
    formData.value.employmentStatus= 0;
}
</script>

<style scoped>
/* 仅添加布局相关样式 */
.page-container {
  display: flex;        /* 启用flex布局 */
  gap: 20px;            /* 左右面板间距 */
  padding: 20px;        /* 容器内边距 */
  box-sizing: border-box;
  width: 100%;          /* 占满父容器宽度 */
  min-height: calc(100vh - 40px); /* 最小高度适配屏幕 */
}

.left-panel {
  flex: 1;              /* 左侧占1份宽度 */
  min-width: 400px;     /* 最小宽度限制 */
}

.right-panel {
  flex: 1;              /* 右侧占1份宽度 */
  min-width: 400px;     /* 最小宽度限制 */
  padding: 0 10px;      /* 右侧内边距 */
}

/* 响应式处理：屏幕较小时自动堆叠 */
@media screen and (max-width: 900px) {
  .page-container {
    flex-direction: column; /* 改为垂直布局 */
  }
  .left-panel, .right-panel {
    min-width: auto;       /* 取消最小宽度限制 */
    width: 100%;           /* 占满宽度 */
  }
}
</style>