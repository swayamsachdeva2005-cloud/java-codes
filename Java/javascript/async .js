async function sam ()
    { let p= new Promise((resolve, reject) => {
        
    
        setTimeout(() => {
            resolve(2)
        },2000)
    })
    let p1=new Promise((resolve, reject) => {
        setTimeout(function()
    {
        resolve(3)
    },3000)
    })
    
     let p2=new Promise((resolve, reject) => {
        setTimeout(function()
    {
        resolve(3)
    },3000)
    })
}


