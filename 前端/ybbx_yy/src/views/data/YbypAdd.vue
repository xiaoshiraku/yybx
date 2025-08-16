<template>
  <div class="add-drug-container">
    <el-form ref="formRef" :model="formData" label-width="100px">
      <el-form-item label="药品类型">
        <el-input v-model="formData.drugClass"></el-input>
      </el-form-item>
      <el-form-item label="药品名称">
        <el-input v-model="formData.cnName"></el-input>
      </el-form-item>
      <el-form-item label="品名">
        <el-input v-model="formData.tradeName"></el-input>
      </el-form-item>
      <el-form-item label="规格">
        <el-input v-model="formData.specification"></el-input>
      </el-form-item>
      <el-form-item label="单位">
        <el-input v-model="formData.unit"></el-input>
      </el-form-item>
      <el-form-item label="价格">
        <el-input v-model="formData.paymentStandard"></el-input>
      </el-form-item>
      <el-form-item label="生产厂家">
        <el-input v-model="formData.manufacturer"></el-input>
      </el-form-item>
      <el-form-item label="备注">
        <el-input v-model="formData.remarks"></el-input>
      </el-form-item>
    </el-form>
    <el-button type="primary" @click="handleSave">保存</el-button>
    <el-button @click="handleCancel">取消</el-button>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { addYbyp } from "../../api/ybypApi.js";

const router = useRouter();
const formRef = ref(null);
const formData = ref({
  drugClass: '',
  cnName: '',
  tradeName: '',
  specification: '',
  unit: '',
  paymentStandard: '',
  manufacturer: '',
  remarks: ''
});

const handleSave = () => {
  addYbyp(formData.value).then((res) => {
    if (res.flag) {
      ElMessage.success("添加成功");
      router.back(); // 返回原页面
    } else {
      ElMessage.error("添加失败");
    }
  }).catch((error) => {
    console.error('handleSave: 添加药品失败', error);
    ElMessage.error("添加失败");
  });
};

const handleCancel = () => {
  router.back(); // 返回原页面
};
</script>

<style scoped>
.add-drug-container {
  padding: 20px;
}
</style>