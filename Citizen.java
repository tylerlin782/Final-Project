/**
 * Stores a citizen's first and last name.
 *
 * @author Tyler Lin
 * @version v1.0
 * @since 5/20/2026
 */
public class Citizen
{
    private String firstName;
    private String lastName;

    /**
     * No-arg constructor.
     */
    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Constructor with first and last name.
     *
     * @param inFirst first name
     * @param inLast last name
     */
    public Citizen(String inFirst, String inLast)
    {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets first name.
     *
     * @param inFirst first name
     */
    public void setFirstName(String inFirst)
    {
        firstName = inFirst;
    }

    /**
     * Gets first name.
     *
     * @return first name
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * Sets last name.
     *
     * @param inLast last name
     */
    public void setLastName(String inLast)
    {
        lastName = inLast;
    }

    /**
     * Gets last name.
     *
     * @return last name
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * Returns first and last name.
     *
     * @return full name
     */
    public String toString()
    {
        return firstName + " " + lastName;
    }
}