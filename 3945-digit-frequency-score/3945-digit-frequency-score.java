class Solution {
    public int digitFrequencyScore(int n) {
        int[] arr=new int[10];
        Arrays.fill(arr,0);
        int digit=0;
        while(n>0){
            digit=n%10;
            arr[digit]++;
            n=n/10;
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                // System.out.println(i+" "+arr[i]);
                sum+=i*arr[i];
            }
        }
        return sum;
    }
}