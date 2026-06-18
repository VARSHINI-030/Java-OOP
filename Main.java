import java.util.Scanner;
class Sum{
   int s=0;
   int add(int n){
     while(n!=0){
      int n1=n%10;
      s+=n1;
      n=n/10;     }
   return s;

}}
public class Main{
       public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter num");
       int n=sc.nextInt();
       Sum a=new Sum();
       int r= a.add(n);
       System.out.println(r);

       }
       }
