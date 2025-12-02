export interface Achievement {
  achievementId: string
  name: string
  description: string
  iconUrl: string
  points: number
  category: string
  criteria: string
  createdAt: string
  updatedAt: string
}

export interface AchievementCreateRequest {
  name: string
  description: string
  iconUrl: string
  points: number
  category: string
  criteria: string
}