import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class MYCONSOLEAPPLICATION_NUMBER_005_A_PROGRAM_TO_IMPLEMENT_BASIC_MATRIX_OPERATIONS_IN_A_FILE{
    public static void displayTheElementsInTheMatrix(int[][] myFirstMatrixData,int[][] mySecondMatrixData)throws IOException{
        int i,j,k;
        int[][] sumOfTwoMatrixData = new int[2][2];
        int[][] differenceOfTheMatrixData = new int[2][2];
        int[][] multiplicationOfTheMatrixData = new int[2][2];
        FileWriter myFileWriter = new FileWriter("FILEOFMYCONSOLEAPPLICATIONNUMBER005.txt");
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The elements in the first matrix is being displayed below:\n");
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                myFileWriter.write(myFirstMatrixData[i][j] +"\t");
            }
            myFileWriter.write("\n");
        }
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The elements in the second matrix is being displayed below:\n");
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                myFileWriter.write(mySecondMatrixData[i][j] +"\t");
            }
            myFileWriter.write("\n");
        }
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                sumOfTwoMatrixData[i][j] = myFirstMatrixData[i][j] + mySecondMatrixData[i][j];
                differenceOfTheMatrixData[i][j] = myFirstMatrixData[i][j] - mySecondMatrixData[i][j];
            }
        }
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                multiplicationOfTheMatrixData[i][j] = 0;
                for(k = 0;k<(2);++k){
                    multiplicationOfTheMatrixData[i][j] = multiplicationOfTheMatrixData[i][j] + myFirstMatrixData[i][k] * mySecondMatrixData[k][j];
                }                
            }
        }
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The sum of the elements in the matrix is being displayed below:\n");
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                myFileWriter.write(sumOfTwoMatrixData[i][j] +"\t");
            }
            myFileWriter.write("\n");
        }
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The difference of the elements in the matrix is being displayed below:\n");
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                myFileWriter.write(differenceOfTheMatrixData[i][j] +"\t");
            }
            myFileWriter.write("\n");
        }
        myFileWriter.write("\nHello Administrator Mr.Younish Gautam,The multiplication of the elements in the matrix is being displayed below:\n");
        for(i = 0;i<(2);++i){
            for(j = 0;j<(2);++j){
                myFileWriter.write(multiplicationOfTheMatrixData[i][j] +"\t");
            }
            myFileWriter.write("\n");
        }
        myFileWriter.close();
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
        displayTheElementsInTheMatrix(myFirstMatrixData,mySecondMatrixData);
        sc.close();
    }
}