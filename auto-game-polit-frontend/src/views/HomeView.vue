<template>
  <div class="home">
    <el-row :gutter="20">
      <el-col :span="24">
        <div class="welcome-card">
          <h1>Game Cockpit Platform</h1>
          <p>Welcome to the Game Cockpit Platform</p>
        </div>
      </el-col>
    </el-row>
    
    <el-row :gutter="20" class="menu-row">
      <el-col :span="4">
        <el-card class="menu-card" @click="goToGames">
          <div class="card-content">
            <el-icon><Collection /></el-icon>
            <h3>游戏大厅</h3>
            <p>浏览和选择各种游戏</p>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="4">
        <el-card class="menu-card" @click="goToCreate">
          <div class="card-content">
            <el-icon><Plus /></el-icon>
            <h3>创建游戏</h3>
            <p>创建新的游戏项目</p>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="4">
        <el-card class="menu-card" @click="goToAiPersonalities">
          <div class="card-content">
            <el-icon><Operation /></el-icon>
            <h3>AI人格管理</h3>
            <p>管理和配置AI人格特征</p>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="4">
        <el-card class="menu-card" @click="goToAiDifficultySettings">
          <div class="card-content">
            <el-icon><Setting /></el-icon>
            <h3>AI难度设置</h3>
            <p>配置AI难度参数</p>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="4">
        <el-card class="menu-card" @click="goToAchievements">
          <div class="card-content">
            <el-icon><Medal /></el-icon>
            <h3>成就管理</h3>
            <p>管理和配置游戏成就</p>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="4">
        <el-card class="menu-card" @click="goToLeaderboards">
          <div class="card-content">
            <el-icon><Trophy /></el-icon>
            <h3>排行榜管理</h3>
            <p>管理和配置游戏排行榜</p>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { Collection, Plus, Operation, Setting, Medal, Trophy } from '@element-plus/icons-vue'

const router = useRouter()

const goToGames = () => {
  router.push('/games')
}

const goToCreate = () => {
  router.push('/create')
}

const goToAiPersonalities = () => {
  router.push('/ai-personalities')
}

const goToAiDifficultySettings = () => {
  router.push('/ai-difficulty-settings')
}

const goToAchievements = () => {
  router.push('/achievements')
}

const goToLeaderboards = () => {
  router.push('/leaderboards')
}
</script>

<style scoped>
.home {
  padding: 20px;
}

.welcome-card {
  text-align: center;
  margin-bottom: 40px;
  padding: 30px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border-radius: 10px;
}

.menu-row {
  margin-top: 20px;
}

.menu-card {
  cursor: pointer;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  height: 200px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.menu-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.2);
}

.card-content {
  text-align: center;
}

.card-content .el-icon {
  font-size: 48px;
  margin-bottom: 15px;
  color: #409eff;
}

.card-content h3 {
  margin-bottom: 10px;
  font-size: 20px;
}

.card-content p {
  color: #666;
}
</style>