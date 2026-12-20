import java.util.*;
import java.lang.*;
import java.io.*;


class Solution {
    public int[] solution(int[] numbers) {
        int n = numbers.length;
        
        int[] result = new int[n];
        
        result[n-1] = -1;
        
        int max = numbers[n-1];
        
        for(int i = n-2; i>=0 ;i--){
            
            if(numbers[i] > numbers[i+1]){
                if(numbers[i] >= max){
                    result[i] = -1;
                    max = numbers[i];
                }else{
                    for(int k=i+1;k<n;k++){
                        if(numbers[i] < result[k]){
                            result[i] = result[k];
                            break;
                        }
                    }
                }
            }else if(numbers[i] < numbers[i+1]){
                result[i] = numbers[i+1];
            }else{
                result[i] = result[i+1];
            }
        }
        
        return result;
    }
}