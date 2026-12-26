import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        int[][] arr = new int[n][m];
        int min= Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            st= new StringTokenizer(br.readLine());
            for(int j=0;j<m;j++){
                arr[i][j]=Integer.parseInt(st.nextToken());
                min = Math.min(arr[i][j],min);
                max = Math.max(arr[i][j],max);
                
            }
        }

        int min_time = Integer.MAX_VALUE;
        int max_height = Integer.MIN_VALUE;
        for(int base=min;base<=max;base++){
            int sum =0; 
            int tem_b = b;
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if(arr[i][j]>=base){
                        sum+=(arr[i][j]-base)*2;
                        tem_b+=(arr[i][j]-base);
                    }else{
                        sum+=(base-arr[i][j]);
                        tem_b-=(base-arr[i][j]);
                    }
                }
            }
            if(tem_b<0)continue;
            if(sum<min_time){
                min_time=sum;
                max_height=base;
            }else if(sum==min_time){
                if(base>max_height){
                    min_time=sum;
                    max_height=base;
                }
            }
        }
        System.out.println(min_time+" "+max_height);
    }
}