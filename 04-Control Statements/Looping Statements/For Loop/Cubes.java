//For Loop
//WAP to Print the cubes of numbers from N to 1
import java.util.*;
public class Cubes{
public static void main(String args[]){
int i;
int n;
int cubes;
Scanner sc=new Scanner(System.in);
System.out.println("Enter number: ");
n=sc.nextInt();
for(i=n;i>=1;i--){
cubes=i*i*i;
System.out.println("Cubes of " + i + " = " + cubes);
}
}
}