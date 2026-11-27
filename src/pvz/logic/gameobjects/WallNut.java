package pvz.logic.gameobjects;

import utils.Position;
import pvz.logic.GameWorld;
import pvz.view.Messages;

public class WallNut extends Plant {

	public static final int MAX_LIFE = 10;

	public static final int COST = 50;

	public static final int DAMAGE = 0;

	public WallNut(Position pos, GameWorld game) {
		super(game, pos, MAX_LIFE, COST, DAMAGE, Messages.WALL_NUT_NAME);
	}

	public WallNut() {
		this(null, null);
	}
	
	@Override
	public void update() {
	}

	@Override
	public String getDescription() {
		return Messages.WALL_NUT_DESCRIPTION.formatted(COST, DAMAGE, MAX_LIFE);
	}

	@Override
	public String getSymbol() {
		return Messages.WALL_NUT_SYMBOL;
	}

	@Override
	public Plant copy(Position pos, GameWorld game) {
		return new WallNut(pos, game);
	}
}
