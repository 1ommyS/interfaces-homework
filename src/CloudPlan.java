public class CloudPlan extends Subscription implements Billable {

    int storageTb;
    int baseTbPrice;
    int extraTbPrice;

    @Override
    public float monthlyCharge(float forMonth) {
        int price = 0;
        if (storageTb > baseTbPrice) {
            int count = baseTbPrice - storageTb;
            price = count * extraTbPrice;
        }
        return 0;
    }

    public CloudPlan(String id, String title, float monthlyPrice, int startDate, boolean active, int storageTb, int baseTbPrice, int extraTbPrice) {
        super(id, title, monthlyPrice, startDate, active);
        this.storageTb = storageTb;
        this.baseTbPrice = baseTbPrice;
        this.extraTbPrice = extraTbPrice;
    }
}