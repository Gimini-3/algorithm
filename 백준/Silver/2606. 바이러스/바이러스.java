import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException{
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int r = Integer.parseInt(br.readLine());
        List<Integer>[] graph = new ArrayList[n+1];
        for(int i=0;i<n+1;i++){
            graph[i]= new ArrayList<>();
        }
        StringTokenizer st ;
        for(int i=0;i<r;i++){
            st = new StringTokenizer(br.readLine());
            int x= Integer.parseInt(st.nextToken());
            int y= Integer.parseInt(st.nextToken());
            graph[x].add(y);
            graph[y].add(x);
        }
        int[] visited = new int[n+1];
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addLast(1);
        visited[1]=1;
        int cnt = 0;
        while(!dq.isEmpty()){
            int now = dq.pop();
            for(int i=0;i<graph[now].size();i++){
                int next = graph[now].get(i);
                if(visited[next]==1)continue;
                dq.add(next);
                visited[next]=1;
                cnt++;
            }
        }
        System.out.println(cnt);
    }
}