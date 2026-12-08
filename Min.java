import java.util.*;
public class Min
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    int n = sc.nextInt();
	    int[] arr = new int[n];
	    for(int i=0;i<n;i++){

	   		arr[i] = sc.nextInt();
		}
	    	int min = arr[0];
			
	    for(int i=1;i<n;i++){
	       
	        if(min>arr[i]){
	            min = arr[i];
	        }
		}
		System.out.println("The minimum of the elements is : "+min);

		int max = arr[0];
		for(int i=1;i<n;i++){
			if(max<arr[i]){
				max = arr[i];
			}
		}
		System.out.println("The maximum of the elements is : "+max);
		
	}
}