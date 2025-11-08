import java.util.*;

class book{
    int bookid = 2514;
    String title;
    String author;
    String isbn;
    boolean isavailable;

    void getBookid(){
        System.out.println(bookid);
    }

    void getTitle(){
        System.out.println(title);
    }

    void author(){
        System.out.println(author);
    }
    void getIsavailable(){
        if (isavailable == true) {
            System.out.println("available");
        }
        else{
            System.out.println("mot available");
        }
    }
    void setAvailable(boolean available){
        System.out.println("");
    }

    void displayDetails(){
        System.out.println("");
    }
}

class member{
    int memberId;
    String name;
    String contactInfo;
    List<Integer>borrowedBooks;

    void getMemberid(){}
    void getName(){}
    void getContactInfo(){}
    void getborrowedBooks(){}
    void borrowBook(int bookid){}
    void returnBook(int bookid){}
    void displayBorrowedBooks(){}
    void displayDetails(){}

}

class library{
    String name; 
    List<book>books;
    List<member>members;

    void addBook(){}
    void addMember(){}
    void lendBook(){}
    void returnBook(){}
    void searchBookByTitle(){}
    void searchBookById(){}
    void displayAllBooks(){}
    void displayAllMembers(){}

}

class Librarian extends member{
    int employeeId;
    int password;

    void addBook(){}
    void removeBook(){}
    void approveMember(){}
}

public class lib_m_s {
    public static void main(String[] args) {
        
    }    
}
