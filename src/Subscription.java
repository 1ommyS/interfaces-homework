public class Subscription {
    private String id;
    private String title;
    protected float monthlyPrice;
    private int startDate;
    protected boolean active;

    public Subscription(String id, String title, float monthlyPrice,
                        int startDate, boolean active) {
        this.id = id;
        this.title = title;
        this.monthlyPrice = monthlyPrice;
        this.startDate = startDate;
        this.active = active;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getStartDate() {
        return startDate;
    }

    public void setStartDate(int startDate) {
        this.startDate = startDate;
    }

    public float getMonthlyPrice() {
        return monthlyPrice;
    }

    public void setMonthlyPrice(float monthlyPrice) {
        this.monthlyPrice = monthlyPrice;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String activate() {
        return "Подписка активирована";
    }

    public String cancel() {
        return "Подписка отменена";
    }

    public float price() {
        return monthlyPrice;
    }

    @Override
    public String toString() {
        return "Subscription{" +
                "active=" + active +
                ", id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", monthlyPrice=" + monthlyPrice +
                ", startDate=" + startDate +
                '}';
    }
}
