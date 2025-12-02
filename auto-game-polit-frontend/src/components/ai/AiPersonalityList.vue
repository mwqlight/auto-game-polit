<template>
  <div class="ai-personality-list">
    <div class="header">
      <h3>AI人格特征</h3>
      <el-button type="primary" @click="openCreateDialog">创建新人格</el-button>
    </div>
    
    <el-table :data="personalities" style="width: 100%" v-loading="loading">
      <el-table-column prop="name" label="名称" width="150" />
      <el-table-column prop="description" label="描述" />
      <el-table-column prop="aggressiveness" label="攻击性" width="100">
        <template #default="scope">
          <el-progress :percentage="scope.row.aggressiveness" :stroke-width="10" />
        </template>
      </el-table-column>
      <el-table-column prop="defensiveness" label="防御性" width="100">
        <template #default="scope">
          <el-progress :percentage="scope.row.defensiveness" :stroke-width="10" />
        </template>
      </el-table-column>
      <el-table-column prop="riskTaking" label="冒险性" width="100">
        <template #default="scope">
          <el-progress :percentage="scope.row.riskTaking" :stroke-width="10" />
        </template>
      </el-table-column>
      <el-table-column prop="planning" label="计划性" width="100">
        <template #default="scope">
          <el-progress :percentage="scope.row.planning" :stroke-width="10" />
        </template>
      </el-table-column>
      <el-table-column prop="reactionSpeed" label="反应速度" width="100">
        <template #default="scope">
          <el-progress :percentage="scope.row.reactionSpeed" :stroke-width="10" />
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button size="small" @click="editPersonality(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="deletePersonality(scope.row.personalityId)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <!-- 创建/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" />
        </el-form-item>
        <el-form-item label="攻击性" prop="aggressiveness">
          <el-slider v-model="form.aggressiveness" :max="100" show-input />
        </el-form-item>
        <el-form-item label="防御性" prop="defensiveness">
          <el-slider v-model="form.defensiveness" :max="100" show-input />
        </el-form-item>
        <el-form-item label="冒险性" prop="riskTaking">
          <el-slider v-model="form.riskTaking" :max="100" show-input />
        </el-form-item>
        <el-form-item label="计划性" prop="planning">
          <el-slider v-model="form.planning" :max="100" show-input />
        </el-form-item>
        <el-form-item label="反应速度" prop="reactionSpeed">
          <el-slider v-model="form.reactionSpeed" :max="100" show-input />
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
import { aiPersonalityApi } from '@/api'
import { AiPersonalityResponse, AiPersonalityCreateRequest } from '@/types/ai-personality'

// 状态
const personalities = ref<AiPersonalityResponse[]>([])
const loading = ref(false)
const dialogVisible = ref(false)
const isEditing = ref(false)
const currentPersonalityId = ref<string | null>(null)

// 表单引用
const formRef = ref<FormInstance>()

// 表单数据
const form = reactive<AiPersonalityCreateRequest>({
  name: '',
  description: '',
  aggressiveness: 50,
  defensiveness: 50,
  riskTaking: 50,
  planning: 50,
  reactionSpeed: 50
})

// 表单验证规则
const rules = {
  name: [{ required: true, message: '请输入名称', trigger: 'blur' }],
  aggressiveness: [{ required: true, message: '请选择攻击性', trigger: 'change' }],
  defensiveness: [{ required: true, message: '请选择防御性', trigger: 'change' }]
}

// 对话框标题
const dialogTitle = computed(() => {
  return isEditing.value ? '编辑AI人格特征' : '创建AI人格特征'
})

// 加载所有AI人格特征
const loadPersonalities = async () => {
  try {
    loading.value = true
    const response = await aiPersonalityApi.getAllAiPersonalities()
    personalities.value = response.data.data || []
  } catch (error) {
    console.error('Failed to load AI personalities:', error)
    ElMessage.error('加载AI人格特征失败')
  } finally {
    loading.value = false
  }
}

// 打开创建对话框
const openCreateDialog = () => {
  isEditing.value = false
  currentPersonalityId.value = null
  // 重置表单
  Object.assign(form, {
    name: '',
    description: '',
    aggressiveness: 50,
    defensiveness: 50,
    riskTaking: 50,
    planning: 50,
    reactionSpeed: 50
  })
  dialogVisible.value = true
}

// 编辑人格特征
const editPersonality = (personality: AiPersonalityResponse) => {
  isEditing.value = true
  currentPersonalityId.value = personality.personalityId
  // 填充表单数据
  Object.assign(form, {
    name: personality.name,
    description: personality.description,
    aggressiveness: personality.aggressiveness,
    defensiveness: personality.defensiveness,
    riskTaking: personality.riskTaking,
    planning: personality.planning,
    reactionSpeed: personality.reactionSpeed
  })
  dialogVisible.value = true
}

// 删除人格特征
const deletePersonality = async (personalityId: string) => {
  try {
    await ElMessageBox.confirm('确定要删除这个人格特征吗？', '确认删除', {
      type: 'warning'
    })
    
    await aiPersonalityApi.deleteAiPersonality(personalityId)
    ElMessage.success('删除成功')
    loadPersonalities() // 重新加载列表
  } catch (error) {
    if (error !== 'cancel') {
      console.error('Failed to delete AI personality:', error)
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
      if (isEditing.value && currentPersonalityId.value) {
        // 编辑现有AI人格特征
        await aiPersonalityApi.createAiPersonality(form)
        ElMessage.success('更新成功')
      } else {
        // 创建新的AI人格特征
        await aiPersonalityApi.createAiPersonality(form)
        ElMessage.success('创建成功')
      }
      
      dialogVisible.value = false
      loadPersonalities() // 重新加载列表
    } catch (error) {
      console.error('Failed to save AI personality:', error)
      ElMessage.error('保存失败')
    }
  })
}

// 组件挂载时加载数据
onMounted(() => {
  loadPersonalities()
})
</script>

<style scoped>
.ai-personality-list {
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