public class MusicPlan extends Subscription implements Billable, TrialSupport {
    private int trialDays = 14;

    public MusicPlan(String id, String title, float monthlyPrice, int startDate, int trialDays) {
        super(id, title, monthlyPrice, startDate);
        this.trialDays = trialDays;
        active = false;
    }


    @Override
    //считаем что forMonth - месяц с дня подписки
    public float monthlyCharge(float forMonth) {
        if (!active) return 0;
        if (forMonth == 1) {
            int paidDays = 30 - trialDays;
            float dailyPrice = monthlyPrice / 30;
            return paidDays * dailyPrice;
        }
        return monthlyPrice;
    }

    @Override
    public int trialDays() {
        return trialDays;
    }

    @Override
    public boolean isInTrial(int date) {
        if (date < getStartDate())
            return false;
        return date - getStartDate() <= trialDays;
    }
}
