package pvz.logic;

import java.util.Random;
import pvz.control.Level;
import utils.Position;
import pvz.logic.factories.ZombieFactory;
import pvz.logic.gameobjects.Zombie;

/**
 * Manages the full lifecycle of zombies for a game session.
 *
 * <p>
 * Responsibilities: deciding each cycle whether to spawn a new zombie
 * (probabilistically, subject to the remaining quota from {@link Level}),
 * delegating per-cycle updates and dead-removal to the underlying
 * {@link ZombieList}, and answering win/loss queries
 *
 */
public class ZombiesManager {

	private GameWorld game;

	private Level level;

	private Random rand;

	private int remainingZombies;

	private int zombiesAlive;

	public ZombiesManager(GameWorld game, Level level, Random rand) {
		this.game = game;
		this.level = level;
		this.rand = rand;
		zombiesAlive = 0;
		remainingZombies = level.getNumberOfZombies();
	}

	/**
	 * Checks if the game should add (if possible) a zombie to the game.
	 * 
	 * @return <code>true</code> if a zombie should be added to the game.
	 */
	private boolean shouldAddZombie() {
		return rand.nextDouble() < level.getZombieFrequency();
	}

	/**
	 * Return a random row within the board limits.
	 * 
	 * @return a random row.
	 */

	private int randomZombieRow() {
		return rand.nextInt(GameWorld.NUM_ROWS);
	}

	public boolean addZombie() {
		int row = randomZombieRow();
		return addZombie(row);
	}

	public boolean addZombie(int row) {
		Position aux = new Position(row, GameWorld.NUM_COLS);
		// The zombie is created before checking if it has to spawn on purpose, spawnRandomZombie uses rand
		// and changing the order would change the whole game for the same seed
		Zombie zombie = ZombieFactory.spawnRandomZombie(game, aux, rand);
		if (getRemainingZombies() > 0 && shouldAddZombie()) {
			if (game.addGameObject(zombie)) {
				remainingZombies--;
				zombieAdded();
				return true;
			}
		}
		return false;
	}

	public int getRemainingZombies() {
		return remainingZombies;
	}

	public void update() {
		addZombie();
	}

	public boolean areAllZombiesDead() {
		return zombiesAlive <= 0;
	}

	public void zombieKilled() {
		zombiesAlive--;
	}

	public void zombieAdded() {
		zombiesAlive++;
	}
}
