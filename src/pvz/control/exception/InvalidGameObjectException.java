package pvz.control.exception;

public class InvalidGameObjectException extends CommandExecuteException {

	private static final long serialVersionUID = 1L;

	public InvalidGameObjectException() {
		super();
	}

	public InvalidGameObjectException(String message, Throwable cause) {
		super(message, cause);
	}

	public InvalidGameObjectException(String message) {
		super(message);
	}

	public InvalidGameObjectException(Throwable cause) {
		super(cause);
	}

}
