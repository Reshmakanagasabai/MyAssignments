package week1.day2;

public class Primenumber {

	public static void main(String[] args) {
		
       int num= 5;
       int count =0;
       for(int i=1;i<=num;i++) {
    	   if(num%i==0) {
    		   count++;
    	   }
       }
	
   if(count==2) System.out.print(num+" is Prime number");
   else System.out.print(num+" is not a Prime number");
}
}
