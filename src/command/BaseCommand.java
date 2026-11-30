package command;

public abstract class BaseCommand implements Command {

    StoreController receiver = StoreController.getInstance();


    public StoreController getReceiver() {
        return receiver;
    }
}
