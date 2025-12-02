<template>
  <div ref="containerRef" class="threejs-container"></div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import * as THREE from 'three'
import { OrbitControls } from 'three/examples/jsm/controls/OrbitControls'

// 定义组件props
interface Props {
  gameId?: string
  gameState?: any
}

const props = withDefaults(defineProps<Props>(), {
  gameId: '',
  gameState: () => ({})
})

// 定义组件引用
const containerRef = ref<HTMLDivElement | null>(null)

// Three.js相关变量
let scene: THREE.Scene
let camera: THREE.PerspectiveCamera
let renderer: THREE.WebGLRenderer
let controls: OrbitControls
let animationId: number

// 初始化Three.js场景
const initScene = () => {
  if (!containerRef.value) return

  // 创建场景
  scene = new THREE.Scene()
  scene.background = new THREE.Color(0x1a1a1a)

  // 创建相机
  camera = new THREE.PerspectiveCamera(
    75,
    containerRef.value.clientWidth / containerRef.value.clientHeight,
    0.1,
    1000
  )
  camera.position.set(0, 5, 10)

  // 创建渲染器
  renderer = new THREE.WebGLRenderer({ antialias: true })
  renderer.setSize(containerRef.value.clientWidth, containerRef.value.clientHeight)
  renderer.setPixelRatio(window.devicePixelRatio)
  containerRef.value.appendChild(renderer.domElement)

  // 添加光源
  const ambientLight = new THREE.AmbientLight(0xffffff, 0.6)
  scene.add(ambientLight)

  const directionalLight = new THREE.DirectionalLight(0xffffff, 0.8)
  directionalLight.position.set(10, 20, 15)
  scene.add(directionalLight)

  // 添加控制器
  controls = new OrbitControls(camera, renderer.domElement)
  controls.enableDamping = true
  controls.dampingFactor = 0.05

  // 根据游戏类型创建不同的可视化元素
  createGameVisualization()

  // 处理窗口大小变化
  window.addEventListener('resize', onWindowResize)
}

// 根据游戏类型创建可视化
const createGameVisualization = () => {
  switch (props.gameId) {
    case 'xiangqi':
      createXiangqiVisualization()
      break
    case 'sudoku':
      createSudokuVisualization()
      break
    case 'snake':
      createSnakeVisualization()
      break
    default:
      createDefaultVisualization()
  }
}

// 创建象棋游戏可视化
const createXiangqiVisualization = () => {
  // 创建棋盘
  const boardGeometry = new THREE.PlaneGeometry(8, 10)
  const boardMaterial = new THREE.MeshStandardMaterial({ 
    color: 0xf0d9b5,
    side: THREE.DoubleSide
  })
  const board = new THREE.Mesh(boardGeometry, boardMaterial)
  board.rotation.x = -Math.PI / 2
  scene.add(board)

  // 添加网格线
  const gridHelper = new THREE.GridHelper(10, 10, 0x000000, 0x000000)
  gridHelper.position.y = 0.01
  scene.add(gridHelper)

  // 添加一些示例棋子
  const pieceGeometry = new THREE.CylinderGeometry(0.3, 0.3, 0.2, 32)
  const redMaterial = new THREE.MeshStandardMaterial({ color: 0xff0000 })
  const blackMaterial = new THREE.MeshStandardMaterial({ color: 0x000000 })

  // 红方棋子
  const redPiece = new THREE.Mesh(pieceGeometry, redMaterial)
  redPiece.position.set(0, 0.11, 0)
  scene.add(redPiece)

  // 黑方棋子
  const blackPiece = new THREE.Mesh(pieceGeometry, blackMaterial)
  blackPiece.position.set(2, 0.11, 2)
  scene.add(blackPiece)
}

// 创建数独游戏可视化
const createSudokuVisualization = () => {
  // 创建9x9网格
  const gridSize = 9
  const cellSize = 1
  
  // 创建网格平面
  const gridGeometry = new THREE.PlaneGeometry(gridSize, gridSize)
  const gridMaterial = new THREE.MeshStandardMaterial({ 
    color: 0xffffff,
    side: THREE.DoubleSide
  })
  const gridPlane = new THREE.Mesh(gridGeometry, gridMaterial)
  gridPlane.rotation.x = -Math.PI / 2
  scene.add(gridPlane)

  // 添加网格线
  const group = new THREE.Group()
  
  // 绘制粗线（3x3区块边界）
  const thickLineMaterial = new THREE.LineBasicMaterial({ color: 0x000000, linewidth: 2 })
  for (let i = 0; i <= gridSize; i += 3) {
    // 垂直线
    const verticalLineGeometry = new THREE.BufferGeometry().setFromPoints([
      new THREE.Vector3(i - gridSize/2, 0.01, -gridSize/2),
      new THREE.Vector3(i - gridSize/2, 0.01, gridSize/2)
    ])
    const verticalLine = new THREE.Line(verticalLineGeometry, thickLineMaterial)
    group.add(verticalLine)
    
    // 水平线
    const horizontalLineGeometry = new THREE.BufferGeometry().setFromPoints([
      new THREE.Vector3(-gridSize/2, 0.01, i - gridSize/2),
      new THREE.Vector3(gridSize/2, 0.01, i - gridSize/2)
    ])
    const horizontalLine = new THREE.Line(horizontalLineGeometry, thickLineMaterial)
    group.add(horizontalLine)
  }
  
  // 绘制细线（单元格边界）
  const thinLineMaterial = new THREE.LineBasicMaterial({ color: 0x888888, linewidth: 1 })
  for (let i = 0; i <= gridSize; i++) {
    // 跳过已经绘制的粗线位置
    if (i % 3 === 0) continue
    
    // 垂直线
    const verticalLineGeometry = new THREE.BufferGeometry().setFromPoints([
      new THREE.Vector3(i - gridSize/2, 0.01, -gridSize/2),
      new THREE.Vector3(i - gridSize/2, 0.01, gridSize/2)
    ])
    const verticalLine = new THREE.Line(verticalLineGeometry, thinLineMaterial)
    group.add(verticalLine)
    
    // 水平线
    const horizontalLineGeometry = new THREE.BufferGeometry().setFromPoints([
      new THREE.Vector3(-gridSize/2, 0.01, i - gridSize/2),
      new THREE.Vector3(gridSize/2, 0.01, i - gridSize/2)
    ])
    const horizontalLine = new THREE.Line(horizontalLineGeometry, thinLineMaterial)
    group.add(horizontalLine)
  }
  
  scene.add(group)
  
  // 添加一些示例数字
  addSudokuNumbers()
}

