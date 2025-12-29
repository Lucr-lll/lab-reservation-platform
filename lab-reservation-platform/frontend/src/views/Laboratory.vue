<template>
  <div class="laboratory">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>实验室列表</span>
          <el-button type="primary" @click="showReservationDialog = true">
            新建预约
          </el-button>
        </div>
      </template>
      
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="实验室名称/编号/位置" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
      
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="labName" label="实验室名称" width="200" />
        <el-table-column prop="labCode" label="实验室编号" width="150" />
        <el-table-column prop="location" label="位置" width="200" />
        <el-table-column prop="capacity" label="容量" width="100" />
        <el-table-column prop="openTime" label="开放时间" width="180">
          <template #default="{ row }">
            {{ row.openTime }} - {{ row.closeTime }}
          </template>
        </el-table-column>
        <el-table-column prop="description" label="描述" show-overflow-tooltip />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="viewLab(row)">查看详情</el-button>
            <el-button type="success" size="small" @click="reserveLab(row)">预约</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.current"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="loadData"
          @current-change="loadData"
        />
      </div>
    </el-card>
    
    <!-- 预约对话框 -->
    <el-dialog v-model="showReservationDialog" title="新建预约" width="600px">
      <el-form :model="reservationForm" :rules="reservationRules" ref="reservationFormRef" label-width="100px">
        <el-form-item label="实验室" prop="labId">
          <el-select v-model="reservationForm.labId" placeholder="请选择实验室" @change="loadEquipment">
            <el-option
              v-for="lab in laboratoryList"
              :key="lab.id"
              :label="lab.labName"
              :value="lab.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="设备" prop="equipmentIds">
          <el-select v-model="reservationForm.equipmentIds" multiple placeholder="请选择设备（可选）">
            <el-option
              v-for="eq in equipmentList"
              :key="eq.id"
              :label="eq.equipmentName"
              :value="eq.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="预约日期" prop="reservationDate">
          <el-date-picker
            v-model="reservationForm.reservationDate"
            type="date"
            placeholder="选择日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="开始时间" prop="startTime">
          <el-time-picker
            v-model="reservationForm.startTime"
            format="HH:mm"
            value-format="HH:mm"
            placeholder="选择开始时间"
          />
        </el-form-item>
        <el-form-item label="结束时间" prop="endTime">
          <el-time-picker
            v-model="reservationForm.endTime"
            format="HH:mm"
            value-format="HH:mm"
            placeholder="选择结束时间"
          />
        </el-form-item>
        <el-form-item label="用途说明" prop="purpose">
          <el-input v-model="reservationForm.purpose" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showReservationDialog = false">取消</el-button>
        <el-button type="primary" @click="submitReservation" :loading="submitting">提交</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import api from '../utils/api'

const loading = ref(false)
const submitting = ref(false)
const tableData = ref([])
const laboratoryList = ref([])
const equipmentList = ref([])
const showReservationDialog = ref(false)
const reservationFormRef = ref(null)

const searchForm = reactive({
  keyword: ''
})

const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

const reservationForm = reactive({
  labId: null,
  equipmentIds: [],
  reservationDate: '',
  startTime: '',
  endTime: '',
  purpose: ''
})

const reservationRules = {
  labId: [{ required: true, message: '请选择实验室', trigger: 'change' }],
  reservationDate: [{ required: true, message: '请选择预约日期', trigger: 'change' }],
  startTime: [{ required: true, message: '请选择开始时间', trigger: 'change' }],
  endTime: [{ required: true, message: '请选择结束时间', trigger: 'change' }]
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await api.get('/laboratory/list', {
      params: {
        current: pagination.current,
        size: pagination.size,
        keyword: searchForm.keyword
      }
    })
    if (res.code === 200) {
      tableData.value = res.data.records || []
      pagination.total = res.data.total || 0
      laboratoryList.value = res.data.records || []
    }
  } catch (error) {
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

const resetSearch = () => {
  searchForm.keyword = ''
  pagination.current = 1
  loadData()
}

const viewLab = (row) => {
  ElMessage.info(`实验室：${row.labName}`)
}

const reserveLab = (row) => {
  reservationForm.labId = row.id
  loadEquipment()
  showReservationDialog.value = true
}

const loadEquipment = async () => {
  if (!reservationForm.labId) return
  try {
    const res = await api.get('/equipment/list', {
      params: { labId: reservationForm.labId }
    })
    if (res.code === 200) {
      equipmentList.value = res.data || []
    }
  } catch (error) {
    console.error(error)
  }
}

const submitReservation = async () => {
  try {
    await reservationFormRef.value.validate()
    submitting.value = true
    
    const params = {
      ...reservationForm,
      reservationDate: reservationForm.reservationDate
    }
    
    const res = await api.post('/reservation/create', params)
    if (res.code === 200) {
      ElMessage.success('预约申请已提交，等待审核')
      showReservationDialog.value = false
      resetForm()
    }
  } catch (error) {
    ElMessage.error(error.message || '提交失败')
  } finally {
    submitting.value = false
  }
}

const resetForm = () => {
  reservationForm.labId = null
  reservationForm.equipmentIds = []
  reservationForm.reservationDate = ''
  reservationForm.startTime = ''
  reservationForm.endTime = ''
  reservationForm.purpose = ''
  equipmentList.value = []
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.laboratory {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>

