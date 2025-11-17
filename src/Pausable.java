public interface Pausable {
    void pause(int from, int to);

    boolean isPausedOn(int date);
}
