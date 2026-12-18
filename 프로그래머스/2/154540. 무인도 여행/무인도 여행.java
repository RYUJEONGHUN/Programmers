import java.util.*;
import java.lang.*;
import java.io.*;

class Point{
    int r;
    int c;
    
    public Point(int r,int c){
        this.r = r;
        this.c = c;
    }
}

class Solution {
    static int[] dr = {-1,0,1,0};
    static int[] dc = {0,1,0,-1};
    static int[][] visited;
    static char[][] arr;
    static int n;
    static int m;
    
    public int[] solution(String[] maps) {
        
        ArrayList<Integer> ans = new ArrayList<Integer>();
        n = maps.length;
        m = maps[0].length();
        
        arr = new char[n][m];
        
        visited = new int[n][m];
        
        for(int i=0;i<n;i++){
            String s = maps[i];
            
            for(int j=0;j<m;j++){
                arr[i][j] = s.charAt(j); 
            }
        }
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]!='X' && visited[i][j]!=1){
                    Queue<Point> q = new LinkedList<Point>();
                    q.add(new Point(i,j));
                    visited[i][j]=1;
                    
                    int v = bfs(q);
                    ans.add(v);
                }
            }
        }
        
        int z = ans.size();
        int[] answer = new int[z];
        
        if(z==0){
            answer = new int[1];
            answer[0] = -1;
            return answer;
        }
        
        Collections.sort(ans);
        
        for(int i=0;i<z;i++){
            answer[i] = ans.get(i);
        }
        
        return answer;
    }
    
    public static int bfs(Queue<Point> q){
        int sum =0;
        
        while(!q.isEmpty()){
            
            Point c =q.poll();
            
            sum += (arr[c.r][c.c]-'0');
                        
            for(int i=0;i<4;i++){
                int zr = c.r+dr[i];
                int zc = c.c+dc[i];
                
                if(zr>=0 && zr<n && zc>=0 && zc<m && arr[zr][zc]!='X' && visited[zr][zc]==0){
                    q.add(new Point(zr,zc));
                    visited[zr][zc] = 1;
                }
            }
        }
        //System.out.println(sum);
        return sum;
    }
}