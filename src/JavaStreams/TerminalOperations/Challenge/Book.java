package JavaStreams.TerminalOperations.Challenge;

public class Book {
        String title;
        Double price;
        int publicationYear;
        String category;

        public Book(String title, Double price, int publicationYear, String category) {
            this.title = title;
            this.price = price;
            this.publicationYear = publicationYear;
            this.category = category;
        }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
        public String toString() {
            return "Books{" +
                    "title='" + title + '\'' +
                    ", price=" + price +
                    ", publicationYear=" + publicationYear +
                    ", category='" + category + '\'' +
                    '}';
        }

}
