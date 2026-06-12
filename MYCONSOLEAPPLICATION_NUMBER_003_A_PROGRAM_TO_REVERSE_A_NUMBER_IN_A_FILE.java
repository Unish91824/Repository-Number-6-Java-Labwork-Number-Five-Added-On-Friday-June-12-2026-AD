import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class MYCONSOLEAPPLICATION_NUMBER_003_A_PROGRAM_TO_REVERSE_A_NUMBER_IN_A_FILE{
    public static void displayTheInformation(int myFirstNumber,int myAnswer,int myCounter)throws IOException{
        FileWriter myFileWriter = new FileWriter("FILEOFMYCONSOLEAPPLICATIONNUMBER003.txt");
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The first number is:"+myFirstNumber);
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The length of the entered number is:"+myCounter);
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The reverse of the entered number is:"+myAnswer);
        myFileWriter.close();
    }
    public static void reverseTheEnteredNumber(int myFirstNumber)throws IOException{
        int myNumber = myFirstNumber;
        int myRemainder,myAnswer = 0,myCounter = 0;
        while(myNumber!=0){
            myRemainder = myNumber % 10;
            myAnswer = myAnswer * 10 + myRemainder;
            myNumber = myNumber / 10;
            myCounter = myCounter + 1;
        }
        displayTheInformation(myFirstNumber,myAnswer,myCounter);
    }
    public static void main(String[] args)throws IOException{
        int myFirstNumber;
        Scanner sc = new Scanner(System.in);
        System.out.println("\nHello Administrator Mr.Younish Will you please,Enter a number?\n");
        myFirstNumber = sc.nextInt();
        reverseTheEnteredNumber(myFirstNumber);
        sc.close();
    }
}