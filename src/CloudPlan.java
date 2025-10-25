public class CloudPlan extends Subscription implements Billable {
    private int storageTb;
    private float baseTbPrice;
    private float extraTbPrice = 150;

    public CloudPlan(String id, String title, float baseTbPrice, int startDate, int startMonth, boolean active, int storageTb) {
        super(id, title, baseTbPrice, startDate, startMonth, active);
        this.storageTb = storageTb;
        this.baseTbPrice = baseTbPrice;
    }

    @Override
    public float monthlyCharge(int subStatusUpdateDate, int forMonth) {
        int totalDaysDiscountInc = subStatusUpdateDate - startDate;
        float dailyCost = (baseTbPrice + extraTbPrice * (storageTb - 1)) / Subscription.daysInMonth(forMonth);
        if (active) return totalDaysDiscountInc * dailyCost;

        return 0;
    }

    @Override
    public String toString() {
        return "CloudPlan{" +
                "storageTb=" + storageTb +
                ", baseTbPrice=" + baseTbPrice +
                ", extraTbPrice=" + extraTbPrice +
                ", id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", startDate=" + startDate +
                ", startMonth=" + startMonth +
                ", active=" + active +
                '}';
    }
}
