import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import GameListView from '../views/GameListView.vue'
import GameBattleView from '../views/GameBattleView.vue'
import GameCreateView from '../views/GameCreateView.vue'
import WebSocketTestView from '../views/WebSocketTestView.vue'
import Game3DView from '../views/Game3DView.vue'
import GameLobbyView from '../views/GameLobbyView.vue'
import AiPersonalityView from '../views/AiPersonalityView.vue'
import AiDifficultySettingView from '../views/AiDifficultySettingView.vue'
import AchievementManagementView from '../views/AchievementManagementView.vue'
import LeaderboardManagementView from '../views/LeaderboardManagementView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },
    {
      path: '/games',
      name: 'games',
      component: GameLobbyView
    },
    {
      path: '/battle/:gameId',
      name: 'battle',
      component: GameBattleView,
      props: true
    },
    {
      path: '/create',
      name: 'create',
      component: GameCreateView
    },
    {
      path: '/websocket-test',
      name: 'websocket-test',
      component: WebSocketTestView
    },
    {
      path: '/3d',
      name: '3d',
      component: Game3DView
    },
    {
      path: '/ai-personalities',
      name: 'ai-personalities',
      component: AiPersonalityView
    },
    {
      path: '/ai-difficulty-settings',
      name: 'ai-difficulty-settings',
      component: AiDifficultySettingView
    },
    {
      path: '/achievements',
      name: 'achievements',
      component: AchievementManagementView
    },
    {
      path: '/leaderboards',
      name: 'leaderboards',
      component: LeaderboardManagementView
    }
  ]
})

export default router