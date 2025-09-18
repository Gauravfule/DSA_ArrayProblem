public class ArraySingleNumber {
    public static void main(String[] args) {
        int []nums={2,2,1,1,4,3,3};
        int result=0;  //(x^0=x )
        for(int i=0;i<nums.length;i++){
            result=result^nums[i];
        }
        System.out.println(result);
    }
    
}
