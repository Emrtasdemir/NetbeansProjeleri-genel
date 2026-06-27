package librarymanagmentsystem;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;

    // Constructor
    public Library() {
        this.books = new ArrayList<>();
    }

    // Kitap ekleme metodu
    public void addBook(Book book) {
        books.add(book);
    }

    // Kitap çıkarma metodu
    public void removeBook(Book book) {
        books.remove(book);
    }

    // Kitapları listeleme metodu
    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("Kütüphane boş.");
        } else {
            System.out.println("Kütüphane Kitapları:");
            for (Book book : books) {
                System.out.println("Başlık: " + book.getTitle() + ", Yazar: " + book.getAuthor() + ", ISBN: " + book.getIsbn() + ", Ödünç Alındı mı?: " + (book.isBorrowed() ? "Evet" : "Hayır"));
            }
        }
    }
}
