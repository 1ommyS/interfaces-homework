public class VideoPlan extends Subscription implements Billable, Pausable, Sharable {

    private int maxProfiles = 4;
    private String[] members = new String[maxProfiles];
    private PauseWindow[] pauses = new PauseWindow[5];

    public VideoPlan(String id, String title, float monthlyPrice, int startDate) {
        super(id, title, monthlyPrice, startDate);
        active = false;
    }


    public String[] getMembers() {
        return members;
    }

    @Override
    public float monthlyCharge(float forMonth) {
        if (!active) return 0;
        int totalDays = 30 - getStartDate();
        float dailyPrice = monthlyPrice / totalDays;
        System.out.printf("Цена за 1 день = %.2f денег", dailyPrice);
        int pauseDays = 0;
        for (PauseWindow pause : pauses) {
            if (pause != null) {
                int days = pause.getPausedDays();
                pauseDays += days;
            }
        }
        int activeDays = totalDays - pauseDays;
        return activeDays * dailyPrice;

    }

    @Override
    public void pause(int from, int to) {
        for (int i = 0; i < pauses.length; i++) {
            if (pauses[i] == null) {
                pauses[i] = new PauseWindow(from, to);
                return;
            }
        }
        System.out.println("Превышен лимит пауз");
    }

    @Override
    public boolean isPausedOn(int date) {
        for (PauseWindow pause : pauses) {
            if (date >= pause.from && date <= pause.to)
                return true;
        }
        return false;
    }

    @Override
    public int maxProfiles() {
        return maxProfiles;
    }

    @Override
    public void addMember(String userId) {
        for (int i = 0; i < members.length; i++) {
            if (members[i] == null) {
                members[i] = userId;
                return;
            }
        }
        System.out.println("Превышен лимит участников");
    }

    @Override
    public void removeMember(String userId) {
        for (int i = 0; i < members.length; i++) {
            if (members[i].equals(userId)) {
                members[i] = null;
                return;
            }
        }
    }

}
