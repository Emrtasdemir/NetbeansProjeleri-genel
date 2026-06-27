package librarymanagmentsystem;

public class Book {
    private String title; 
    private String author; 
    private String isbn;  
    private boolean isBorrowed; 
          
    //Constructor
    public Book(String title, String author, String isbn){
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isBorrowed = false;  
    }
    
    //Getter metotları 
    public String getTitle(){
          return title;
    }
    public String getAuthor(){
          return author;
    }
    public String getIsbn(){
          return isbn;
    }
    public boolean isBorrowed(){
          return isBorrowed;
    }
    
    //Setter metotları
    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public void setIsbn(String isbn){
        this.isbn = isbn;
    }
    public void setBorrowed(boolean borrowed){
        isBorrowed = borrowed;
    }
    
    
    //Kitabı ödünç alma metodu
    public void borrow(){
        if (!this.isBorrowed){
             this.isBorrowed = true;
             System.out.println(this.title + " kitabı ödünç alındı.");
        }else{
            System.out.println(this.title+" kitabı zaten ödünç alınmış");
        }     
    }
    
    //Kitabı geri getirme metodu
    public void returnBook(){
        if (this.isBorrowed){       
        this.isBorrowed = false;
            System.out.println(this.title + " kitabı geri getirildi.");           
    } else {
            System.out.println(this.title + " kitabı zaten kütüphanede.");
        }
    }
}
