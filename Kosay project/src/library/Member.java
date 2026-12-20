package library;

public class Member {
    private String name;
    private int memberId;
    private int borrowedCount;

    public Member() {
        this.name = "Guest";
        this.memberId = 0;
        this.borrowedCount = 0;
    }

    public Member(String name, int memberId, int borrowedCount) {
        this.name = name;
        this.memberId = memberId;
        setBorrowedCount(borrowedCount);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public void setBorrowedCount(int borrowedCount) {
        if (borrowedCount >= 0) {
            this.borrowedCount = borrowedCount;
        } else {
            this.borrowedCount = 0;
        }
    }

    public boolean canBorrowMore() {
        return borrowedCount < 5;
    }

    public void addBorrowedBook() {
        if (canBorrowMore()) {
            borrowedCount++;
            System.out.println(name + " now has " + borrowedCount + " borrowed book(s).");
        } else {
            System.out.println(name + " has reached the borrowing limit (5 books).");
        }
    }
}