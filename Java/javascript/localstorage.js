let key= prompt("enter key")
let value=prompt("enter value")
localStorage.setItem(key ,value)
if(key == blue)
{
   localStorage.removeItem(key);
}
console.log(`key is${key}and value is${localStorage.getItem(key)}`)