package pvz.control.command;

import pvz.control.exception.CommandExecuteException;
import pvz.control.exception.CommandParseException;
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

	public Command create(String[] words) throws CommandParseException {
		if (words.length == 1) {
			return this;
		}
		throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
	}

	protected static void checkWords(String[] words, int expected) throws CommandParseException {
		if (words.length < expected)
			throw new CommandParseException(Messages.COMMAND_PARAMETERS_MISSING);
		if (words.length > expected)
			throw new CommandParseException(Messages.INVALID_COMMAND);
	}

	public abstract void execute(GameModel game, GameView view) throws CommandExecuteException;

	public String getName() {
		return name;
	}

	public String getShortcut() {
		return shortcut;
	}

	public String getDetails() {
		return details;
	}

	public String getHelp() {
		return help;
	}
}
