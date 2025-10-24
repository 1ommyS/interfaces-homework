public class MusicPlan extends Subscription implements Billable, TrialSupport {

    private int trialDays = 14;

    public MusicPlan(String id, String title, float monthlyPrice, int startDate, boolean active, int trialDays) {
        super(id, title, monthlyPrice, startDate, active);
        this.trialDays = trialDays;
    }

    @Override
    public float monthlyCharge(float forMonth) {
        float priceDay = monthlyPrice / 30;
        float priceM = 0;
        for (int i = 0; i < forMonth; i++) {
            priceM += priceDay;
        }
        return priceM;
    }

    @Override
    public int trialDays() {
        return trialDays;
    }

    @Override
    public boolean isInTrial(int date) {
        int tr = date - startDate;
        return tr <= trialDays;
    }
}