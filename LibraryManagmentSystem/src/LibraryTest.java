
import librarymanagmentsystem.Book;
import librarymanagmentsystem.Library;

public class LibraryTest {

    public static void main(String[] args) {
        //Kütüphane oluşturma
        Library library = new Library();

        //Kitap ekleme
        Book book1 = new Book("1984", "George Orwell", "978-0451524935");
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", "978-0061120084");

        library.addBook(book1);
        library.addBook(book2);

        //Kitapları listeleme
        System.out.println("Kütüphane Kitapları");
        library.listBooks();

        //Kitap çıkarmak
        System.out.println("Kitap çıkarılıyor: " + book1.getTitle());
        library.removeBook(book1);

        //Güncellenmiş kitap listesini gösterme
        System.out.println("Güncellenmiş Kütühane Kitapları:");
        library.listBooks();

        // Kitap ödünç alma ve geri getirme işlemleri
        System.out.println("Kitap ödünç alınıyor: " + book1.getTitle());
        book1.borrow();

        System.out.println("Kitap ödünç alınıyor: " + book1.getTitle());
        book1.borrow(); // Aynı kitabı tekrar ödünç almaya çalışma

        System.out.println("Kitap geri getiriliyor: " + book1.getTitle());
        book1.returnBook();

        System.out.println("Kitap geri getiriliyor: " + book1.getTitle());
        book1.returnBook(); // Aynı kitabı tekrar geri getirme
    }
}
