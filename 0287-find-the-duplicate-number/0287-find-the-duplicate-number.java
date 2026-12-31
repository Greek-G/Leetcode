class Solution {
    public int findDuplicate(int[] n) {
        int slow=0;
        int fast=0;
        do{
            slow=n[slow];
            fast=n[fast];
            fast=n[fast];
        }while(fast!=slow);

        slow=0;
        while(slow!=fast){
            slow=n[slow];
            fast=n[fast];

        }

        return slow;
    }
}