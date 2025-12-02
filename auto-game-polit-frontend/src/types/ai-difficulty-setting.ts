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

export interface AiDifficultySettingApiResponse<T> {
  code: number
  message: string
  data: T
  timestamp: string
}