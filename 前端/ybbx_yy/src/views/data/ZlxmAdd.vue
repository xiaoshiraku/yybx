<template>
  <div class="add-container">
    <h2>添加诊疗项目</h2>
    <el-form :model="newItem" ref="addForm" label-width="120px">
      <el-form-item label="财务分类">
        <el-input v-model="newItem.financialClassification"></el-input>
      </el-form-item>
      <el-form-item label="项目代码">
        <el-input v-model="newItem.itemCode"></el-input>
      </el-form-item>
      <el-form-item label="国家标准代码">
        <el-input v-model="newItem.nationalStandardCode"></el-input>
      </el-form-item>
      <el-form-item label="诊疗项目名称">
        <el-input v-model="newItem.itemName"></el-input>
      </el-form-item>
      <el-form-item label="项目内容">
        <el-input v-model="newItem.itemContent"></el-input>
      </el-form-item>
      <el-form-item label="排除内容">
        <el-input v-model="newItem.exclusionContent"></el-input>
      </el-form-item>
      <el-form-item label="计价单位">
        <el-input v-model="newItem.pricingUnit"></el-input>
      </el-form-item>
      <el-form-item label="价格">
        <el-input v-model="newItem.price"></el-input>
      </el-form-item>
      <el-form-item label="说明">
        <el-input v-model="newItem.explanation"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSave">保存</el-button>
        <el-button @click="handleCancel">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { addZlxm } from "../../api/zlxmApi.js";

const router = useRouter();
const addForm = ref(null);
const newItem = ref({
  financialClassification: '',
  itemCode: '',
  nationalStandardCode: '',
  itemName: '',
  itemContent: '',
  exclusionContent: '',
  pricingUnit: '',
  price: '',
  explanation: ''
});

const handleSave = () => {
  addForm.value.validate((valid) => {
    if (valid) {
      addZlxm(newItem.value).then(() => {
        ElMessage.success('添加成功');
        router.push({ name: 'Zlxm' });
      }).catch((error) => {
        console.error('添加失败:', error);
        ElMessage.error('添加失败');
      });
    } else {
      ElMessage.warning('请填写完整信息');
    }
  });
};

const handleCancel = () => {
  router.push({ name: 'Zlxm' });
};
</script>

<style scoped>
.add-container {
  padding: 20px;
}
</style>