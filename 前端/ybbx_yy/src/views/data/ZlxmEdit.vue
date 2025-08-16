<template>
  <div class="edit-container">
    <h2>修改诊疗项目</h2>
    <el-form :model="editItem" ref="editForm" label-width="120px">
      <el-form-item label="财务分类">
        <el-input v-model="editItem.financialClassification"></el-input>
      </el-form-item>
      <el-form-item label="项目代码">
        <el-input v-model="editItem.itemCode"></el-input>
      </el-form-item>
      <el-form-item label="国家标准代码">
        <el-input v-model="editItem.nationalStandardCode"></el-input>
      </el-form-item>
      <el-form-item label="诊疗项目名称">
        <el-input v-model="editItem.itemName"></el-input>
      </el-form-item>
      <el-form-item label="项目内容">
        <el-input v-model="editItem.itemContent"></el-input>
      </el-form-item>
      <el-form-item label="排除内容">
        <el-input v-model="editItem.exclusionContent"></el-input>
      </el-form-item>
      <el-form-item label="计价单位">
        <el-input v-model="editItem.pricingUnit"></el-input>
      </el-form-item>
      <el-form-item label="价格">
        <el-input v-model="editItem.price"></el-input>
      </el-form-item>
      <el-form-item label="说明">
        <el-input v-model="editItem.explanation"></el-input>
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
import { useRoute, useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { updateZlxm } from "../../api/zlxmApi.js";

const route = useRoute();
const router = useRouter();
const editForm = ref(null);
const editItem = ref(JSON.parse(route.query.item));

onMounted(() => {
  console.log('编辑界面加载，当前编辑项目:', editItem.value);
});

const handleSave = () => {
  editForm.value.validate((valid) => {
    if (valid) {
      updateZlxm(editItem.value).then(() => {
        ElMessage.success('修改成功');
        router.push({ name: 'Zlxm' });
      }).catch((error) => {
        console.error('修改失败:', error);
        ElMessage.error('修改失败');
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
.edit-container {
  padding: 20px;
}
</style>