import java.util.*;
import java.lang.*;
import java.io.*;

class Point{
    int to;
    int type;
    
    public Point(int to,int type){
        this.to = to;
        this.type = type;
    }
}

class Solution {
    static ArrayList<char[]> tarr = new ArrayList<char[]>(); // 순서
    
    public int solution(int n, int infection, int[][] edges, int k) {

        int answer = 0;
        
        ArrayList<ArrayList<Point>> parr = new ArrayList<ArrayList<Point>>();
        
        for(int i=0;i<=n;i++){
            parr.add(new ArrayList<Point>());
        }
        
        for(int i=0;i<edges.length;i++){
            parr.get(edges[i][0]).add(new Point(edges[i][1],edges[i][2]));
            parr.get(edges[i][1]).add(new Point(edges[i][0],edges[i][2]));
        }
        
        dfs(new char[k],0,k); 
        
        int vmax = Integer.MIN_VALUE;
                
        for(char[] carr : tarr){
            
            int[] visited = new int[n+1]; //감염된 노드
            
            visited[infection] = 1;
            
            for(int i=0;i<k;i++){ //carr 순회
                
                Queue<Integer> q = new LinkedList<Integer>();
                
                for(int j=1;j<=n;j++){
                    if(visited[j]==1){
                        q.add(j);
                    }
                }
                
                while(!q.isEmpty()){
                    
                    int a = q.poll();
                    
                    ArrayList<Point> plist = parr.get(a);
                    
                    for(Point p : plist){
                        if(p.type == (carr[i] - '0') && visited[p.to] != 1){
                            q.add(p.to);
                            visited[p.to] = 1;
                        }
                    }
                }
                
            } 
            
            int temp = 0;
            for(int w=1;w<=n;w++){
                if(visited[w]==1){
                    temp++;
                }
            }
            vmax = Math.max(vmax,temp);
        }
        
        return vmax;
    }
    
    public static void dfs(char[] temp,int level,int k){
        
        if(level == k){
            tarr.add(temp.clone());
            return;
        }
        
        temp[level] = '1';
        dfs(temp,level+1,k);
        
        temp[level] = '2';
        dfs(temp,level+1,k);
        
        temp[level] = '3';
        dfs(temp,level+1,k);
    }
}