<template>
  <div class="game-card" @click="handleClick">
    <div class="card-content">
      <!-- 游戏封面 -->
      <div class="game-cover">
        <img 
          v-if="game.thumbnailUrl" 
          :src="game.thumbnailUrl" 
          :alt="game.name"
          class="cover-image"
        />
        <div v-else class="cover-placeholder">
          <el-icon size="30"><Grid /></el-icon>
        </div>
        <div class="play-count" v-if="game.playCount !== undefined">
          <el-icon><User /></el-icon>
          {{ game.playCount }}
        </div>
      </div>
      
      <!-- 游戏信息 -->
      <div class="game-info">
        <h3 class="game-title">{{ game.name }}</h3>
        <p class="game-description">{{ game.description }}</p>
        
        <!-- 游戏标签 -->
        <div class="game-tags">
          <el-tag 
            v-if="game.category" 
            :type="getCategoryTagType(game.category)"
            size="small"
          >
            {{ getCategoryLabel(game.category) }}
          </el-tag>
          <el-tag 
            v-if="game.difficulty" 
            :type="getDifficultyTagType(game.difficulty)"
            size="small"
          >
            {{ game.difficulty }}
          </el-tag>
          <el-tag 
            v-if="game.rating !== undefined" 
            type="warning"
            size="small"
          >
            <el-icon><Star /></el-icon>
            {{ game.rating.toFixed(1) }}
          </el-tag>
        </div>
        
        <!-- 游戏元信息 -->
        <div class="game-meta">
          <span class="players">
            <el-icon><User /></el-icon>
            {{ game.minPlayers }}-{{ game.maxPlayers }}人
          </span>
          <span class="duration" v-if="game.estimatedDuration">
            <el-icon><Clock /></el-icon>
            {{ game.estimatedDuration }}
          </span>
        </div>
      </div>
    </div>
    
    <!-- 卡片底部操作按钮 -->
    <div class="card-actions">
      <el-button 
        type="primary" 
        size="small" 
        @click.stop="handlePlay"
      >
        开始游戏
      </el-button>
      <el-dropdown @command="handleCommand" v-if="showActions">
        <el-button size="small" type="info">
          <el-icon><More /></el-icon>
        </el-button>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item command="view">
              <el-icon><View /></el-icon>
              查看详情
            </el-dropdown-item>
            <el-dropdown-item command="edit">
              <el-icon><Edit /></el-icon>
              编辑游戏
            </el-dropdown-item>
            <el-dropdown-item command="delete" divided>
              <el-icon><Delete /></el-icon>
              删除游戏
            </el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { 
  Grid, 
  User, 
  Star, 
  Clock, 
  More, 
  View, 
  Edit, 
  Delete 
} from '@element-plus/icons-vue'
import type { GameResponse } from '@/types/game'

// 定义组件属性
interface Props {
  game: GameResponse
  showActions?: boolean
}

const props = withDefaults(defineProps<Props>(), {
  showActions: true
})

// 定义事件
const emit = defineEmits<{
  (e: 'play', gameId: string): void
  (e: 'view', gameId: string): void
  (e: 'edit', gameId: string): void
  (e: 'delete', gameId: string): void
}>()

// 路由
const router = useRouter()

// 分类标签类型
const getCategoryTagType = (category: string) => {
  const typeMap: Record<string, 'primary' | 'success' | 'warning' | 'danger' | 'info'> = {
    strategy: 'primary',
    action: 'success',
    rpg: 'warning',
    casual: 'info',
    competitive: 'danger'
  }
  return typeMap[category] || 'info'
}

// 分类标签文本
const getCategoryLabel = (category: string) => {
  const labelMap: Record<string, string> = {
    strategy: '策略',
    action: '动作',
    rpg: '角色扮演',
    casual: '休闲',
    competitive: '竞技'
  }
  return labelMap[category] || category
}

// 难度标签类型
const getDifficultyTagType = (difficulty: string) => {
  const typeMap: Record<string, 'primary' | 'success' | 'warning' | 'danger' | 'info'> = {
    简单: 'success',
    中等: 'warning',
    困难: 'danger',
    专家: 'danger'
  }
  return typeMap[difficulty] || 'info'
}

// 处理卡片点击
const handleClick = () => {
  emit('view', props.game.gameId)
}

// 处理开始游戏
const handlePlay = () => {
  emit('play', props.game.gameId)
}

// 处理下拉菜单命令
const handleCommand = (command: string) => {
  switch (command) {
    case 'view':
      router.push(`/games/${props.game.gameId}`)
      break
    case 'edit':
      router.push(`/games/${props.game.gameId}/edit`)
      break
    case 'delete':
      handleDelete()
      break
  }
}

// 处理删除操作
const handleDelete = async () => {
  try {
    await ElMessageBox.confirm(
      `确定要删除游戏 "${props.game.name}" 吗？`,
      '确认删除',
      {
        type: 'warning',
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }
    )
    emit('delete', props.game.gameId)
  } catch {
    // 用户取消删除
  }
}
</script>

<style scoped>
.game-card {
  border: 1px solid #ebeef5;
  border-radius: 8px;
  overflow: hidden;
  transition: all 0.3s ease;
  background: #fff;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  height: 100%;
  display: flex;
  flex-direction: column;
}

.game-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 6px 16px rgba(0, 0, 0, 0.15);
  border-color: #409eff;
}

.card-content {
  flex: 1;
  padding: 16px;
}

.game-cover {
  position: relative;
  height: 160px;
  border-radius: 4px;
  overflow: hidden;
  margin-bottom: 12px;
}

.cover-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.cover-placeholder {
  width: 100%;
  height: 100%;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #909399;
}

.play-count {
  position: absolute;
  top: 8px;
  right: 8px;
  background: rgba(0, 0, 0, 0.7);
  color: white;
  padding: 2px 6px;
  border-radius: 10px;
  font-size: 12px;
  display: flex;
  align-items: center;
  gap: 2px;
}

.game-title {
  margin: 0 0 8px 0;
  font-size: 16px;
  font-weight: 600;
  color: #333;
  line-height: 1.4;
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.game-description {
  margin: 0 0 12px 0;
  color: #666;
  font-size: 13px;
  line-height: 1.4;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.game-tags {
  display: flex;
  gap: 6px;
  margin-bottom: 12px;
  flex-wrap: wrap;
}

.game-meta {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #999;
}

.game-meta .el-icon {
  margin-right: 4px;
}

.card-actions {
  display: flex;
  justify-content: space-between;
  padding: 12px 16px;
  border-top: 1px solid #eee;
  background: #fafafa;
}
</style>