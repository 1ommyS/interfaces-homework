public class Subscription {
    private String id;
    private String title;
    protected float monthlyPrice;
    private int startDate;
    protected boolean active;

    public Subscription(String id, String title, float monthlyPrice, int startDate) {
        this.id = id;
        this.title = title;
        this.monthlyPrice = monthlyPrice;
        this.startDate = startDate;
        this.active = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getStartDate() {
        return startDate;
    }

    public void activate() {
        active = true;
    }

    public void cancel() {
        active = false;
    }

    public boolean isActive() {
        return active;
    }

    public float price() {
        return monthlyPrice;
    }


}
