public class MainApp {
    public static void main(String[] args) {
        // HTMLReader sınıfını oluştur
        HTMLReader reader = new HTMLReader();
        
        // HTML dosyasını oku ve GUI olarak göster
        reader.render("sample.html");
    }
}
