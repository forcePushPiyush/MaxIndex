public class maxIndex {
    int maxIndexDiff(int[] arr) {
        int lmin[] = new int[arr.length] , rmax[] = new int[arr.length];
        lmin[0]=arr[0];
        rmax[arr.length-1]=arr[arr.length-1];
        for(int i=1;i<arr.length;i++){
            lmin[i]=Math.min(lmin[i-1], arr[i]);
        }
        for(int i=arr.length-2;i>=0;i--){
            rmax[i]=Math.max(rmax[i+1], arr[i]);
        }
        int a=0;
        int b=0;
        int res=0;
        int count=0;
        while(a<arr.length && b<arr.length){
            if(lmin[a]<=rmax[b]){
                count=b-a;
                res=Math.max(count, res);
                b++;
            }else{
                a++;
            }
        }return res;
    }
}
