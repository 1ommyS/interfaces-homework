

public class CloudPlan extends Subscription implements Billable {
    private int storageTb;
    private int baseTbPrice;
    private int extraTbPrice;

    public CloudPlan(String id, String title, float monthlyPrice, int startDate, int storageTb, int baseTbPrice, int extraTbPrice) {
        super(id, title, monthlyPrice, startDate);
        this.storageTb = storageTb;
        this.baseTbPrice = baseTbPrice;
        this.extraTbPrice = extraTbPrice;
    }

    @Override
    public float monthlyCharge(float forMonth) {
        if (!active) return 0;
        if (storageTb > 1) {
            return monthlyPrice + baseTbPrice + (storageTb - 1) * extraTbPrice;
        }
        return monthlyPrice + baseTbPrice;


    }
}


