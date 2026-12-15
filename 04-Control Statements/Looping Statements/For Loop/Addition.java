//For Loop
//WAP to Find the addition of first N natural numbers.

import java.util.*;
public class Addition{
public static void main(String args[]){
int sum=0;
int i;
int n;
Scanner sc=new Scanner(System.in);
System.out.println("Enter any natural number: ");
n=sc.nextInt();
for(i=0;i<=n;i++){
System.out.println("Entered natural numbers are: "+i);
sum=sum+i;
}
System.out.println("addition of first N natural numbers: "+sum);
}
}