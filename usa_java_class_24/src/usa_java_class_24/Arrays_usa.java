package usa_java_class_24;

public class Arrays_usa {

	public static void main(String[] args) {
		
		String abc []=new String[5];
		
		abc[1]="Incepta";
		abc[2]="Pharmaceuticals";
		abc[3]="Limited";
		
		for(String x:abc) {
			System.out.println("The value of index is "+ x);
		};
		
		System.out.println("------------------------------------------------");
		
		for (int x=0;x<abc.length;x++) {
			
			System.out.println("The value of index  " +x+" is "+ abc[x]);
		};
		

	}

}
