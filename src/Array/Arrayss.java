package Array;

import java.util.Scanner;

public class Arrayss {
    Scanner scanner=new Scanner(System.in);
public void input(int []a){
    System.out.println("Enter"+a.length+"elements");
    for(int i=0; i<a.length;i++)
        a[i]=scanner.nextInt();
}

    }
