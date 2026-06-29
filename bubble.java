import java.util.Arrays;

public class bubble {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n[]= {5,7,6,4,3,2,8,9,6};
		bubblesort(n);
		        System.out.print("I\nlove\nCodechef");
		  
	}
     static void bubblesort(int []arr) {
    	 for(int i=0;i<arr.length;i++) {
    		 boolean swapped=false;
    		 for(int j=1;j<arr.length-i;j++) {
    			 if(arr[j]<arr[j-1]) {
    				 int temp=arr[j];
    				 arr[j]=arr[j-1];
    				 arr[j-1]=temp;
    				 swapped=true;
    			 }
    		 }
    		 if(!swapped) {
    			 break;
    		 }
    	 }
     }
}
