import java.util.*;
public class Main{
    public static void PrintArrayList(ArrayList<Integer> arr){  
        for(int i=0;i<arr.size();i++){
            System.out.print(arr.get(i)+" ");
        }
        System.out.println(" ");
    }
    
    public static void updateofindex(ArrayList<Integer> arr,int idx,int newvalue){
        arr.set(idx,newvalue);
    }
    public static void main(String[] args){
        ArrayList<Integer> arr =new ArrayList<>();
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(50);
        System.out.println("ArrayList:");
        PrintArrayList(arr);
        arr.remove(3);
         System.out.println("ArrayList After deletion of 3rd index:");
        PrintArrayList(arr);
       // arr.set(3,300);
       updateofindex(arr,3,300);
        System.out.println("ArrayList After update of 3rd index:");
        PrintArrayList(arr);
        arr.add(50);
        System.out.println("Final Array: ");
         PrintArrayList(arr);
    }
}
