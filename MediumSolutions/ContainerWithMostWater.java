package MediumSolutions;
public class ContainerWithMostWater{
    public int maxArea(int[] height){
        int left = 0;
        int right = height.length-1;
        int maxArea=-1;
        while(left<right){
            int area = (right-left)*Math.min(height[left], height[right]);
            if(area>maxArea){
                maxArea=area;
            }
            if(height[left]<height[right]){
                left ++;
            }else{
                right--;
            }

        }
        return maxArea;

    }
}