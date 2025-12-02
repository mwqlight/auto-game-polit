import { ref, Ref, onUnmounted } from 'vue';
import { GameWebSocketClient } from '@/utils/websocket-client';
import { WebSocketMessage, GameMoveMessage } from '@/types/websocket';

// 创建WebSocket客户端实例
const websocketClient = new GameWebSocketClient({
  endpoint: '/ws/game',
  reconnectInterval: 3000,
  maxRetries: 5
});

// 响应式状态
const isConnected = ref(false);
const gameMessages: Ref<WebSocketMessage[]> = ref([]);

// 初始化WebSocket连接
export function useWebSocket() {
  // 连接WebSocket
  const connect = () => {
    websocketClient.connect();
    isConnected.value = true;
  };

  // 断开WebSocket连接
  const disconnect = () => {
    websocketClient.disconnect();
    isConnected.value = false;
  };

  // 发送游戏移动消息
  const sendGameMove = (move: GameMoveMessage) => {
    const message: WebSocketMessage<GameMoveMessage> = {
      type: 'GAME_MOVE',
      gameId: move.gameId,
      playerId: move.playerId,
      payload: move,
      timestamp: Date.now()
    };
    
    websocketClient.sendMessage(message);
  };

  // 发送加入游戏消息
  const joinGame = (gameId: string, playerId: string) => {
    const message: WebSocketMessage = {
      type: 'JOIN_GAME',
      gameId: gameId,
      playerId: playerId,
      payload: { action: 'join' },
      timestamp: Date.now()
    };
    
    websocketClient.sendMessage(message);
  };

  // 发送聊天消息
  const sendChatMessage = (gameId: string, playerId: string, content: string) => {
    const message: WebSocketMessage = {
      type: 'CHAT_MESSAGE',
      gameId: gameId,
      playerId: playerId,
      payload: { content },
      timestamp: Date.now()
    };
    
    websocketClient.sendMessage(message);
  };

  // 订阅消息
  const subscribeToMessages = (handler: (message: WebSocketMessage) => void) => {
    websocketClient.subscribe(handler);
  };

  // 取消订阅消息
  const unsubscribeFromMessages = (handler: (message: WebSocketMessage) => void) => {
    websocketClient.unsubscribe(handler);
  };

  // 组件卸载时断开连接
  onUnmounted(() => {
    disconnect();
  });

  return {
    isConnected,
    gameMessages,
    connect,
    disconnect,
    sendGameMove,
    joinGame,
    sendChatMessage,
    subscribeToMessages,
    unsubscribeFromMessages
  };
}