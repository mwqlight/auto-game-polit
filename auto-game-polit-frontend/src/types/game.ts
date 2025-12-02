export interface GameCreateRequest {
  gameId: string
  name: string
  description: string
  category?: string
  tags?: string[]
  minPlayers?: number
  maxPlayers?: number
  estimatedDuration?: string
  difficulty?: string // 难度等级
  rating?: number // 评分
  playCount?: number // 游玩次数
  thumbnailUrl?: string // 缩略图URL
}

export interface GameResponse {
  gameId: string
  name: string
  description: string
  category?: string
  tags?: string[]
  minPlayers?: number
  maxPlayers?: number
  estimatedDuration?: string
  status?: string
  difficulty?: string // 难度等级
  rating?: number // 评分
  playCount?: number // 游玩次数
  thumbnailUrl?: string // 缩略图URL
  createdAt?: string
}

export interface ApiResponse<T> {
  code: number
  message: string
  data: T
  timestamp: string
}