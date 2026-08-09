import java.util.*;
public class Main{
    public static void main(String[] args){
        StringBuilder str=new StringBuilder();
        str.append("abcd");
        str.append('e');
        str.append("fgh");
        System.out.println(str);
        System.out.println("Length of str:"+str.length());
        System.out.println("Character at idx 4:"+str.charAt(4));
        str.setCharAt(5,'Z');//replace f with Z;
        System.out.println("Upadate the 5th index with Z : "+str);
       str.insert(6,'Y');// just added no element is replaced;
        System.out.println("UPdation:"+str);
        String sb=str.toString();//here string built is converted into string
        //string built is clss string is keyword these can only be done in string bult only
        
        System.out.println(sb);
    }
    
}
