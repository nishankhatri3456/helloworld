import java.util.Scanner;
public class add {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter number");
int a = sc.nextInt();
int sum =0;
while(a!=0){
    int b = a%10;
    
    sum =sum+b;
    a/=10; 
    
}
System.out.println("sum of digit is " + sum);
    
}
    

}