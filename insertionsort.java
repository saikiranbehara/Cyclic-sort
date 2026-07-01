import java.util.Arrays;

public class insertionsort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {5,6,7,8,9,5,4,3,2,13,34,45,34,33};
          insertion(arr);
          System.out.print(Arrays.toString(arr));
	}
	static void insertion(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j>0;j--) {
				if(arr[j]<arr[j-1]) {
					swap(arr,j,j-1);
				}else {
					break;
				}
			}
		}
	}
	static void swap(int arr[],int first,int last) {
		int temp=arr[first];
		arr[first]=arr[last];
		arr[last]=temp;
	}

}
