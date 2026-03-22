package com.library;

import java.util.Scanner;
import com.library.service.LibraryService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();

        while (true) {

            System.out.println("\n\n1.View Books\n2.Issue\n3.Return\n4.By Author\n5.Exit");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    service.viewAllBooks();
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    int m = sc.nextInt();
                    System.out.print("Book ID: ");
                    int b = sc.nextInt();
                    service.issueBook(m, b);
                    System.out.print("Book Issued");
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    int m2 = sc.nextInt();
                    System.out.print("Book ID: ");
                    int b2 = sc.nextInt();
                    service.returnBook(m2, b2);
                    System.out.print("Book Returned");
                    break;

                case 4:
                    System.out.print("Author ID: ");
                    int a = sc.nextInt();
                    service.viewBooksByAuthor(a);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}