import java.util.*;
class Book{
    int bookId;
    String bookName;
    Book(int bookId,String bookName){
        this.bookId =bookId;
        this.bookName =bookName;
    }
    void display() {
        System.out.println(bookId + "\t" + bookName);
    }
}
class Library{
    void display(Book []book) {
        System.out.println("bookId\t bookName");
        for(Book b:book){
            b.display();
        }
    }
}
class Libsystem{
    public static void main(String args[]){
        Scanner  sc =new Scanner(System.in);
        System.out.println("Enter the no of books:");
        int n=sc.nextInt();
        Book []books=new Book[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the book id:"+(i+1));
            int bookId =sc.nextInt();
            System.out.println("Enter the book name:"+(i+1));
            String name =sc.next();

            books[i]=new Book(bookId, name);

        }
        Library lib = new Library();
        lib.display(books);}
    }
