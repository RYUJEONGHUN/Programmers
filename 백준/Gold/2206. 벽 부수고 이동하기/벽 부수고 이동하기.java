
import java.io.*;
import java.util.*;


class Its{
	int i;
	int j;
	boolean broken;
	int level;
	
	public Its(int i,int j,boolean broken,int level) {
		this.i = i;
		this.j = j;
		this.broken = broken;
		this.level = level;
	}
}


public class Main {
	
	static int[] dr = {0,-1,0,1};
	static int[] dc = {1,0,-1,0};
	static int[][] arr;
	static int[][] notbrokenvisited;
	static int[][] brokenvisited;
	static int N;
	static int M;
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		arr = new int[N][M];
		notbrokenvisited =  new int[N][M];
		brokenvisited =  new int[N][M];
		
		
		for(int i=0;i<N;i++) {
			st = new StringTokenizer(br.readLine());
			String s = st.nextToken();
			for(int j=0;j<M;j++) {
				arr[i][j] = s.charAt(j) - '0';
			}
		}
		
		
		Queue<Its> q = new LinkedList<Its>();
		
		q.add(new Its(0,0,false,1));
		
		notbrokenvisited[0][0] = 1;
		
		int result = -1;
		
		while(!q.isEmpty()) {
			
			Its ti = q.poll();
			
			if(ti.i == N-1 && ti.j == M-1) {
				result = ti.level;
				break;
			}
			
			for(int z=0;z<4;z++) {
				int tr = ti.i + dr[z];
				int tc = ti.j + dc[z];
				
				if(tr >= 0 && tr < N && tc >=0  && tc < M) {
					if(ti.broken) {
						if(arr[tr][tc] == 0 && brokenvisited[tr][tc]==0) {
							q.add(new Its(tr,tc,ti.broken,ti.level+1));
							brokenvisited[tr][tc] = 1;
						}
	
					}else {
						if(arr[tr][tc] == 1 && ti.broken == false) {
							brokenvisited[tr][tc] = 1;
							q.add(new Its(tr,tc,true,ti.level+1));
						}else if(arr[tr][tc] == 0 && notbrokenvisited[tr][tc]==0) {
							q.add(new Its(tr,tc,ti.broken,ti.level+1));
							notbrokenvisited[tr][tc] = 1;
						}
					}
					
				}
			}
		}
		
		System.out.println(result);
	}

}
