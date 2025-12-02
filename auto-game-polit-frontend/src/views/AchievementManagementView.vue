<template>
  <div class="achievement-management">
    <el-page-header title="返回首页" @back="goBack">
      <template #content>
        <span>成就管理</span>
      </template>
    </el-page-header>
    
    <el-card class="management-card">
      <template #header>
        <div class="card-header">
          <span>成就列表</span>
          <el-button type="primary" @click="openCreateDialog">创建成就</el-button>
        </div>
      </template>
      
      <el-table :data="achievements" stripe style="width: 100%">
        <el-table-column prop="name" label="成就名称" width="180" />
        <el-table-column prop="description" label="描述" width="200" />
        <el-table-column prop="category" label="分类" width="120" />
        <el-table-column prop="points" label="点数" width="80" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button size="small" @click="editAchievement(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteAchievement(scope.row.achievementId)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <!-- 创建/编辑成就对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px">
      <el-form :model="currentAchievement" label-width="100px">
        <el-form-item label="成就名称">
          <el-input v-model="currentAchievement.name" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="currentAchievement.description" type="textarea" />
        </el-form-item>
        <el-form-item label="图标URL">
          <el-input v-model="currentAchievement.iconUrl" />
        </el-form-item>
        <el-form-item label="点数">
          <el-input-number v-model="currentAchievement.points" :min="0" />
        </el-form-item>
        <el-form-item label="分类">
          <el-input v-model="currentAchievement.category" />
        </el-form-item>
        <el-form-item label="达成条件">
          <el-input v-model="currentAchievement.criteria" type="textarea" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveAchievement">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useRouter } from 'vue-router'
import { achievementApi } from '@/api'
import type { Achievement } from '@/types/achievement'

const router = useRouter()
const achievements = ref<Achievement[]>([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const currentAchievement = ref<Partial<Achievement>>({})
const isEditing = ref(false)

// 获取成就列表
const fetchAchievements = async () => {
  try {
    const response = await achievementApi.getAchievements()
    achievements.value = response.data.items
    ElMessage.success('成就列表获取成功')
  } catch (error) {
    ElMessage.error('获取成就列表失败')
  }
}

// 打开创建对话框
const openCreateDialog = () => {
  dialogTitle.value = '创建成就'
  currentAchievement.value = {}
  isEditing.value = false
  dialogVisible.value = true
}

// 编辑成就
const editAchievement = (achievement: Achievement) => {
  dialogTitle.value = '编辑成就'
  currentAchievement.value = { ...achievement }
  isEditing.value = true
  dialogVisible.value = true
}

// 保存成就
const saveAchievement = async () => {
  try {
    if (isEditing.value) {
      await achievementApi.updateAchievement(currentAchievement.value.achievementId!, currentAchievement.value)
      ElMessage.success('成就更新成功')
    } else {
      await achievementApi.createAchievement(currentAchievement.value)
      ElMessage.success('成就创建成功')
    }
    dialogVisible.value = false
    fetchAchievements()
  } catch (error) {
    ElMessage.error('保存成就失败')
  }
}

// 删除成就
const deleteAchievement = async (achievementId: string) => {
  try {
    await ElMessageBox.confirm('确定要删除这个成就吗？', '提示', {
      type: 'warning'
    })
    
    await achievementApi.deleteAchievement(achievementId)
    ElMessage.success('成就删除成功')
    fetchAchievements()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除成就失败')
    }
  }
}

// 返回首页
const goBack = () => {
  router.push('/')
}

onMounted(() => {
  fetchAchievements()
})
</script>

<style scoped>
.achievement-management {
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