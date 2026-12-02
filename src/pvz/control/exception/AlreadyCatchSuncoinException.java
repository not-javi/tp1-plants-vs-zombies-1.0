package pvz.control.exception;

public class AlreadyCatchSuncoinException extends CommandExecuteException {

	private static final long serialVersionUID = 1L;

	public AlreadyCatchSuncoinException() {
		super();
	}

	public AlreadyCatchSuncoinException(String message, Throwable cause) {
		super(message, cause);
	}

	public AlreadyCatchSuncoinException(String message) {
		super(message);
	}

	public AlreadyCatchSuncoinException(Throwable cause) {
		super(cause);
	}

}
