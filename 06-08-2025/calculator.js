function calculate(c,a,b){
    switch(c){
        case '+':
            return a+b;
            break;
        case '-':
            return a-b;
            break;
        case '*':
            return a*b;
            break;
        case '/':
            if(b==0)return "Not possible to divide with 0";
            return a/b;
            break;
        case '%':
            if(b==0)return "Not possible to divide with 0";
            return a%b;
            break;
        default:
            return "Invalid Operator";
    }
}

console.log(calculate('*',123,23))
console.log(calculate('/',134246,24))