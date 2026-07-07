public abstract class Member {
    private int memberId;
    private String name;
    protected Book issuedBook;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.issuedBook = null;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public Book getIssuedBook() {
        return issuedBook;
    }

    public void setIssuedBook(Book issuedBook) {
        this.issuedBook = issuedBook;
    }

    public abstract double calculateFine(int daysLate);

    @Override
    public String toString() {
        String bookInfo = (issuedBook == null) ? "No book issued" : issuedBook.getTitle();
        return "Member[id=" + memberId + ", name=" + name + ", type=" + getClass().getSimpleName()
                + ", issuedBook=" + bookInfo + "]";
    }
}
