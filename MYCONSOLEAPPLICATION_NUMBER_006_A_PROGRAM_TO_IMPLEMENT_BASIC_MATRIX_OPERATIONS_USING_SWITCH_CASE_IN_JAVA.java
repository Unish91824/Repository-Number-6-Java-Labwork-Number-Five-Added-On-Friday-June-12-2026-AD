import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;  
public class MYCONSOLEAPPLICATION_NUMBER_006_A_PROGRAM_TO_IMPLEMENT_BASIC_MATRIX_OPERATIONS_USING_SWITCH_CASE_IN_JAVA{
    public static void displayTheElementsInTheMatrix(int[][] myFirstMatrixData,int[][] mySecondMatrixData,int[][] sumOfTheElementsInTheMatrix,int[][] differenceOfTheElementsInTheMatrix,int[][] multiplicationOfTheElementsInTheMatrix)throws IOException{
        int i,j,myChoiceOfOption;
        Scanner sc = new Scanner(System.in);
        FileWriter myFileWriter = new FileWriter("FILEOFMYCONSOLEAPPLICATIONNUMBER006.txt");
        System.out.println("\nList Of Menus.\n");
        System.out.println("\n1.Display The Elements In The Matrix.\n");
        System.out.println("\n2.Display The Sum Of The Elements In The Matrix.\n");
        System.out.println("\n3.Display The Difference Of The Elements In The Matrix.\n");
        System.out.println("\n4.Display The Multiplication Of The Elements In The Matrix.\n");
        System.out.println("\n5.Exit The System.\n");
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter your choice of option?\n");
        myChoiceOfOption = sc.nextInt();
        System.out.println("\nHello Administrator Mr.Younish Gautam,Please,check for the program at the directory location below:\n");
        System.out.println("\nPath Of The File: C:\\Users\\gauta\\OneDrive\\Documents\\BSCCSIT-WORK-SERIES\\Semester-VII\\CSC-409-Advanced-Java-Programming\\LABWORK\\LABWORK-NUMBER-005-JUNE-11-2026-AD\\FILEOFMYCONSOLEAPPLICATIONNUMBER006.txt");
        switch(myChoiceOfOption){
            case 1:{
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The elements in the first matrix is being displayed below:\n");
                for(i = 0;i<(2);++i){
                    for(j = 0;j<(2);++j){
                        myFileWriter.write(myFirstMatrixData[i][j] +"\t");
                    }
                    myFileWriter.write("\n");
                }
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The elements in the second matrix is being displayed below:\n");
                for(i=0;i<(2);++i){
                    for(j = 0;j<(2);++j){
                        myFileWriter.write(mySecondMatrixData[i][j] +"\t");
                    }
                    myFileWriter.write("\n");
                }
                break;
            }
            case 2:{
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The sum of the elements in the matrix is being displayed below:\n");
                for(i = 0;i<(2);++i){
                    for(j = 0;j<(2);++j){
                        myFileWriter.write(sumOfTheElementsInTheMatrix[i][j] +"\t");
                    }
                    myFileWriter.write("\n");
                }
                break;
            }
            case 3:{
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The difference of the elements in the matrix is being displayed below:\n");
                for(i = 0;i<(2);++i){
                    for(j = 0;j<(2);++j){
                        myFileWriter.write(differenceOfTheElementsInTheMatrix[i][j] +"\t");
                    }
                    myFileWriter.write("\n");
                }
                break;
            }
            case 4:{
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The multiplication of the elements in the matrix is being displayed below:\n");
                for(i = 0;i<(2);++i){
                    for(j = 0;j<(2);++j){
                        myFileWriter.write(multiplicationOfTheElementsInTheMatrix[i][j] +"\t");
                    }
                    myFileWriter.write("\n");
                }
                break;
            }
            case 5:{
                System.out.println("\nHello Administrator Mr.Younish Gautam,Please,check the directory location below for the output.\n");
                System.out.println("\nDirectory Location: C:\\Users\\gauta\\OneDrive\\Documents\\BSCCSIT-WORK-SERIES\\Semester-VII\\CSC-409-Advanced-Java-Programming\\LABWORK\\LABWORK-NUMBER-005-JUNE-11-2026-AD\\MYCONSOLEAPPLICATION_NUMBER_006_A_PROGRAM_TO_IMPLEMENT_BASIC_MATRIX_OPERATIONS_USING_SWITCH_CASE_IN_JAVA.java");
                myFileWriter.write("\nHello Administrator Mr.Younish Gautam,You have chosed to exit the system.\n");
                break;
            }
            default:{
                System.out.println("\nHello Administrator Mr.Younish Gautam,The choice you have entered doesnot fall on the option.\n");
                break;
            }
        }
        myFileWriter.close();
    }
    public static void processTheElementsInTheMatrix(int[][] myFirstMatrixData,int[][] mySecondMatrixData)throws IOException{
        int i,j,k;
        int[][] sumOfTheElementsInTheMatrix = new int[2][2];
        int[][] differenceOfTheElementsInTheMatrix = new int[2][2];
        int[][] multiplicationOfTheElementsInTheMatrix = new int[2][2];
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                sumOfTheElementsInTheMatrix[i][j] = myFirstMatrixData[i][j] + mySecondMatrixData[i][j];
                differenceOfTheElementsInTheMatrix[i][j] = myFirstMatrixData[i][j] - mySecondMatrixData[i][j];
            }
        }
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                multiplicationOfTheElementsInTheMatrix[i][j] = 0;
                for(k = 0;k<(2);++k){
                    multiplicationOfTheElementsInTheMatrix[i][j] = multiplicationOfTheElementsInTheMatrix[i][j] + myFirstMatrixData[i][k] * mySecondMatrixData[k][j];
                }
            }
        }
        displayTheElementsInTheMatrix(myFirstMatrixData,mySecondMatrixData,sumOfTheElementsInTheMatrix,differenceOfTheElementsInTheMatrix,multiplicationOfTheElementsInTheMatrix);
    }
    public static void main(String[] args)throws IOException{
        int i,j;
        Scanner sc = new Scanner(System.in);
        int[][] myFirstMatrixData = new int[2][2];
        int[][] mySecondMatrixData = new int[2][2];
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter the data on the first matrix?\n");
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                myFirstMatrixData[i][j] = sc.nextInt();
            }
        }
        System.out.println("\nHello Administrator Mr.Younish Gautam Will you please,Enter the data on the second matrix?\n");
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                mySecondMatrixData[i][j] = sc.nextInt();
            }
        }
        processTheElementsInTheMatrix(myFirstMatrixData,mySecondMatrixData);
        sc.close();
    }
}