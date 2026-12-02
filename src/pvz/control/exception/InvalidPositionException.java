package pvz.control.exception;

import pvz.view.Messages;
import utils.Position;

public class InvalidPositionException extends CommandExecuteException {

	private static final long serialVersionUID = 1L;

	public InvalidPositionException() {
		super();
	}

	public InvalidPositionException(String message, Throwable cause) {
		super(message, cause);
	}

	public InvalidPositionException(String message) {
		super(message);
	}

	public InvalidPositionException(Throwable cause) {
		super(cause);
	}
	
	public InvalidPositionException(Position pos) {
		super(Messages.INVALID_POSITION + ": " + pos.positionToString());
	}

}
