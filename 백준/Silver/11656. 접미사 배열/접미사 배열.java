import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        List<String> list = new ArrayList<>();
        for(int i=0;i<str.length();i++){
            String x= str.substring(i,str.length());
            list.add(x);
       //     System.out.println(x);
        }

        list.sort((x,y)->{
            return x.compareTo(y);
        });
        
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }
        
    }
    
}