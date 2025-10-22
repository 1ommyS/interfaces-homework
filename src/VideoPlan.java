import java.util.Arrays;

public class VideoPlan extends Subscription implements Billable, Pausable, Sharable {
    int profiles = 0;
    private int maxProfiles;
    private String[] members = new String[10];
    private PauseWindow[] pauses = new PauseWindow[11];

    public VideoPlan(String id, String title, float monthlyPrice,
                     int startDate, boolean active, int maxProfiles,
                     String[] members, PauseWindow[] pauses) {
        super(id, title, monthlyPrice, startDate, active);
        this.maxProfiles = maxProfiles;
        this.members = members;
        this.pauses = pauses;
    }

    public int getMaxProfiles() {
        return maxProfiles;
    }

    public void setMaxProfiles(int maxProfiles) {
        this.maxProfiles = maxProfiles;
    }

    public String[] getMembers() {
        return members;
    }

    public void setMembers(String[] members) {
        this.members = members;
    }

    public PauseWindow[] getPauses() {
        return pauses;
    }

    public void setPauses(PauseWindow[] pauses) {
        this.pauses = pauses;
    }

    @Override
    public float monthlyCharge(float forMonth) {
        float dayPrice = monthlyPrice / 30;
        float daysPrice = 0;
        for (int date = 1; date <= forMonth; date++) {
            if (isPausedOn(date) == false) daysPrice += dayPrice;
            else daysPrice +=0;

        }

        return daysPrice;
    }

    @Override
    public boolean isPausedOn(int date) {

        for (int i = 0; i < pauses.length; i++) {
            if (date >= pauses[i].getFrom() && date <= pauses[i].getTo()) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void pause(int from, int to) {
        System.out.println("Подписка временно приостановлена на " + (to - from) + " день(дней)");
        if (from > to || from <= 0 || from > 30) throw new RuntimeException("Введи корркетные числа дат");
    }

    @Override
    public int maxProfiles() {
        return maxProfiles;
    }

    @Override
    public void addMember(String userId) {
        for (int i = 0; i < members.length; i++) {
            if (members[i] == null && profiles < maxProfiles) {
                profiles++;
                members[i] = userId;
                break;
            }
        }
    }

    @Override
    public void removeMember(String userId) {
        for (int i = 0; i < members.length; i++) {
            if (members[i] == userId) {
                members[i] = null;
                break;
            }
        }
    }

    @Override
    public String toString() {
        return "VideoPlan{" +
                "pauses=" + Arrays.toString(pauses) +
                ", members=" + Arrays.toString(members) +
                ", maxProfiles=" + maxProfiles +
                ", active=" + active +
                ", monthlyPrice=" + monthlyPrice +
                '}';
    }
}
