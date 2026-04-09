import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String name=sc.next();
        StringBuilder sb=new StringBuilder(name);
        sb=sb.reverse();
        if(name.equals(sb.toString())){  
                System.out.println("Yes");  
        }
        else {
            System.out.println("No");
        }
        
    }
}



