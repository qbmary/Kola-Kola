public class Book
{
    String name;
    String author;
    String date;
    public Book (String name, String author, String date)
    {
        this.name = name;
        this.author = author;
        this.date = date;
    }
    public String toString()
    {
        return ("Название: " + name + ", автор: " + author + ", " + date);
    }

}
