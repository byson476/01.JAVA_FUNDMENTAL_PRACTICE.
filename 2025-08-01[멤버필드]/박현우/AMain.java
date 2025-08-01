
public class AMain {
	public static void main(String[] args) {
		A a =new A();
		
		a.i = 10;
		a.j = 11;
		
		System.out.println("값 출력(i)"+a.i);
		System.out.println("값 출력(j)"+a.i);
		
		a.i(8);
		
		a.j(11);
		
	}
}
