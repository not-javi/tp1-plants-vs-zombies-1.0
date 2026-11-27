package pvz.control.command;

import pvz.logic.GameModel;
import pvz.logic.factories.ZombieFactory;
import pvz.view.Messages;
import utils.Position;

public class AddZombieCommand extends AddCommand {

	public AddZombieCommand() {
		this(null, null);
	}

	protected AddZombieCommand(String zombieName, Position pos) {
		super(Messages.COMMAND_ADD_ZOMBIE_NAME, Messages.COMMAND_ADD_ZOMBIE_SHORTCUT,
				Messages.COMMAND_ADD_ZOMBIE_DETAILS, Messages.COMMAND_ADD_ZOMBIE_HELP, zombieName, pos);
	}

	@Override
	protected AddCommand createCommand(String zombieName, Position pos) {
		return new AddZombieCommand(zombieName, pos);
	}

	@Override
	protected boolean isValidObject() {
		return ZombieFactory.spawnZombie(objectName, null, pos) != null;
	}

	@Override
	protected boolean addObject(GameModel game) {
		return game.addGameObject(objectName, pos);
	}

	@Override
	protected String addErrorMessage() {
		return Messages.INVALID_POSITION;
	}

}
