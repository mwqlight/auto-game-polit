import apiClient from '../index'

export interface AiDifficultySettingCreateRequest {
  gameId: string
  level: number
  name: string
  description: string
  thinkingTimeMs: number
  errorRate: number
  strategyDepth: number
  resourceManagement: number
}

export interface AiDifficultySettingResponse {
  difficultyId: string
  gameId: string
  level: number
  name: string
  description: string
  thinkingTimeMs: number
  errorRate: number
  strategyDepth: number
  resourceManagement: number
  createdAt: string
}

export interface ApiResponse<T> {
  code: number
  message: string
  data: T
  timestamp: string
}

export const aiDifficultySettingApi = {
  createAiDifficultySetting: (data: AiDifficultySettingCreateRequest) => 
    apiClient.post<ApiResponse<AiDifficultySettingResponse>>('/ai-difficulty-settings', data),

  getAiDifficultySettingById: (difficultyId: string) => 
    apiClient.get<ApiResponse<AiDifficultySettingResponse>>(`/ai-difficulty-settings/${difficultyId}`),

  getAiDifficultySettingByGameAndLevel: (gameId: string, level: number) => 
    apiClient.get<ApiResponse<AiDifficultySettingResponse>>(`/ai-difficulty-settings/game/${gameId}/level/${level}`),

  getAiDifficultySettingsByGameId: (gameId: string) => 
    apiClient.get<ApiResponse<AiDifficultySettingResponse[]>>(`/ai-difficulty-settings/game/${gameId}`),

  getAllAiDifficultySettings: () => 
    apiClient.get<ApiResponse<AiDifficultySettingResponse[]>>('/ai-difficulty-settings'),

  deleteAiDifficultySetting: (difficultyId: string) => 
    apiClient.delete<ApiResponse<void>>(`/ai-difficulty-settings/${difficultyId}`)
}