<template>
  <div class="edit-container">
    <el-form :model="item" ref="editForm" label-width="120px">
      <el-form-item label="财务分类">
        <el-input v-model="item.financialClassification"></el-input>
      </el-form-item>
      <el-form-item label="项目代码">
        <el-input v-model="item.itemCode"></el-input>
      </el-form-item>
      <el-form-item label="国家标准代码">
        <el-input v-model="item.nationalStandardCode"></el-input>
      </el-form-item>
      <el-form-item label="项目名称">
        <el-input v-model="item.itemName"></el-input>
      </el-form-item>
      <el-form-item label="项目内容">
        <el-input v-model="item.itemContent"></el-input>
      </el-form-item>
      <el-form-item label="排除内容">
        <el-input v-model="item.exclusionContent"></el-input>
      </el-form-item>
      <el-form-item label="计价单位">
        <el-input v-model="item.pricingUnit"></el-input>
      </el-form-item>
      <el-form-item label="价格">
        <el-input v-model.number="item.price"></el-input>
      </el-form-item>
      <el-form-item label="说明">
        <el-input v-model="item.explanation"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSave">保存</el-button>
        <el-button @click="handleCancel">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { ElMessage } from 'element-plus';
import { updateYlfwxm } from '../../api/ylfwssApi.js';

const router = useRouter();
const route = useRoute();
const editForm = ref(null);
const item = ref({});

onMounted(() => {
  const itemData = JSON.parse(route.query.item);
  item.value = { ...itemData };
});

const handleSave = () => {
  updateYlfwxm(item.value).then((res) => {
    if (res.flag) {
      ElMessage.success('修改成功');
      router.back(); // 返回原页面
    } else {
      ElMessage.error('修改失败: ' + res.message);
    }
  }).catch((error) => {
    ElMessage.error('修改请求出错: ' + error.message);
  });
};

const handleCancel = () => {
  router.back(); // 返回原页面
};
</script>

<style scoped>
.edit-container {
  padding: 20px;
}
</style>