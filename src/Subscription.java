public class Subscription {

    protected String id;
    protected String title;
    protected float monthlyPrice;
    protected int startDate;
    protected boolean active;

    float price() {
        return  monthlyPrice;
    }

    boolean isActive() {
        return active;
    }

    void cancel() {
        this.active = false;
    }

    void activate() {
        this.active = true;
    }

    public String getId() {
        return id;
    }

    public Subscription(String id, String title, float monthlyPrice, int startDate, boolean active) {
        this.id = id;
        this.title = title;
        this.monthlyPrice = monthlyPrice;
        this.startDate = startDate;
        this.active = active;
    }
}