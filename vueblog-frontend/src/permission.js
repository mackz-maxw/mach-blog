import router from "./router";


router.beforeEach((to, from, next) => {

  if (to.matched.some(record => record.meta.requireAuth)) { // if the router should auth

    const token = localStorage.getItem("token")
    console.log("------------" + token)

    if (token) { // if token exist
      if (to.path === '/login') {

      } else {
        next()
      }
    } else {
      next({
        path: '/login'
      })
    }
  } else {
    next()
  }
})