
import java.util.*;

// Find the element is array
public class ArrayFindEle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no Find the Array= ");
        int k=sc.nextInt();
        int a[]={10,20,30,40};
        for(int i=0;i<a.length;i++){
            if(a[i]==k){
                System.out.println("The Elements K are index number=  "+i);
            }
            
        }

    }
    
}
