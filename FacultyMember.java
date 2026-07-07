public class FacultyMember extends Member {
    private static final double FINE_PER_DAY = 2.0;
    private static final int GRACE_DAYS = 5;

    public FacultyMember(int memberId, String name) {
        super(memberId, name);
    }

    @Override
    public double calculateFine(int daysLate) {
        if (daysLate <= GRACE_DAYS) {
            return 0.0;
        }
        return (daysLate - GRACE_DAYS) * FINE_PER_DAY;
    }
}
