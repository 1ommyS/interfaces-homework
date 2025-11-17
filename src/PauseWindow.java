import java.util.Arrays;

public class PauseWindow {
    private int from;
    private int to;
    //private int[] window;

    public PauseWindow(int from, int to) {
        this.from = from;
        this.to = to;
        //this.window = createPauseWindow(from, to);
    }

    public int getFrom() {
        return from;
    }

    public int getTo() {
        return to;
    }

    /*   public int[] createPauseWindow(int from, int to) {
        if (from > to) System.err.println("не верные данные");
        else if (from == to) {
            int[] window = {from};

            return window;
        }
        int size = to - from + 1;
        int[] window = new int[size];
        for (int i = 0; i < size; i++) {
            window[i] = from + i;
        }

        return window;
    }*/

}
