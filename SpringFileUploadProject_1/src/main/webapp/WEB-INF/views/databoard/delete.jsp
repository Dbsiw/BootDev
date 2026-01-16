<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<script>
const app=Vue.createApp({
	data(){
		return {
			pwd:'',
			no:0
		}
	},
	mounted(){
		this.no=NO
	},
	methods:{
		del(){
			if(this.pwd==='')
			{
				this.$refs.pwd.focus()
				return
			}
			axios.delete('/databoard/delete_ok/',{
				params:{
					no:this.no,
					pwd:this.pwd
				}
			}).then(response=>{
				if(response.data==='yes')
				{
					location.href="/databoard/list"
				}
				else
				{
					alert("비밀번호가 틀립니다!!")
					this.pwd=''
					this.$refs.pwd.focus()
				}
			})
		}
	}
})
</script>
</body>
</html>