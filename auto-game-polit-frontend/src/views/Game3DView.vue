<template>
  <div class="game-3d-view">
    <h1 class="title">3D游戏可视化</h1>
    <div class="game-selector">
      <el-select 
        v-model="selectedGame" 
        placeholder="选择游戏" 
        @change="onGameChange"
        class="game-select"
      >
        <el-option
          v-for="game in games"
          :key="game.id"
          :label="game.name"
          :value="game.id"
        />
      </el-select>
    </div>
    <div class="visualization-container">
      <ThreeJSGameVisualizer 
        :game-id="selectedGame" 
        :game-state="gameState"
        v-if="selectedGame"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import ThreeJSGameVisualizer from '@/components/ThreeJSGameVisualizer.vue'

// 定义游戏选项
const games = [
  { id: 'xiangqi', name: '象棋' },
  { id: 'sudoku', name: '数独' },
  { id: 'snake', name: '贪吃蛇' }
]

// 响应式数据
const selectedGame = ref('')
const gameState = reactive({
  // 这里可以根据实际游戏状态进行扩展
  xiangqi: {
    board: Array(10).fill(null).map(() => Array(9).fill(null)),
    pieces: []
  },
  sudoku: {
    grid: Array(9).fill(null).map(() => Array(9).fill(0))
  },
  snake: {
    snake: [{ x: 0, y: 0 }, { x: 1, y: 0 }, { x: 2, y: 0 }],
    food: { x: 5, y: 5 }
  }
})

// 游戏切换处理
const onGameChange = (gameId: string) => {
  // 可以在这里添加获取实际游戏状态的逻辑
  console.log(`切换到游戏: ${gameId}`)
}
</script>

<style scoped>
.game-3d-view {
  padding: 20px;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.title {
  text-align: center;
  margin-bottom: 20px;
  color: #333;
}

.game-selector {
  margin-bottom: 20px;
  display: flex;
  justify-content: center;
}

.game-select {
  width: 200px;
}

.visualization-container {
  flex: 1;
  border: 1px solid #ddd;
  border-radius: 8px;
  overflow: hidden;
  background-color: #f5f5f5;
}
</style>