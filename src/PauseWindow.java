public class PauseWindow {
    private int wStart;
    private int wEnd;

    public PauseWindow(int wStart, int wEnd) {
        this.wStart = wStart;
        this.wEnd = wEnd;
    }

    public int getStart() {
        return wStart;
    }

    public void setStart(int wStart) {
        this.wStart = wStart;
    }

    public int getEnd() {
        return wEnd;
    }

    public void setEnd(int wEnd) {
        this.wEnd = wEnd;
    }
}
