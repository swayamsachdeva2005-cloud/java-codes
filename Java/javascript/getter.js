class animal{
    constructor(name)
    {
        this._name=name
    }
    fly()
    {
        alert("sucess is the key to fulfil your dreams")
    }
    get name()
    {
        return this._name
    }

}
let a=new animal("tiger")
a.fly()
 document.write(a.name)