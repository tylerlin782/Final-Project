import java.util.*;
import java.io.*;

/**
 * Handles registration file processing and registration checks.
 *
 * @author Tyler Lin
 * @version v1.0
 * @since May 2026
 */
public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;

    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    /**
     * No-arg constructor.
     */
    public RegistrationMethods()
    {
        inputFileName = "";
        outputFileName = "";
    }

    /**
     * Gets input and output file names from the user.
     *
     * @throws IOException if file error occurs
     */
    public void setFileNames() throws IOException
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to the registration.csv file (ie c:/tmp/registration.csv): ");
        inputFileName = keyboard.nextLine();

        File inputFile = new File(inputFileName);

        while (!inputFile.exists())
        {
            System.out.println("File not found. Please try again.");
            System.out.print("Enter the path to the registration.csv file (ie c:/tmp/registration.csv): ");
            inputFileName = keyboard.nextLine();
            inputFile = new File(inputFileName);
        }

        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();

        PrintWriter clearFile = new PrintWriter(outputFileName);
        clearFile.close();
    }

    /**
     * Counts how many data lines are in the input file.
     *
     * @return number of car owners
     * @throws IOException if file error occurs
     */
    public int getArraySize() throws IOException
    {
        File file = new File(inputFileName);
        Scanner inputStream = new Scanner(file);

        int count = 0;

        if (inputStream.hasNextLine())
        {
            inputStream.nextLine();
        }

        while (inputStream.hasNextLine())
        {
            String line = inputStream.nextLine();

            if (!line.trim().equals(""))
            {
                count++;
            }
        }

        inputStream.close();

        return count;
    }

    /**
     * Reads registration csv file and stores data into an array.
     *
     * @param inArray array of CarOwner objects
     * @throws IOException if file error occurs
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException
    {
        File file = new File(inputFileName);
        Scanner inputStream = new Scanner(file);

        int element = 0;

        if (inputStream.hasNextLine())
        {
            inputStream.nextLine();
        }

        while (inputStream.hasNextLine() && element < inArray.length)
        {
            String line = inputStream.nextLine();

            if (line.trim().equals(""))
            {
                continue;
            }

            String[] tokens = line.split(",");

            if (tokens.length < 5)
            {
                System.out.println("Bad line skipped: " + line);
                continue;
            }

            String lastName = tokens[0].trim();
            String firstName = tokens[1].trim();
            String license = tokens[2].trim();
            int month = Integer.parseInt(tokens[3].trim());
            int year = Integer.parseInt(tokens[4].trim());

            inArray[element] = new CarOwner(firstName, lastName, license, month, year);

            element++;
        }

        inputStream.close();
    }

    /**
     * Prints an array to the output file.
     *
     * @param inArray array of CarOwner objects
     * @param inMsg heading message
     * @throws IOException if file error occurs
     */
    public void printArrayToFile(CarOwner[] inArray, String inMsg) throws IOException
    {
        FileWriter fw = new FileWriter(outputFileName, true);
        PrintWriter outputFile = new PrintWriter(fw);

        outputFile.println(inMsg);

        for (int i = 0; i < inArray.length; i++)
        {
            if (inArray[i] != null)
            {
                outputFile.println(inArray[i]);
            }
        }

        outputFile.println();

        outputFile.close();
    }

    /**
     * Finds owners with registrations over 12 months old.
     *
     * @param inArray array of CarOwner objects
     * @return array of overdue owners
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int monthsTotal = REG_YEAR * 12 + REG_MONTH;
        int counter = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            if (inArray[i] != null)
            {
                int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();

                if (monthsTotal - ownerMonths > 12)
                {
                    counter++;
                }
            }
        }

        CarOwner[] overdue = new CarOwner[counter];

        int index = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            if (inArray[i] != null)
            {
                int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();

                if (monthsTotal - ownerMonths > 12)
                {
                    overdue[index] = inArray[i];
                    index++;
                }
            }
        }

        return overdue;
    }

    /**
     * Finds owners with registrations 10 to 12 months old.
     *
     * @param inArray array of CarOwner objects
     * @return array of almost due owners
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
    {
        int monthsTotal = REG_YEAR * 12 + REG_MONTH;
        int counter = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            if (inArray[i] != null)
            {
                int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
                int monthsOld = monthsTotal - ownerMonths;

                if (monthsOld > 9 && monthsOld <= 12)
                {
                    counter++;
                }
            }
        }

        CarOwner[] almostDue = new CarOwner[counter];

        int index = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            if (inArray[i] != null)
            {
                int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
                int monthsOld = monthsTotal - ownerMonths;

                if (monthsOld > 9 && monthsOld <= 12)
                {
                    almostDue[index] = inArray[i];
                    index++;
                }
            }
        }

        return almostDue;
    }

    /**
     * Gets output file name.
     *
     * @return output file name
     */
    public String getOutputFileName()
    {
        return outputFileName;
    }
}