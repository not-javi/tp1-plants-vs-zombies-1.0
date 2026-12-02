package pvz.control.command;

import pvz.control.exception.CommandExecuteException;
import pvz.control.exception.CommandParseException;
import pvz.logic.GameModel;
import pvz.view.GameView;
import pvz.view.Messages;
import utils.Position;

public class CatchCommand extends Command {

	private Position pos;

	public CatchCommand() {
		this.name = Messages.COMMAND_CATCH_NAME;
		this.shortcut = Messages.COMMAND_CATCH_SHORTCUT;
		this.details = Messages.COMMAND_CATCH_DETAILS;
		this.help = Messages.COMMAND_CATCH_HELP;
	}

	public CatchCommand(Position pos) {
		this();
		this.pos = pos;
	}

	@Override
	public Command create(String[] words) throws CommandParseException {
		checkWords(words, 3);
		try {
			int col = Integer.parseInt(words[1]);
			int row = Integer.parseInt(words[2]);
			return new CatchCommand(new Position(row, col));
		} catch (NumberFormatException nfe) {
			throw new CommandParseException(Messages.INVALID_POSITION, nfe);
		}
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		game.catchObject(pos);
		view.showGame();
	}

}
