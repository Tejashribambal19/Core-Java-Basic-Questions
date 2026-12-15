//For Loop
//WAP to Find the addition of first N Odd numbers.

import java.util.*;
public class OddAddition{
public static void main(String args[]){
int sum=0;
int i;
int n;
Scanner sc=new Scanner(System.in);
System.out.println("Enter any number: ");
n=sc.nextInt();
for(i=0;i<=n;i+=2){
System.out.println("Odd numbers are: "+i);

sum=sum+i;
}
System.out.println("addition of first N odd numbers: "+sum);
}
}