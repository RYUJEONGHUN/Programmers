
import java.lang.*;
import java.io.*;
import java.util.*;

class Point1{
	int r;
	int c;
	
	public Point1(int r,int c) {
		this.r = r;
		this.c = c;
	}
}

public class Main {
	static int[] dr = {-1,1,0,0};
	static int[] dc = {0,0,-1,1};
	static int[][] arr;
	static int[][] visited;
	static int N;
	static int L;
	static int R;
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		L = Integer.parseInt(st.nextToken());
		R = Integer.parseInt(st.nextToken());
			
		
		arr = new int[N][N];
		visited = new int[N][N];
		
		for(int i=0;i<N;i++) {
			st = new StringTokenizer(br.readLine());
			for(int j=0;j<N;j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		int movecnt = 0;
		
		while(true) {
			visited = new int[N][N];
			if(!checkAndMove()) {
				movecnt++;
			}else {
				break;
			}
		}
				
		System.out.print(movecnt);
		
	}
	
	public static boolean checkAndMove() {
		
		boolean nomove = true;
		
		int[][] visited = new int[N][N];
		
		int sum = 0;
				
		for(int i=0;i<N;i++) {
			for(int j=0;j<N;j++) {
				
				if(visited[i][j] == 0) {
					
					for(int k=0;k<4;k++) {
						int tr = i + dr[k];
						int tc = j + dc[k];
						
						if(tr>=0 && tr<N && tc>=0 && tc<N && visited[tr][tc]==0) {
							int stand = Math.abs(arr[i][j] - arr[tr][tc]);
							if(stand >= L && stand <= R) {
								sum = 0;
								nomove = false;
								Queue<Point1> q = new LinkedList<Point1>();
								ArrayList<Point1> a = new ArrayList<Point1>();
								q.add(new Point1(i,j));
								a.add(new Point1(i,j));
								sum += arr[i][j];
								visited[i][j]=1;
								doBfs(q,visited,a,sum);
								break;
							}
						}
					}
					
				}
				visited[i][j] = 1;
			}
		}
		return nomove;
	}
	
	public static void doBfs(Queue<Point1> q,int[][] visited,ArrayList<Point1> a,int sum) {
		
		while(!q.isEmpty()) {
			
			Point1 p1 = q.poll();
			
			for(int k=0;k<4;k++) {
				int tr = p1.r + dr[k];
				int tc = p1.c + dc[k];
				
				if(tr>=0 && tr<N && tc>=0 && tc<N && visited[tr][tc]==0) {
					int stand = Math.abs(arr[p1.r][p1.c] - arr[tr][tc]);
					
					if(stand >= L && stand <= R) {
						visited[tr][tc]=1;
						q.add(new Point1(tr,tc));
						a.add(new Point1(tr,tc));
						sum += arr[tr][tc];
					}
				}
			}
		}
		
		int dap = sum / a.size();
		for(Point1 p : a) {
			arr[p.r][p.c] = dap;
		}
		
		return;
	}
}
