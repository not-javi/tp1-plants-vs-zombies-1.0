package pvz.logic.actions;

import utils.Position;
import java.util.List;
import pvz.logic.Attacker;
import pvz.logic.GameWorld;

public class ExplosionAction implements GameAction {

	private final int damage;

	private final List<Position> positions;

	private final Attacker attacker;

	public ExplosionAction(int damage, Attacker attacker, List<Position> positions) {
		this.damage = damage;
		this.positions = positions;
		this.attacker = attacker;
	}

	public static ExplosionAction plantExplosion(int damage, List<Position> positions) {
		return new ExplosionAction(damage, Attacker.EXPLOSION, positions);
	}

	public static ExplosionAction zombieExplosion(int damage, List<Position> positions) {
		return new ExplosionAction(damage, Attacker.ZOMBIE, positions);
	}

	@Override
	public void execute(GameWorld game) {
		for (Position pos : positions) {
			attacker.attack(game, pos, damage);
		}
	}
}
