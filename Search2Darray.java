public class Search2Darray {
    public static void main(String[] args) {
        int a[][]={{1,2,3},{4,5,6},{7,8,9}};
        int item=3;
        int n=a.length;
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                if(a[i][j]==item){
                    System.out.println("True");
                }
                else{
                    System.out.println("Flase");
                }


            }
        }
    }
}
