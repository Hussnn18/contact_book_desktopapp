package ui;
/*
public class pro {
	public static int fibbo(int i,int a,int b) {
		if(i<10) {
			System.out.println(a+" ");
			int t=a;
			a=b;
			b=t+b;
			i++;
			return fibbo(i,a,b);
			}
		else {
			return 0;
		} 
	}
	public static void main(String[] args) {
		System.out.println("Husanpreet Singh\nURN: 2302551");
		fibbo(0,0,1);
	}

}
import java.util.Scanner;
public class pro {
	public static void isprime(int m){
	    if(m>=200){return;}
	        boolean pr=true;
	        for(int i=2;i<m;i++)
	        {
	            if(m%i==0){
	                pr=false;
	                break;
	            }
	        }
	            
	            if(pr){
	                System.out.print(m+" ");
	              
	            }
	            if(m==110) { System.out.println();}
	           isprime(m + 1);
	    }
	public static void main(String[] args) {
	    //Scanner scan=new Scanner(System.in);
	    System.out.println("Husanpreet Singh\nURN: 2302551");
	    isprime(2);
	}
}
class pro {
    public static void main(String[] args) {
        int rows =6;
        System.out.println("Husanpreet Singh\nURN: 2302551");
        for(int i =0;i<rows;i++){
            for(int j=0;j<rows-i;j++){
                System.out.print(" ");
            }
            for(int k=0;k<(i*2)-1;k++){
                    System.out.print("*");
                }
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
import java.util.Scanner;
class pro {
    public static void main(String[] args) {
    	System.out.println("Husanpreet Singh\nURN: 2302551");
        int res=0,rem=0;
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter whatever number you want:");
        int a=scan.nextInt();
        int num=a;
        while(num>0){
            rem=num%10;
            res=res+rem;
            num=num/10;
        }
        System.out.println("Sum of digits of given number:"+res);
    }
}
import java.util.Scanner;
class pro {
    public static void main(String[] args) {
        int res=0,rem=0;
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter whatever you want:");
        int a=scan.nextInt();
        int num=a;
        while(num>0){
            rem=num%10;
            res=res*10+rem;
            num=num/10;
        }
        if(res==a){
            System.out.println("Yess,It is palindrome number.");
        }
        else{
            System.out.println("No,It's not palindrome number.");
        }
    }
}*/
import java.util.Scanner;
class pro {
    public static void main(String[] args) {
        int res=0,rem=0;
        System.out.println("Husanpreet Singh\nURN: 2302551");
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter whatever you want:");
        int a=scan.nextInt();
        int num=a;
        while(num>0){
            rem=num%10;
            res=res+(rem*rem*rem);
            num=num/10;
        }
        if(res==a){
            System.out.println("Yess it is armstrong number.");
        }
        else{
            System.out.println("No it's not armstrong number.");
        }
    }
}