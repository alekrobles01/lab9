import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.text.DecimalFormat;
/**
 * Sales Analysis class reads weekly data from a file and helps calculate the
 * average sales and also gives the weeks with the highest and lowest sales.
 *
 * @author Alek Robles Ibarra
 * @version  V1.0
 * @since 11/14/2025
 */
public class SalesAnalysis
{
    double[] weeklyNumber;
    String inputFile;
    int lineNumber = 0;
    public static final int WEEKS_IN_MONTH = 4;
    private static final DecimalFormat moneyFormat = new DecimalFormat("#,##0.00");

    /**
     * Constructs an object with the given input file
     * @param fileName the path to the sales data file
     */
    public SalesAnalysis(String fileName)
    {
        inputFile =fileName;
        weeklyNumber = new double [WEEKS_IN_MONTH];
        lineNumber = 0;
    }

    /**
     * Reads the input and fills the weeklyNumber array with the total sales per week.
     * @throws FileNotFoundException if the input cannot be found.
     */
    public void processFile() throws FileNotFoundException

    {
        //Scanner(File) throws FileNOtFoundException
        //Filenotfoundexcpetion is a CHECKED exception since it extends into IOEexcpetion
        //in which it must be declared.
        
        
        File inputCharFile = new File(inputFile);
        Scanner fileScanner =  new Scanner(inputCharFile);

        try{
            fileScanner = new Scanner(inputCharFile);
        }catch(FileNotFoundException e){
            System.out.println("File not found: " + e.getMessage());
        }
        while (fileScanner.hasNextLine()){
            String line = fileScanner.nextLine();
            String[] tempArray = line.split(",");
            setArrayElements(tempArray);

        }
        fileScanner.close();

    }

    /**
     * Processes an array of strings representing daily sales for a week and sums them.
     *
     * @param  inArray array of string for daily sales.
     * @throws NumberFormatException if a string cannot be parsed as a double(UNCHECKED)
     */
    private void setArrayElements(String[] inArray)
    {
        //double.parsedouble throws numberformatexception
        //numberformatexception is UNCHECKED since it extends from illegalargumentexcpetion to runtimeexception
        // invalid numeric formating will cause a programmer error, so java does not requre the programmer to catch it.
        
        double total = 0.0;
        for (String s : inArray){
            String trimmedS = s.trim();

            try {
                double value = Double.parseDouble(trimmedS);
                total += value;

            } catch (NumberFormatException e){
                System.out.println("Error: invalid format");
            }
        }
        if (lineNumber < weeklyNumber.length){
            weeklyNumber[lineNumber] = total;
            lineNumber++;
        }
    }

    /**
     * Prints weekly sales information 
     */
    public void writeOutput()
    {
        double totalSales = 0.0;
        double min = weeklyNumber[0];
        double max = weeklyNumber[0];
        int minWeek = 0;
        int maxWeek = 0;
        for (int i = 0; i < WEEKS_IN_MONTH; i++){
            double weekSales = weeklyNumber[i];
            totalSales += weekSales;

            if (weekSales < min){
                min = weekSales;
                minWeek = i;
            }
            if (weekSales > max){
                max = weekSales;
                maxWeek = i;
            }
            double avgDaily= weekSales / 7.0;
            System.out.println("Week" + (i+1)+ " Info");
            System.out.println("Total Sales: $" + moneyFormat.format(weekSales));
            System.out.println("Avg Daily Sales for Week: $" + moneyFormat.format(avgDaily));
            System.out.println();
        }
        double avgWeekly = totalSales / WEEKS_IN_MONTH;
        System.out.println("Total Sales for all weeks: $" + moneyFormat.format(totalSales));
        System.out.println("Avg weekly sales: $" + moneyFormat.format(avgWeekly));
        System.out.println("Week" + (maxWeek+1) + " had the highest amount of sales");
        System.out.println("Week" + (minWeek+1) + " had the lowest amount of sales");

    }
}