public class Main {
    public static void main(String[] args) {
        // Создаем автора
        Author author = new Author("Михаил Булгаков", 1967);
        
        // Создаем книгу, передавая ей объект автора
        Book book = new Book("Мастер и Маргарита", author);
        
        // Выводим информацию
        book.displayBookInfo();
    }
}

class Author {
    private String name;
    private int birthYear;

    public Author(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getBirthYear() { return birthYear; }
    public void setBirthYear(int birthYear) { this.birthYear = birthYear; }
}

class Book {
    private String title;
    private Author author; // Ссылка на объект Author

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    public void displayBookInfo() {
        System.out.println("Книга: " + title);
        System.out.println("Автор: " + author.getName() + " (" + author.getBirthYear() + " г.р.)");
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
}