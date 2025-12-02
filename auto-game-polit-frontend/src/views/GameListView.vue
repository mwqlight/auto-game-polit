<template>
  <div class="game-list">
    <h1>游戏列表</h1>
    <el-button type="primary" @click="goToCreate">创建新游戏</el-button>
    <el-table :data="games" style="width: 100%; margin-top: 20px;">
      <el-table-column prop="gameId" label="游戏ID" width="180" />
      <el-table-column prop="name" label="游戏名称" width="180" />
      <el-table-column prop="description" label="描述" />
      <el-table-column prop="createdAt" label="创建时间" width="200" />
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button size="small" @click="viewGame(scope.row.gameId)">查看</el-button>
          <el-button size="small" type="danger" @click="deleteGame(scope.row.gameId)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { gameApi } from '../api/modules/game'
import { GameResponse } from '../types/game'

const router = useRouter()
const games = ref<GameResponse[]>([])

const fetchGames = async () => {
  try {
    const response = await gameApi.getAllGames()
    games.value = response.data.data || []
  } catch (error) {
    ElMessage.error('获取游戏列表失败')
  }
}

const goToCreate = () => {
  router.push('/games/create')
}

const viewGame = (gameId: string) => {
  router.push(`/games/${gameId}`)
}

const deleteGame = async (gameId: string) => {
  ElMessageBox.confirm('确定要删除这个游戏吗？', '确认删除', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await gameApi.deleteGame(gameId)
      ElMessage.success('删除成功')
      fetchGames()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  }).catch(() => {
    // 取消删除
  })
}

onMounted(() => {
  fetchGames()
})
</script>

<style scoped>
.game-list {
  padding: 20px;
}
</style>