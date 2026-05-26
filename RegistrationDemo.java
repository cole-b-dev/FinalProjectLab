import java.io.IOException;
/**
 * The RegistrationDemo program demonstrates the Citizen, CarOwner, and RegistrationMethods classes. It reads registration data from a csv file, stores the data in an array, prints expired registrations, and prints registrations that are almost due.
 *
 * @author Cole Brinkley
 * @version v1.0
 * @since 05-25-2026
 */
public class RegistrationDemo
{
    public static void main(String[] args) throws IOException
    {
        //Variables
        int size;

        //Objects
        RegistrationMethods dmv = new RegistrationMethods();

        // Input
        dmv.setFileNames();

        //Operations
        size = dmv.getArraySize();

        CarOwner[] ltState = new CarOwner[size];

        dmv.processTextToArray(ltState);

        dmv.printArrayToFile("List of Car Owners", ltState);

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);

        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);

        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        //Output
        System.out.println("The output file is located at:");
        System.out.println(dmv.getOutputFileName());
    }
}