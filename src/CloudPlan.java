public class CloudPlan extends Subscription implements Billable {
    private int storageTb;
    private int baseTbPrice;
    private int extraTbPrice;

    public CloudPlan(String id, String title, float monthlyPrice,
                     int startDate, boolean active, int baseTbPrice,
                     int extraTbPrice, int storageTb) {
        super(id, title, monthlyPrice, startDate, active);
        this.baseTbPrice = baseTbPrice;
        this.extraTbPrice = extraTbPrice;
        this.storageTb = storageTb;
    }

    public int getBaseTbPrice() {
        return baseTbPrice;
    }

    public void setBaseTbPrice(int baseTbPrice) {
        this.baseTbPrice = baseTbPrice;
    }

    public int getExtraTbPrice() {
        return extraTbPrice;
    }

    public void setExtraTbPrice(int extraTbPrice) {
        this.extraTbPrice = extraTbPrice;
    }

    public int getStorageTb() {
        return storageTb;
    }

    public void setStorageTb(int storageTb) {
        this.storageTb = storageTb;
    }

    @Override
    public float monthlyCharge(float forMonth) {
        float dayPrice = monthlyPrice / 30;
        float daysPrice = 0;
        for (int date = 1; date <= forMonth; date++) {
            daysPrice += dayPrice;
        }

        return daysPrice + baseTbPrice + extraTbPrice;
    }
}
