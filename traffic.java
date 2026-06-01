import java.util.Scanner;
class traffic{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the code:");
/*String code=sc.next();
switch(code)
{
case "R":
System.out.println("STOP");
break;
case "G":
System.out.println("GO");
break;
case "Y":
System.out.println("READY");
break;
default:
System.out.println("invalid code");

}
}
}*/
char code=sc.next().charAt(0);
switch(code)
{
case 'R':
System.out.println("STOP");
break;
case 'G':
System.out.println("GO");
break;
case 'Y':
System.out.println("READY");
break;
default:
System.out.println("invalid code");

}
}
}