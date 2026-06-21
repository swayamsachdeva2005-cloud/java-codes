let p=new Promise((resolve, reject) => {
  setTimeout(function() {
    resolve(1)
  },1000)
})
let p1=new Promise((resolve, reject) => {
    setTimeout(function()
{
    resolve(2)
},2000)
})
let p2=new Promise((resolve, reject) => {
    setTimeout(function(){
    resolve(3)
},3000)
})
// p.then(function(value)
// {
//     console.log(value)
// })
// p1.then(function(value)
// {
//     console.log(value)
// })
// p2.then(function(value)
// {
//     console.log(value)
// })
let p3=Promise.all([p,p1,p2])
p3.then(function(value)
{
    console.log(value)
})