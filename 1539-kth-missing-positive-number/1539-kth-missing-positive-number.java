class Solution {
    public int findKthPositive(int[] arr, int k) {
        if(k < arr[0]) return k;
        int n = 0;
        int track[] = new int[arr.length];
        for(int i = 0;i<arr.length;i++){
            int count  = (arr[i]-n) -1;
            track[i] = count;
            n = arr[i];
        }

        for(int i=0;i<arr.length;i++){
            System.out.println(track[i] + "," +k);
            if(k-track[i] < 0){
                return arr[i-1]+k;
            }
            if(k-track[i]==0){
                return arr[i]-1;
            }
            k-=track[i];
        }
        return arr[arr.length-1]+k;
    }
}