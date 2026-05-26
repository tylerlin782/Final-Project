import java.io.*;

/**
 * Demo class for the registration tracking system.
 *
 * @author Tyler Lin
 * @version v1.0
 * @since 5/25/2026
 */
public class RegistrationDemo
{
    /**x
     * Main method.
     *
     * @param args command line arguments
     * @throws IOException if file error occurs
     */
    public static void main(String[] args) throws IOException
    {
        RegistrationMethods dmv = new RegistrationMethods();

        dmv.setFileNames();

        int size = dmv.getArraySize();

        CarOwner[] ltState = new CarOwner[size];

        dmv.processTextToArray(ltState);

        dmv.printArrayToFile(ltState, "List of Car Owners");

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);

        dmv.printArrayToFile(overdue, "Owners with Expired Registration");

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);

        dmv.printArrayToFile(almostDue, "Owners with registration expiring in three months or less");

        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}