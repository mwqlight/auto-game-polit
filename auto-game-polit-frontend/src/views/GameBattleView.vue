<template>
  <div class="game-battle-view">
    <div class="battle-header">
      <h1>实时游戏对战</h1>
      <div class="connection-status">
        <span :class="['status-indicator', { connected: isConnected }]"></span>
        <span>{{ isConnected ? '已连接' : '未连接' }}</span>
      </div>
    </div>

    <div class="battle-content">
      <div class="game-board">
        <!-- 这里将是游戏棋盘，根据具体游戏类型渲染 -->
        <div class="placeholder-board">
          <p>游戏棋盘区域</p>
          <p>WebSocket连接状态: {{ isConnected ? '已连接' : '未连接' }}</p>
        </div>
      </div>

      <div class="battle-sidebar">
        <div class="player-info">
          <h3>玩家信息</h3>
          <div class="players-list">
            <div v-for="player in players" :key="player.id" class="player-item">
              <span class="player-name">{{ player.name }}</span>
              <span class="player-status">{{ player.status }}</span>
            </div>
          </div>
        </div>

        <div class="chat-section">
          <h3>游戏聊天</h3>
          <div class="chat-messages">
            <div v-for="msg in chatMessages" :key="msg.id" class="chat-message">
              <span class="sender">{{ msg.sender }}:</span>
              <span class="content">{{ msg.content }}</span>
            </div>
          </div>
          <div class="chat-input">
            <input 
              v-model="newMessage" 
              @keyup.enter="sendChatMessage" 
              placeholder="输入聊天消息..."
              :disabled="!isConnected"
            />
            <button @click="sendChatMessage" :disabled="!isConnected || !newMessage">发送</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue';
import { useWebSocket } from '@/composables/useWebSocket';
import { useRoute } from 'vue-router';

// 使用WebSocket组合式API
const { 
  isConnected, 
  connect, 
  disconnect, 
  joinGame, 
  sendChatMessage: sendWsChatMessage 
} = useWebSocket();

// 路由参数
const route = useRoute();
const gameId = route.params.id as string;

// 组件状态
const players = ref([
  { id: 'player1', name: '玩家1', status: '在线' },
  { id: 'player2', name: '玩家2', status: '在线' }
]);

const chatMessages = ref<{id: string, sender: string, content: string}[]>([]);
const newMessage = ref('');

// 发送聊天消息
const sendChatMessage = () => {
  if (newMessage.value.trim() && isConnected.value) {
    sendWsChatMessage(gameId, 'player1', newMessage.value);
    // 添加到本地显示
    chatMessages.value.push({
      id: Date.now().toString(),
      sender: '我',
      content: newMessage.value
    });
    newMessage.value = '';
  }
};

// 处理接收到的WebSocket消息
const handleMessage = (message: any) => {
  console.log('Received WebSocket message:', message);
  
  switch (message.type) {
    case 'CHAT_MESSAGE':
      chatMessages.value.push({
        id: Date.now().toString(),
        sender: message.playerId || '系统',
        content: message.payload?.content || message.payload
      });
      break;
    case 'PLAYER_JOINED':
      // 处理玩家加入
      console.log('Player joined:', message);
      break;
    case 'GAME_MOVE':
      // 处理游戏移动
      console.log('Game move:', message);
      break;
    default:
      console.log('Unknown message type:', message.type);
  }
};

// 组件挂载时连接WebSocket
onMounted(() => {
  connect();
  // 订阅消息
  useWebSocket().subscribeToMessages(handleMessage);
  
  // 加入游戏
  if (gameId) {
    joinGame(gameId, 'player1');
  }
});

// 组件卸载时清理
onUnmounted(() => {
  disconnect();
  useWebSocket().unsubscribeFromMessages(handleMessage);
});
</script>

<style scoped>
.game-battle-view {
  padding: 20px;
  height: calc(100vh - 80px);
  display: flex;
  flex-direction: column;
}

.battle-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.connection-status {
  display: flex;
  align-items: center;
  gap: 8px;
}

.status-indicator {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background-color: #ccc;
}

.status-indicator.connected {
  background-color: #4caf50;
}

.battle-content {
  flex: 1;
  display: flex;
  gap: 20px;
}

.game-board {
  flex: 3;
  background-color: #f5f5f5;
  border-radius: 8px;
  padding: 20px;
}

.placeholder-board {
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  color: #666;
}

.battle-sidebar {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.player-info, .chat-section {
  background-color: white;
  border-radius: 8px;
  padding: 16px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.players-list {
  margin-top: 12px;
}

.player-item {
  display: flex;
  justify-content: space-between;
  padding: 8px 0;
  border-bottom: 1px solid #eee;
}

.player-item:last-child {
  border-bottom: none;
}

.chat-messages {
  height: 200px;
  overflow-y: auto;
  margin: 12px 0;
  padding: 8px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.chat-message {
  margin-bottom: 8px;
  font-size: 14px;
}

.sender {
  font-weight: bold;
  margin-right: 8px;
}

.chat-input {
  display: flex;
  gap: 8px;
}

.chat-input input {
  flex: 1;
  padding: 8px;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.chat-input button {
  padding: 8px 16px;
  background-color: #1976d2;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.chat-input button:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}
</style>