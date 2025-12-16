package Anjanijava.com.challanges.ClassesandObjects;

public class Book {
    String title;
    String author;
    String isbn;

    static int totalNoOfBooks;

    boolean isBorrowed;

    boolean returnBook;

    static  {
        totalNoOfBooks = 0;
    }

    //obj initialize
    {
        totalNoOfBooks++;
    }

    Book(String isbn , String title , String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    Book(String isbn) {
        this(isbn,"Unknown" ,"Unknown");

    }

    static int getTotalNoOfBooks() {
        return totalNoOfBooks;
    }

    void borrowBook() {
        if (isBorrowed) {
            System.out.println("Book is already Borrowed");
        } else {
            this.isBorrowed = true;
            System.out.println("Enjoy Reading");

        }

    }

        void returnBook() {
            if (isBorrowed) {
                this.isBorrowed = false;
                System.out.println("Hope,you enjoyed it,Please give feedback");
            }else{
                System.out.println("Not borrowed,There in library");

            }
        }

    public static void main(String[] args) {
        Book bk = new Book("153-528-512","Design","Owas");
        Book myBook = new Book("264-582-854");
        System.out.println(Book.getTotalNoOfBooks());
        bk.borrowBook();
        myBook.borrowBook();
        bk.returnBook();
        myBook.returnBook();

    }

    }

