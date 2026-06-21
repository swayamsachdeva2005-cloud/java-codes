function loadscript(src,callback) {
    var script= document.createElement("script")
    script .src=src
    
    document.body.appendChild(script)
    script.onload=function()
    {
        console.log("script"+src)
    }
    callback();
}
function callback()
{
    alert("hello world")
}
loadscript("https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js",callback)
