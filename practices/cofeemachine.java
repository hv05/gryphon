package practices;


class boilwater extends Thread {
	public void run() {
		System.out.println("water is boiling ");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("water is ready \n");
	}
}


class boilmilk extends Thread {
	public void run() {
		System.out.println("milk is boiling ");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("milk is ready \n");
	}
}

class grindcoffee extends Thread {
	public void run() {
		System.out.println("grinding coffee beans");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("coffee powder is ready \n");
	}
}






public class cofeemachine {
	public static void main(String args []) {
		grindcoffee coffee = new grindcoffee();
		boilmilk milk = new boilmilk();
		boilwater water = new boilwater();
		
		coffee.start();
		
		try {
			coffee.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
			
		}
milk.start();
		
		try {
			milk.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
			
		}
		
water.start();
		
		try {
			water.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
			
		}
		
		System.out.println("coffee is ready");
	}

}
