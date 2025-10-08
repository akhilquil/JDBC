var s=""
for(i=1;i<=10;i++){
    s=""
    for(j=1;j<=10;j++){
        if(j===5)continue;
        s+=(i*j)+" ";
    }
    console.log(s);
}