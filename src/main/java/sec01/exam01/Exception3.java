package sec01.exam01;

public class Exception3 {

	public static void method() throws ClassNotFoundException {
		Class.forName("fdsarewfsdaf");
	}
	public static void main(String[] args) {
		method();

	}

}
