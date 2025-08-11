package week1.day2;

public class secondlargestnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int arr[]	= { 10, 2, 1,8, 5};
     int max=0;
     for(int i=0;i<arr.length;i++) {
    	 if(arr[i]>max)
    		 max=arr[i];
     }
     int secondmax=0;
     for(int i=0;i<arr.length;i++) {
    	 if(arr[i]>secondmax && arr[i]!=max) {
    		 secondmax=arr[i];
    	 }
     }
     System.out.print(secondmax);
	}
	

}
