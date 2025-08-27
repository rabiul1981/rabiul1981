package usa_java_class_24;

public class Mul_dim_array {

	public static void main(String[] args) {
		
		Object a[][]=new Object[4][4];
		
		a[0][0]="Mohammad";
		a[0][1]="Rabiul";
		a[0][2]="Awal";
		a[0][3]="Bhuiyan";
		
		a[1][0]="---My company:--------";
		a[1][1]="Incepta";
		a[1][2]="Pharmaceuticals";
		a[1][3]="Limited";
				
			System.out.println(a[1][1]);	
		
		for(int x=0;x<a.length;x++) {
			for(int y=0;y<a[0].length;y++) {
				System.out.println(a[x][y]);
			}
		}
		
		
		for(Object c[]:a) {
			for(Object d:c) {
				System.out.println("The object index is "+ d);
				
			}
		}
				
	}

}
