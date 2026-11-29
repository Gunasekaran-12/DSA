#include<iostream>
#include<vector>
#include<algorithm>
#include<array>
using namespace std;
int main(){
    vector<int> start = {1,2,3,3};
    vector<int> end = {3,4,5,6};
    vector<int> profit = {50,10,40,70};

    int n = start.size();

    vector<array<int,3>>jobs;

    for(int i = 0; i < n; i ++){
        jobs.push_back({end[i],start[i],profit[i]});
    }
    sort(jobs.begin(),jobs.end());

    
    vector<int>ends(n);
    
    for(int i = 0; i < n; i ++){
        ends[i] = jobs[i][0];
    }
    
    vector<int>dp(n+1,0);

    for(int i = 1; i <= n; i ++){

        int s = jobs[i-1][1];
        int p = jobs[i-1][2];
        
        int j = upper_bound(ends.begin(),ends.begin() + i - 1 , s) - ends.begin();

        dp[i] = max(dp[i-1], p + dp[j]);

    }

    cout<<dp[n];

}