package pvz.control.command;

import pvz.control.exception.CommandExecuteException;
import pvz.logic.GameModel;
import pvz.view.Messages;
import utils.Position;

public class AddPlantCheatCommand extends AddPlantCommand {

	public AddPlantCheatCommand() {
		this(null, null);
	}

	protected AddPlantCheatCommand(String plantName, Position pos) {
		super(Messages.COMMAND_CHEAT_PLANT_NAME, Messages.COMMAND_CHEAT_PLANT_SHORTCUT,
				Messages.COMMAND_CHEAT_PLANT_DETAILS, Messages.COMMAND_CHEAT_PLANT_HELP, plantName, pos);
	}

	@Override
	protected AddCommand createCommand(String plantName, Position pos) {
		return new AddPlantCheatCommand(plantName, pos);
	}

	@Override
	protected boolean addObject(GameModel game) throws CommandExecuteException {
		return game.addPlantForFree(objectName, pos);
	}
}