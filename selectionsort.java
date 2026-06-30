import java.util.Arrays;

public class selectionsort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   int ans[]= {-3,9,-6,5,0,76,56,433,3456,7789,1};
          selection(ans);
      System.out.print(Arrays.toString(ans));
      }
static void selection(int arr[]) {
	for(int i=0;i<arr.length;i++) {
		int last=arr.length-i-1;
		int maxvalue=maxsearch(arr,0,last);
		swap(arr,maxvalue,last);
		}
}
static void swap(int arr[],int first,int last) {
	int temp=arr[first];
	arr[first]=arr[last];
	arr[last]=temp;
}
static int maxsearch(int arr[],int start,int last) {
	int max=start;
	for(int j=start;j<=last;j++){
		if(arr[max]<arr[j])
			max=j;
	}
	return max;
}
}
