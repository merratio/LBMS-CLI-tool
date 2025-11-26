package model;

import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private ArrayList<Book> books;//data struct to store books in memory

    public Library(){
        books = new ArrayList<>();
    }

    public Library(ArrayList<Book> bookList){
        books = new ArrayList<>(bookList);
    }

    public ArrayList<Book> getBooks(){
        return books;
    }

    public void setBooks(ArrayList<Book> books){
        this.books = books;
    }

    public Book bookInfo(){
        Scanner input = new Scanner(System.in);
        String isbn, title, auth, pub, year, gen;

        System.out.println("Complete the steps to add your book to the library");

        System.out.println("Enter the isbn of your book");
        isbn = input.nextLine();

        System.out.println("Enter the title of your book");
        title = input.nextLine();

        System.out.println("Enter the author of your book");
        auth = input.nextLine().trim();

        System.out.println("Enter the publisher of your book");
        pub = input.nextLine().trim();

        System.out.println("Enter the year of publication of your book");
        year = input.nextLine().trim();

        System.out.println("Enter the genre of your book");
        gen = input.nextLine().trim();


        return new Book(isbn, title, auth, pub, year, gen);
    }

    //add a condition for checking if the isbn already exist
    public void addBookToFile(Book book){
        ArrayList<Book> books = getBooksFromFile();
        if(!books.isEmpty()){
            if(searchByIsbn(book.getIsbn(),books) == null){
                books.add(book);
            }else{
                System.out.println("A book with this isbn already exists in the library");
                return;
            }
        }else{
            books.add(book);
        }

        try(FileOutputStream os = new FileOutputStream("books.ser");
            ObjectOutputStream out = new ObjectOutputStream(os)){

            out.writeObject(books);
            out.close();
            System.out.println("Books has been added to the library");


        }catch(IOException e){
            System.out.println("Error creating file");
        }
    }

    public ArrayList<Book> getBooksFromFile(){
        ArrayList<Book> books = new ArrayList<>();
        try(FileInputStream is = new FileInputStream("books.ser");
            ObjectInputStream in = new ObjectInputStream(is)){

            books = (ArrayList<Book>) in.readObject();
            System.out.println(books);

        }catch(IOException | ClassNotFoundException i) {
            System.out.println(i.getMessage());
        }

        return books;

    }

    public Book searchByIsbn(String isbn, ArrayList<Book> books){
        for(Book book : books){
            if(book.getIsbn().equals(isbn)) {
                return book;
            }
        }

        return null;
    }

    public void removeBookFromFile(String isbn){
        //read file
        ArrayList<Book> books = getBooksFromFile();
        Book book = searchByIsbn(isbn, books);

        //remove item
        if(book != null){
            books.remove(book);
        }

        //write file
        try(FileOutputStream os = new FileOutputStream("books.ser");
            ObjectOutputStream out = new ObjectOutputStream(os)){

            out.writeObject(books);

            System.out.println("Book with isbn " + isbn + " has been deleted");

        }catch(IOException e){
            System.out.println("Error creating file");
        }
    }
    //search for each attribute(maybe)


}
