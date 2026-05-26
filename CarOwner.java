/**
 * Stores car owner information.
 *
 * @author Tyler Lin
 * @version v1.0
 * @since 5/20/2026
 */
public class CarOwner extends Citizen
{
    private String license;
    private int month;
    private int year;

    /**
     * No-arg constructor.
     */
    public CarOwner()
    {
        super("No Name", "No Name");
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Constructor with owner and registration information.
     *
     * @param inFirst first name
     * @param inLast last name
     * @param inLicense license plate
     * @param inMonth registration month
     * @param inYear registration year
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets license.
     *
     * @param inLicense license plate
     */
    public void setLicense(String inLicense)
    {
        license = inLicense;
    }

    /**
     * Gets license.
     *
     * @return license plate
     */
    public String getLicense()
    {
        return license;
    }

    /**
     * Sets month.
     *
     * @param inMonth registration month
     */
    public void setMonth(int inMonth)
    {
        month = inMonth;
    }

    /**
     * Gets month.
     *
     * @return registration month
     */
    public int getMonth()
    {
        return month;
    }

    /**
     * Sets year.
     *
     * @param inYear registration year
     */
    public void setYear(int inYear)
    {
        year = inYear;
    }

    /**
     * Gets year.
     *
     * @return registration year
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Returns owner, license, and registration date.
     *
     * @return car owner information
     */
    public String toString()
    {
        return super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
    }
}