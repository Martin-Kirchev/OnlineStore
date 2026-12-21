package util.input;

public class IdPair {

    private final int firstID;
    private final int secondID;

    public IdPair(int firstID, int secondId) {
        this.firstID = firstID;
        this.secondID = secondId;
    }

    public int getFirstID() {
        return firstID;
    }

    public int getSecondID() {
        return secondID;
    }
}
