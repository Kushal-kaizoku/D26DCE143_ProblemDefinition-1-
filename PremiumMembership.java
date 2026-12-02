package club.model;

public class PremiumMembership extends Membership implements Freezable {

    private static final int MAX_FREEZE_DAYS = 30;
    private int frozenDays = 0;

    public PremiumMembership(String name, int months) throws Exception {
        super(name, months);
    }

    public PremiumMembership(String name) throws Exception {
        super(name);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500;
    }

    @Override
    public double totalFee() {

        double total = super.totalFee();

        if (months >= 6) {
            total = total - (total * 10 / 100);
        }

        return total;
    }

    @Override
    public void freeze(int days) throws Exception{

        if (frozenDays + days > MAX_FREEZE_DAYS) {

            int left = MAX_FREEZE_DAYS - frozenDays;

            throw new Exception(
                "Freeze limit exceeded: only " + left + " day(s) left"
            );
        }

        frozenDays = frozenDays + days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}