import axios from 'axios'
import { gameApi } from './modules/game'
import { aiPersonalityApi } from './modules/ai-personality'
import { aiDifficultySettingApi } from './modules/ai-difficulty-setting'
import * as achievementApi from './modules/achievement'
import * as leaderboardApi from './modules/leaderboard'

const apiClient = axios.create({
  baseURL: 'http://localhost:8080/api/v1',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

// API模块聚合
export { gameApi, aiPersonalityApi, aiDifficultySettingApi, achievementApi, leaderboardApi }

export default apiClient