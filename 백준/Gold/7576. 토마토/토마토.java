
import java.util.*;
import java.util.StringTokenizer;
import java.io.*;

class Point{
	int r;
	int c;
	int time;
	
	public Point(int r,int c,int time) {
		this.r = r;
		this.c = c;
		this.time = time;
	}
}

public class Main {
	static int N;
	static int M;
	static int[][] arr;
	static int[] dr = {-1,1,0,0};
	static int[] dc = {0,0,-1,1};
	static int[][] visited;
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		M = Integer.parseInt(st.nextToken());
		N = Integer.parseInt(st.nextToken());
		
		arr = new int[N][M];
		visited = new int[N][M];
		
		ArrayList<Point> sarr = new ArrayList<Point>();
		
		int totalcount = 0;
		
		for(int i=0;i<N;i++) {
			st = new StringTokenizer(br.readLine());
			for(int j=0;j<M;j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
				
				if(arr[i][j] == 1) {
					sarr.add(new Point(i,j,0));
				}else if(arr[i][j] == 0) {
					totalcount++;
				}
			}
		}
		
		int change = 0;
		int result = -1;
		boolean check = true;
		
		if(totalcount==0) {
			System.out.println(0);
		}else {
			Queue<Point> q = new LinkedList<Point>();
			
			for(Point p : sarr) {
				q.add(p);
				visited[p.r][p.c] = 1;
			}
			
			while(!q.isEmpty() && check) {
				
				Point cp = q.poll();
				
				for(int i=0;i<4;i++) {
					int xr = cp.r + dr[i];
					int xc = cp.c + dc[i];
					
					if(xr >= 0 && xr < N && xc >= 0 && xc < M && visited[xr][xc]!=1 && arr[xr][xc]==0) {
						arr[xr][xc]=1;
						
						totalcount--;
						if(totalcount==0) {
							result = cp.time+1;
							check = false;
							break;
						}
						
						q.add(new Point(xr,xc,cp.time+1));
						visited[xr][xc]=1;
					}
				}
			}
			
			System.out.print(result);
		}
		
	}
}
