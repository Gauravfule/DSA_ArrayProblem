public class RepeatMissingno {
    public static void main(String[] args) {
        int a[][]={{9,1,7},{8,9,2},{3,4,6}};
        int n=a.length;
        int count =0;

        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                for(int k=0;k<=n;k++){
                    if(a[i][j]==a[j][k]){
                        count++;
                    }
                }
            }
        }
    }
}
