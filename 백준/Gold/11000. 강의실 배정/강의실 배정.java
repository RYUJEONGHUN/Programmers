import java.util.*;
import java.lang.*;
import java.io.*;


class Tutor{
	int s;
	int t;
	
	public Tutor(int s,int t) {
		this.s = s;
		this.t = t;
	}
	
	public int getS() {
		return s;
	}
}

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		
		HashMap<Integer,Integer> m = new HashMap<Integer,Integer>(); 
		
		PriorityQueue<Tutor> q = new PriorityQueue<Tutor>(Comparator.comparing(Tutor::getS)); 
		
		
		for(int i=0; i<N; i++) {
			st = new StringTokenizer(br.readLine());
			
			int s = Integer.parseInt(st.nextToken());
			int t = Integer.parseInt(st.nextToken());
			
			q.add(new Tutor(s,t));
		}
		
		
		PriorityQueue<Integer> room = new PriorityQueue<>();

		while(!q.isEmpty()) {

		    Tutor tq = q.poll();

		    // 기존 강의실 재사용 가능
		    if(!room.isEmpty() && tq.s >= room.peek()) {
		        room.poll();
		    }

		    // 강의 종료 시간 추가
		    room.add(tq.t);
		}

		System.out.println(room.size());
	}

}
