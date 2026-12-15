import java.util.*;
import java.io.*;
import java.lang.*;

class Data{
    
    int[] arr;
    int col;
    int first;
    
    public Data(int[] arr,int col,int first){
        this.arr = arr;
        this.col = col;
        this.first = first;
    }
    
    public int getCol(){
        return col;    
    }
    public int getFirst(){
        return first;    
    }
    
}


class Solution {
    public int solution(int[][] data, int col, int row_begin, int row_end) {
        
        ArrayList<Data> darr = new ArrayList<Data>();
                
        int n = data.length;
        int m = data[0].length;
        
        for(int i=0;i<n;i++){
            darr.add(new Data(data[i],data[i][col-1],data[i][0]));
        }
        
        darr.sort(Comparator.comparing(Data::getCol)
                  .thenComparing(Data::getFirst,Comparator.reverseOrder())
        );
        
        int answer = 0;
        
        for(int i=row_begin; i <= row_end; i++){
            int sa = 0;
            int[] s = darr.get(i-1).arr;
            
            for(int j=0;j<m;j++){
                sa = sa + (s[j] % i);
            }
            
            answer = answer ^ sa;
        }        

        return answer;
    }
}