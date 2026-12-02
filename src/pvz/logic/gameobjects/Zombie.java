package pvz.logic.gameobjects;

import utils.Position;
import pvz.logic.GameWorld;
import pvz.view.Messages;

public abstract class Zombie extends GameObject {
	
	private final static int POINTS = 10;

	private int freqCount = -1;

	private final int speed;
	
	private int maxLife;
	
	private boolean killedByExplosion = false;

	public Zombie(GameWorld game, Position pos, int life, int speed, int damage, String name) {
		super(game, pos, life, damage, name);
		this.speed = speed;
		this.maxLife = life;
	}

	@Override
	public boolean receivePlantAttack(int damage) {
		if (isAlive()) {
			this.takeDamage(damage);
			return true;
		}
		return false;
	}
	
	@Override
	public boolean receiveExplosionAttack(int damage) {
		if (isAlive()) {
			this.takeDamage(damage);
			// Only true if this explosion is the one that kills it, if it was already dead it doesn't get here
			if (!isAlive()) killedByExplosion = true;
			return true;
		}
		return false;
	}
	
	public int getMaxLife() {
		return maxLife;
	}

	@Override
	public void update() {
		if (!isAlive())
			return;
		Position next = pos.left();
		// If the next cell is free it walks when freqCount reaches its speed, if not it attacks what's in front and stays there
		if (game.isEmpty(next)) {
			freqCount++;
			if (freqCount >= speed) {	
				freqCount = 0;
				pos = next;
				game.zombieAttack(pos.left(), this.getDamage());
			}
		} else {
			if (game.zombieAttack(next, this.getDamage()))
				freqCount = 0;
			else if (freqCount < speed)
				freqCount++;
		}
	}

	@Override
	public void onExit() {
		game.zombieKilled();
		game.addPoints(killedByExplosion ? 2 * POINTS : POINTS);
	}

	@Override
	public boolean canBeSpawnedAt(Position pos) {
		return game.isInBoardLimit(pos) && game.isEmpty(pos);
	}

	public abstract Zombie copy(Position pos, GameWorld game);
	
	@Override
	public String getDescription() {
		return Messages.ZOMBIE_DESCRIPTION.formatted(getName(), speed, getDamage(), getMaxLife());
	}
}
