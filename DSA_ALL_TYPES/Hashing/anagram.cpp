#include<iostream>
#include<unordered_map>
using namespace std;

class Solution {

    public:

    bool ValidAnagram(string s, string t){

        unordered_map<int,int>mp;

        if(s.length() != t.length()){
            return false;
        }

        for(char c : s){
            mp[c] ++;
        }

        for(char c : t){
            mp[c] --;

            if(mp[c] < 0)
                return false;
        }

        return true;
    }
};

int main(){
    
    Solution sol;

    string s,t;
    s = "banana";
    t = "bnana";

    if(sol.ValidAnagram(s,t))
        cout<<"Anagram";
    else
        cout<<"Not Anagram";
}

