class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer>seen=new HashSet<>();
        //here seen I assumed has a blank paper where to add numbers what i see

        for (int i=0;i<nums.length;i++)
         {
            int number=nums[i];// 	Reads the number at the current index
            if(seen.contains(number))//that means if u have number in the papaer 
            {
                return true;
            }
            seen.add(number);
         }
         return false;



            }
}