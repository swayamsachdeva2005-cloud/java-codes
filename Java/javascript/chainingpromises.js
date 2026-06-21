let p=new Promise((resolve, reject) => {
    setTimeout(function()
{
    console.log("p works properly")

},4000)
resolve(34)
})
p.then(function(value)
{
    console.log(value)
    let  p1=new Promise((resolve, reject) => {
        setTimeout(function()
    {
       resolve(Promise)
    },4000)})
    return p1
}).then(function(value){
    console.log("code is running successfully")
    return 2
})
