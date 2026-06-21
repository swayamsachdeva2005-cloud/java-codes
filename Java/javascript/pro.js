try{
    let c= prompt("enter age")
    c=Number.parseInt(c)
    if (c>100)
    {
    throw new Error("Invalid age")
    }
}
catch(error)
{
    console.log(error.name)
    console.log(error.message)
    console.log(error.stack)
}