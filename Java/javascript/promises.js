let p= new Promise((resolve, reject) => {
    setTimeout(()=>
    {
        console.log("hello")
    },6000)
    reject(new Error("i am a error")
    )
})
p.then( function(value){
console.log("true")
})
console.log(p)
let p1= new Promise((resolve, reject) => {
    setTimeout(()=>
    {
        console.log("hello")
        resolve(true)
    },6000)
})
p1.then( function(value){
console.log("true")
})
p.catch((error)=>{
    console.log("there is a error")

})
console.log(p1)