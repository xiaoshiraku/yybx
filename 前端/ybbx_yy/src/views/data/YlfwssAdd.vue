<template>
  <div class="add-service-container">
    <h1>添加医疗服务项目</h1>
    <el-form :model="newItem" ref="itemForm" label-width="120px">
      <el-form-item label="财务分类">
        <el-input v-model="newItem.financialClassification"></el-input>
      </el-form-item>
      <el-form-item label="项目代码">
        <el-input v-model="newItem.itemCode"></el-input>
      </el-form-item>
      <el-form-item label="国家标准代码">
        <el-input v-model="newItem.nationalStandardCode"></el-input>
      </el-form-item>
      <el-form-item label="项目名称">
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
    </el-form>
    <el-button type="primary" @click="handleSave">保存</el-button>
    <el-button @click="handleCancel">取消</el-button>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { addYlfwxm } from "../../api/ylfwssApi.js";

const router = useRouter();
const itemForm = ref(null);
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
  addYlfwxm(newItem.value).then((res) => {
    if (res.flag) {
      ElMessage.success("添加成功");
      router.back(); // 返回原界面
    } else {
      ElMessage.error("添加失败");
    }
  }).catch((error) => {
    console.error('handleSave: 添加医疗服务项目请求出错', error);
    ElMessage.error("添加失败");
  });
};

const handleCancel = () => {
  router.back(); // 返回原界面
};
</script>

<style scoped>
.add-service-container {
  padding: 20px;
}
</style>