try{
    
    throw new  ReferenceError("sam is a good boy")
    
}
catch(error){
    console.log(error.name)
    console.log(error.message)
    console.log(error.stack)
    
}