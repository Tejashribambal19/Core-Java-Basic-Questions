//Do-While
//WAP to input number and find factorial of number.

import java.util.*;
public class Factorial{
public static void main(String args[]){

Scanner sc = new Scanner(System.in);
int i=1,n,fact=1;
System.out.println("Enter any number: ");
n=sc.nextInt();
do{
fact=fact*i;
i++;
}
while(i<=n);
System.out.println("Factorial of a number: "+fact);
}
}