import { WebSocketMessage, WebSocketConfig } from '@/types/websocket';

export class GameWebSocketClient {
  private websocket: WebSocket | null = null;
  private config: WebSocketConfig;
  private messageHandlers: Array<(message: WebSocketMessage) => void> = [];
  private reconnectAttempts: number = 0;
  private isConnected: boolean = false;

  constructor(config: WebSocketConfig) {
    this.config = {
      reconnectInterval: 3000,
      maxRetries: 5,
      ...config
    };
  }

  connect(): void {
    if (this.isConnected) return;

    const protocol = window.location.protocol === 'https:' ? 'wss://' : 'ws://';
    const host = window.location.host;
    const url = `${protocol}${host}${this.config.endpoint}`;

    try {
      this.websocket = new WebSocket(url);

      this.websocket.onopen = () => {
        console.log('WebSocket connected to', url);
        this.isConnected = true;
        this.reconnectAttempts = 0;
      };

      this.websocket.onmessage = (event) => {
        try {
          const message: WebSocketMessage = JSON.parse(event.data);
          this.handleMessage(message);
        } catch (error) {
          console.error('Error parsing WebSocket message:', event.data, error);
        }
      };

      this.websocket.onclose = () => {
        console.log('WebSocket disconnected');
        this.isConnected = false;
        
        // 尝试重连
        if (this.reconnectAttempts < (this.config.maxRetries || 5)) {
          this.reconnectAttempts++;
          setTimeout(() => {
            console.log(`Attempting to reconnect (${this.reconnectAttempts}/${this.config.maxRetries || 5})`);
            this.connect();
          }, this.config.reconnectInterval || 3000);
        }
      };

      this.websocket.onerror = (error) => {
        console.error('WebSocket error:', error);
      };
    } catch (error) {
      console.error('Failed to establish WebSocket connection:', error);
    }
  }

  disconnect(): void {
    if (this.websocket) {
      this.websocket.close();
      this.websocket = null;
      this.isConnected = false;
    }
  }

  sendMessage(message: WebSocketMessage): void {
    if (!this.websocket || this.websocket.readyState !== WebSocket.OPEN) {
      console.warn('WebSocket is not connected. Message not sent:', message);
      return;
    }

    try {
      this.websocket.send(JSON.stringify(message));
    } catch (error) {
      console.error('Error sending WebSocket message:', message, error);
    }
  }

  subscribe(handler: (message: WebSocketMessage) => void): void {
    this.messageHandlers.push(handler);
  }

  unsubscribe(handler: (message: WebSocketMessage) => void): void {
    const index = this.messageHandlers.indexOf(handler);
    if (index > -1) {
      this.messageHandlers.splice(index, 1);
    }
  }

  private handleMessage(message: WebSocketMessage): void {
    // 调用所有订阅的处理程序
    this.messageHandlers.forEach(handler => {
      try {
        handler(message);
      } catch (error) {
        console.error('Error in WebSocket message handler:', error);
      }
    });
  }

  isConnectedState(): boolean {
    return this.isConnected;
  }
}