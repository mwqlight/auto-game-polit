<template>
  <div class="game-lobby">
    <!-- 头部搜索区域 -->
    <div class="header-section">
      <h1 class="page-title">游戏大厅</h1>
      <el-input
        v-model="searchQuery"
        placeholder="搜索游戏..."
        class="search-input"
        size="large"
        clearable
      >
        <template #prefix>
          <el-icon><Search /></el-icon>
        </template>
      </el-input>
      
      <!-- 快捷筛选 -->
      <div class="quick-filters">
        <el-button 
          v-for="tag in quickFilterTags" 
          :key="tag"
          :type="selectedTag === tag ? 'primary' : 'default'"
          @click="toggleTagFilter(tag)"
          size="small"
        >
          {{ tag }}
        </el-button>
      </div>
    </div>

    <!-- 热门游戏推荐 -->
    <div class="section">
      <div class="section-header">
        <h2 class="section-title">热门游戏</h2>
        <el-button link type="primary" @click="loadHotGames">刷新</el-button>
      </div>
      <div v-if="hotGames.length > 0" class="games-grid">
        <GameCard 
          v-for="game in hotGames" 
          :key="game.gameId" 
          :game="game"
          @play="handlePlayGame"
        />
      </div>
      <el-empty v-else description="暂无热门游戏" />
    </div>

    <!-- 最新游戏 -->
    <div class="section">
      <div class="section-header">
        <h2 class="section-title">最新游戏</h2>
        <el-button link type="primary" @click="loadLatestGames">刷新</el-button>
      </div>
      <div v-if="latestGames.length > 0" class="games-grid">
        <GameCard 
          v-for="game in latestGames" 
          :key="game.gameId" 
          :game="game"
          @play="handlePlayGame"
        />
      </div>
      <el-empty v-else description="暂无最新游戏" />
    </div>

    <!-- 分类游戏 -->
    <div class="section">
      <div class="section-header">
        <h2 class="section-title">所有游戏</h2>
      </div>
      <el-tabs v-model="activeCategory" class="categories-tabs" @tab-change="filterGames">
        <el-tab-pane
          v-for="category in categories"
          :key="category.value"
          :label="category.label"
          :name="category.value"
        >
          <div v-if="filteredGames.length > 0" class="games-grid">
            <GameCard 
              v-for="game in filteredGames" 
              :key="game.gameId" 
              :game="game"
              @play="handlePlayGame"
            />
          </div>
          <el-empty v-else description="该分类下暂无游戏" />
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search } from '@element-plus/icons-vue'
import GameCard from '@/components/base/GameCard.vue'
import { gameApi } from '@/api/modules/game'
import type { GameResponse } from '@/types/game'

// 数据状态
const allGames = ref<GameResponse[]>([])
const hotGames = ref<GameResponse[]>([])
const latestGames = ref<GameResponse[]>([])
const searchQuery = ref('')
const selectedTag = ref('')
const activeCategory = ref('all')

// 路由
const router = useRouter()

// 分类定义
const categories = [
  { label: '全部', value: 'all' },
  { label: '策略', value: 'strategy' },
  { label: '动作', value: 'action' },
  { label: '角色扮演', value: 'rpg' },
  { label: '休闲', value: 'casual' },
  { label: '竞技', value: 'competitive' }
]

// 快捷筛选标签
const quickFilterTags = ['热门', '新游', '多人', '单机']

// 计算属性 - 过滤后的游戏
const filteredGames = computed(() => {
  let result = allGames.value
  
  // 分类过滤
  if (activeCategory.value !== 'all') {
    result = result.filter(game => game.category === activeCategory.value)
  }
  
  // 标签过滤
  if (selectedTag.value) {
    result = result.filter(game => 
      game.tags && game.tags.includes(selectedTag.value)
    )
  }
  
  // 搜索过滤
  if (searchQuery.value) {
    const query = searchQuery.value.toLowerCase()
    result = result.filter(game => 
      game.name.toLowerCase().includes(query) || 
      game.description.toLowerCase().includes(query) ||
      (game.tags && game.tags.some(tag => tag.toLowerCase().includes(query)))
    )
  }
  
  return result
})

// 加载所有游戏
const loadAllGames = async () => {
  try {
    const response = await gameApi.getAllGames()
    allGames.value = response.data || []
  } catch (error) {
    ElMessage.error('加载游戏列表失败')
    console.error('Failed to load games:', error)
  }
}

// 加载热门游戏
const loadHotGames = async () => {
  try {
    const response = await gameApi.getHotGames()
    hotGames.value = response.data || []
  } catch (error) {
    ElMessage.error('加载热门游戏失败')
    console.error('Failed to load hot games:', error)
  }
}

// 加载最新游戏
const loadLatestGames = async () => {
  try {
    const response = await gameApi.getLatestGames()
    latestGames.value = response.data || []
  } catch (error) {
    ElMessage.error('加载最新游戏失败')
    console.error('Failed to load latest games:', error)
  }
}

// 切换标签筛选
const toggleTagFilter = (tag: string) => {
  selectedTag.value = selectedTag.value === tag ? '' : tag
}

// 过滤游戏（分类切换时调用）
const filterGames = () => {
  // 这里不需要做任何事情，因为filteredGames是计算属性
}

// 处理游戏开始
const handlePlayGame = (gameId: string) => {
  router.push(`/battle/${gameId}`)
}

// 删除游戏
const handleDeleteGame = async (gameId: string) => {
  try {
    await ElMessageBox.confirm('确定要删除这个游戏吗？', '确认删除', {
      type: 'warning',
      confirmButtonText: '确定',
      cancelButtonText: '取消'
    })
    
    await gameApi.deleteGame(gameId)
    ElMessage.success('游戏删除成功')
    
    // 重新加载游戏列表
    await loadAllGames()
    await loadHotGames()
    await loadLatestGames()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除游戏失败')
      console.error('Failed to delete game:', error)
    }
  }
}

// 组件挂载时加载数据
onMounted(async () => {
  await Promise.all([
    loadAllGames(),
    loadHotGames(),
    loadLatestGames()
  ])
})
</script>

<style scoped>
.game-lobby {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.header-section {
  margin-bottom: 30px;
}

.page-title {
  font-size: 28px;
  font-weight: bold;
  color: #333;
  margin-bottom: 20px;
}

.search-input {
  width: 100%;
  max-width: 500px;
  margin-bottom: 20px;
}

.quick-filters {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
}

.section {
  margin-bottom: 40px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-title {
  font-size: 22px;
  font-weight: bold;
  color: #333;
  margin: 0;
}

.games-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
}

.categories-tabs {
  margin-top: 20px;
}

@media (max-width: 768px) {
  .game-lobby {
    padding: 15px;
  }
  
  .games-grid {
    grid-template-columns: 1fr;
  }
  
  .page-title {
    font-size: 24px;
  }
  
  .section-title {
    font-size: 20px;
  }
}
</style>