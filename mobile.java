package week1.day1;

public class mobile {
	public void makeCall() {
		String mobileModel = "vivo";
	 float mobileWeight = 145;
		System.out.println("mobileModel:"+mobileModel);
		System.out.println("mobileweight:"+mobileWeight);
	}
	public void sendMsg() {
		boolean isFullCharged = true;
		int mobileCost = 90000;
		System.out.println("Is the mobile fully charged:"+isFullCharged);
		System.out.println("mobilecost:"+mobileCost);
	}

	public static void main(String[] args) {
		mobile obj = new mobile();
		obj.makeCall();
		obj.sendMsg();
		System.out.println("This is my mobile");

	}

}
