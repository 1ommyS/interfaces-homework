public class MusicPlan extends Subscription implements Billable, TrialSupport {
    private int trialDays;

    public MusicPlan(String id, String title,
                     float monthlyPrice, int startDate,
                     boolean active, int trialDays) {
        super(id, title, monthlyPrice, startDate, active);
        this.trialDays = trialDays;
    }

    public int getTrialDays() {
        return trialDays;
    }

    public void setTrialDays(int trialDays) {
        this.trialDays = trialDays;
    }

    @Override
    public float monthlyCharge(float forMonth) {
        float dayPrice = monthlyPrice / 30;
        float daysPrice = 0;
        for (int date = 1; date <= forMonth; date++) {
            if (date > trialDays) daysPrice += dayPrice;
        }

        return daysPrice;
    }

    @Override
    public int trialDays() {
        return trialDays;
    }

    @Override
    public boolean isInTrial(int date) {
        if (date <= trialDays) return true;//пробный период активен

        return false;//пробный период закончился
    }

    @Override
    public String toString() {
        return "MusicPlan{" +
                "trialDays=" + trialDays +
                ", active=" + active +
                ", monthlyPrice=" + monthlyPrice +
                '}';
    }
}
