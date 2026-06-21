let p= fetch("https://www.7timer.info/bin/astro.php?lon=113.2&lat=23.1&ac=0&unit=metric&output=json")
p.then((response)=>
{
    console.log( response.status)
    console.log( response.ok)
    return response.json();
}).then((value2)=>
{
    console.log(value2)
    return value2;
})
