class Solution {

  //leetcode 779
  // 1
  // 1 0
  // 10 01
  // 1001 0110    upto k-mid it is same as n-1 , then it become transpose

    public int kthGrammar(int n, int k) {
        if(n == 1 && k == 1) return 0 ; //Base Condition

        int mid = (int)Math.pow(2,n-1)/2 ; // Find the mid value as every time it is getting doubled 2^n-1

        if(k <= mid) return kthGrammar(n-1,k);  // if k is less than mid then it is same as n-1
        else return 1- kthGrammar(n-1,k-mid);  // if k is greater than mid then it is same as transpose of n-1
    }
}