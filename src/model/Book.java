package model;

import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    private String isbn;
    private String title;
    private String author;
    private String publisher;//for this project i am assuming a book has 1 publisher(for simplicity)
    private String yearOfPub;
    private String genre;

    //default constructor
    public Book(){
        isbn = "";
        title = "";
        author = "";
        publisher = "";
        yearOfPub = "";
        genre = "";
    }

    //primary constructor
    public Book(String isbn, String title, String author, String publisher, String yearOfPub, String genre){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearOfPub = yearOfPub;
        this.genre = genre;
    }

    //copy constructor
    public Book(Book book){
        this.isbn = book.isbn;
        this.title = book.title;
        this.author = book.author;
        this.publisher = book.publisher;
        this.yearOfPub = book.yearOfPub;
        this.genre = book.genre;
    }

    //getters and setters
    //isbn
    public String getIsbn(){return isbn;}

    public void setIsbn(String isbn){this.isbn = isbn;}
    //title
    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }
    //author
    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }
    //publisher
    public String getPublisher(){
        return publisher;
    }

    public void setPublisher(String publisher){
        this.publisher = publisher;
    }
    //year
    public String getYearOfPub(){
        return yearOfPub;
    }

    public void setYearOfPub(String yearOfPub){
        this.yearOfPub = yearOfPub;
    }
    //genre
    public String getGenre(){
        return genre;
    }

    public void setGenre(String genre){
        this.genre = genre;
    }

    public String toString(){
        return "ISBN: " + isbn + " "
                + "Title: " + title + " "
                + "Author: " + author + " "
                + "Publisher: " + publisher + " "
                + "Year of Publication: " + yearOfPub + " "
                + "Genre: " + genre;
    }


}
