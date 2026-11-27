package pvz.logic.gameobjects;

import pvz.logic.GameWorld;
import utils.Position;

public abstract class Plant extends GameObject {
	
	private int cost;

	public Plant(GameWorld game, Position p, int life, int cost, int damage, String name ) {
		super(game, p, life, damage, name);
		this.cost = cost;
	}

	@Override
	public boolean receiveZombieAttack(int damage) {
		if (isAlive()) {
			this.takeDamage(damage);
			return true;
		}
		return false;
	}

	public int getCost() {
		return this.cost;
	}

	@Override
	public boolean canBeSpawnedAt(Position pos) {
		return game.isInsideBoard(pos) && game.isEmpty(pos);
	}
	
	public abstract Plant copy(Position pos, GameWorld game);
}
