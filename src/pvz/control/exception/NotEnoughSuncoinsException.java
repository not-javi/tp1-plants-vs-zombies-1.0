package pvz.control.exception;

public class NotEnoughSuncoinsException extends CommandExecuteException {

	private static final long serialVersionUID = 1L;

	public NotEnoughSuncoinsException() {
		super();
	}

	public NotEnoughSuncoinsException(String message, Throwable cause) {
		super(message, cause);
	}

	public NotEnoughSuncoinsException(String message) {
		super(message);
	}

	public NotEnoughSuncoinsException(Throwable cause) {
		super(cause);
	}

}
