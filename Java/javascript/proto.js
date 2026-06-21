let a={
    name2:"sam",
    class:"first",
};
let p= {
    run:()=>{
        alert("hello")
    }
}
a.__proto__=p
p.__proto__={
    name:"sam1"
}

a.run()
console.log(a.name)