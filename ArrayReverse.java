// Algo the reverse the array
import  java.util.*;
public class ArrayReverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // size of array input
        System.out.println("Enter the size of array= ");
        int size=sc.nextInt();
        int arr[]=new int[size];
        
        // for loop input the element in array
        System.out.println("Enter the element of arrar up to"+size+"");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int start=0,end=size-1;

        while (start<end){
            int temp =arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;
        }   

        // print the revers array
        System.out.println("Reverse Array");
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }

    }
    
}
