package command;

public abstract class BaseCommand implements Command {

    private final StoreService receiver;

    public BaseCommand(StoreService receiver) {
        this.receiver = receiver;
    }

    protected StoreService getReceiver() {
        return receiver;
    }

}
