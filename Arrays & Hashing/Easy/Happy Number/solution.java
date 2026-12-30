import java.util.*;
class Solution {
    public boolean isHappy(int n) {
       ArrayList<Integer> list=new ArrayList<>();
       while(n!=1){
         if(list.contains(n))
         return false;

         list.add(n);
          int sum=0;
          while(n>0){
            int d=n%10;
            sum=sum+(d*d);
            n=n/10;
          }
          n=sum;
       } 
       return true;
    }
}