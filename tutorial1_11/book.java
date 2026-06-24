public class book {

    String title;
    String author;
    int pages;

    public book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    public void readBook() {
        System.out.println(title + " is being read.");
    }
}