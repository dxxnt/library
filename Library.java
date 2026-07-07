import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member added: " + member.getName());
    }

    private Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    private Member findMemberById(int memberId) {
        for (Member member : members) {
            if (member.getMemberId() == memberId) {
                return member;
            }
        }
        return null;
    }

    public void issueBook(int bookId, int memberId) {
        Book book = findBookById(bookId);
        Member member = findMemberById(memberId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (member == null) {
            System.out.println("Member not found.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Book is already issued.");
            return;
        }
        if (member.getIssuedBook() != null) {
            System.out.println("Member already has a book issued. Return it first.");
            return;
        }

        book.issueBook();
        member.setIssuedBook(book);
        System.out.println("Book \"" + book.getTitle() + "\" issued to " + member.getName());
    }

    public void returnBook(int memberId, int daysLate) {
        Member member = findMemberById(memberId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }
        Book book = member.getIssuedBook();
        if (book == null) {
            System.out.println("This member has no book issued.");
            return;
        }

        book.returnBook();
        member.setIssuedBook(null);

        double fine = member.calculateFine(daysLate);
        System.out.println("Book \"" + book.getTitle() + "\" returned by " + member.getName());
        System.out.println("Fine: Rs " + fine);
    }

    public void displayBooks() {
        System.out.println("----- Books -----");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void displayMembers() {
        System.out.println("----- Members -----");
        for (Member member : members) {
            System.out.println(member);
        }
    }
}
