class bookMaker {
    public static void main(String[] args) {

        book book1 = new book("The Giving Tree", "Shel Silverstein", "Children's Literature");

        book book2 = new book("Harry Potter", "J.K. Rowling", "Fantasy");

        book1.checkBook();
        book2.checkBook();
    }
}