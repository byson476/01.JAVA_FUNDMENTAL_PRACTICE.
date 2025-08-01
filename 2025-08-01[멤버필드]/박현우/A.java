
public class A {
	int i;
	int j;
	
	
	void i(int i) {
		for (int t =1; t<i; t++) {
			for(int y =2; y <i; y++) {
				if(t==7 && y ==7) {
					System.out.printf("%d x %d = %3d  ",y,t,y*t);
				}
			}
		}
		System.out.println();
	}
	void j(int j) {
		for (int t =1; t<j-1; t++) {
			for(int y =2; y <j-1; y++) {
				if(t==9 && y ==9) {
					System.out.printf("%d x %d = %3d  ",y,t,y*t);
				}
			}

		}
	}
	
}
