import java.util.*;
class Main {
    public static int[] union(int arr[],int brr[]){
        int n=arr.length,m=brr.length;
        int crr[]=new int[n+m];
        for(int i=0;i<n;i++){
            crr[i]=arr[i];
        }
        for(int i=0;i<m;i++){
        crr[i+n]=brr[i];
        }
        Arrays.sort(crr);
        return crr;
    }
    public static void main(String args[]){
        int[] arr={1,2};
        int[] brr={3,4,5};
        int[] result=union(arr, brr);
        System.out.println(Arrays.toString(result));
    }
    
}
