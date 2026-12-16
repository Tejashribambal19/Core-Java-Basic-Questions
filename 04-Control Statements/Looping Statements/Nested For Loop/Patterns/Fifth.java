//WAP to print following Structures
/*
    *
   **
  ***
 ****
*****
*/

import java.util.*;
public class Fifth{
public static void main(String args[]){
int r,c,s;  //s-spacing
for(r=1;r<=5;r++){
	for(s=1;s<=(5-r);s++){
	System.out.print(" ");
	}
		for(c=1;c<=r;c++){
		System.out.print('*');
		}
System.out.println();
}
}
}

