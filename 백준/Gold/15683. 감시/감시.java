
import java.util.*;
import java.io.*;

class Fourway{
	int right;
	int left;
	int up;
	int down;
	
	public Fourway(int right,int left,int up,int down) {
		this.right = right;
		this.left = left;
		this.up = up;
		this.down = down;
	}

}

class Point2{
	int i;
	int j;
	
	public Point2(int i,int j) {
		this.i = i;
		this.j = j;
	}
}

public class Main {
	static int N;
	static int M;
	static int[][] arr;
	static int[][] tarr;
	static int result = Integer.MAX_VALUE;
	
	static ArrayList<Integer> cand = new ArrayList<Integer>();
	static ArrayList<Point2> pand = new ArrayList<Point2>();
	static ArrayList<ArrayList<Fourway>> numberlist  = new ArrayList<ArrayList<Fourway>>();
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		arr = new int[N][M];
		tarr = new int[N][M];
		
		for(int i=0;i<N;i++) {
			 st = new StringTokenizer(br.readLine());
			for(int j=0;j<M;j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
				
				if(arr[i][j]!=0 && arr[i][j]!=6) {
					cand.add(arr[i][j]);
					pand.add(new Point2(i,j));
				}
			}
		}
				
		for(int i=0;i<6;i++) {
			numberlist.add(new ArrayList<Fourway>());
		}
		
		setting(numberlist);
						
		int s =  cand.size();
		
		dfs(0,new Fourway[s],s);
		
		System.out.println(result);
	}
	
	public static void dfs(int level,Fourway[] temp, int size) {
		
		if(level == size) {
			maketarr();
			dogo(temp);
			int count = makesa();
			result = Math.min(result, count);
			return;
		}
		
		ArrayList<Fourway> flist = numberlist.get(cand.get(level));
		
		for(int i=0;i<flist.size();i++) {
			temp[level] = flist.get(i);
			dfs(level+1,temp,size);
		}
	}
	
	public static int makesa() {
		int count = 0;
		for(int i=0;i<N;i++) {
			for(int j=0;j<M;j++) {
				if(tarr[i][j] == 0) {
					count++;
				}
			}
		}
		return count;
	}
	
	public static void dogo(Fourway[] temp) {
		
		for(int i=0; i< temp.length; i++) {
			Fourway f = temp[i];
			Point2 pt = pand.get(i);
			
			if(f.right == 1) {
				int tj = pt.j;
				while(tj<M && tarr[pt.i][tj] !=6) {
					if(tarr[pt.i][tj] == 0) {
						tarr[pt.i][tj] = -1;
					}
					tj++;
				}
			}
			if(f.left == 1) {
				int tj = pt.j;
				while(tj >= 0 && tarr[pt.i][tj] !=6) {
					if(tarr[pt.i][tj] == 0) {
						tarr[pt.i][tj] = -1;
					}
					tj--;
				}
			}
			if(f.up == 1) {
				int ti = pt.i;
				while(ti >= 0 && tarr[ti][pt.j] !=6) {
					if(tarr[ti][pt.j] == 0) {
						tarr[ti][pt.j] = -1;
					}
					ti--;
				}
			}
			if(f.down == 1) {
				int ti = pt.i;
				while(ti < N && tarr[ti][pt.j] !=6) {
					if(tarr[ti][pt.j] == 0) {
						tarr[ti][pt.j] = -1;
					}
					ti++;
				}
			}
			
		}
	}
	
	public static void maketarr() {
		for(int i=0;i<N;i++) {
			for(int j=0;j<M;j++) {
				tarr[i][j] = arr[i][j];				
			}
		}
		return;
	}
	
	public static void setting(ArrayList<ArrayList<Fourway>>  numberlist) {
		
		numberlist.get(1).add(new Fourway(1,0,0,0));
		numberlist.get(1).add(new Fourway(0,1,0,0));
		numberlist.get(1).add(new Fourway(0,0,1,0));
		numberlist.get(1).add(new Fourway(0,0,0,1));
		
		numberlist.get(2).add(new Fourway(1,1,0,0));
		numberlist.get(2).add(new Fourway(0,0,1,1));
		
		numberlist.get(3).add(new Fourway(1,0,1,0));
		numberlist.get(3).add(new Fourway(1,0,0,1));
		numberlist.get(3).add(new Fourway(0,1,0,1));
		numberlist.get(3).add(new Fourway(0,1,1,0));

		
		numberlist.get(4).add(new Fourway(1,1,1,0));
		numberlist.get(4).add(new Fourway(1,0,1,1));
		numberlist.get(4).add(new Fourway(1,1,0,1));
		numberlist.get(4).add(new Fourway(0,1,1,1));

		numberlist.get(5).add(new Fourway(1,1,1,1));
		
		return;
	}
}
