import apiClient from '..'
import type { Leaderboard, LeaderboardCreateRequest, LeaderboardEntry } from '@/types/leaderboard'

// 获取排行榜列表
export const getLeaderboards = () => {
  return apiClient.get<{ items: Leaderboard[]; total: number }>('/leaderboards')
}

// 创建排行榜
export const createLeaderboard = (data: LeaderboardCreateRequest) => {
  return apiClient.post<Leaderboard>('/leaderboards', data)
}

// 更新排行榜
export const updateLeaderboard = (leaderboardId: string, data: Partial<LeaderboardCreateRequest>) => {
  return apiClient.put<Leaderboard>(`/leaderboards/${leaderboardId}`, data)
}

// 删除排行榜
export const deleteLeaderboard = (leaderboardId: string) => {
  return apiClient.delete(`/leaderboards/${leaderboardId}`)
}

// 提交分数
export const submitScore = (data: { leaderboardId: string; userId: string; username: string; score: number }) => {
  return apiClient.post<LeaderboardEntry>('/leaderboard-entries/submit', data)
}

// 获取排行榜条目
export const getLeaderboardEntries = (leaderboardId: string) => {
  return apiClient.get<LeaderboardEntry[]>(`/leaderboard-entries/${leaderboardId}`)
}

// 获取前N名排行榜条目
export const getTopLeaderboardEntries = (leaderboardId: string, limit: number = 10) => {
  return apiClient.get<LeaderboardEntry[]>(`/leaderboard-entries/${leaderboardId}/top`, {
    params: { limit }
  })
}

// 获取玩家排名
export const getPlayerRank = (leaderboardId: string, userId: string) => {
  return apiClient.get<LeaderboardEntry>(`/leaderboard-entries/${leaderboardId}/player/${userId}`)
}