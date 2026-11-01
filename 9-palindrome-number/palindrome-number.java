class Solution {
    public boolean isPalindrome(int x) {
 int org = x;
  if(x<0){
    return false;
  }
  int rev = 0;
  while(x>0){
    int rem = x%10;
    rev = rev*10+rem;
    x/=10;
  }
  if(rev == org){
    return true;
  }else{
    return false;
  }
    }
}