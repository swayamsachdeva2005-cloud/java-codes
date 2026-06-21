let a=3
function promp()
{
     let c=prompt("enter number")
     return Number.parseInt(c)
}
let c=promp()
 while(a!=c)
 {
    alert("try again")
    c=promp()
 }
 console.log("you win")

