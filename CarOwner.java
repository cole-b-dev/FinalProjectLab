
/**
 * This class extends the Citizen class. It stores a citizen's vehicle license number, registration month, and registration year. 
 *
 * @author Cole Brinkley
 * @version v1.0
 * @since 05-24-2026
 */
public class CarOwner extends Citizen
{
    // Instance Variables
    private String license;
    private int month;
    private int year;

    /**
     * No-arg constructor that sets the name, license, month, and year to default values
     */
    public CarOwner()
    {
        super();
        license = "Not Assigneed";
        month = 0;
        year = 0;
    }

    /**
     * Constructor that accepts name, license, registration month, and registration year.
     * 
     * @param inFirst The car owner's first name
     * @param inLast The car owner's last name
     * @param inLicense The car owner's license number
     * @param inMonth The registration month
     * @param inYear The registration year
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the license number.
     * 
     * @param inLicense The license number
     */
    public void setLicense(String inLicense)
    {
        license = inLicense;
    }

    /**
     * Gets the license number.
     * 
     * @return The license number
     */
    public String getLicense()
    {
        return license;
    }

    /**
     * Sets the registration month.
     * 
     * @param inMonth The registratio month
     */
    public void setMonth(int inMonth)
    {
        month = inMonth;
    }

    /**
     * Sets the registration month.
     * This method matches the UML spelling.
     * 
     * @param inMonth The registratio month
     */
    public void setmonth(int inMonth)
    {
        month = inMonth;
    }

    /**
     * Gets the registration month.
     * 
     * @return The registration month
     */
    public int getMonth()
    {
        return month;
    }

    /**
     * Sets the registration year.
     * 
     * @param inYear The registration year
     */
    public void setYear(int inYear)
    {
        year = inYear;
    }

    /**
     * gets the registration year.
     * 
     * @return the registration year
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Returns the car owner's full registration information.
     * 
     * @return The caar owner's formatted registation information
     */
    public String toString()
    {
        return String.format("%-22s\t%-12s\t%02d/%04d", super.toString(), license, month, year);
    }
}