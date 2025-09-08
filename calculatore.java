import java .util.Scanner;
public class calculatore {
    public static void main(String[]args){
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter first number: ");
      int op1 = sc.nextInt();
      System.out.println("Enter second number: ");
      int op2 = sc.nextInt();
      System.out.println("Enter operator(+, -, *, /): ");
      String op = sc.next();
      System.out.println(op1 + op + op2);
      switch(op){
        case "+":
        System.out.println("Result is :"+(op1+op2));
        break;
        case"-":
        System.out.println("Result is :"+(op1-op2));
        break;
        case"*":
        System.out.println("Result is :"+(op1*op2));
        break;
        case"/":
        if(op2 == 0){
            System.out.println("Cannot divide");
        }else{
        System.out.println("Result is :"+(op1 / op2));
        }
        break;
        default:
        System.out.println("invalid");
      }
    }
}
