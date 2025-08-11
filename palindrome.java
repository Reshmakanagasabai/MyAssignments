package week1.day2;

public class palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int num = 34543;
       int temp = num;
       int rev=0;
       for(int i=num;i>0;i=i/10) {
    	   int d=i%10;
    	   rev=(rev*10)+d;
       }
       if(temp==rev) System.out.println("Palindrome");
	}

}
