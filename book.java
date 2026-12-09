public class book {

    String title;
    String author;
    String genre;

    // Constructor
    public book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    // Check if the book is The Giving Tree
    public void checkBook() {

        if (title.equalsIgnoreCase("The Giving Tree")) {
            System.out.println("This is The Giving Tree!");
            System.out.println("Why does Shel Silverstein look so creepy on the cover?");
        }
        else {
            System.out.println("This is not The Giving Tree.");
        }
    }
}
