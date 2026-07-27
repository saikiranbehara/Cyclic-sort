import java.util.*;
import java.sql.*;
public class cyclesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   int ans[]= {4,3,2,7,8,2,3,1};
      cyclesort(ans);
   System.out.println(Arrays.toString(ans));
	}
    public static void cyclesort(int []nums) {
    	int i=0;
    	int n=nums.length;
    	while(i<n) {
    		int index=nums[i]-1;
    		if(nums[i]!=nums[index]) {
    			swap(nums,i,index);
    		}else {
    			i++;
    		}
    	}
    }
    public static void swap(int []arr,int first,int index) {
    	int temp=arr[first];
    	arr[first]=arr[index];
    	arr[index]=temp;
    }
}
