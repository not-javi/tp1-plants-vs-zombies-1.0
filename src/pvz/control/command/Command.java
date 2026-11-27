package pvz.control.command;

import pvz.logic.GameModel;
import pvz.view.GameView;
import pvz.view.Messages;

public abstract class Command {

	protected String name = "";
	protected String shortcut = "";
	protected String details = "";
	protected String help = "";

	public boolean matchCommand(String com) {
		return (com.equalsIgnoreCase(name) || com.equalsIgnoreCase(shortcut));
	}

	public Command create(String[] words) {
		if (words.length == 1) {
			return this;
		}
		return new ErrorCommand(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
	}

	protected static Command checkWords(String[] words, int expected) {
		if (words.length < expected)
			return new ErrorCommand(Messages.COMMAND_PARAMETERS_MISSING);
		if (words.length > expected)
			return new ErrorCommand(Messages.INVALID_COMMAND);
		return null;
	}

	public abstract void execute(GameModel game, GameView view);

	protected String getName() {
		return name;
	}

	protected String getShortcut() {
		return shortcut;
	}

	public String getDetails() {
		return details;
	}

	public String getHelp() {
		return help;
	}
}
