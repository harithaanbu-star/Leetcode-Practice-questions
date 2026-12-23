class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int arr2[] = new int[nums2.length];
        int arr1[] = new int[nums1.length];
        Stack<Integer> st = new Stack<>();
        for(int i=nums2.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums2[i]){
                st.pop();
            }if(st.isEmpty()){
                arr2[i]=-1;
            }
            else{
                arr2[i]=st.peek();
            }
            st.push(nums2[i]);
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums2.length;i++){
            map.put(nums2[i],arr2[i]);
        }
        for(int i=0;i<nums1.length;i++){
            arr1[i]=map.get(nums1[i]);
        }
        return arr1;
    }
}