package pvz.logic.gameobjects;

import pvz.logic.GameWorld;
import pvz.view.Messages;
import utils.Position;
import java.util.List;
import pvz.logic.actions.ExplosionAction;

public class CherryBomb extends Plant {

	public static final int MAX_LIFE = 2;

	public static final int FREQUENCY = 2;

	public static final int DAMAGE = 10;

	public static final int COST = 50;
	
	public static final int RADIUS = 1;

	private int freqCount;

	public CherryBomb(Position pos, GameWorld game) {
		super(game, pos, MAX_LIFE, COST, DAMAGE, Messages.CHERRY_BOMB_NAME);
		freqCount = -1;
	}
	
	public CherryBomb() {
		this(null, null);
	}

	@Override
	public void update() {
		if (!isAlive()) {
			return;
		}
		freqCount++;
		if (freqCount >= FREQUENCY) {
			List<Position> positions = this.pos.squareArea(RADIUS);
			game.pushAction(ExplosionAction.plantExplosion(DAMAGE, positions));
			this.takeDamage(this.life);
		}
	}
	
	@Override
	public String getNameShortcut() {
		return Messages.CHERRY_BOMB_NAME_SHORTCUT;
	}

	@Override
	public String getSymbol() {
		if (freqCount == FREQUENCY -1) {
			return Messages.CHERRY_BOMB_SYMBOL.toUpperCase();
		}
		return Messages.CHERRY_BOMB_SYMBOL;
	}

	@Override
	public Plant copy(Position pos, GameWorld game) {
		return new CherryBomb(pos, game);
	}
}
