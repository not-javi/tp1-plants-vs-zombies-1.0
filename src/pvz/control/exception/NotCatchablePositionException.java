package pvz.control.exception;

public class NotCatchablePositionException extends CommandExecuteException {

	private static final long serialVersionUID = 1L;

	public NotCatchablePositionException() {
		super();
	}

	public NotCatchablePositionException(String message, Throwable cause) {
		super(message, cause);
	}

	public NotCatchablePositionException(String message) {
		super(message);
	}

	public NotCatchablePositionException(Throwable cause) {
		super(cause);
	}

}
