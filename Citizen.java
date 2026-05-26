
/**
 * This class stores the citizens first and last name. 
 *
 * @author Cole brinkley
 * @version v1.0
 * @since 05-24-2026
 */
public class Citizen
{
    // Instance Variables
    private String firstName;
    private String lastName;

    /**
     * No-arg constructor that sets the first name and last name to No Name.
     */
    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Constructor that accepts first name and last name.
     * 
     * @param inFirst;
     * @param inLast The citizen's last name
     */
    public Citizen(String inFirst, String inLast)
    {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the citizen's first name.
     * 
     * @param inFirst the citizen's first name
     */
    public void setFirstName(String inFirst)
    {
        firstName = inFirst;
    }

    /**
     * Gets the citizen's first name.
     * 
     * @return the citizen's first name
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * Sets the citizen's last name.
     * 
     * @param inLast The citizen's last name
     */
    public void setLastName(String inLast)
    {
        lastName = inLast;
    }

    /**
     * Gets the citizen's last name.
     * 
     * @return The citizen's last name
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * Returns the citizen's first name and last name.
     * 
     * @return The citizen's full name
     */
    public String toString()
    {
        return firstName + " " + lastName;
    }
}