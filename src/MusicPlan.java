import java.util.Scanner;

public class MusicPlan extends Subscription implements Billable, TrialSupport {
    private int trialDays = 14;
    Scanner sc = new Scanner(System.in);

    public MusicPlan(String id, String title, float monthPrice, int startDate, boolean active, int trialDays) {
        super(id, title, monthPrice, startDate, active);
        this.trialDays = trialDays;
    }

    @Override
    public float monthlyCharge(float forMonth){
        if (active){
            int subscriptionDay = sc.nextInt();
             if (isInTrial(subscriptionDay)){
                return forMonth - ((forMonth / 30) * 14);
            }
        }

        return forMonth;
    }

    @Override
    public int trialDays() {
        return trialDays;
    }

    public boolean isInTrial(int date) {
        if (date >= 1 && date <= 14){
            return true;
        }

        return false;
    }
}
