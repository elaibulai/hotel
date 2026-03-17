import { useUserStore } from '@/stores'
import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      redirect:'/home',
      // route level code-splitting
      // this generates a separate chunk (About.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      component: () => import('../views/Home/index.vue'),
      children: [
        {path:'/home',component: () => import('../views/Home/home.vue')},
        {path:'/hotel',component: () => import('../views/Home/hotel.vue')},
        {path:'/roomDetail',component: () => import('../views/Home/roomDetail.vue')},
        {path: '/person', component: () => import('../views/Home/person.vue') },
        {path: '/detail',component: () => import('../views/Detail/index.vue')},
        {path: '/order',component: () => import('../views/Home/order.vue')},
        {path: '/pay',component: () => import('../views/Home/pay.vue')},
        {path: '/comment',component: () => import('../views/Home/comment.vue')},
      ]
    },{
      path: '/login',
      name: 'login',
      component: () => import('../views/Login/index.vue'),
    },{
      path: '/regist',
      name: 'regist',
      component: () => import('../views/Regist/index.vue'),
    }, {
      path: '/layout',
      redirect:'/layout/sysUser',
      component: () => import('../views/Layout/index.vue'),
      children: [
        {
          path: '/layout/sysUser',
          name: 'sysUser',
          component: () => import('../views/Layout/sysUser.vue'),
        },
        {
          path: '/layout/floor',
          name: 'floor',
          component: () => import('../views/Layout/floor.vue'),
        },
        {
          path: '/layout/res',
          name: 'res',
          component: () => import('../views/Layout/res.vue'),
        },
        {
          path: '/layout/comment',
          name: 'comment',
          component: () => import('../views/Layout/comment.vue'),
        },
        {
          path: '/layout/room',
          name: 'room',
          component: () => import('../views/Layout/room.vue'),
        },
        {
          path: '/layout/type',
          name: 'type',
          component: () => import('../views/Layout/type.vue'),
        },
      ]
    },
  ],
})
const list=['/login','/regist']
router.beforeEach((to, from, next) => {
  const userStore=useUserStore()
  const token = userStore.userInfo.token
  if (list.includes(to.path)) {
    next()
  }
  if (token) {
    next()

  } else {
    next('/login')

  }
})
export default router
