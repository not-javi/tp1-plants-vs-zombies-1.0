package pvz.control.command;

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

	protected abstract boolean isValidObject();

	protected abstract boolean addObject(GameModel game);

	protected abstract String addErrorMessage();

	@Override
	public Command create(String[] words) {
		Command error = checkWords(words, 4);
		if (error != null)
			return error;
		try {
			int col = Integer.parseInt(words[2]);
			int row = Integer.parseInt(words[3]);
			return createCommand(words[1], new Position(row, col));
		} catch (NumberFormatException nfe) {
			return new ErrorCommand(Messages.INVALID_COMMAND);
		}
	}

	@Override
	public void execute(GameModel game, GameView view) {
		if (!game.isValidPosition(pos)) {
			view.showError(Messages.INVALID_POSITION);
		} else if (!isValidObject()) {
			view.showError(Messages.INVALID_GAME_OBJECT);
		} else if (!addObject(game)) {
			view.showError(addErrorMessage());
		} else {
			game.update();
			view.showGame();
		}
	}
}
