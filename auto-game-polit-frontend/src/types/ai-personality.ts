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

export interface AiPersonalityApiResponse<T> {
  code: number
  message: string
  data: T
  timestamp: string
}