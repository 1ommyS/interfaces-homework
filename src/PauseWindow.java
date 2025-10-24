public class PauseWindow {
    int from;
    int to;

    public PauseWindow(int from, int to) {
        this.from = from;
        this.to = to;
    }

    public int getPausedDays() {
        return to - from + 1;
    }
}
