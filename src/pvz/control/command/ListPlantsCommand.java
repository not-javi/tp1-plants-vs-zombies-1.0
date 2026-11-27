package pvz.control.command;

import pvz.logic.GameModel;
import pvz.logic.factories.PlantFactory;
import pvz.logic.gameobjects.Plant;
import pvz.view.GameView;
import pvz.view.Messages;

public class ListPlantsCommand extends Command {

	public ListPlantsCommand() {
		this.name = Messages.COMMAND_LIST_PLANTS_NAME;
		this.shortcut = Messages.COMMAND_LIST_PLANTS_SHORTCUT;
		this.details = Messages.COMMAND_LIST_PLANTS_DETAILS;
		this.help = Messages.COMMAND_LIST_PLANTS_HELP;
	}

	@Override
	public void execute(GameModel game, GameView view) {
		view.showMessage(getPlantsList());
	}

	private String getPlantsList() {
	    StringBuilder sb = new StringBuilder();
	    for (Plant plant : PlantFactory.getAvailablePlants()) {
	        sb.append(plant.getDescription()).append(System.lineSeparator());
	    }
	    return sb.toString();
	}
}
