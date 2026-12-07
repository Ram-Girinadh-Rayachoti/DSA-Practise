package DsaProblems;

public class BookExchange {

    public static void main(String[] args) {

        System.out.println(maxBooks(5, 2, 10)); // 3
        System.out.println(maxBooks(1, 2, 5));   // 9

    }

    private static long maxBooks(long cost, long x, long money) {

        if (cost <= 0 || x <= 0 || money < 0) {
            throw new IllegalArgumentException("Invalid input");
        }

        // Exchanging 1 empty book for 1 new book never ends.
        if (x == 1) {
            return -1; // Represents unlimited books
        }

        // Step 1: Buy initial books
        long purchasedBooks = money / cost;

        // Step 2: Read all purchased books
        long totalBooks = purchasedBooks;
        long emptyBooks = purchasedBooks;

        // Step 3: Exchange empty books
        while (emptyBooks >= x) {

            long newBooks = emptyBooks / x;

            // Unused empty books after exchange
            long remainingEmptyBooks = emptyBooks % x;

            // Read newly received books
            totalBooks += newBooks;

            // Newly read books also become empty
            emptyBooks = remainingEmptyBooks + newBooks;
        }

        return totalBooks;
    }
}