let a=()=> { return new Promise((resolve, reject) => {
    setTimeout(()=>{
        resolve(456)
        alert("h")
    },3000)
})}
 let f=async()=>{
    let k= await a()
    console.log(k)
     let m= await a()
    console.log(m)
    let h= await a()
    console.log(h)
}
f()