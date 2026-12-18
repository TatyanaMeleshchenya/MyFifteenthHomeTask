package MySixthHomeTask;

public class Main {
    public static void main(String[] args) {
        Book book = new Book(
                "Brody's Castle",
                1931,
                "Archibald Cronin",
                654);
//        book.author ="Арчибальд Кронин";
//        book.title = "Замок Броуди";
//        book.pages = 654;
//        book.releaseYear = 1931;

        System.out.println(book.isBig());
        System.out.println(book.estimatePrice());
        System.out.println(book.matches("Brody's"));
    }
}
