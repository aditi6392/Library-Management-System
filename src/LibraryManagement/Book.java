package LibraryManagement;

public class Book {
    String id;
    String title;
    String author;

    boolean isborrowed;
    public Book(String id,String title,String author){
        this.id=id;
        this.title=title;
        this.author=author;
        this.isborrowed=false;
    }
    public Book(String id,String title , String author,boolean isborrowed){
        this.id=id;
        this.title=title;
        this.author=author;
        this.isborrowed=isborrowed;

    }
    public void display(){
        System.out.println("Id="+id + "Title=" + title + "Author=" +author + "Status="+ (isborrowed?"Borrowed":"Available"));
    }
    //converts book object to a CSV file
    public String toCSV(){
        return id+","+title+","+author+","+isborrowed;
    }
    //create a book object to a csv lin
    public static Book fromCSV(String line){
        String[] parts=line.split(",",-1);
        if (parts.length==4){
            return new Book(parts[0],parts[1],parts[2],Boolean.parseBoolean(parts[3]));

        }
        return null;
    }
}
