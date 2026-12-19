
class Solution {
    public int reversePairs(int[] nums) {
        return mergeSort(nums , 0 , nums.length-1);
    }

    public static int mergeSort(int[] nums, int si , int ei){
        if(si>=ei){
            return 0;
        }
        int count = 0;
        int mid = si + (ei-si)/2 ;
        count+= mergeSort(nums,si,mid); //left
        count+= mergeSort(nums,mid+1,ei); //right
        count+= countPairs(nums,si,mid,ei); //reverse pairs

        merge(nums,si,mid,ei);
        return count;

    }
    public static void merge(int[] nums , int si , int mid , int ei){
        int i = si;
        int j = mid+1;
        int k = 0 ;

        int[] temp = new int[ei-si+1];

        while(i<=mid && j<=ei){
            if (nums[i]<=nums[j]){
                temp[k] = nums[i];
                i++;
            }
            else{
                temp[k] = nums[j];
                j++;
            }
            k++;
        }

        while(i<=mid){
            temp[k++] = nums[i++];
        }

        while(j<=ei){
            temp[k++] = nums[j++];
        }

        for (int x=0 ; x<temp.length ; x++){
            nums[si+x] = temp[x];

        }
    }

    public static int countPairs(int[] nums , int si , int mid , int ei){
        int count=0;
        int right = mid+1;
        for (int left = si ; left<=mid ; left++){
            while(right<=ei && (long)nums[left] > 2L * nums[right]){
                right++;
            }

            count+= right - (mid+1);
        }
        return count;
    }



        




    



    
     


}
