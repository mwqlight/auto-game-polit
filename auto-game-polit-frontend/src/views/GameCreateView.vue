<template>
  <div class="game-create">
    <h1>创建新游戏</h1>
    <el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
      <el-form-item label="游戏ID" prop="gameId">
        <el-input v-model="form.gameId" />
      </el-form-item>
      <el-form-item label="游戏名称" prop="name">
        <el-input v-model="form.name" />
      </el-form-item>
      <el-form-item label="游戏描述" prop="description">
        <el-input v-model="form.description" type="textarea" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submitForm">创建游戏</el-button>
        <el-button @click="resetForm">重置</el-button>
        <el-button @click="goBack">返回</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import { gameApi } from '../api/modules/game'
import { GameCreateRequest } from '../types/game'

const router = useRouter()
const formRef = ref<FormInstance>()

const form = reactive<GameCreateRequest>({
  gameId: '',
  name: '',
  description: ''
})

const rules = reactive<FormRules>({
  gameId: [{ required: true, message: '请输入游戏ID', trigger: 'blur' }],
  name: [{ required: true, message: '请输入游戏名称', trigger: 'blur' }],
  description: [{ required: true, message: '请输入游戏描述', trigger: 'blur' }]
})

const submitForm = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await gameApi.createGame(form)
        ElMessage.success('游戏创建成功')
        router.push('/games')
      } catch (error) {
        ElMessage.error('游戏创建失败')
      }
    }
  })
}

const resetForm = () => {
  formRef.value?.resetFields()
}

const goBack = () => {
  router.push('/games')
}
</script>

<style scoped>
.game-create {
  padding: 20px;
  max-width: 600px;
}
</style>