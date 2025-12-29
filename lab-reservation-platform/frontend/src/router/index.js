import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '../stores/user'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: () => import('../layouts/MainLayout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('../views/Dashboard.vue'),
        meta: { title: '首页', requiresAuth: true }
      },
      {
        path: 'laboratory',
        name: 'Laboratory',
        component: () => import('../views/Laboratory.vue'),
        meta: { title: '实验室列表', requiresAuth: true }
      },
      {
        path: 'reservation',
        name: 'Reservation',
        component: () => import('../views/Reservation.vue'),
        meta: { title: '我的预约', requiresAuth: true }
      },
      {
        path: 'notification',
        name: 'Notification',
        component: () => import('../views/Notification.vue'),
        meta: { title: '通知中心', requiresAuth: true }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  if (to.meta.requiresAuth && !userStore.token) {
    next('/login')
  } else {
    next()
  }
})

export default router

