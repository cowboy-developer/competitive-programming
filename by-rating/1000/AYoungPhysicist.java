import java.util.*;

public class AYoungPhysicist{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int [][] a = new int [n][3];
        int [] helper = new int [3];

        for(int i=0; i<n; ++i)
            for(int j=0; j<3; ++j){
                a[i][j]=sc.nextInt();
                helper[j]+=a[i][j];
            }
        
        boolean flag = true;
        for(int i=0; i<3; ++i){
            if(helper[i]!=0)
                flag=false;
        }

        if(flag)
            System.out.println("YES");
        else
            System.out.println("NO");

        sc.close();
    }
}