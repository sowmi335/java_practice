import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		int n=scn.nextInt();
		String ans = " ";
		while(n>0){
		    int t=n%2;
		    ans=t+ans;//since ans is string the incoming t is append .If w take int it will be added
		    n= n/2;
		}
		System.out.println(ans);
	}
}
