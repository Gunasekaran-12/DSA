#include<iostream>
#include<vector>
using namespace std;

string reverse(string str){
    int n = str.length();

    string res = "";

    for(int i = n - 1; i >= 0; i --)   
        res += str[i];

    return res;
}

int main(){

    int n;
    cin>>n;

    int n2 = n;

    string res = "";
    while(n != 0){
       if(n % 2 == 1)
            res += '1';
        else
        res += '0';

        n = n / 2;
    }

    string ans = reverse(res);
    
    cout<<"Decimal Number : "<<n2<<" -> Binary Number : "<<ans;
    cout<<endl;


    int binaryLength = ans.length();
    int decimalNumber = 0;
    int p = 1;

    for(int i = binaryLength - 1; i >= 0; i --){

        if(ans[i] == '1')
            decimalNumber += p;

        p = p*2;
    }

    cout<<"Binary Number : "<<ans<<" -> Decimal Number : "<<decimalNumber;
 
}