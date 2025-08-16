<template>
    <div>
        <el-main>
            <div class="card-container">
                <!-- 左侧药品报销管理 -->
                <el-card class="content-card">
                    <div class="header" >
                        <span>药品报销管理</span>
                    </div>
                    <el-divider style="margin: 0;"></el-divider>
                    <div class="table-header">
                        <el-button type="primary" class="add-btn" @click="handleAdd">+ 新增</el-button>
                    </div>
                    <el-table :data="ypbxList" style="width: 100%" class="data-table" @row-click="handleRowClick">
                        <el-table-column align="center" prop="drugClass" label="等级" min-width="120" />
                        <el-table-column align="center" prop="reimbursementRate" label="报销比例" min-width="120" />
                        <el-table-column align="center" prop="status" label="状态" min-width="100">
                            <template #default="scope">
                                <el-button 
                                    v-if="scope.row.status == 0" 
                                    type="success" 
                                    size="small" >启用</el-button>
                                <el-button 
                                    v-else 
                                    type="danger" 
                                    size="small" >停用</el-button>
                            </template>
                        </el-table-column>
                        <el-table-column label="操作" width="80" fixed="right">
                            <template #default="scope">
                                <el-button link type="danger" 
                                    icon="Delete"
                                    size="small" 
                                    @click="handleDelete(scope.row.id)">
                                    删除
                                </el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                    <!-- 分页组件 -->
                    <el-pagination
                    @current-change="handleCurrentChange"
                    :current-page="page.currentPage"
                    :page-size="page.pageSize"
                    layout="prev, pager, next"
                    :total="page.total"
                    >
                    </el-pagination>
                </el-card>

                <!-- 右侧详情区域 -->
                <el-card class="detail-card">
                    <div class="detail-header">详细信息</div>
                    <div class="detail-form">
                        <el-form label-width="100px">
                            <el-form-item label="名称：">
                                <el-input v-model="currentItem.drugClass" />
                            </el-form-item>
                            <el-form-item label="报销比例：">
                                <el-input-number v-model="currentItem.reimbursementRate" :min="0" :max="100" />
                            </el-form-item>
                            <el-form-item label="状态：">
                                <el-radio-group v-model="currentItem.status">
                                    <el-radio :value="0">正常</el-radio>
                                    <el-radio :value="1">停用</el-radio>
                                </el-radio-group>
                            </el-form-item>
                            <!-- <el-form-item label="说明：">
                                <el-input type="textarea" v-model="currentItem.description" />
                            </el-form-item> -->
                            <el-form-item>
                                <el-button type="primary" @click="handleUpdate">修改</el-button>
                                <!-- <el-button @click="resetItem">重置</el-button> -->
                            </el-form-item>
                        </el-form>
                    </div>
                </el-card>
            </div>
        </el-main>
    </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { listAllYpbx, deleteYpbx, updateYpbx, addYpbx } from '../../api/ypbxApi';

const ypbxList = ref([]);
const currentItem = ref({}); // 用于存储当前选中项
const page = ref({
    currentPage: 1,
    pageSize: 10,
    total: 0
});

// 处理当前页码变化
const handleCurrentChange = (newPage) => {
  page.value.currentPage = newPage;
  getYpbxList();
};

// 获取药品报销列表
const getYpbxList = () => {
    listAllYpbx(page.value).then(res => { 
        ypbxList.value = res.data.records;
        page.value.total = res.data.total;
        // 若列表不为空，则设置默认选中项
        if (ypbxList.value.length > 0) {
            currentItem.value = { ...ypbxList.value[0] }; // 默认选择第一项
        }
    });
}

// 处理行点击事件
const handleRowClick = (row) => {
    currentItem.value = { ...row }; // 更新详情信息
};

// 删除操作
const handleDelete = (id) => {
    ElMessageBox.confirm('你确定要删除该项吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
    }).then(() => {
        deleteYpbx(id).then(() => {
            ElMessage.success('删除成功');
            getYpbxList(); // 刷新列表
        }).catch(() => {
            ElMessage.error('删除失败');
        });
    });
};

// 修改操作
const handleUpdate = () => {
    updateYpbx(currentItem.value).then(() => {
        ElMessage.success('修改成功');
        getYpbxList(); // 刷新列表
    }).catch(() => {
        ElMessage.error('修改失败');
    });
};

// 新增操作
const handleAdd = () => { 
    addYpbx(currentItem.value).then(() => {
        ElMessage.success('新增成功');
        getYpbxList(); // 刷新列表
    }).catch(() => {
        ElMessage.error('新增失败');
    });
};

// 重置操作
const resetItem = () => {
    handleRowClick(currentItem.value); // 重置为当前选中项
};

onMounted(() => { 
    getYpbxList();
});
</script>

<style scoped>
.header {
    text-align: center; /* 直接将文本居中 */
    padding: 10px;     /* 可选：增加内边距，提升视觉效果 */
}

.card-container {
    display: flex;
    gap: 20px; /* 添加间距 */
}

.content-card {
    flex: 1; /* 自适应宽度 */
    border: 1px solid #ddd;
    box-shadow: none;
    padding: 20px; /* 内边距 */
}

.detail-card {
    width: 300px; /* 固定宽度 */
    border: 1px solid #ddd;
    box-shadow: none;
    padding: 20px; /* 内边距 */
}

.table-header {
    display: flex;
    justify-content: flex-end;
    margin-bottom: 15px;
}

.add-btn {
    margin-bottom: 10px;
}

.data-table {
    border: 1px solid #ddd;
}
.data-table :deep(.el-table__header) th {
    background-color: #f5f5f5;
}

.detail-header {
    text-align: center;
    font-weight: bold;
    padding-bottom: 10px;
    margin-bottom: 15px;
    border-bottom: 1px solid #eee;
}

.detail-form {
    padding: 10px;
}
</style>