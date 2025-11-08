<template>
    <div>
  
      <el-container>
        <el-header>
            <div 
            class="animated-emoji"
            @mouseover="hover = true"
            @mouseleave="hover = false"
            >
                {{ hover ? '✍️' : '📝' }}
            </div>
        </el-header>
        <el-main>
          <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px" class="demo-ruleForm">
            <el-form-item label="Username" prop="username">
              <el-input v-model="ruleForm.username"></el-input>
            </el-form-item>
            <el-form-item v-if="isRegister" label="Email" prop="email">
              <el-input v-model="ruleForm.email"></el-input>
            </el-form-item>
            <el-form-item label="Password" prop="password">
              <el-input type="password" v-model="ruleForm.password"></el-input>
            </el-form-item>
  
            <el-form-item>
              <el-button type="primary" @click="submitForm('ruleForm')">{{ isRegister ? 'Register' : 'Login' }}</el-button>
              <el-button @click="resetForm('ruleForm')">Reset</el-button>
              <el-button type="text" @click="toggleMode">{{ isRegister ? 'Already have an account? Login' : 'No account? Register' }}</el-button>
            </el-form-item>
          </el-form>
  
        </el-main>
      </el-container>
  
    </div>
  </template>
  
  <script>
    export default {
      name: "Login",
      data() {
        return {
            hover: false,
            ruleForm: {
                username: '',
                email: '',
                password: ''
            },
            rules: {
            username: [
                { required: true, message: 'Please enter username', trigger: 'blur' },
                { min: 3, max: 15, message: '3-15 characters', trigger: 'blur' }
            ],
            email: [
                { required: true, message: 'Please enter email', trigger: 'blur' },
                { type: 'email', message: 'Invalid email', trigger: ['blur', 'change'] }
            ],
            password: [
                { required: true, message: 'Please enter password', trigger: 'change' }
            ]
            },
            isRegister: false
        };
      },
      methods: {
        toggleMode(){
          this.isRegister = !this.isRegister
        },
        submitForm(formName) {
          this.$refs[formName].validate((valid) => {
            if (valid) {
              // Store current address as _this
              // console.log('ruleform: ',this.ruleForm);
              const _this = this
              // Get axios address as this
              const action = this.isRegister ? '/register' : '/login'
              const payload = this.isRegister ? {
                username: this.ruleForm.username,
                email: this.ruleForm.email,
                password: this.ruleForm.password
              } : {
                username: this.ruleForm.username,
                password: this.ruleForm.password
              }
              this.$axios.post(action, payload).then(res => {// login or register
  
                console.log("resource: ",res.data)
                console.log("resource header: ",res.headers)
                if (_this.isRegister) {
                  // After register, auto-login
                  _this.$axios.post('/login', {
                    username: _this.ruleForm.username,
                    password: _this.ruleForm.password
                  }).then(loginRes => {
                    const jwt = loginRes.headers['authorization']
                    const userInfo = loginRes.data.data
                    _this.$store.commit("SET_TOKEN", jwt)
                    _this.$store.commit("SET_USERINFO", userInfo)
                    _this.$router.push("/blogs")
                  })
                } else {
                  const jwt = res.headers['authorization']
                  const userInfo = res.data.data
                  _this.$store.commit("SET_TOKEN", jwt)
                  _this.$store.commit("SET_USERINFO", userInfo)
                  _this.$router.push("/blogs")// Switch page to /blogs
                }
              })
  
            } else {
              console.log('error submit!!');
              return false;
            }
          });
        },
        resetForm(formName) {
          this.$refs[formName].resetFields();
        }
      }
    }
  </script>
  
  <style scoped>
    .el-header, .el-footer {
      background-color: #B3C0D1;
      color: #333;
      text-align: center;
      line-height: 60px;
    }
  
    .el-aside {
      background-color: #D3DCE6;
      color: #333;
      text-align: center;
      line-height: 200px;
    }
  
    .el-main {
      color: #333;
      text-align: center;
      line-height: 160px;
    }
  
    body > .el-container {
      margin-bottom: 40px;
    }
  
    .el-container:nth-child(5) .el-aside,
    .el-container:nth-child(6) .el-aside {
      line-height: 260px;
    }
  
    .el-container:nth-child(7) .el-aside {
      line-height: 320px;
    }
  
    .animated-emoji {
    font-size: 28px;
    transition: transform 0.3s;
    cursor: pointer;
    }
    .animated-emoji:hover {
    transform: scale(1.2);
    }
  
    .demo-ruleForm {
      max-width: 500px;
      margin: 0 auto;
    }
  
  </style>