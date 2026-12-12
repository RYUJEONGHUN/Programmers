import java.util.*;
import java.lang.*;
import java.io.*;

class Point{
    int one;
    int two;
    
    public Point(int one,int two){
        this.one = one;
        this.two = two;
    }
    
    public int getOne(){
        return one;
    }
    
    public int getTwo(){
        return two;
    }
}

class Solution {
    static ArrayList<char[]> tarr = new ArrayList<char[]>(); // 순서
    
    public int solution(int n, int infection, int[][] edges, int k) {

        int answer = 0;
        
        ArrayList<ArrayList<Point>> parr = new ArrayList<ArrayList<Point>>();
        
        parr.add(new ArrayList<Point>());
        parr.add(new ArrayList<Point>());
        parr.add(new ArrayList<Point>());
        
        for(int i=0;i<edges.length;i++){
            if(edges[i][2]==1){
                parr.get(0).add(new Point(edges[i][0],edges[i][1]));
            }else if(edges[i][2]==2){
                parr.get(1).add(new Point(edges[i][0],edges[i][1]));
            }else{
                parr.get(2).add(new Point(edges[i][0],edges[i][1]));
            }
        }
        
        parr.get(0).sort(Comparator.comparing(Point::getOne).thenComparing(Point::getTwo));
        parr.get(1).sort(Comparator.comparing(Point::getOne).thenComparing(Point::getTwo));
        parr.get(2).sort(Comparator.comparing(Point::getOne).thenComparing(Point::getTwo));

        dfs(new char[k],0,k); 
        
        int vmax = Integer.MIN_VALUE;
        ArrayList<Point> ptarr = new ArrayList<Point>();
        
        
        for(char[] carr : tarr){
            
            ArrayList<Integer> injected = new ArrayList<Integer>(); //감염된 노드
            injected.add(infection);
        
            
            for(int i=0;i<k;i++){ //carr 순회
                if(carr[i] == '1'){
                     ptarr = parr.get(0);
                }else if(carr[i] == '2'){
                     ptarr = parr.get(1);
                }else{
                     ptarr = parr.get(2);
                }
                
                boolean changed = true;

                while(changed){
                        changed = false;

                        for(Point pa : ptarr){

                            if(injected.contains(pa.one)
                                && !injected.contains(pa.two)){

                                injected.add(pa.two);
                                changed = true;

                            }else if(injected.contains(pa.two)
                                && !injected.contains(pa.one)){

                                injected.add(pa.one);
                                changed = true;
                            }
                        }
                }
                
                vmax = Math.max(vmax,injected.size());
            } 
        }
        
        return vmax;
    }
    
    public static void dfs(char[] temp,int level,int k){
        
        if(level == k){
            tarr.add(temp.clone());
            return;
        }
        
        temp[level] = '0';
        dfs(temp,level+1,k);
        
        temp[level] = '1';
        dfs(temp,level+1,k);
        
        temp[level] = '2';
        dfs(temp,level+1,k);
    }
}