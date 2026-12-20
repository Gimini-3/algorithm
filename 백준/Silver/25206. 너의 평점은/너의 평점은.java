import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        HashMap<String,Float> map = new HashMap<>();
        map.put("A+",4.5f);
        map.put("A0",4.0f);
        map.put("B+",3.5f);
        map.put("B0",3.0f);
        map.put("C+",2.5f);
        map.put("C0",2.0f);
        map.put("D+",1.5f);
        map.put("D0",1.0f);
        map.put("F", 0.0f);
        float sum = 0.0f;
        float sum2 = 0.0f;
        for(int i=0;i<20;i++){
            st=new StringTokenizer(br.readLine());
          st.nextToken();
            float f= Float.parseFloat(st.nextToken());
            String grade = st.nextToken();
            if(grade.equals("P")){
                continue;
            }
            sum+=f*map.get(grade);
            sum2+=f;
        }

        System.out.println(sum/sum2);
    }
}