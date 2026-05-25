import java.util.*;

public class Book 
{
    // Initializing values for Books
    private String title; // Book title
    private String isbn; // ISBN of book
    private boolean ebook; // If the book is an ebook
    private int year; // Year the book published
    private int edition; // Edition number of the book
    private Author[] authors; // Array to hold author of the books
    
    // To initializing a book object with given variables
    public Book(String title, String isbn, boolean ebook, int year, int edition, Author author1, Author author2, Author author3) 
    {
        this.title = title;                              
        this.isbn = isbn;                               
        this.ebook = ebook;                            
        this.year = year;
        this.edition = edition;  
        this.authors = new Author[]{author1, author2, author3}; // Initializing the authors array with a size of 3
    }

    // Getter method to retrieve title of book
    public String getTitle() 
    {
        return title;
    }

    // Getter method to retrieve ISBN of book
    public String getIsbn() 
    {
        return isbn;
    }

    // Getter method to check if the book is a ebook
    public boolean isEbook() 
    {
        return ebook;
    }

    // Getter method to retrieve the year of publication of the book
    public int getYear() 
    {
        return year;
    }

    // Getter method to retrieve book edition
    public int getEdition() 
    {
        return edition;
    }

    // Getter method to retrieve array of authors
    public Author[] getAuthors() 
    {
        return authors;
    }

    // Setter method to update title of book
    public void setTitle(String title) 
    {
        this.title = title;
    }

    // Setter method to update ISBN of book
    public void setIsbn(String isbn) 
    {
        this.isbn = isbn;
    }

    // Setter method to update the ebook status of th book
    public void setEbook(boolean ebook) 
    {
        this.ebook = ebook;
    }

    // Setter method to update the year f publication of the book
    public void setYear(int year) 
    {
        this.year = year;
    }

    // Setter method to update the edition of the book
    public void setEdition(int edition) 
    {
        this.edition = edition;
    }

    // Setter method to update the array of authors
    public void setAuthors(Author[] authors) 
    {
        this.authors = authors;
    }

    //Method to check whether the book has a author by name
    public boolean hasAuthor(String authorName) 
    {
        // Looping through each author in the authors array
        for (Author author : authors) 
        {
            // Checking if the author is not null anf matches the provided name
            if (author != null && author.getFamilyName().equalsIgnoreCase(authorName)) 
            {
                return true;   // Checking if the author is not null anf matches the provided name
            }
        }
        return false;
    }

    //To convert the book data into CSV format
    public String toCSVString() 
    {
        String csv = this.title + ",";
        String[] authorData = new String[12];

        //loop through the author array
        for (int i = 0; i < 3; i++)
        {
            if (i < this.authors.length && this.authors[i] != null)   // Check if the author is not null
            {
                authorData[i * 4] = this.authors[i].getFamilyName();
                authorData[i * 4 + 1] = this.authors[i].getFirstName();
                authorData[i * 4 + 2] = this.authors[i].getNationality();
                authorData[i * 4 + 3] = Integer.toString(this.authors[i].getBirthYear());
            }
            else 
            {
                //if no author add empty values
                authorData[i * 4] = "";
                authorData[i * 4 + 1] = "";
                authorData[i * 4 + 2] = "";
                authorData[i * 4 + 3] = "";
            }
        }

        csv += String.join(",", authorData) + ",";

        // Adding remaining book details to the CSV
        csv += this.year + "," + this.isbn + "," + this.ebook + "," + this.edition;

        return csv;  // Returning the constructued CSV
    }

    //Return the String of the book object
    public String toString() 
    {
        String result =("Title: " + title + "\n" + "Published: " + year + "\n" + "ISBN: " + isbn + "\n" + "eBook: " + ebook + "\n" + "Edition: " + edition + "\n");

        //To add author details using loops
        for (Author author : authors) 
        {
            if (author != null)
            {
                result +=("Name: " + author.getFirstName() + " " + author.getFamilyName() + ", " + "Nationality: " + author.getNationality() + ", " + "Born: " + author.getBirthYear() + " ");

            }
        }

        return result;
    }
}
