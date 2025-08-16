<template>
  <div class="drug-table-container">
    <!-- 搜索框和按钮容器 -->
    <div class="search-container">
      <el-input v-model="searchKeyword" placeholder="请输入药品名称等关键字搜索" style="width: 200px;"></el-input>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
    </div>
    <!-- 操作按钮 -->
    <el-button type="success" @click="handleAdd">添加药品</el-button>
    <el-button type="danger" @click="handleDeleteSelected">删除选中</el-button>
    <!-- 药品表格 -->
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
        prop="drugClass"
        label="药品类型"
      />
      <el-table-column
        prop="cnName"
        label="药品名称"
      />
      <el-table-column
        prop="tradeName"
        label="品名"
      />
      <el-table-column
        prop="specification"
        label="规格"
      />
      <el-table-column
        prop="unit"
        label="单位"
      />
      <el-table-column
        prop="paymentStandard"
        label="价格"
      />
      <el-table-column
        prop="manufacturer"
        label="生产厂家"
      />
      <el-table-column
        prop="remarks"
        label="备注"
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
  listAllYbyp,
  addYbyp,
  deleteYbyp,
  findYbypByName,
  updateYbyp
} from "../../api/ybypApi.js";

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
  console.log('onMounted: 开始获取药品列表');
  getDrugList();
});

// 方法
const handleSearch = () => {
  console.log('handleSearch: 开始搜索药品');
  page.value.currentPag = 1;
  if (searchKeyword.value) {
    // 如果输入了关键字，使用 findYbypByName API 进行查询
    findYbypByName({
      currentPage: page.value.currentPag,
      pageSize: page.value.pageSize,
      cnName: searchKeyword.value
    }).then((res) => {
      console.log('handleSearch: 根据关键字查询药品列表成功', res);
      tableData.value = res.data.records;
      page.value.total = res.data.total;
      page.value.currentPag = res.data.current;
      page.value.pagCount = res.data.pages;
    }).catch((error) => {
      console.error('handleSearch: 根据关键字查询药品列表失败', error);
    });
  } else {
    // 如果没有输入关键字，使用 listAllYbyp API 进行查询
    getDrugList();
  }
};

const handleAdd = () => {
  console.log('handleAdd: 开始添加药品');
  router.push({ name: 'YbypAdd' }); // 跳转到添加页面
};

const handleDeleteSelected = () => {
  console.log('handleDeleteSelected: 开始删除选中药品');
  if (multipleSelection.value.length === 0) {
    ElMessage.warning("请选择要删除的药品");
    return;
  }
  ElMessageBox.confirm("此操作将删除选中的药品记录，是否继续?", "提示", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning"
  })
    .then(() => {
      const deletePromises = multipleSelection.value.map(item => deleteYbyp(item.id));
      Promise.all(deletePromises).then(() => {
        console.log('handleDeleteSelected: 删除选中药品成功');
        ElMessage.success("删除成功");
        getDrugList();
      }).catch((error) => {
        console.error('handleDeleteSelected: 删除选中药品失败', error);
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
  console.log('handleEdit: 开始编辑药品，药品ID为', row.id);
  router.push({
    name: 'YbypEdit',
    query: {
      item: JSON.stringify(row)
    }
  });
};

const handleDelete = (id) => {
  console.log('handleDelete: 开始删除药品，药品ID为', id);
  ElMessageBox.confirm("此操作将删除该药品记录，是否继续?", "提示", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning"
  })
    .then(() => {
      deleteYbyp(id).then((res) => {
        if (res.flag) {
          console.log('handleDelete: 删除药品成功');
          ElMessage.success("删除成功");
          getDrugList();
        } else {
          console.error('handleDelete: 删除药品失败', res.message);
          ElMessage.error("删除失败");
        }
      }).catch((error) => {
        console.error('handleDelete: 删除药品请求出错', error);
      });
    })
    .catch(() => {
      console.log('handleDelete: 用户取消删除操作');
    });
};

const getDrugList = () => {
  console.log('getDrugList: 开始获取药品列表，查询参数为', {
    currentPage: page.value.currentPag,
    pageSize: page.value.pageSize,
    cnName: searchKeyword.value
  });
  if (searchKeyword.value) {
    // 如果有搜索关键字，使用 findYbypByName API 进行查询
    findYbypByName({
      currentPage: page.value.currentPag,
      pageSize: page.value.pageSize,
      cnName: searchKeyword.value
    }).then((res) => {
      console.log('getDrugList: 根据关键字查询药品列表成功', res);
      tableData.value = res.data.records;
      page.value.total = res.data.total;
      page.value.currentPag = res.data.current;
      page.value.pagCount = res.data.pages;
    }).catch((error) => {
      console.error('getDrugList: 根据关键字查询药品列表失败', error);
    });
  } else {
    // 如果没有搜索关键字，使用 listAllYbyp API 进行查询
    listAllYbyp({
      currentPage: page.value.currentPag,
      pageSize: page.value.pageSize,
      cnName: searchKeyword.value
    }).then((res) => {
      console.log('getDrugList: 获取所有药品列表成功', res);
      tableData.value = res.data.records;
      page.value.total = res.data.total;
      page.value.currentPag = res.data.current;
      page.value.pagCount = res.data.pages;
    }).catch((error) => {
      console.error('getDrugList: 获取所有药品列表失败', error);
    });
  }
};

// 处理每页数量变化
const handleSizeChange = (newSize) => {
  page.value.pageSize = newSize;
  getDrugList();
};

// 处理当前页码变化
const handleCurrentChange = (newPage) => {
  page.value.currentPag = newPage;
  getDrugList();
};
</script>

<style scoped>
.drug-table-container {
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