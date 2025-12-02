import apiClient from '../index'

export interface AiPersonalityCreateRequest {
  name: string
  description: string
  aggressiveness: number
  defensiveness: number
  riskTaking: number
  planning: number
  reactionSpeed: number
}

export interface AiPersonalityResponse {
  personalityId: string
  name: string
  description: string
  aggressiveness: number
  defensiveness: number
  riskTaking: number
  planning: number
  reactionSpeed: number
  createdAt: string
}

export interface ApiResponse<T> {
  code: number
  message: string
  data: T
  timestamp: string
}

export const aiPersonalityApi = {
  createAiPersonality: (data: AiPersonalityCreateRequest) => 
    apiClient.post<ApiResponse<AiPersonalityResponse>>('/ai-personalities', data),

  getAiPersonalityById: (personalityId: string) => 
    apiClient.get<ApiResponse<AiPersonalityResponse>>(`/ai-personalities/${personalityId}`),

  getAllAiPersonalities: () => 
    apiClient.get<ApiResponse<AiPersonalityResponse[]>>('/ai-personalities'),

  deleteAiPersonality: (personalityId: string) => 
    apiClient.delete<ApiResponse<void>>(`/ai-personalities/${personalityId}`)
}