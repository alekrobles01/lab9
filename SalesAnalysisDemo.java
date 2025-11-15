import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
/**
 * Demomonstrates the SalesAnalysis class by prompting the user for a sales data file.
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 11/14/2025
 */
public class SalesAnalysisDemo
{
    public static void main(String[] args){
        String filePath;
        Scanner userInputScanner = new Scanner(System.in);
        File f;

        while (true){
            System.out.print("Enter the path to the SalesData.txt File:");
            filePath = userInputScanner.nextLine();
            f = new File(filePath);
            if( f.exists() && f.isFile()){
                break;
            } else{
                System.out.println(" Error: File was not found!");
            }
        }
        
        try{
            SalesAnalysis sa = new SalesAnalysis(filePath);
            sa.processFile();
            sa.writeOutput();
            
        } catch (FileNotFoundException e){
            System.out.print("An error occurred during file processing!");
        } finally{
            userInputScanner.close();
            System.out.println("Sales analysis completed!");
            
        }
    }
}