// 添加数独数字
const addSudokuNumbers = () => {
  // 这里只是示例，实际应该根据gameState来显示数字
  const numbers = [
    { value: '5', row: 0, col: 0 },
    { value: '3', row: 0, col: 2 },
    { value: '7', row: 1, col: 1 },
    { value: '6', row: 2, col: 0 },
    { value: '1', row: 2, col: 2 }
  ]
  
  numbers.forEach(num => {
    const canvas = document.createElement('canvas')
    canvas.width = 128
    canvas.height = 128
    const ctx = canvas.getContext('2d')
    if (ctx) {
      ctx.fillStyle = '#000000'
      ctx.font = 'bold 96px Arial'
      ctx.textAlign = 'center'
      ctx.textBaseline = 'middle'
      ctx.fillText(num.value, 64, 64)
      
      const texture = new THREE.CanvasTexture(canvas)
      const material = new THREE.SpriteMaterial({ map: texture })
      const sprite = new THREE.Sprite(material)
      sprite.scale.set(0.8, 0.8, 1)
      sprite.position.set(
        num.col - 4,
        0.02,
        4 - num.row
      )
      scene.add(sprite)
    }
  })
}

// 创建贪吃蛇游戏可视化
const createSnakeVisualization = () => {
  // 创建游戏区域平面
  const groundGeometry = new THREE.PlaneGeometry(20, 20)
  const groundMaterial = new THREE.MeshStandardMaterial({ 
    color: 0x228B22,
    side: THREE.DoubleSide
  })
  const ground = new THREE.Mesh(groundGeometry, groundMaterial)
  ground.rotation.x = -Math.PI / 2
  scene.add(ground)

  // 添加网格线
  const gridHelper = new THREE.GridHelper(20, 20, 0x006400, 0x006400)
  gridHelper.position.y = 0.01
  scene.add(gridHelper)

  // 创建蛇身
  const snakeSegments = []
  const segmentGeometry = new THREE.BoxGeometry(0.9, 0.9, 0.9)
  const segmentMaterial = new THREE.MeshStandardMaterial({ color: 0x32CD32 })
  
  // 蛇头
  const headSegment = new THREE.Mesh(segmentGeometry, segmentMaterial)
  headSegment.position.set(0, 0.5, 0)
  scene.add(headSegment)
  snakeSegments.push(headSegment)
  
  // 蛇身
  for (let i = 1; i < 4; i++) {
    const segment = new THREE.Mesh(segmentGeometry, segmentMaterial)
    segment.position.set(i, 0.5, 0)
    scene.add(segment)
    snakeSegments.push(segment)
  }

  // 创建食物
  const foodGeometry = new THREE.SphereGeometry(0.5, 32, 32)
  const foodMaterial = new THREE.MeshStandardMaterial({ color: 0xFF0000 })
  const food = new THREE.Mesh(foodGeometry, foodMaterial)
  food.position.set(5, 0.5, 3)
  scene.add(food)
}

// 创建默认可视化
const createDefaultVisualization = () => {
  // 创建一个简单的立方体作为默认可视化
  const geometry = new THREE.BoxGeometry()
  const material = new THREE.MeshStandardMaterial({ color: 0x00ff00 })
  const cube = new THREE.Mesh(geometry, material)
  scene.add(cube)
}

// 窗口大小变化处理
const onWindowResize = () => {
  if (!containerRef.value || !camera || !renderer) return
  
  camera.aspect = containerRef.value.clientWidth / containerRef.value.clientHeight
  camera.updateProjectionMatrix()
  renderer.setSize(containerRef.value.clientWidth, containerRef.value.clientHeight)
}

// 动画循环
const animate = () => {
  animationId = requestAnimationFrame(animate)
  
  // 更新控制器
  if (controls) {
    controls.update()
  }
  
  // 渲染场景
  if (renderer && scene && camera) {
    renderer.render(scene, camera)
  }
}

// 组件挂载时初始化
onMounted(() => {
  initScene()
  animate()
})

// 组件卸载时清理
onUnmounted(() => {
  if (animationId) {
    cancelAnimationFrame(animationId)
  }
  
  if (renderer && containerRef.value) {
    containerRef.value.removeChild(renderer.domElement)
  }
  
  window.removeEventListener('resize', onWindowResize)
})
</script>

<style scoped>
.threejs-container {
  width: 100%;
  height: 100%;
  min-height: 400px;
}
</style>