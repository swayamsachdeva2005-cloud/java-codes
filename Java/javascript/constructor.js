class railwayform
{
    constructor(name,train,timing)
    {
        this.name=name
        this.train=train
        this.timing=timing

    }
    submit()
    {
        alert(this.name +" form was submitted of "+this.train+" at "+this.timing)
    }
    cancel()
    {
        alert("form has been canceled soon")
    }

}
let rohan=new railwayform("rohan","rajdani","10pm")
rohan.submit()
let sam=new railwayform("sam","shalimar","8pm")
sam.submit()
rohan.cancel()