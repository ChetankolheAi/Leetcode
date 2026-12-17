class KthLargest {

    int k;
    List<Integer> li;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        li = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            li.add(nums[i]);
        }
        Collections.sort(li);
    }
    
    public int add(int val) {
        int i = 0;
        while(i<li.size() && li.get(i)<val){
            i++;
        }
        li.add(i,val);
        int index = li.size()-k;
        return li.get(index);
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */