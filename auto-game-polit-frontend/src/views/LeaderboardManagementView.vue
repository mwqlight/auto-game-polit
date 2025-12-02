<template>
  <div class="leaderboard-management">
    <el-page-header title="返回首页" @back="goBack">
      <template #content>
        <span>排行榜管理</span>
      </template>
    </el-page-header>
    
    <el-card class="management-card">
      <template #header>
        <div class="card-header">
          <span>排行榜列表</span>
          <el-button type="primary" @click="openCreateDialog">创建排行榜</el-button>
        </div>
      </template>
      
      <el-table :data="leaderboards" stripe style="width: 100%">
        <el-table-column prop="name" label="排行榜名称" width="180" />
        <el-table-column prop="gameId" label="游戏ID" width="150" />
        <el-table-column prop="period" label="周期" width="120" />
        <el-table-column prop="description" label="描述" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button size="small" @click="editLeaderboard(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteLeaderboard(scope.row.leaderboardId)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <!-- 创建/编辑排行榜对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px">
      <el-form :model="currentLeaderboard" label-width="100px">
        <el-form-item label="排行榜名称">
          <el-input v-model="currentLeaderboard.name" />
        </el-form-item>
        <el-form-item label="游戏ID">
          <el-input v-model="currentLeaderboard.gameId" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="currentLeaderboard.description" type="textarea" />
        </el-form-item>
        <el-form-item label="计分规则">
          <el-input v-model="currentLeaderboard.scoringRule" type="textarea" />
        </el-form-item>
        <el-form-item label="周期">
          <el-select v-model="currentLeaderboard.period" placeholder="请选择周期">
            <el-option label="每日" value="DAILY" />
            <el-option label="每周" value="WEEKLY" />
            <el-option label="每月" value="MONTHLY" />
            <el-option label="总计" value="ALL_TIME" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveLeaderboard">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useRouter } from 'vue-router'
import { leaderboardApi } from '@/api'
import type { Leaderboard } from '@/types/leaderboard'

const router = useRouter()
const leaderboards = ref<Leaderboard[]>([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const currentLeaderboard = ref<Partial<Leaderboard>>({})
const isEditing = ref(false)

// 获取排行榜列表
const fetchLeaderboards = async () => {
  try {
    const response = await leaderboardApi.getLeaderboards()
    leaderboards.value = response.data.items
    ElMessage.success('排行榜列表获取成功')
  } catch (error) {
    ElMessage.error('获取排行榜列表失败')
  }
}

// 打开创建对话框
const openCreateDialog = () => {
  dialogTitle.value = '创建排行榜'
  currentLeaderboard.value = {}
  isEditing.value = false
  dialogVisible.value = true
}

// 编辑排行榜
const editLeaderboard = (leaderboard: Leaderboard) => {
  dialogTitle.value = '编辑排行榜'
  currentLeaderboard.value = { ...leaderboard }
  isEditing.value = true
  dialogVisible.value = true
}

// 保存排行榜
const saveLeaderboard = async () => {
  try {
    if (isEditing.value) {
      await leaderboardApi.updateLeaderboard(currentLeaderboard.value.leaderboardId!, currentLeaderboard.value)
      ElMessage.success('排行榜更新成功')
    } else {
      await leaderboardApi.createLeaderboard(currentLeaderboard.value)
      ElMessage.success('排行榜创建成功')
    }
    dialogVisible.value = false
    fetchLeaderboards()
  } catch (error) {
    ElMessage.error('保存排行榜失败')
  }
}

// 删除排行榜
const deleteLeaderboard = async (leaderboardId: string) => {
  try {
    await ElMessageBox.confirm('确定要删除这个排行榜吗？', '提示', {
      type: 'warning'
    })
    
    await leaderboardApi.deleteLeaderboard(leaderboardId)
    ElMessage.success('排行榜删除成功')
    fetchLeaderboards()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除排行榜失败')
    }
  }
}

// 返回首页
const goBack = () => {
  router.push('/')
}

onMounted(() => {
  fetchLeaderboards()
})
</script>

<style scoped>
.leaderboard-management {
  padding: 20px;
}

.management-card {
  margin-top: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}
</style>