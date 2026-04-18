import java.util.*;
class Book{
    int bookId;
    String title;
    String author;
    boolean isAvailable=true; 
    Book(int bookId,String title,String author){
        this.bookId = bookId;
        this.title = title;
        this.author =author;

    }
    void display(){
        System.out.println("Book id:"+bookId);
        System.out.println("Title of Book is :"+title);
        System.out.println("Author of the book:"+author);
        System.out.println("Status: " + (isAvailable ? "Available" : "Issued"));
    }
}
class Library{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        List<Book> books = new ArrayList<>();
        int ch;
        do{
            System.out.println("\n1.Add Book 2.Issue 3.Return 4.Display 5.Exit");
            System.out.println("Enter choice");
            ch= sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("Enter the book id");
                    int bookId =sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter the title :");
                    String title =sc.nextLine();

                    System.out.println("Author");
                    String Author =sc.nextLine();
                    books.add(new Book(bookId, title, Author));
                    
                    break;
                case 2:
                    System.out.println("Book id to issue");
                    int issueid=sc.nextInt();
                    boolean found=false;
                    for(Book b:books){
                        if(b.bookId==issueid){
                            if(b.isAvailable){
                                b.isAvailable=false;
                                System.out.println("Book issued Successfully");
                            }
                            else{
                                System.out.println("Already issued");
                            }
                            break;
                        }
                    }
                       if(!found) System.out.println("Book ID not found!");
                case 3:
                        System.out.println("Enter the return book id:");
                        int returnid= sc.nextInt();
                        boolean foundReturn = false;
                        for(Book b:books){
                            if(b.bookId==returnid){
                                b.isAvailable =true;
                                System.out.println("Returned!"); 
                                 break;
                                }
                               
                            }
                                if(!foundReturn) {
                                    System.out.println("Book ID not found!");
    }
                                break;
                case 4:
                    System.out.println("ID | Title | Author | Status");
                    for(Book b: books) b.display();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default: System.out.println("Invalid choice!");


            
                
            }
        }while (ch!=5);
            
        
    }
}
