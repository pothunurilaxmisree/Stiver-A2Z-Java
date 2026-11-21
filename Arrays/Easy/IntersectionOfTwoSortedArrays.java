class Solution {
    public int[] intersectionArray(int[] nums1, int[] nums2) {
        int i=0,j=0;
        ArrayList<Integer> res = new ArrayList<>();
        while(i<nums1.length && j<nums2.length){
            if(nums1[i] == nums2[j]){
                res.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i]<nums2[j]){
                i++;
            }
            else{
                j++;
            }
        }
        int[] result = res.stream().mapToInt(k -> k).toArray();
        return result;
    }
}