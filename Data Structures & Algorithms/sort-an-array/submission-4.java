class Solution {
    public int[] sortArray(int[] nums) {
   devide(0,nums.length-1,nums);
return nums;
    }

    private static void devide(int start, int end, int[] nums) {

        if(start==end){
            return;
        }
        int mid=(start+end)/2;
        devide(start,mid,nums);
        devide(mid+1,end,nums);
        conqure(start,mid,end,nums);

    }

    private static void conqure(int start, int mid, int end, int[] nums) {

        int[] array=new int[end-start+1];//?
int pt1=start;//?
int pt2=mid+1;//?
int k=0;
        while(pt1<=mid && pt2<=end ){
            if(nums[pt1]<=nums[pt2]){
                array[k++]=nums[pt1];
                pt1++;
            }else{
                array[k++]=nums[pt2];
                pt2++;
            }
        }

        while(pt1<=mid){//?
            array[k++]=nums[pt1];
            pt1++;
        }
        while(pt2<=end){
            array[k++]=nums[pt2];
            pt2++;
        }
        for(int i=0;i<array.length;i++){
            nums[start+i]=array[i];
        }
    }
}