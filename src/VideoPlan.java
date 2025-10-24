public class VideoPlan extends Subscription implements Billable, Pausable, Sharable {

    private int maxProfiles = 4;
    private String[] members = new String[maxProfiles];
    private PauseWindow[] pauses = new PauseWindow[5];

    @Override
    public float monthlyCharge(float forMonth) {
        if (active) {
            float priceDay = monthlyPrice / 30;
            float dayPrice = 0;
            for (int i = 0; i < 30; i++) {
                if (!isPausedOn(i)) {
                    dayPrice++;
                }
            }
            return priceDay * dayPrice;
        }
        return 0;
    }

    @Override
    public void pause(int from, int to) {
        if (from >= to) {
            for (int i = 0; i < pauses.length; i++) {
                if (pauses[i] == null) {
                    pauses[i] = new PauseWindow(from, to);
                    return;
                }
            }
        }
    }

    @Override
    public boolean isPausedOn(int date) {
        for (int i = 0; i < pauses.length; i++) {
            if (pauses[i] != null) {
                if (date >= pauses[i].getF() && date <= pauses[i].getT()) {
                    return true;
                }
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
        for (int i = 0; i < maxProfiles; i++) {
            if (members[i] == null) {
                members[i] = userId;
                return;
            }
        }
    }

    @Override
    public void removeMember(String userId) {
        for (int i = 0; i < maxProfiles; i++) {
            if (members[i].equals(userId)) {
                members[i] = null;
                return;
            }
        }
    }

    public VideoPlan(String id, String title, float monthlyPrice, int startDate, boolean active) {
        super(id, title, monthlyPrice, startDate, active);
    }
}
