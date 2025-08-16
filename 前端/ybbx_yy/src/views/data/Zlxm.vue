<template>
  <div class="treatment-table-container">
    <!-- 搜索框和按钮容器 -->
    <div class="search-container">
      <el-input v-model="searchKeyword" placeholder="请输入诊疗项目名称等关键字搜索" style="width: 200px;"></el-input>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
    </div>
    <!-- 操作按钮 -->
    <el-button type="success" @click="handleAdd">添加诊疗项目</el-button>
    <el-button type="danger" @click="handleDeleteSelected">删除选中</el-button>
    <!-- 诊疗项目表格 -->
    <el-table
      :data="tableData"
      style="width: 100%;margin-top: 10px; max-height: 600px; overflow-y: auto;"
      @selection-change="handleSelectionChange"
    >
      <el-table-column
        type="selection"
        width="55"
      />
      <el-table-column
        align="center"
        type="index"
        :index="indexMethod"
        label="序号"
        width="65"
      />
      <el-table-column
        prop="financialClassification"
        label="财务分类"
      />
      <el-table-column
        prop="itemCode"
        label="项目代码"
      />
      <el-table-column
        prop="nationalStandardCode"
        label="国家标准代码"
      />
      <el-table-column
        prop="itemName"
        label="诊疗项目名称"
      />
      <el-table-column
        prop="itemContent"
        label="项目内容"
      />
      <el-table-column
        prop="exclusionContent"
        label="排除内容"
      />
      <el-table-column
        prop="pricingUnit"
        label="计价单位"
      />
      <el-table-column
        prop="price"
        label="价格"
      />
      <el-table-column
        prop="explanation"
        label="说明"
      />
      <el-table-column
        label="操作"
      >
        <template #default="scope">
          <el-button link type="primary" @click="handleEdit(scope.row)">修改</el-button>
        </template>
      </el-table-column>
    </el-table> 
    <!-- 分页组件 -->
    <el-pagination
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
      :current-page="page.currentPag"
      :page-sizes="[10, 20, 30, 40]"
      :page-size="page.pageSize"
      layout="total, sizes, prev, pager, next, jumper"
      :total="page.total"
    >
    </el-pagination>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage, ElMessageBox } from 'element-plus';
import {
  listAllZlxm,
  addZlxm,
  deleteZlxm,
  updateZlxm
} from "../../api/zlxmApi.js";

const router = useRouter();
const itemForm = ref(null);
const page = ref({
  total: 0,
  pageSize: 10,
  currentPag: 1,
  pagCount: 0
});

const searchKeyword = ref("");
const tableData = ref([]);
const multipleSelection = ref([]);

// 计算属性
const indexMethod = computed(() => {
  return page.value.currentPag * page.value.pageSize - page.value.pageSize + 1;
});

// 生命周期钩子
onMounted(() => {
  console.log('onMounted: 开始获取诊疗项目列表');
  getTreatmentList();
});

// 方法
const handleSearch = () => {
  console.log('handleSearch: 开始搜索诊疗项目');
  page.value.currentPag = 1;
  if (searchKeyword.value) {
    // 如果输入了关键字，使用 listAllZlxm API 进行查询
    listAllZlxm({
      currentPage: page.value.currentPag,
      pageSize: page.value.pageSize,
      itemName: searchKeyword.value
    }).then((res) => {
      console.log('handleSearch: 根据关键字查询诊疗项目列表成功', res);
      tableData.value = res.data.records;
      page.value.total = res.data.total;
      page.value.currentPag = res.data.current;
      page.value.pagCount = res.data.pages;
    }).catch((error) => {
      console.error('handleSearch: 根据关键字查询诊疗项目列表失败', error);
    });
  } else {
    // 如果没有输入关键字，使用 listAllZlxm API 进行查询
    getTreatmentList();
  }
};

const handleAdd = () => {
  console.log('handleAdd: 开始添加诊疗项目');
  router.push({ name: 'ZlxmAdd' }); // 跳转到添加页面
};

const handleDeleteSelected = () => {
  console.log('handleDeleteSelected: 开始删除选中诊疗项目');
  if (multipleSelection.value.length === 0) {
    ElMessage.warning("请选择要删除的诊疗项目");
    return;
  }
  ElMessageBox.confirm("此操作将删除选中的诊疗项目记录，是否继续?", "提示", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning"
  })
    .then(() => {
      const deletePromises = multipleSelection.value.map(item => deleteZlxm(item.id));
      Promise.all(deletePromises).then(() => {
        console.log('handleDeleteSelected: 删除选中诊疗项目成功');
        ElMessage.success("删除成功");
        getTreatmentList();
      }).catch((error) => {
        console.error('handleDeleteSelected: 删除选中诊疗项目失败', error);
        ElMessage.error("删除失败");
      });
    })
    .catch(() => {
      console.log('handleDeleteSelected: 用户取消删除操作');
    });
};

const handleSelectionChange = (val) => {
  multipleSelection.value = val;
};

const handleEdit = (row) => {
  console.log('handleEdit: 开始编辑诊疗项目，项目ID为', row.id);
  router.push({
    name: 'ZlxmEdit',
    query: {
      item: JSON.stringify(row)
    }
  });
};

const getTreatmentList = () => {
  console.log('getTreatmentList: 开始获取诊疗项目列表，查询参数为', {
    currentPage: page.value.currentPag,
    pageSize: page.value.pageSize,
    itemName: searchKeyword.value
  });
  if (searchKeyword.value) {
    // 如果有搜索关键字，使用 listAllZlxm API 进行查询
    listAllZlxm({
      currentPage: page.value.currentPag,
      pageSize: page.value.pageSize,
      itemName: searchKeyword.value
    }).then((res) => {
      console.log('getTreatmentList: 根据关键字查询诊疗项目列表成功', res);
      tableData.value = res.data.records;
      page.value.total = res.data.total;
      page.value.currentPag = res.data.current;
      page.value.pagCount = res.data.pages;
    }).catch((error) => {
      console.error('getTreatmentList: 根据关键字查询诊疗项目列表失败', error);
    });
  } else {
    // 如果没有搜索关键字，使用 listAllZlxm API 进行查询
    listAllZlxm({
      currentPage: page.value.currentPag,
      pageSize: page.value.pageSize,
      itemName: searchKeyword.value
    }).then((res) => {
      console.log('getTreatmentList: 获取所有诊疗项目列表成功', res);
      tableData.value = res.data.records;
      page.value.total = res.data.total;
      page.value.currentPag = res.data.current;
      page.value.pagCount = res.data.pages;
    }).catch((error) => {
      console.error('getTreatmentList: 获取所有诊疗项目列表失败', error);
    });
  }
};

// 处理每页数量变化
const handleSizeChange = (newSize) => {
  page.value.pageSize = newSize;
  getTreatmentList();
};

// 处理当前页码变化
const handleCurrentChange = (newPage) => {
  page.value.currentPag = newPage;
  getTreatmentList();
};
</script>

<style scoped>
.treatment-table-container {
  padding: 20px;
}

.search-container {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.search-container .el-input {
  margin-right: 10px;
}
</style>