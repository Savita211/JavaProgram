package interview;

import java.util.Arrays;

public class SumArray {
 public static void main(String[] args) {
	 int[] arr= {1,2,3,4,5,6,7};
	 int sum=6;
	 Arrays.sort(arr);
	 for(int i=0;i<arr.length;i++){
		for(int j=i+1;j<arr.length;j++) {
			if(arr[i]+arr[j]==sum) {
				System.out.println(arr[i]+""+arr[j]+"="+sum);
			}else if(arr[i]+arr[j]>sum){
				break;
			}
		}
	 }
	 
 }
}
