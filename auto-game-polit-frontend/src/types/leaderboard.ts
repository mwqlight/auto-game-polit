export interface Leaderboard {
  leaderboardId: string
  gameId: string
  name: string
  description: string
  scoringRule: string
  period: string
  createdAt: string
  updatedAt: string
}

export interface LeaderboardCreateRequest {
  gameId: string
  name: string
  description: string
  scoringRule: string
  period: string
}

export interface LeaderboardEntry {
  leaderboardId: string
  userId: string
  username: string
  score: number
  rank: number
  metadata: string
  lastUpdated: string
}