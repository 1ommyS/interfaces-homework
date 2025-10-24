public class PauseWindow implements Pausable {


    private int from;
    private int to;

    public PauseWindow(int from, int to) {
        this.from =from;
        this.to=to;
    }

    @Override
    public void pause(int from, int to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public boolean isPausedOn(int date) {
        return false;
    }

    public int getF() {
        return from;
    }

    public void setF(int from) {
        this.from = from;
    }

    public int getT() {
        return to;
    }

    public void setT(int to) {
        this.to = to;
    }
}