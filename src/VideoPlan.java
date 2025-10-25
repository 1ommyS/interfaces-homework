import java.util.Arrays;
import java.util.Objects;

public class VideoPlan extends Subscription implements Billable, Pausable, Sharable {
    private int maxProfiles = 4;
    private String[] members = new String[maxProfiles];
    private PauseWindow[] pauses = new PauseWindow[5];

    public VideoPlan(String id, String title, float monthlyPrice, int startDate, int startMonth, boolean active) {
        super(id, title, monthlyPrice, startDate, startMonth, active);
        if (members[0] == null) {
            members[0] = new String("Я");
        }
    }

    @Override
    public float monthlyCharge(int subStatusUpdateDate, int forMonth) {
        int pausedDaysCount = 0;

        for (int i = 0; i < pauses.length; i++) {
            if (pauses[i] != null) pausedDaysCount = pausedDaysCount + pauses[i].getEnd() - pauses[i].getStart();
        }

        int totalDaysDiscountInc = (subStatusUpdateDate - (startDate + pausedDaysCount));
        float dailyCost = (monthlyPrice / Subscription.daysInMonth(forMonth));
        if (active && (pausedDaysCount < subStatusUpdateDate - startDate)) return totalDaysDiscountInc * dailyCost;

        return 0;
    }

    @Override
    public void pause(int from, int to) {
        if (pauses[pauses.length - 1] == null) {
            for (int i = 0; i < pauses.length; i++) {
                if (pauses[i] == null) {
                    pauses[i] = new PauseWindow(from, to);
                    break;
                }
            }
        } else {
            System.out.print("Не осталось свободных мест пауз");
        }
    }

    @Override
    public boolean isPausedOn(int date) {
        for (int i = 0; pauses[i] != null; i++) {
            if (pauses[i].getStart() <= date && pauses[i].getEnd() >= date) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int maxProfiles() {
        return maxProfiles;
    }

    @Override
    public void addMember(String userId) {
        if (members[members.length - 1] == null) {
            for (int i = 0; i < members.length; i++) {
                if (members[i] == null) {
                    members[i] = userId;
                    break;
                }
            }
        } else {
            System.out.print("Не осталось свободных мест для профиля");
        }
    }

    @Override
    public void removeMember(String userId) {
        for (int i = 0; i < members.length; i++) {
            if (Objects.equals(members[i], userId)) {
                members[i] = null;
                break;
            }
        }
    }

    @Override
    public String toString() {
        return "VideoPlan{" +
                "maxProfiles=" + maxProfiles +
                ", members=" + Arrays.toString(members) +
                ", pauses.length=" + pauses.length +
                ", id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", monthlyPrice=" + monthlyPrice +
                ", startDate=" + startDate +
                ", startMonth=" + startMonth +
                ", active=" + active +
                '}';
    }
}
