import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
public  class Main{
    public static void find(String s){
        Set <Character> set= new HashSet();
        int left=0;
        int max=0;
        int start=0;
        for(int right=0; right < s.length(); right++){
           while(set.contains(s.charAt(right))){
               set.remove(s.charAt(left));
               left++;
           }
                 set.add(s.charAt(right));
                 if(right- left+1 >max){
                     start=left;
                     max=right-left + 1;
                     
                 }
        }
        System.out.println(s.substring(start, start +max));
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        String s=sc.nextLine();
        find(s);
    }
}