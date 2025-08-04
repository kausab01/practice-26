import java.util.Scanner;

public class P0 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner a= new Scanner(System.in);
		
		
		System.out.println("Enter any int :");
        int i=Integer.parseInt(a.nextLine());
        System.out.println(" "+i);
        System.out.println("Enter any float :");
        float f=Float.parseFloat(a.nextLine());
        System.out.println(" "+f);
        System.out.println("Enter any char :");
        char c=a.nextLine().charAt(0);
        System.out.println(" "+c);
        System.out.println("Enter any double :");
        double d=Double.parseDouble(a.nextLine());;
        System.out.println(" "+d);
	
        System.out.println("Enter any string :");
        String s=a.nextLine();
        System.out.println(" "+s);
	}

}
