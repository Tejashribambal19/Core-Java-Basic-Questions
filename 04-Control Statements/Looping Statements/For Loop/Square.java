//For Loop
//WAP to Print the squares of numbers from 1 to N

import java.util.*;
public class Square{
public static void main(String args[]){
int i;
int n;
int square;
Scanner sc=new Scanner(System.in);
System.out.println("Enter number: ");
n=sc.nextInt();
for(i=1;i<=n;i++)
{
square=i*i;
System.out.println("Square of " + i + " = " + square);
}
}
}