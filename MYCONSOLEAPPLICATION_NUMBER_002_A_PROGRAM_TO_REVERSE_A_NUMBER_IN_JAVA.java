import java.util.Scanner;
public class MYCONSOLEAPPLICATION_NUMBER_002_A_PROGRAM_TO_REVERSE_A_NUMBER_IN_JAVA{
    public static void processTheEnteredInformation(int myEnteredNumber){
        int myNumber = myEnteredNumber;
        int myRemainder,myAnswer=0,myCounter = 0;
        while(myNumber!=0){
            myRemainder = myNumber % 10;
            myAnswer = myAnswer * 10 + myRemainder;
            myNumber = myNumber / 10;
            myCounter = myCounter + 1;
        }
        System.out.println("\nHello Administrator Mr.Younish Gautam,The original number is:"+myEnteredNumber);
        System.out.println("\nHello Administrator Mr.Younish Gautam,The total length of the number is:"+myCounter);
        System.out.println("\nHello Administrator Mr.Younish Gautam,The reverse of the original number is:"+myAnswer);
    }
    public static void main(String[] args){
        int myEnteredNumber;
        Scanner sc = new Scanner(System.in);
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter a number?\n");
        myEnteredNumber = sc.nextInt();
        processTheEnteredInformation(myEnteredNumber);
        sc.close();
    }
}