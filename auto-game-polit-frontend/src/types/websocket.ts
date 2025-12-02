export interface WebSocketMessage<T = any> {
  type: string;
  gameId?: string;
  playerId?: string;
  payload: T;
  timestamp: number;
}

export interface GameMoveMessage {
  gameId: string;
  playerId: string;
  moveType: string;
  moveData: any;
  timestamp: number;
}

export interface WebSocketConfig {
  endpoint: string;
  reconnectInterval?: number;
  maxRetries?: number;
}

export interface GameWebSocketClient {
  connect(): void;
  disconnect(): void;
  sendMessage(message: WebSocketMessage): void;
  subscribe(handler: (message: WebSocketMessage) => void): void;
  unsubscribe(handler: (message: WebSocketMessage) => void): void;
}