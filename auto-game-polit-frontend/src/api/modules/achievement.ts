import apiClient from '..'
import type { Achievement, AchievementCreateRequest } from '@/types/achievement'

// 获取成就列表
export const getAchievements = () => {
  return apiClient.get<{ items: Achievement[]; total: number }>('/achievements')
}

// 创建成就
export const createAchievement = (data: AchievementCreateRequest) => {
  return apiClient.post<Achievement>('/achievements', data)
}

// 更新成就
export const updateAchievement = (achievementId: string, data: Partial<AchievementCreateRequest>) => {
  return apiClient.put<Achievement>(`/achievements/${achievementId}`, data)
}

// 删除成就
export const deleteAchievement = (achievementId: string) => {
  return apiClient.delete(`/achievements/${achievementId}`)
}

// 获取玩家成就列表
export const getPlayerAchievements = (userId: string) => {
  return apiClient.get<Achievement[]>(`/player-achievements/${userId}`)
}

// 解锁成就
export const unlockAchievement = (userId: string, achievementId: string) => {
  return apiClient.post(`/player-achievements/${userId}/unlock/${achievementId}`)
}

// 更新成就进度
export const updateAchievementProgress = (userId: string, achievementId: string, progress: number) => {
  return apiClient.put(`/player-achievements/${userId}/progress/${achievementId}`, null, {
    params: { progress }
  })
}