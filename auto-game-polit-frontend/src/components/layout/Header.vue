<template>
  <header class="header">
    <div class="logo">
      <h1>GamePolit</h1>
    </div>
    <nav class="nav">
      <router-link to="/">首页</router-link>
      <router-link to="/games">游戏大厅</router-link>
      <router-link to="/create">创建游戏</router-link>
      <router-link to="/3d">3D可视化</router-link>
      <router-link to="/websocket-test">WebSocket测试</router-link>
    </nav>
  </header>
</template>

<script setup lang="ts">
</script>

<style scoped>
.header {
  background-color: #42b883;
  color: white;
  padding: 1rem 2rem;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 4px rgba(0,0,0,.1);
}

.logo h1 {
  margin: 0;
  font-size: 1.5rem;
}

.nav a {
  color: white;
  text-decoration: none;
  margin-left: 1rem;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  transition: background-color 0.3s;
}

.nav a:hover {
  background-color: rgba(255,255,255,0.2);
}

.nav a.router-link-exact-active {
  background-color: rgba(255,255,255,0.3);
}
</style>