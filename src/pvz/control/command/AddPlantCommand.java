package pvz.control.command;

import pvz.logic.GameModel;
import pvz.view.Messages;
import pvz.logic.factories.PlantFactory;
import utils.Position;

public class AddPlantCommand extends AddCommand {

	public AddPlantCommand() {
		this(null, null);
	}

	protected AddPlantCommand(String plantName, Position pos) {
		this(Messages.COMMAND_ADD_PLANT_NAME, Messages.COMMAND_ADD_PLANT_SHORTCUT, Messages.COMMAND_ADD_PLANT_DETAILS,
				Messages.COMMAND_ADD_PLANT_HELP, plantName, pos);
	}

	protected AddPlantCommand(String name, String shortcut, String details, String help, String plantName,
			Position pos) {
		super(name, shortcut, details, help, plantName, pos);
	}

	@Override
	protected AddCommand createCommand(String plantName, Position pos) {
		return new AddPlantCommand(plantName, pos);
	}

	@Override
	protected boolean isValidObject() {
		return PlantFactory.spawnPlant(objectName, null, pos) != null;
	}

	@Override
	protected boolean addObject(GameModel game) {
		return game.addGameObject(objectName, pos);
	}

	@Override
	protected String addErrorMessage() {
		return Messages.NOT_ENOUGH_COINS;
	}
}