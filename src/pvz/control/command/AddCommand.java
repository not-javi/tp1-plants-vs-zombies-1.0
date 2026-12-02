package pvz.control.command;

import pvz.control.exception.CommandExecuteException;
import pvz.control.exception.CommandParseException;
import pvz.logic.GameModel;
import pvz.view.GameView;
import pvz.view.Messages;
import utils.Position;

public abstract class AddCommand extends Command {

	protected Position pos;

	protected String objectName;

	protected AddCommand(String name, String shortcut, String details, String help, String objectName, Position pos) {
		this.name = name;
		this.shortcut = shortcut;
		this.details = details;
		this.help = help;
		this.objectName = objectName;
		this.pos = pos;
	}

	protected abstract AddCommand createCommand(String objectName, Position pos);

	protected abstract boolean addObject(GameModel game) throws CommandExecuteException;

	@Override
	public Command create(String[] words) throws CommandParseException {
		checkWords(words, 4);
		try {
			int col = Integer.parseInt(words[2]);
			int row = Integer.parseInt(words[3]);
			return createCommand(words[1], new Position(row, col));
		} catch (NumberFormatException nfe) {
			throw new CommandParseException(Messages.INVALID_POSITION, nfe);
		}
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		addObject(game);
		game.update();
		view.showGame();
	}
}
