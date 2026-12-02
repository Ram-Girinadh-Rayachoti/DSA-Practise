package DsaProblems;

public class TrappingRainWater {
    public static void main(String[] args) {
        int[] arr = {4, 2, 0, 3, 2, 5};
        int water = trap(arr);
        System.out.println("Trapped water is : "+water);
    }

    private static int trap(int[] arr) {
        int n = arr.length;
        int leftMax = 0;
        int rightMax = 0;
        int left = 0;
        int right = n-1;
        int water = 0;
        while(left<=right){
            if(arr[left]<arr[right]){
                if(arr[left]>leftMax){
                    leftMax=arr[left];
                } else {
                    water+=leftMax-arr[left];
                }
                left++;
            } else {
                if(arr[right]>rightMax){
                    rightMax=arr[right];
                } else {
                    water+=rightMax-arr[right];
                }
                right--;
            }
        }
        return water;
    }
}
