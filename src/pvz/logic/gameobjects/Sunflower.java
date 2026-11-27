package pvz.logic.gameobjects;

import utils.Position;
import pvz.logic.GameWorld;
import pvz.view.Messages;

public class Sunflower extends Plant {

	public static final int FREQUENCY = 3;

	public static final int MAX_LIFE = 1;

	public static final int COST = 20;
	
	private static final int DAMAGE = 0;

	private int freqCount;

	public Sunflower(Position pos, GameWorld game) {
		super(game, pos, MAX_LIFE, COST, DAMAGE, Messages.SUNFLOWER_NAME);
		freqCount = -1;
	}

	public Sunflower() {
		this(null, null);
	}
	
	@Override
	public void update() {
		if (!isAlive()) {
			return;
		}
		freqCount++;
		if (freqCount >= FREQUENCY) {
			game.generateSun();
			freqCount = 0;
		}
	}

	@Override
	public String getDescription() {
		return Messages.SUNFLOWER_DESCRIPTION.formatted(COST, DAMAGE, MAX_LIFE);
	}

	@Override
	public String getSymbol() {
	    return Messages.SUNFLOWER_SYMBOL;
	}

	@Override
	public Plant copy(Position pos, GameWorld game) {
		return new Sunflower(pos, game);
	}
}
