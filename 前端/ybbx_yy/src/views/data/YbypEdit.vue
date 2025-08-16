<template>
  <div class="drug-edit-container">
    <el-form
      ref="itemForm"
      :model="item"
      :rules="rules"
      label-width="120px"
    >
      <el-form-item label="药品类型" prop="drugClass">
        <el-input v-model="item.drugClass"></el-input>
      </el-form-item>
      <el-form-item label="药品名称" prop="cnName">
        <el-input v-model="item.cnName"></el-input>
      </el-form-item>
      <el-form-item label="品名" prop="tradeName">
        <el-input v-model="item.tradeName"></el-input>
      </el-form-item>
      <el-form-item label="规格" prop="specification">
        <el-input v-model="item.specification"></el-input>
      </el-form-item>
      <el-form-item label="单位" prop="unit">
        <el-input v-model="item.unit"></el-input>
      </el-form-item>
      <el-form-item label="价格" prop="paymentStandard">
        <el-input v-model="item.paymentStandard"></el-input>
      </el-form-item>
      <el-form-item label="生产厂家" prop="manufacturer">
        <el-input v-model="item.manufacturer"></el-input>
      </el-form-item>
      <el-form-item label="备注" prop="remarks">
        <el-input v-model="item.remarks"></el-input>
      </el-form-item>
    </el-form>
    <el-button @click="handleCancel">取消</el-button>
    <el-button type="primary" @click="save('itemForm')">保存</el-button>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { ElMessage } from 'element-plus';
import { updateYbyp } from "../../api/ybypApi.js";

const router = useRouter();
const route = useRoute();
const itemForm = ref(null);
const item = ref(route.query.item ? JSON.parse(route.query.item) : {});

const rules = ref({
  // cnName: [
  //   { required: true, message: "请输入药品名称", trigger: "blur" }
  // ]
});

const handleCancel = () => {
  router.back();
};

const save = (formName) => {
  itemForm.value.validate((valid) => {
    if (valid) {
      updateYbyp(item.value).then((res) => {
        if (res.flag) {
          console.log('save: 修改药品成功');
          ElMessage.success(res.message);
          router.back();
        } else {
          console.error('save: 修改药品失败', res.message);
          ElMessage.error(res.message);
        }
      }).catch((error) => {
        console.error('save: 修改药品请求出错', error);
      });
    } else {
      console.error('save: 表单验证失败');
      return false;
    }
  });
};
</script>

<style scoped>
.drug-edit-container {
  padding: 20px;
}
</style>