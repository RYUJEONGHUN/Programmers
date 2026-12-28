
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;


class Ground{
	int original;
	int getnum;
	
	public Ground(int original,int getnum) {
		this.original = original;
		this.getnum = getnum;
	}
}

class Point17144{
	int r;
	int c;
	
	public Point17144(int r,int c) {
		this.r = r;
		this.c = c;
	}
}

public class Main {
	static int R;
	static int C;
	static int T;
	static Ground[][] arr;
	static Ground[][] tarr;
	static int[] dr = {0,1,0,-1};
	static int[] dc = {1,0,-1,0};
	
	static ArrayList<Point17144> dustpoarr = new  ArrayList<Point17144>();
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		R = Integer.parseInt(st.nextToken());
		C = Integer.parseInt(st.nextToken());
		T = Integer.parseInt(st.nextToken());
		
		arr = new Ground[R][C];
		tarr = new Ground[R][C];
		
		for(int i=0;i<R;i++) {
			st = new StringTokenizer(br.readLine());
			for(int j=0;j<C;j++) {
				int k = Integer.parseInt(st.nextToken());
				Ground tg = new Ground(k,0);
				arr[i][j] = tg;
				
				if(arr[i][j].original == -1) {
					dustpoarr.add(new Point17144(i,j));  
				}
				
			}
		}
		
		while(T > 0) {
			widebreath();
			widesum();
			move();
			
			T--;
		}
		
		int result = 0;
		
		Point17144 d1 = dustpoarr.get(0);
		Point17144 d2 = dustpoarr.get(1);
		
		for(int i=0;i<R;i++) {
			for(int j=0;j<C;j++) {
				if(d1.r == i && d1.c == j) {
					continue;
				}
				if(d2.r == i && d2.c == j) {
					continue;
				}
				result += arr[i][j].original;
			}
		}
		
		System.out.println(result);
	}
	
	public static void widebreath() {
		
		Ground[][] warr = arr;
		
		Point17144 d1 = dustpoarr.get(0);
		Point17144 d2 = dustpoarr.get(1);
		
		for(int i=0;i<R;i++) {
			for(int j=0;j<C;j++) {
				if(d1.r == i && d1.c == j) {
					continue;
				}
				if(d2.r == i && d2.c == j) {
					continue;
				}
				
				if(warr[i][j].original / 5 == 0 ) {
					continue;
				}else {
					Queue<Point17144> q = new LinkedList<Point17144>();
					
					for(int z=0; z<4; z++) {
						int tr = i + dr[z];
						int tc = j + dc[z];
						
						if(tr>=0 && tr<R && tc>=0 && tc<C) {
							if(d1.r == tr && d1.c == tc) {
								continue;
							}
							if(d2.r == tr && d2.c == tc) {
								continue;
							}
							
							q.add(new Point17144(tr,tc));
						}
					}
					
					int quantitiy = warr[i][j].original / 5 ;
					
					while(!q.isEmpty()) {
						Point17144 p = q.poll();
						
						warr[p.r][p.c].getnum += quantitiy;
						
						warr[i][j].original -= quantitiy;
					}
				}
			}
		}
	}
	
	public static void widesum() {
		
		for(int i=0;i<R;i++) {
			for(int j=0;j<C;j++) {
				arr[i][j].original =  arr[i][j].original + arr[i][j].getnum;
				arr[i][j].getnum = 0;
			}
		}
	}
	
	public static void move() {

	    int up = dustpoarr.get(0).r;
	    int down = dustpoarr.get(1).r;

	    // ===== 위쪽 공기청정기 (반시계) =====

	    // 왼쪽 열
	    for(int i = up-1; i > 0; i--) {
	        arr[i][0].original = arr[i-1][0].original;
	    }

	    // 위쪽 행
	    for(int j = 0; j < C-1; j++) {
	        arr[0][j].original = arr[0][j+1].original;
	    }

	    // 오른쪽 열
	    for(int i = 0; i < up; i++) {
	        arr[i][C-1].original = arr[i+1][C-1].original;
	    }

	    // 아래쪽 행
	    for(int j = C-1; j > 1; j--) {
	        arr[up][j].original = arr[up][j-1].original;
	    }

	    arr[up][1].original = 0;


	    // ===== 아래쪽 공기청정기 (시계) =====

	    // 왼쪽 열
	    for(int i = down+1; i < R-1; i++) {
	        arr[i][0].original = arr[i+1][0].original;
	    }

	    // 아래쪽 행
	    for(int j = 0; j < C-1; j++) {
	        arr[R-1][j].original = arr[R-1][j+1].original;
	    }

	    // 오른쪽 열
	    for(int i = R-1; i > down; i--) {
	        arr[i][C-1].original = arr[i-1][C-1].original;
	    }

	    // 위쪽 행
	    for(int j = C-1; j > 1; j--) {
	        arr[down][j].original = arr[down][j-1].original;
	    }

	    arr[down][1].original = 0;
	    
	}
	
	
}
