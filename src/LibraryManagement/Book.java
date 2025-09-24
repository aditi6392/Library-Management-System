package LibraryManagement;

public class Book {
    String id;
    String title;
    String author;

    boolean isborrowed;
    public Book(String id,String title , String author){
        this.id=id;
        this.title=title;
        this.author=author;
        this.isborrowed=false;

    }
    public void display(){
        System.out.println("Id="+id + "Title=" + title + "Author=" +author + "Status="+ (isborrowed?"Borrowed":"Available"));
    }
}
