public class Subscription {
    protected String id;
    protected String title;
    protected float monthPrice;
    protected int startDate;
    protected boolean active;

    public Subscription(String id, String title, float monthPrice, int startDate, boolean active) {
        this.id = id;
        this.title = title;
        this.monthPrice = monthPrice;
        this.startDate = startDate;
        this.active = active;
    }

    public boolean activate(boolean active){
        return active;
    }

    public boolean cancel(boolean active){
        return !active;
    }

    public void isActive(boolean active){
        System.out.println(active);
    }

    public void price(float monthPrice){
        System.out.println(monthPrice);
    }
}
