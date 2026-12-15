//WAP to Find the addition of first N natural numbers
import java.util.*;
public class NaturalNo{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int i=1;
int n;
int sum=0;
System.out.println("enter number: ");
n=sc.nextInt();
do{
sum=sum+i;
i++;
}
while(i<=n);
System.out.println("Addition of first N natural numbers: "+sum);
}
}
