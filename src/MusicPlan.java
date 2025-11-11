public class MusicPlan extends Subscription implements Billable, TrialSupport {
    private  int trialDays = 14;

    public MusicPlan(String id, String title, float monthlyPrice, int startDate, boolean active, int trialDays) {
        super(id, title, monthlyPrice, startDate, active);
        this.trialDays = trialDays;
    }

    @Override
    public float monthlyCharge(int forMonth) {
        if (getStartDate() < forMonth) {
//            Считаю что в startDate передаем месяц
//            Если переданный forMonth меньше getStartDate, значит подписка еще не началась
            return 0.0f;
        }

        if (getStartDate() == forMonth) {
//            Берем что каждый месяц 30 дней
            float paidDays = 30 - trialDays;
            float dayCoast = monthlyPrice / 30;
            return paidDays * dayCoast;
        }

        if (getStartDate() > forMonth) {
            return monthlyPrice;
        }

        return 0.0f;
    }

    @Override
    public int trialDays() {
        return trialDays;
    }

    @Override
    public boolean isInTrial(int checkDate) {
        if (checkDate < trialDays) {
            return true;
        }
        return false;
    }
}
