package util.result;

public class Result {

    private ResultState state;
    private String message;
    private Object data;

    public Result(ResultState state, String message, Object data) {

        this.state = state;
        this.message = message;
        this.data = data;
    }

    public Result(ResultState state, String message) {

        this.state = state;
        this.message = message;
        this.data = null;
    }

    public static Result successful(String message, String data) {

        return new Result(ResultState.SUCCESSFUL, message, data);
    }

    public static Result successful(String message) {

        return new Result(ResultState.SUCCESSFUL, message);
    }

    public static Result failed(String message, String... data) {

        return new Result(ResultState.FAILED, message, data);
    }

    public static Result failed(String message) {

        return new Result(ResultState.FAILED, message);
    }

    public ResultState getState() {
        return state;
    }

    public String getMessage() {
        return message;
    }

    public Object getData() {
        return data;
    }
}
