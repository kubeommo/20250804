package sec01.exam04;

public class B1Ex {

	public static void main(String[] args) {
		double x = 3.14;
		int y = (int) x;
		A1 a1 = new B1();
		a1.run();
		
		B1 b1 = (B1) a1;
		b1.methodB1();
	}

}
