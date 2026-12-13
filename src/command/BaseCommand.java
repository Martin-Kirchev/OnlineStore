package command;

public abstract class BaseCommand implements Command {

    StoreService receiver = StoreService.getInstance();



    protected StoreService getReceiver() {
        return receiver;
    }

}
