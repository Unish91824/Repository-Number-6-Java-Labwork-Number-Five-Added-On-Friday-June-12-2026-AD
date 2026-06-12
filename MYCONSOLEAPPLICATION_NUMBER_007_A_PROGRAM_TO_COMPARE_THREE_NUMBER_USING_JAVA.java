import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class MYCONSOLEAPPLICATION_NUMBER_007_A_PROGRAM_TO_COMPARE_THREE_NUMBER_USING_JAVA{
    public static void displayTheResults(int myFirstNumber,int mySecondNumber,int myThirdNumber,int mySmallestNumber,int myGreatestNumber)throws IOException{
        FileWriter myFileWriter = new FileWriter("FILEOFMYCONSOLEAPPLICATIONNUMBER007.txt");
        System.out.println("\nHello Mr.Younish Gautam,Please check the directory location below for the file.\n");
        System.out.println("\nPath Of The Document:C:\\Users\\gauta\\OneDrive\\Documents\\BSCCSIT-WORK-SERIES\\Semester-VII\\CSC-409-Advanced-Java-Programming\\LABWORK\\LABWORK-NUMBER-005-JUNE-11-2026-AD\\FILEOFMYCONSOLEAPPLICATIONNUMBER007.txt");
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The first number is:"+myFirstNumber);
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The second number is:"+mySecondNumber);
        myFileWriter.write("\nHello Administrator Mr.Younish Gatuam,The third number is:"+myThirdNumber);
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The greatest number among three numbers is:"+myGreatestNumber);
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The smallest number among three numbers is:"+mySmallestNumber);
        myFileWriter.close();
    }
    public static void compareTheVariables(int myFirstNumber,int mySecondNumber,int myThirdNumber)throws IOException{
        int mySmallestNumber,myGreatestNumber;
        if(myFirstNumber>mySecondNumber && myFirstNumber>myThirdNumber){
            myGreatestNumber = myFirstNumber;
        }
        else if(mySecondNumber>myFirstNumber && mySecondNumber>myThirdNumber){
            myGreatestNumber = mySecondNumber;
        }
        else{
            myGreatestNumber = myThirdNumber;
        }
        if(myFirstNumber<mySecondNumber && myFirstNumber<myThirdNumber){
            mySmallestNumber = myFirstNumber;
        }
        else if(mySecondNumber<myFirstNumber && mySecondNumber<myThirdNumber){
            mySmallestNumber = mySecondNumber;
        }
        else{
            mySmallestNumber = myThirdNumber;
        }
        displayTheResults(myFirstNumber,mySecondNumber,myThirdNumber,mySmallestNumber,myGreatestNumber);
    }
    public static void main(String[] args)throws IOException{
        Scanner sc = new Scanner(System.in);
        int myFirstNumber,mySecondNumber,myThirdNumber;
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter the first number?\n");
        myFirstNumber = sc.nextInt();
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter the second number?\n");
        mySecondNumber = sc.nextInt();
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter the third number?\n");
        myThirdNumber = sc.nextInt();
        compareTheVariables(myFirstNumber,mySecondNumber,myThirdNumber);
        sc.close();
    }
}