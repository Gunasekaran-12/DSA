#include<iostream>
#include<vector>
#include<array>
#include<algorithm>
#include<queue>
using namespace std;
int main(){
    
    vector<int> start = {1,2,3,3};
    vector<int> end = {3,5,5,4};
    vector<int> profit = {50,10,40,70};

    vector<array<int,3>> jobs;

    int n = start.size();

    for(int i = 0; i < n; i ++){
        jobs.push_back({start[i],end[i],profit[i]});
    }

    sort(jobs.begin(),jobs.end());

    priority_queue<pair<int,int>,vector<pair<int,int>>,greater<pair<int,int>>>pq;

    int maxProfit = 0;
    for(auto job : jobs){
        int s = job[0];
        int e = job[1];
        int p = job[2];

        while(!pq.empty() && pq.top().first <= s){
            
            maxProfit = max(maxProfit , pq.top().second);
            pq.pop();

        }

        pq.push({e,maxProfit + p});
    }
    

    while(!pq.empty()){
        maxProfit = max(maxProfit , pq.top().second);
        pq.pop();

        // cout<<pq.top().second<<" - "<<maxProfit<<endl;
    }

    cout<<maxProfit;
    // cout<<maxProfit;

}