import java.util.*;
import java.io.*;
import java.lang.*;


class Solution {
    public int solution(int[] order) {
        
        int n = order.length;
        
        Stack<Integer> q = new Stack<Integer>();
        
        int count = 0;
        
        for(int i=1;i<=n;i++){
            
            if(order[count] == i){
                count++;
            }else if(q.size() > 0 && order[count] == q.peek()){
                q.pop();
                count++;
                i--;
            }else{
                q.add(i);
            } 
        }
        
        while(q.size() != 0){
            if(order[count] == q.peek()){
                q.pop();
                count++;
            }else{
                break;
            }
        }
        
        return count;
    }
}