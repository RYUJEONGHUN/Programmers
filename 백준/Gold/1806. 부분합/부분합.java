
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		ArrayList<Integer> arr = new ArrayList<Integer>();
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int S = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		
		for(int i=0;i<N;i++) {
			arr.add(Integer.parseInt(st.nextToken()));
		}
				
		
		int left = 0;
		int right = 0;
		
		int sum = arr.get(0);
		
		int Slen = 100001;
		
		while(right < N && left < N && right >= left) {
			
			if(sum >=  S) {
				Slen = Math.min(right-left+1, Slen);
				if(left < N) {
					sum = sum - arr.get(left);
				}
				left++;
				
			}else {
				right++;
				if(right < N) {
					sum = sum + arr.get(right);
				}
			}
		}
		
		if(Slen == 100001) {
			Slen = 0;
		}
		
		System.out.println(Slen);
	}

}
