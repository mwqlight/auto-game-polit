<template>
  <div class="ai-difficulty-setting-list">
    <div class="header">
      <h3>AI难度设置</h3>
      <el-button type="primary" @click="openCreateDialog">创建新难度</el-button>
    </div>
    
    <el-table :data="difficultySettings" style="width: 100%" v-loading="loading">
      <el-table-column prop="name" label="难度名称" width="150" />
      <el-table-column prop="level" label="难度等级" width="100" />
      <el-table-column prop="gameId" label="游戏ID" width="150" />
      <el-table-column prop="thinkingTimeMs" label="思考时间(ms)" width="120" />
      <el-table-column prop="errorRate" label="错误率(%)" width="100">
        <template #default="scope">
          <el-progress :percentage="scope.row.errorRate" :stroke-width="10" status="exception" />
        </template>
      </el-table-column>
      <el-table-column prop="strategyDepth" label="策略深度" width="100">
        <template #default="scope">
          <el-rate v-model="scope.row.strategyDepth" :max="10" disabled />
        </template>
      </el-table-column>
      <el-table-column prop="resourceManagement" label="资源管理(%)" width="120">
        <template #default="scope">
          <el-progress :percentage="scope.row.resourceManagement" :stroke-width="10" />
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button size="small" @click="editDifficultySetting(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="deleteDifficultySetting(scope.row.difficultyId)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <!-- 创建/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
        <el-form-item label="游戏ID" prop="gameId">
          <el-input v-model="form.gameId" />
        </el-form-item>
        <el-form-item label="难度等级" prop="level">
          <el-input-number v-model="form.level" :min="1" :max="10" />
        </el-form-item>
        <el-form-item label="难度名称" prop="name">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" />
        </el-form-item>
        <el-form-item label="思考时间(ms)" prop="thinkingTimeMs">
          <el-slider v-model="form.thinkingTimeMs" :min="100" :max="5000" show-input />
        </el-form-item>
        <el-form-item label="错误率(%)" prop="errorRate">
          <el-slider v-model="form.errorRate" :max="100" show-input />
        </el-form-item>
        <el-form-item label="策略深度" prop="strategyDepth">
          <el-rate v-model="form.strategyDepth" :max="10" />
        </el-form-item>
        <el-form-item label="资源管理(%)" prop="resourceManagement">
          <el-slider v-model="form.resourceManagement" :max="100" show-input />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox, FormInstance } from 'element-plus'
import { aiDifficultySettingApi } from '@/api'
import { AiDifficultySettingResponse, AiDifficultySettingCreateRequest } from '@/types/ai-difficulty-setting'

// 状态
const difficultySettings = ref<AiDifficultySettingResponse[]>([])
const loading = ref(false)
const dialogVisible = ref(false)
const isEditing = ref(false)
const currentDifficultyId = ref<string | null>(null)

// 表单引用
const formRef = ref<FormInstance>()

// 表单数据
const form = reactive<AiDifficultySettingCreateRequest>({
  gameId: '',
  level: 1,
  name: '',
  description: '',
  thinkingTimeMs: 1000,
  errorRate: 0,
  strategyDepth: 5,
  resourceManagement: 50
})

// 表单验证规则
const rules = {
  gameId: [{ required: true, message: '请输入游戏ID', trigger: 'blur' }],
  level: [{ required: true, message: '请选择难度等级', trigger: 'change' }],
  name: [{ required: true, message: '请输入难度名称', trigger: 'blur' }],
  thinkingTimeMs: [{ required: true, message: '请设置思考时间', trigger: 'change' }],
  errorRate: [{ required: true, message: '请设置错误率', trigger: 'change' }],
  strategyDepth: [{ required: true, message: '请设置策略深度', trigger: 'change' }],
  resourceManagement: [{ required: true, message: '请设置资源管理能力', trigger: 'change' }]
}

// 对话框标题
const dialogTitle = computed(() => {
  return isEditing.value ? '编辑AI难度设置' : '创建AI难度设置'
})

// 加载所有AI难度设置
const loadDifficultySettings = async () => {
  try {
    loading.value = true
    const response = await aiDifficultySettingApi.getAllAiDifficultySettings()
    difficultySettings.value = response.data.data || []
  } catch (error) {
    console.error('Failed to load AI difficulty settings:', error)
    ElMessage.error('加载AI难度设置失败')
  } finally {
    loading.value = false
  }
}

// 打开创建对话框
const openCreateDialog = () => {
  isEditing.value = false
  currentDifficultyId.value = null
  // 重置表单
  Object.assign(form, {
    gameId: '',
    level: 1,
    name: '',
    description: '',
    thinkingTimeMs: 1000,
    errorRate: 0,
    strategyDepth: 5,
    resourceManagement: 50
  })
  dialogVisible.value = true
}

// 编辑难度设置
const editDifficultySetting = (setting: AiDifficultySettingResponse) => {
  isEditing.value = true
  currentDifficultyId.value = setting.difficultyId
  // 填充表单数据
  Object.assign(form, {
    gameId: setting.gameId,
    level: setting.level,
    name: setting.name,
    description: setting.description,
    thinkingTimeMs: setting.thinkingTimeMs,
    errorRate: setting.errorRate,
    strategyDepth: setting.strategyDepth,
    resourceManagement: setting.resourceManagement
  })
  dialogVisible.value = true
}

// 删除难度设置
const deleteDifficultySetting = async (difficultyId: string) => {
  try {
    await ElMessageBox.confirm('确定要删除这个难度设置吗？', '确认删除', {
      type: 'warning'
    })
    
    await aiDifficultySettingApi.deleteAiDifficultySetting(difficultyId)
    ElMessage.success('删除成功')
    loadDifficultySettings() // 重新加载列表
  } catch (error) {
    if (error !== 'cancel') {
      console.error('Failed to delete AI difficulty setting:', error)
      ElMessage.error('删除失败')
    }
  }
}

// 提交表单
const submitForm = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (!valid) return
    
    try {
      if (isEditing.value && currentDifficultyId.value) {
        // 编辑现有AI难度设置
        await aiDifficultySettingApi.createAiDifficultySetting(form)
        ElMessage.success('更新成功')
      } else {
        // 创建新的AI难度设置
        await aiDifficultySettingApi.createAiDifficultySetting(form)
        ElMessage.success('创建成功')
      }
      
      dialogVisible.value = false
      loadDifficultySettings() // 重新加载列表
    } catch (error) {
      console.error('Failed to save AI difficulty setting:', error)
      ElMessage.error('保存失败')
    }
  })
}

// 组件挂载时加载数据
onMounted(() => {
  loadDifficultySettings()
})
</script>

<style scoped>
.ai-difficulty-setting-list {
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.dialog-footer {
  text-align: right;
}
</style>