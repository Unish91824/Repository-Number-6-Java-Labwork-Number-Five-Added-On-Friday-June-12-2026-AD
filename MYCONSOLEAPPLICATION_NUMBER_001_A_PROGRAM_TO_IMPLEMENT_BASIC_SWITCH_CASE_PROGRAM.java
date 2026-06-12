import java.util.Scanner;
public class MYCONSOLEAPPLICATION_NUMBER_001_A_PROGRAM_TO_IMPLEMENT_BASIC_SWITCH_CASE_PROGRAM{
    public static void displayTheProcessedResults(int myFirstNumber,int mySecondNumber,int sumOfTwoNumbers,int differenceOfTwoNumbers,int multiplicationOfTwoNumbers,int divisionOfTwoNumbers){
        int myChoiceOfOption;
        Scanner sc = new Scanner(System.in);
        System.out.println("\n*****Choice Of Options.\n");
        System.out.println("\n1.Display Two Numbers.\n");
        System.out.println("\n2.Display The Sum Of Two Numbers.\n");
        System.out.println("\n3.Display The Difference Of Two Numbers.\n");
        System.out.println("\n4.Display The Multiplication Of Two Numbers.\n");
        System.out.println("\n5.Display The Division Of Two Numbers.\n");
        System.out.println("\n6.Exit The System.\n");
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter your choice of option?\n");
        myChoiceOfOption = sc.nextInt();
        switch(myChoiceOfOption){
            case 1:{
                System.out.println("\nHello Administrator Mr.Younish Gautam,The first number is:"+myFirstNumber);
                System.out.println("\nHello Administrator Mr.Younish Gautam,The second number is:"+mySecondNumber);
                break;
            }
            case 2:{
                System.out.println("\nHello Administrator Mr.Younish Gautam,The sum of two numbers is:"+sumOfTwoNumbers);
                break;
            }
            case 3:{
                System.out.println("\nHello Administrator Mr.Younish Gautam,The difference of two numbers is:"+differenceOfTwoNumbers);
                break;
            }
            case 4:{
                System.out.println("\nHello Administrator Mr.Younish Gautam,The multiplication of two numbers is:"+multiplicationOfTwoNumbers);
                break;
            }
            case 5:{
                System.out.println("\nHello Administrator Mr.Younish Gautam,The division of two numbers is:"+divisionOfTwoNumbers);
                break;
            }
            case 6:{
                System.out.println("\nHello Administrator Mr.Younish Gautam,We are planning to exit the system.\n");
                break;
            }
            default:{
                System.out.println("\nHello Administrator Mr.Younish Gautam,The choice you have made doesnot fall on the option.\n");
                break;
            }
        }
    }
    public static void processTheEnteredInformation(int myFirstNumber,int mySecondNumber){
        int sumOfTwoNumbers,differenceOfTwoNumbers;
        int multiplicationOfTwoNumbers,divisionOfTwoNumbers;
        sumOfTwoNumbers = myFirstNumber + mySecondNumber;
        differenceOfTwoNumbers = myFirstNumber - mySecondNumber;
        multiplicationOfTwoNumbers = myFirstNumber * mySecondNumber;
        divisionOfTwoNumbers = myFirstNumber / mySecondNumber;
        displayTheProcessedResults(myFirstNumber,mySecondNumber,sumOfTwoNumbers,differenceOfTwoNumbers,multiplicationOfTwoNumbers,divisionOfTwoNumbers);
    }
    public static void main(String[] args){
        int myFirstNumber,mySecondNumber;
        Scanner sc = new Scanner(System.in);
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter the first number?\n");
        myFirstNumber = sc.nextInt();
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter the second number?\n");
        mySecondNumber = sc.nextInt();
        processTheEnteredInformation(myFirstNumber,mySecondNumber);
        sc.close();
    }
}