public class MusicPlan extends Subscription implements Billable, TrialSupport {
    private int trialDays;

    public MusicPlan(String id, String title, float monthlyPrice, int startDate, int startMonth, boolean active, int trialDays) {
        super(id, title, monthlyPrice, startDate, startMonth, active);

        if (!active) {
            trialDays = 0;
        }
        this.trialDays = trialDays;
    }

    @Override
    public float monthlyCharge(int subStatusUpdateDate, int forMonth) {

        int totalDaysDiscountInc = (subStatusUpdateDate - (startDate + trialDays));
        float dailyCost = (monthlyPrice / Subscription.daysInMonth(forMonth));
        if (active && !isInTrial(subStatusUpdateDate)) return totalDaysDiscountInc * dailyCost;

        return 0;
    }

    @Override
    public int trialDays() {
        return trialDays;
    }

    @Override
    public boolean isInTrial(int date) {
        return date - startDate <= trialDays;
    }

    @Override
    public String toString() {
        return "MusicPlan{" +
                "trialDays=" + trialDays +
                ", id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", monthlyPrice=" + monthlyPrice +
                ", startDate=" + startDate +
                ", startMonth=" + startMonth +
                ", active=" + active +
                '}';
    }
}
