<template>
  <div class="ai-difficulty-setting-view">
    <div class="page-header">
      <el-page-header @back="goBack">
        <template #content>
          <span class="header-title">AI难度设置管理</span>
        </template>
      </el-page-header>
    </div>
    
    <div class="page-content">
      <AiDifficultySettingList />
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import AiDifficultySettingList from '@/components/ai/AiDifficultySettingList.vue'

const router = useRouter()

const goBack = () => {
  router.push('/')
}
</script>

<style scoped>
.ai-difficulty-setting-view {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.page-header {
  padding: 20px;
  border-bottom: 1px solid #ebeef5;
}

.header-title {
  font-size: 20px;
  font-weight: 500;
}

.page-content {
  flex: 1;
  overflow-y: auto;
}
</style>