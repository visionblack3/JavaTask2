
import java.util.Scanner;


class Book{
    int bookID;
    String authName;
    String title;
    boolean isAvail;

    public Book(int bookID,String authName,String title,boolean avail)
    {
        this.bookID=bookID;
        this.authName=authName;
        this.title=title;
        this.isAvail=avail;
    }
}
class Library{
    private Book[] books;
    private int len=0;
     
    public Library()
    {
        this.books=new Book[5];
    }
    public String addBook(Book b1)
    {
        if(len<5)
        {
            books[len]=b1;
            this.len=this.len+1;
            return "Successfully added";
        }
        else{
            return "Library is full";
        }
    }
    public void replaceName(int a)
    {
        int x=-1;
        for(int i=0;i<len;i++)
        {
            if(a==books[i].bookID)
            {
                x=i;
                break;
            }
        }
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the new Auhtor Name: ");
        String newName=sc.nextLine();
        books[x].authName=newName;
        System.out.print("Enter the new Title: ");
        String newTitle=sc.nextLine();
        books[x].title=newTitle;
        System.out.println("Altered data");
        if(x!=-1)
            System.out.println(books[x].bookID+"\t"+books[x].authName+"\t"+books[x].title);
        else
            System.out.println("No Books Found");
    }
    public void displayBooks()
    {
        System.out.println("Id\tName\tAuthor Name\tAvailability");
        for(int i=0;i<len;i++)
        {
            System.out.println(books[i].bookID+"\t"+
            books[i].authName+"\t"+
            books[i].title+"\t\t"+
            books[i].isAvail);                  
        }
    }
}
class LibraryBook {
    public static void main(String[] args) {
        Library l1=new Library();
        Scanner sc=new Scanner(System.in);
        int x=0;
        while(x!=4)
        {
            System.out.println("Enter 1-> Add Book 2-> Display Book 3-> Replace book 4-> Exit");
            x=sc.nextInt();
            if(x==1)
            {
                System.out.print("Enter the Id:");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.print("Enter the author Name: ");
                String name=sc.nextLine();
                System.out.print("Enter the title: ");
                String title=sc.nextLine();

                Book b1=new Book(id,name,title,true);

                System.out.println(l1.addBook(b1));
            }
            else if(x==2)
            {
                l1.displayBooks();
            }
            else if(x==3)
            {
                System.out.print("Enter the id : ");
                int y=sc.nextInt();
                l1.replaceName(y);
            }
        }
    }
}
