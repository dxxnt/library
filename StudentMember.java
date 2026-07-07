public class StudentMember extends Member {
    private static final double FINE_PER_DAY = 5.0;

    public StudentMember(int memberId, String name) {
        super(memberId, name);
    }

    @Override
    public double calculateFine(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }
        return daysLate * FINE_PER_DAY;
    }
}
