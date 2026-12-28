class Solution {
    public int minLights(int[] arr) {
        int n=arr.length;
        int[] d=new int[n+1];
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                int l=Math.max(0,i-arr[i]);
                int r=Math.min(n-1,i+arr[i]);
                d[l]++;
                if(r+1<n) d[r+1]--;
            }
        }
        int c=0;
        int res=0;
        for(int i=0;i<n;i++){
            c+=d[i];
            if(c==0){
                res++;
                int p=Math.min(i+1,n-1);
                int l=Math.max(0,p-1);
                int r=Math.min(n-1,p+1);
                d[l]++;
                if(r+1<n) d[r+1]--;
                c++;
            }
        }
        return res;
    }
}