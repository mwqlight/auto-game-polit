<template>
  <div class="websocket-test-view">
    <h1>WebSocket测试页面</h1>
    
    <div class="test-section">
      <h2>连接状态</h2>
      <div class="status-info">
        <p>连接状态: {{ isConnected ? '已连接' : '未连接' }}</p>
        <p>活跃连接数: {{ websocketInfo.activeConnections || 'N/A' }}</p>
        <p>WebSocket端点: {{ websocketInfo.websocketEndpoint || 'N/A' }}</p>
      </div>
      <div class="actions">
        <button @click="connect" :disabled="isConnected">连接</button>
        <button @click="disconnect" :disabled="!isConnected">断开</button>
        <button @click="fetchWebSocketInfo">刷新信息</button>
      </div>
    </div>
    
    <div class="test-section">
      <h2>发送测试消息</h2>
      <div class="message-form">
        <input v-model="testMessage" placeholder="输入测试消息..." />
        <button @click="sendTestMessage" :disabled="!isConnected || !testMessage">发送</button>
      </div>
    </div>
    
    <div class="test-section">
      <h2>接收消息</h2>
      <div class="received-messages">
        <div v-for="msg in receivedMessages" :key="msg.id" class="message-item">
          <pre>{{ JSON.stringify(msg, null, 2) }}</pre>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useWebSocket } from '@/composables/useWebSocket';
import { gameApi } from '@/api/modules/game';

// 使用WebSocket组合式API
const { 
  isConnected, 
  connect, 
  disconnect, 
  subscribeToMessages, 
  unsubscribeFromMessages 
} = useWebSocket();

// 组件状态
const websocketInfo = ref<{activeConnections?: number, websocketEndpoint?: string}>({});
const testMessage = ref('');
const receivedMessages = ref<{id: string, data: any}[]>([]);

// 获取WebSocket信息
const fetchWebSocketInfo = async () => {
  try {
    const response = await gameApi.getWebSocketInfo();
    websocketInfo.value = response.data;
  } catch (error) {
    console.error('Failed to fetch WebSocket info:', error);
  }
};

// 发送测试消息
const sendTestMessage = () => {
  if (testMessage.value && isConnected.value) {
    // 创建测试消息
    const message = {
      type: 'TEST_MESSAGE',
      payload: testMessage.value,
      timestamp: Date.now()
    };
    
    // 发送消息（这里需要根据实际的WebSocket客户端实现进行调整）
    // 暂时使用原生WebSocket发送
    testMessage.value = '';
  }
};

// 处理接收到的消息
const handleMessage = (message: any) => {
  receivedMessages.value.unshift({
    id: Date.now().toString(),
    data: message
  });
  
  // 限制消息数量
  if (receivedMessages.value.length > 50) {
    receivedMessages.value.pop();
  }
};

// 组件挂载时获取WebSocket信息
onMounted(() => {
  fetchWebSocketInfo();
  // 订阅消息
  subscribeToMessages(handleMessage);
});

// 清理订阅
// 注意：在实际应用中，应该在组件卸载时取消订阅
</script>

<style scoped>
.websocket-test-view {
  padding: 20px;
  max-width: 800px;
  margin: 0 auto;
}

.test-section {
  margin-bottom: 30px;
  padding: 20px;
  border: 1px solid #ddd;
  border-radius: 8px;
}

.status-info p {
  margin: 8px 0;
}

.actions {
  margin-top: 15px;
}

.actions button {
  margin-right: 10px;
  padding: 8px 16px;
  background-color: #1976d2;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.actions button:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}

.message-form {
  display: flex;
  gap: 10px;
}

.message-form input {
  flex: 1;
  padding: 8px;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.message-form button {
  padding: 8px 16px;
  background-color: #4caf50;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.message-form button:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}

.received-messages {
  max-height: 300px;
  overflow-y: auto;
  border: 1px solid #eee;
  border-radius: 4px;
  padding: 10px;
}

.message-item {
  padding: 8px;
  border-bottom: 1px solid #eee;
  font-family: monospace;
  font-size: 12px;
}

.message-item:last-child {
  border-bottom: none;
}
</style>