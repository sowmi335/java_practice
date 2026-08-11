import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        String s= scn.nextLine();//101
        int ans =0;
        int pow=1;
        for(int i=s.length()-1;i>=0;i--){
            ans=(s.charAt(i)-'0')*pow+ans;
            //(s.charAt(i)-'0')if we donot write this s.charAt(i)is take the ascii value
            pow=pow*2;
        }
        System.out.println(ans);//ans=5
    }
}
