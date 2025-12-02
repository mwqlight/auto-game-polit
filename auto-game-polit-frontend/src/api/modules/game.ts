import apiClient from '../index'
import { GameCreateRequest, GameResponse } from '../../types/game'

export interface WebSocketInfo {
  activeConnections: number;
  websocketEndpoint: string;
  supportedProtocols: string[];
}

export interface GameStats {
  playerCount: number;
  gameId: string;
}

export const gameApi = {
  createGame: (data: GameCreateRequest) => 
    apiClient.post<GameResponse>('/games', data),

  getGameById: (gameId: string) => 
    apiClient.get<GameResponse>(`/games/${gameId}`),

  getAllGames: () => 
    apiClient.get<GameResponse[]>('/games'),
    
  getHotGames: () => 
    apiClient.get<GameResponse[]>('/games/hot'),
    
  getLatestGames: () => 
    apiClient.get<GameResponse[]>('/games/latest'),

  deleteGame: (gameId: string) => 
    apiClient.delete(`/games/${gameId}`),
  
  // WebSocket相关API
  getWebSocketInfo: () => 
    apiClient.get<WebSocketInfo>('/websocket/info'),
    
  getGameStats: (gameId: string) => 
    apiClient.get<GameStats>(`/websocket/game-stats/${gameId}`)
}