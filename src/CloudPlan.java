public class CloudPlan extends Subscription implements Billable {
    int storageTb;
    float baseTbPrice;
    float extraTbPrice = 150;

    public CloudPlan(String id, String title, float baseTbPrice, int startDate, int startMonth, boolean active, int storageTb) {
        super(id, title, baseTbPrice, startDate, startMonth, active);
        this.baseTbPrice = baseTbPrice;
        this.storageTb = storageTb;
    }

    @Override
    public float monthlyCharge(int subStatusUpdateDate, int forMonth) {
        if (active) {
            return (subStatusUpdateDate - startDate) * ((baseTbPrice + extraTbPrice * (storageTb - 1)) / Subscription.daysInMonth(forMonth));
        }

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
