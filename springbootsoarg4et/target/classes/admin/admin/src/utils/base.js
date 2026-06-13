const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootsoarg4et/",
            name: "springbootsoarg4et",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootsoarg4et/front/h5/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于微信小程序的校园互助平台设计与实现"
        } 
    }
}
export default base
