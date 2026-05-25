import java.util.*;

public class Author 
{
    // Store author's first name, family name, nationality and year of birth as variables.
    private String firstName;
    private String familyName;
    private String nationality;
    private int birthYear;

    // Initializeing the Author object with specified values for all fields
    public Author(String firstName, String familyName, String nationality, int birthYear) 
    {
        this.firstName = firstName;
        this.familyName = familyName;
        this.nationality = nationality;
        this.birthYear = birthYear;
    }

    // Initializing the object author with values for all variables.
    public Author(Author author) {
        this.firstName = author.getFirstName();
        this.familyName = author.getFamilyName();
        this.nationality = author.getNationality();
        this.birthYear = author.getBirthYear();
    }

    //intializing default values for author
    public Author() 
    {
        this.firstName = "David";
        this.familyName = "McMeekin";
        this.nationality = "Aust";
        this.birthYear = 1990;
    }

    //retrive the values of the variables
    public String getFirstName() 
    {
        return firstName;
    }

    public String getFamilyName() 
    {
        return familyName;
    }

    public String getNationality() 
    {
        return nationality;
    }

    public int getBirthYear() 
    {
        return birthYear;
    }

    // To change the values of the variables
    public void setFirstName(String firstName) 
    {
        this.firstName = firstName;
    }

    public void setFamilyName(String familyName) 
    {
        this.familyName = familyName;
    }

    public void setNationality(String nationality) 
    {
        this.nationality = nationality;
    }

    public void setBirthYear(int birthYear) 
    {
        this.birthYear = birthYear;
    }

    //Using toString method to format the Auhtor deatils in order
    public String toString() 
    {
        return (firstName + " " + familyName + " " + "Nationality: " + nationality + " " + "Born: " + birthYear);
    }
}

