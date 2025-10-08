const library={
    books:[{title:"Gone",author:"Micheal Grant",status:"notissued"},
    {title:"MHA",author:"Stewart",status:"notissued"},
    {title:"Tyranny",author:"Voldigoad",status:"notissued"},
    {title:"Blood Hound",author:"Vikir van baskerville",status:"notissued"},
    {title:"The day you left",author:"camus morg",status:"notissued"}],

    listofAvilableBooks:function(){
        for(i=0;i<this.books.length;i++){
            console.log("Title: "+this.books[i].title)
            console.log("Author: "+this.books[i].author)
            console.log("Status: "+this.books[i].status)
            console.log()
        }
    },
    issueBook:function(title){
        for(i=0;i<this.books.length;i++){
            if(this.books[i].title==title){
                if(this.books[i].status==="notissued"){
                    this.books[i].status="issued"
                    console.log("issued")
                }
                else{
                    console.log("This book is not available")
                }
            }
        }
    }
}
library.listofAvilableBooks()
library.issueBook("Gone")
console.log()
// library.listofAvilableBooks()
library.issueBook("Gone")