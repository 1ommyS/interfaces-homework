public class VideoPlan extends Subscription implements Billable, Pausable, Sharable {
    int maxProfiles = 4;

    String[] members = {"Анна", "Борис", "Виктор"};

    int[][] periods = {
            {10, 15},
            {20, 25}
    };

    public VideoPlan(String id, String title, float monthlyPrice, int startDate, boolean active) {
        super(id, title, monthlyPrice, startDate, active);
    }

    public String getMembers() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < members.length; i++) {
            sb.append(members[i]);
            if (i < members.length - 1) {
                sb.append(',');
            }
        }
        return sb.toString();
    }

    @Override
    public float monthlyCharge(int forMonth) {
        if (!isActive()) {
            return 0.0f;
        }

        for (int day = 1; day <= 31; day++) {
            if (isPausedOn(day)) {
                return 0.0f;
            }
        }

        return getMonthlyPrice();
    }

    @Override
    public void pause(int from, int to) {
        if (from < 1 || to < 1) {
            throw new IllegalArgumentException("Даты должны быть положительными");
        }
        if (from > to) {
            throw new IllegalArgumentException("Начальная дата должна быть <= конечной");
        }

        int[][] newPeriods = new int[periods.length + 1][2];

        for (int i = 0; i < periods.length; i++) {
            newPeriods[i] = periods[i];
        }

        newPeriods[periods.length] = new int[]{from, to};

        periods = newPeriods;

        for (int i = 0; i < periods.length; i++) {
            System.out.print("Период " + i + ": ");
            for (int j = 0; j < periods[i].length; j++) {
                System.out.print(periods[i][j] + " ");
            }
            System.out.println();
        }
    }

    @Override
    public boolean isPausedOn(int date) {
        if (date < 1) {
            return false;
        }

        for (int[] preriod : periods) {
            int start = preriod[0];
            int end = preriod[1];

            if (date >= start && date <= end) {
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

        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("ID пользователя не может быть пустым");
        }

        if (members.length >= maxProfiles) {
            throw new IllegalStateException(
                    "Превышено максимальное число профилей: " + maxProfiles
            );
        }

        String[] newMembers = new String[members.length + 1];

        for (int i = 0; i < members.length; i++) {
            newMembers[i] = members[i];
        }

        newMembers[members.length] = userId;

        members = newMembers;
    }

    @Override
    public void removeMember(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("ID пользователя не может быть пустым");
        }

        int indexToRemove = -1;
        for (int i = 0; i < members.length; i++) {
            if (members[i].equals(userId)) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove == -1) {
            return;
        }

        String[] newMembers = new String[members.length - 1];

        for (int i = 0, j = 0; i < members.length; i++) {
            if (i != indexToRemove) {
                newMembers[j++] = members[i];
            }
        }

        members = newMembers;
    }
}
