public class VideoPlan extends Subscription implements Billable, Pausable, Sharable {
    private int maxProfiles = 4;
    private String[] members = new String[maxProfiles];
    private PauseWindow[] pauses = new PauseWindow[5];

    public VideoPlan(String id, String title, float monthPrice, int startDate, boolean active, int maxProfiles, String[] members, PauseWindow[] pauses) {
        super(id, title, monthPrice, startDate, active);
        this.maxProfiles = maxProfiles;
        this.members = members;
        this.pauses = pauses;
    }

    @Override
    public float monthlyCharge(float forMonth) {
        if (active) {
            float finalPrise = 0;
            for (int i = startDate; i < startDate + 30; i++) {
                if (isPausedOn(i)) continue;
                else finalPrise += forMonth / 30;
            }

            return finalPrise;
        }

        return 0;
    }

    @Override
    public void pause(int from, int to) {
        PauseWindow pause1 = new PauseWindow(from, to);
    }

    @Override
    public boolean isPausedOn(int date) {
        for (int i = 0; i < pauses.length; i++) {
            if (pauses[i].getFrom() < date && pauses[i].getTo() > date) {
                return true;
            }
        }

        return false;
    }

    @Override
    public int maxProfiles() {
        return maxProfiles;
    }
}


