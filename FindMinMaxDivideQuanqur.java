public class FindMinMaxDivideQuanqur {
    public static void main(String[] args) {
        int[] arr={100,80,2,5,9};
        int n=arr.length-1;
        int[] ans=FindMinMax(0,n,arr);
        System.out.println("Min= "+ans[0]+" and Max= "+ans[1]);
    }

    private static int[] FindMinMax(int start, int end, int[] arr) {

        for(int i=start;i<=end;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int n=end-start+1;
        if(n==1){
            return new int[]{arr[start],arr[end]};
        }

        if(n==2){
            if(arr[start]<arr[end]){
                return new int[] {arr[start],arr[end]};
            }else{
                return new int[]{arr[end],arr[start]};
            }
        }

        int mid=start+(end-start)/2;

        int[] leftSide=FindMinMax(start,mid,arr);

        int[] rightSide=FindMinMax(mid+1,end,arr);

        int finalMin=Math.min(leftSide[0],rightSide[0] );

        int finalMax=Math.max(leftSide[1],rightSide[1]);

        return new int[]{finalMin,finalMax};
    }
}
