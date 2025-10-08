let bankAccount={
    balance:0,
    deposit:function(amt){
        this.balance+=amt;
    },
    withdraw:function(amt){
        (this.balance>amt && amt>0)? this.balance-=amt : console.log("Error")
    }
}
bankAccount.deposit(100)
console.log(bankAccount.balance)
bankAccount.withdraw(12)
console.log(bankAccount.balance)
bankAccount.withdraw(120)
