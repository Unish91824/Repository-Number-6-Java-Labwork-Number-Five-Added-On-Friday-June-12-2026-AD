import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class MYCONSOLEAPPLICATION_NUMBER_004_A_PROGRAM_TO_IMPLEMENT_BASIC_SWITCH_CASE_OPERATIONS_IN_A_FILE{
    public static void processAndDisplayTheInformation(int myFirstNumber,int mySecondNumber)throws IOException{
        int myChoiceOfOption;
        Scanner sc = new Scanner(System.in);
        int sumOfTwoNumbers,differenceOfTwoNumbers;
        int multiplicationOfTwoNumbers,divisionOfTwoNumbers;
        FileWriter myFileWriter = new FileWriter("FILEOFMYCONSOLEAPPLICATIONNUMBER004.txt");
        System.out.println("\n*****List Of Menus*****\n");
        System.out.println("\n1.Display The Numbers.\n");
        System.out.println("\n2.Find The Sum Of Two Numbers.\n");
        System.out.println("\n3.Find The Difference Of Two Numbers.\n");
        System.out.println("\n4.Find The Multiplication Of Two Numbers.\n");
        System.out.println("\n5.Find The Division Of Two Numbers.\n");
        System.out.println("\n6.Exit The System.\n");
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter your choice of option?\n");
        myChoiceOfOption = sc.nextInt();
        System.out.println("\nPlease,Check the information at the directory location below:\n");
        System.out.println("\nPath Of The File:C:\\Users\\gauta\\OneDrive\\Documents\\BSCCSIT-WORK-SERIES\\Semester-VII\\CSC-409-Advanced-Java-Programming\\LABWORK\\LABWORK-NUMBER-005-JUNE-11-2026-AD\\FILEOFMYCONSOLEAPPLICATIONNUMBER004.txt");
        switch(myChoiceOfOption){
            case 1:{
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The first number is:"+myFirstNumber);
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The second number is:"+mySecondNumber);
                break;
            }
            case 2:{
                sumOfTwoNumbers = myFirstNumber + mySecondNumber;
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The sum of two numbers is:"+sumOfTwoNumbers);
                break;
            }
            case 3:{
                differenceOfTwoNumbers = myFirstNumber - mySecondNumber;
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The difference of two numbers is:"+differenceOfTwoNumbers);
                break;
            }
            case 4:{
                multiplicationOfTwoNumbers = myFirstNumber * mySecondNumber;
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The multiplication of two numbers is:"+multiplicationOfTwoNumbers);
                break;
            }
            case 5:{
                divisionOfTwoNumbers = myFirstNumber / mySecondNumber;
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The division of two numbers is:"+divisionOfTwoNumbers);
                break;
            }
            case 6:{
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,We are planning to exit the system.\n");
            }
            default:{
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The choice you have made doesnot fall on the option.\n");
                break;
            }
        }
        myFileWriter.close();
    }
    public static void main(String[] args)throws IOException{
        int myFirstNumber,mySecondNumber;
        Scanner sc = new Scanner(System.in);
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter the first number?\n");
        myFirstNumber = sc.nextInt();
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter the second number?\n");
        mySecondNumber = sc.nextInt();
        processAndDisplayTheInformation(myFirstNumber,mySecondNumber);
        sc.close();
    }
}