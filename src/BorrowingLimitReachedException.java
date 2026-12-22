public class BorrowingLimitReachedException extends Exception {
    private static final long serialVersionUID = 1L;

    public BorrowingLimitReachedException(String message) {
        super(message);
    }
}
