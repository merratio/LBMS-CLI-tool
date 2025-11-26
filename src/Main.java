import model.Book;
import model.Library;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner input = new Scanner(System.in);


        boolean action = true;
//handle values that are outside of the listed cases
        do{
            System.out.println("Welcome to my Library");
            System.out.println("Enter the corresponding number of the action that you want to carry out");
            System.out.println("1. Add book");
            System.out.println("2. Remove book");
            System.out.println("3. Search book");
            int option = input.nextInt();
            input.nextLine();

            switch(option){
                case 1:
                    lib.addBookToFile(lib.bookInfo());
                    break;
                case 2:
                    System.out.println("Enter isbn: ");
                    String i = input.next();
                    lib.removeBookFromFile(i);
                    break;
                case 3:
                    System.out.println("Enter isbn: ");
                    String isbn = input.next();
                    System.out.println(isbn);
                    Book book = lib.searchByIsbn(isbn, lib.getBooksFromFile());
                    if(book != null){
                        System.out.println(book);
                    }else{
                        System.out.println("There is no book with the isbn " + isbn);
                    }
                    break;
                default:
                    System.out.println("This is an invalid operation. Try again");
                    break;

            }

            String con;
            do{
                System.out.println("Would you like to continue using the system? (Y/N)");
                con = input.next();

            }while(!con.equals("Y") && !con.equals("y")&& !con.equals("N") && !con.equals("n"));

            if(con.equals("N") || con.equals("n")){
                action = false;
            }


        }while(action == true);

    }
}