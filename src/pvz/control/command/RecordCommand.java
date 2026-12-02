package pvz.control.command;

import pvz.logic.GameModel;
import pvz.view.GameView;
import pvz.view.Messages;

public class RecordCommand extends Command{
	public RecordCommand() {
		this.name = Messages.COMMAND_RECORD_NAME;
		this.shortcut = Messages.COMMAND_RECORD_SHORTCUT;
		this.details = Messages.COMMAND_RECORD_DETAILS;
		this.help = Messages.COMMAND_RECORD_HELP;
	}

	@Override
	public void execute(GameModel game, GameView view) {
		view.showMessage(Messages.RECORD.formatted(game.getLevel(), game.getRecord()));
	}
}
