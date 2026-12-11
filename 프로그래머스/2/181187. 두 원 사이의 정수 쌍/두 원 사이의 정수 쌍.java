import java.util.*;
import java.lang.*;
import java.io.*;


class Solution {
    public long solution(int r1, int r2) {
        
        long answer = 0;
        
        double ha = r2 / Math.sqrt(2);
        
        
        for(int i=1;i<=r2;i++){
            double a = 0;
            if (i < r1) {
                a = getcircle(i, r1);
            }
            
            double b = getcircle(i,r2);
            
            answer += Math.floor(b) - Math.ceil(a) + 1;
            
        }
        
        return answer * 4;

    }
    
    public static double getcircle(int x, int r){
        
        double dx = (double)x;
        double dr = (double)r;

        double y = Math.sqrt(dr*dr - dx*dx);
        return y;
    }
}