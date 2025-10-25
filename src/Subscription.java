public class Subscription {
    String id;
    String title;
    float monthlyPrice;
    int startDate;
    int startMonth;
    boolean active;

    public Subscription(String id, String title, float monthlyPrice, int startDate, int startMonth, boolean active) {
        this.id = id;
        this.title = title;
        this.monthlyPrice = monthlyPrice;
        this.startMonth = startMonth;
        this.startDate = startDate;
        this.active = active;
    }

    public static int daysInMonth(int month) {

        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> 28; //Скидка
            default -> -1;
        };
    }

    @Override
    public String toString() {
        return "Subscription{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", monthlyPrice=" + monthlyPrice +
                ", startDate=" + startDate +
                ", active=" + active +
                '}';
    }
}
