public class ArrayMergeSort {
    public static void main(String[] args) {
        int a[]={1,2,3,0,0,0};
        int b[]={2,5,6};
        int m=3;
        int n=3;
        int idx=m+n-1;
        int i=m-1;
        int j=n-1;
        while(i>=0 &&j>=0){
            if(a[i]>=b[j]){
                a[idx]=a[i];
                idx--;
                i--;
            }
            else{
                a[idx]=b[j];
                idx--;
                j--;
            }
        }
        while(j>=0){
            a[idx]=b[j];
            idx--;
            j--;
        }
        
        for(int k=0;k<=a.length;k++){
            System.out.println(a[k]);
        }



    }
    
}
