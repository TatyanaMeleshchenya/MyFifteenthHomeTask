package MySixthHomeTask;

public class Book {
    public String title;
    public int releaseYear;
    public String author;
    public int pages;

    public boolean isBig() {
        if (pages > 500) {
            return true;
        } else {
            return false;
        }
    }

    public boolean matches(String Castle) {
        if (title.contains(Castle) || author.contains(Castle)) {
            return true;
            } else {
            return false;
        }
    }

    public int estimatePrice() {
        int price = pages * 3;
        return Math.max(price, 250);
    }

    public Book(String title, int releaseYear, String author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;
    }
}
