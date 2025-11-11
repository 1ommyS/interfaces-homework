public class CloudPlan extends Subscription implements Billable {
    protected int storageTb;
    final int BASE_TB_LIMIT = 50;
    final int EXTRA_TB_PRICE = 2;

    public CloudPlan(String id, String title, float monthlyPrice, int startDate, boolean active, int storageTb) {
        super(title, id, monthlyPrice, startDate, active);
        if (storageTb < 0) {
            throw new IllegalArgumentException("Объём хранилища не может быть отрицательным");
        }
        this.storageTb = storageTb;
    }

    @Override
    public float monthlyCharge(int forMonth) {
        float seasonalFactor = 1.0f;
        if (forMonth == 12) {
            seasonalFactor = 1.2f;
        }

        if (storageTb <= BASE_TB_LIMIT) {
            return monthlyPrice * seasonalFactor;
        }
        int extraTb = storageTb - BASE_TB_LIMIT;
        float extraCost = extraTb * EXTRA_TB_PRICE;
        return (monthlyPrice + extraCost) * seasonalFactor;
    }
}
