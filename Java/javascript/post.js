let sam=async()=>{
let options={
    method:"POST",
    headers:{"content-type":"application/json"},
    

body: JSON.stringify({
    title: 'sam',
    body: 'bhai',
    userId: 1,
  }),

}
let p= await fetch('https://jsonplaceholder.typicode.com/posts',options)
 let response=await p.json()
 return response
}

const mainfunc=async()=>
{
    let r= await sam()
    console.log(r)
    return r;
}
mainfunc();