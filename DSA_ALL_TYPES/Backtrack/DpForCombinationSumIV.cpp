#include<iostream>
#include<vector>
using namespace std;

class Solutions {

    public:

    vector<int>dp;

    vector<int> backtrack(vector<int>nums , int target){
        int n = nums.size();

        dp.assign(target + 1, -1);
        dp[0] = 1;

        for(int i = 1; i <= target; i ++){
            for(int j = 0; j < n; j ++){
                int num = nums[j];
                if(i >= num){
                    dp[i] += dp[i - num];
                }
            }
        }
        return dp;
    }
};

int main(){

    Solutions sol;

    vector<int>nums = {1,2,3};
    int target = 4;

    vector<int>ans = sol.backtrack(nums,target);

    for(int x : ans)
        cout<<x<<" ";
    

}




// #include<iostream>
// #include<vector>
// #include<algorithm>
// using namespace std;

// class Solutions {
//     public:

//     // vector<vector<int>>ans;
//     // vector<int>current;
//     vector<int>dp;

//     int combination1(vector<int>candidates, int target, int start){

//         if(target == 0)
//             return 1;

//         if(dp[target] != -1)
//             return dp[target];
        
//         int count = 0;

//         for(int i = start; i < candidates.size(); i ++){

//             // current.push_back(i);

//             if(candidates[i] > target)
//                 break;

//             count += combination1(candidates , target - candidates[i], i);

//             // current.pop_back();
//         }
//         return dp[target] = count;
//     }

//     vector<int> backtrack(vector<int>candidates, int target){
//         // sort(candidates.begin(),candidates.end());

//         dp.assign(target + 1, -1);

//         combination1(candidates,target,0);
        
//         return dp;
//     }
// };

// int main(){
//     Solutions sol;

//     vector<int> candidates = {1,2,3};

//     int target = 4;

//     // int n = 8;
//     // int k = 3;

//     // vector<vector<int>>result 
//     vector<int>result = sol.backtrack(candidates,target);

//     cout<<"Total Different Combination : ";
//     for(int x : result)
//         cout<<x<<" ";

//     // for(vector<int>candi : result){
//     //     cout<<"[";
//     //     for(int x : candi){
//     //         cout<<x<<" ";
//     //     }
//     //     cout<<"]";
//     // }

// }
