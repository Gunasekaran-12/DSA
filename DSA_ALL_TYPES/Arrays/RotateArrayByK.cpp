#include<iostream>
#include<vector>
using namespace std;
int main(){
    int n;cin>>n;
    vector<int>arr(n),temp(n);

    for(int i = 0; i < n; i ++){
        int x; cin>>x;
        arr[i] = x;
    }
    int k;
    cin>>k;
    k%=n;

    for(int i = 0; i < n; i ++){
        temp[(i + k) % n] = arr[i];
    }

    for(int x:temp){
        cout<<x<<" ";
    }
}