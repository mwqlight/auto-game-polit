<template>
  <div class="ai-personality-view">
    <el-page-header title="返回" @back="goBack">
      <template #content>
        <span>AI人格特征管理</span>
      </template>
    </el-page-header>
    
    <div class="content">
      <AiPersonalityList />
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import AiPersonalityList from '@/components/ai/AiPersonalityList.vue'

const router = useRouter()

const goBack = () => {
  router.back()
}
</script>

<style scoped>
.ai-personality-view {
  padding: 20px;
}

.content {
  margin-top: 20px;
}
</style>