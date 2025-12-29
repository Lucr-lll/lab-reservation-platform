<template>
  <div class="dashboard">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-item">
            <div class="stat-value">{{ stats.totalLabs }}</div>
            <div class="stat-label">实验室总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-item">
            <div class="stat-value">{{ stats.myReservations }}</div>
            <div class="stat-label">我的预约</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-item">
            <div class="stat-value">{{ stats.pendingReservations }}</div>
            <div class="stat-label">待审核</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-item">
            <div class="stat-value">{{ stats.unreadNotifications }}</div>
            <div class="stat-label">未读通知</div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-card style="margin-top: 20px">
      <template #header>
        <div class="card-header">
          <span>欢迎使用实验室智能预约平台</span>
        </div>
      </template>
      <div class="welcome-content">
        <p>您可以在这里：</p>
        <ul>
          <li>浏览和查询实验室信息</li>
          <li>预约实验室和设备</li>
          <li>查看预约状态和通知</li>
          <li>管理个人预约记录</li>
        </ul>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../utils/api'

const stats = ref({
  totalLabs: 0,
  myReservations: 0,
  pendingReservations: 0,
  unreadNotifications: 0
})

onMounted(async () => {
  // 加载统计数据
  try {
    const res = await api.get('/laboratory/list?size=1')
    if (res.code === 200) {
      stats.value.totalLabs = res.data.total || 0
    }
  } catch (error) {
    console.error(error)
  }
})
</script>

<style scoped>
.dashboard {
  padding: 20px;
}

.stat-card {
  text-align: center;
}

.stat-item {
  padding: 20px;
}

.stat-value {
  font-size: 36px;
  font-weight: bold;
  color: #409eff;
  margin-bottom: 10px;
}

.stat-label {
  font-size: 14px;
  color: #666;
}

.welcome-content {
  padding: 20px;
}

.welcome-content ul {
  margin-top: 10px;
  padding-left: 20px;
}

.welcome-content li {
  margin-bottom: 8px;
}
</style>

