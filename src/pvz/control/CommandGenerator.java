package pvz.control;

import java.util.Arrays;
import java.util.List;
import pvz.control.command.*;
import pvz.control.exception.CommandParseException;
import pvz.view.Messages;

public class CommandGenerator {
	
	public static final List<Command> AVAILABLE_COMMANDS = Arrays.asList(new AddPlantCommand(), new AddZombieCommand(),
			new AddPlantCheatCommand(), new CatchCommand(), new ListPlantsCommand(), new ListZombiesCommand(),
			new ResetCommand(), new RecordCommand(), new HelpCommand(), new ExitCommand(), new UpdateCommand());
	
	public static Command parse(String[] commandWords) throws CommandParseException {
	    for (Command command : AVAILABLE_COMMANDS) {
	        if (command.matchCommand(commandWords[0])) {
	            return command.create(commandWords);
	        }
	    }
	    throw new CommandParseException(Messages.UNKNOWN_COMMAND);
	}
	
	public static String commandHelp() {
	    StringBuilder text = new StringBuilder(Messages.HELP_AVAILABLE_COMMANDS);
	    for (Command command : AVAILABLE_COMMANDS) {
	        text.append(System.lineSeparator());
	        text.append(command.getDetails());
	        text.append(": ");
	        text.append(command.getHelp());
	    }
	    return text.toString();
	}
	
	
	
	
	
	
	
	
}
