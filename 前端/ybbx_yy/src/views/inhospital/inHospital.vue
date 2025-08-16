<template>
  <div class="container">
    <div class="title" style="font-size: 25px;">入院登记</div>
    <el-divider></el-divider>
    <div style="margin-top: 20px;">
      <el-button type="primary" @click="handleCheckIn">登记</el-button>
      <el-button @click="handleClear">清空</el-button>
    </div>
    <h2 class="title">基本信息</h2>
    <br>
    <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
      <el-row :gutter="20">
        <!-- 姓名 -->
        <el-col :span="12">
          <el-form-item label="姓名" prop="brName">
            <el-input v-model="form.brName" placeholder="请输入姓名" />
          </el-form-item>
        </el-col>

        <!-- 身份证号 -->
        <el-col :span="12">
          <el-form-item label="身份证号" prop="idCard">
            <el-input v-model="form.idCard" placeholder="请输入身份证号" />
          </el-form-item>
        </el-col>

        <!-- 年龄 + 单位 -->
        <el-col :span="12">
          <el-form-item label="年龄" prop="age">
            <el-input-number v-model="form.age" :min="0" style="width: 100px;" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="年龄单位" prop="ageType">
            <el-radio-group v-model="form.ageType">
              <el-radio :label="0">岁</el-radio>
              <el-radio :label="1">月</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>

        <!-- 性别 -->
        <el-col :span="12">
          <el-form-item label="性别" prop="gender">
            <el-radio-group v-model="form.gender">
              <el-radio :label="1">女</el-radio>
              <el-radio :label="0">男</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>

        <!-- 出生日期 -->
        <el-col :span="12">
          <el-form-item label="出生日期" prop="birthDate">
            <el-date-picker
              v-model="form.birthDate"
              type="date"
              placeholder="选择日期"
              format="YYYY-MM-DD"
              value-format="YYYY-MM-DD"
              @change="validateDate('birthDate')"
            />
          </el-form-item>
        </el-col>

        <!-- 地址 -->
        <el-col :span="12">
          <el-form-item label="地址" prop="address">
            <el-input v-model="form.address" placeholder="请输入地址" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-divider></el-divider>
      <h2 class="title">登记信息</h2>
      <br>

      <el-row :gutter="20">
        <!-- 住院号 -->
        <el-col :span="12">
          <el-form-item label="住院号" prop="hospitalId">
            <el-input v-model="form.hospitalId" placeholder="请输入住院号" />
          </el-form-item>
        </el-col>

        <!-- 结算类别 -->
        <el-col :span="12">
          <el-form-item label="结算类别" prop="settlementType">
            <el-radio-group v-model="form.settlementType">
              <el-radio :label="0">医保</el-radio>
              <el-radio :label="1">自费</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>

        <!-- 工作状态 -->
        <el-col :span="12">
          <el-form-item label="工作状态" prop="employmentStatus">
            <el-radio-group v-model="form.employmentStatus">
              <el-radio :label="0">在职</el-radio>
              <el-radio :label="1">退休</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>

        <!-- 入院时间 -->
        <el-col :span="12">
          <el-form-item label="入院时间" prop="admissionTime">
            <el-date-picker
              v-model="form.admissionTime"
              type="date"
              placeholder="选择日期"
              format="YYYY-MM-DD"
              value-format="YYYY-MM-DD"
              @change="validateDate('admissionTime')"
            />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
  </div>
</template>

<script setup>
import { ref, watch, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { addPatient } from '../../api/patientApi';

const formRef = ref(null);
const form = ref({
  hospitalId: '',
  brName: '',
  idCard: '',
  age: 0,
  ageType: 0,
  gender: '',
  birthDate: '',
  address: '',
  settlementType: '',
  employmentStatus: '',
  admissionTime: ''
});

const rules = {
  hospitalId: [{ required: true, message: '请输入住院号', trigger: 'blur' }],
  brName: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  idCard: [{ required: true, message: '请输入身份证号', trigger: 'blur' }],
  age: [{ required: true, message: '请输入年龄', trigger: 'blur' }],
  ageType: [{ required: true, message: '请选择年龄单位', trigger: 'change' }],
  gender: [{ required: true, message: '请选择性别', trigger: 'change' }],
  birthDate: [{ required: true, message: '请选择出生日期', trigger: 'change' }],
  settlementType: [{ required: true, message: '请选择结算类别', trigger: 'change' }],
  employmentStatus: [{ required: true, message: '请选择工作状态', trigger: 'change' }],
  admissionTime: [{ required: true, message: '请选择入院时间', trigger: 'change' }]
};

// 日期验证函数
const validateDate = (field) => {
  const selectedDate = new Date(form.value[field]);
  const today = new Date();
  
  // 设置时间部分为0，只比较日期
  today.setHours(0, 0, 0, 0);
  selectedDate.setHours(0, 0, 0, 0);
  
  if (selectedDate > today) {
    ElMessage.warning('日期超过今日，请重新选择');
    form.value[field] = ''; // 清空选择
  }
};

// 年龄变化时自动计算出生日期
watch([() => form.value.age, () => form.value.ageType], ([newAge, newType]) => {
  if (!newAge || newAge < 0) return;
  
  const today = new Date();
  let birthDate;
  
  if (newType === 0) { // 岁
    birthDate = new Date(today.getFullYear() - newAge, today.getMonth(), today.getDate());
  } else { // 月
    birthDate = new Date(today.getFullYear(), today.getMonth() - newAge, today.getDate());
  }
  
  // 确保计算的出生日期不超过今天
  if (birthDate > today) {
    ElMessage.warning('根据输入年龄计算的出生日期超过今日，请调整');
    form.value.birthDate = '';
    return;
  }
  
  form.value.birthDate = birthDate.toISOString().split('T')[0];
});

const handleCheckIn = () => {
  formRef.value.validate(async valid => {
    if (!valid) return;
    
    try {
      const res = await addPatient(form.value);
      if (res.flag) {
        ElMessage.success('登记成功！');
        handleClear();
      } else {
        ElMessage.error(res.message || '登记失败！');
      }
    } catch (err) {
      ElMessage.error('请求失败，请稍后再试');
    }
  });
};

const handleClear = () => {
  form.value = {
    hospitalId: '',
    brName: '',
    idCard: '',
    age: 0,
    ageType: 0,
    gender: '',
    birthDate: '',
    address: '',
    settlementType: '',
    employmentStatus: '',
    admissionTime: ''
  };
};

onMounted(() => {})
</script>

<style scoped>
.container {
  max-width: 100%;
  margin: 0 auto;
  padding: 20px 40px;
  box-sizing: border-box;
}

.title {
  font-weight: bold;
  font-size: 20px;
  text-align: left;
}

.el-form {
  width: 100%;
}

.el-form-item {
  margin-bottom: 20px;
}
</style>