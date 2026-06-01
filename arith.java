import java.util.Scanner;
class arith{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the 1st number:");
int a=sc.nextInt();
System.out.println("enter the 2nd number:");
int b=sc.nextInt();
System.out.println("enter the opertors:");
int operators=sc.nextInt();

switch(operators)
{
case 1:
System.out.println("ADDITION"+(a+b));
break;
case 2:
System.out.println("SUBRACTION"+(a-b));
break;
case 3:
System.out.println("MULTIPLY"+(a*b));
break;
case 4:
System.out.println("DIVISION"+(a/b));
break;
default:
System.out.println("invalid day");

}
}
}

