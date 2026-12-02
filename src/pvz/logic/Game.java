package pvz.logic;

import java.util.Random;
import pvz.control.Level;
import pvz.control.exception.*;
import utils.Position;
import pvz.logic.factories.*;
import pvz.logic.gameobjects.*;
import pvz.logic.record.FileRecordsManager;
import pvz.logic.record.RecordsManager;
import pvz.view.Messages;
import java.io.*;
import java.util.ArrayDeque;
import java.util.Deque;
import pvz.logic.actions.GameAction;

public class Game implements GameModel, GameStatus, GameWorld {

	private Level level;
	private Random rand;
	private int sunCoins;
	private int cycle;
	private ZombiesManager zombiesManager;
	private SunsManager sunsManager;
	private GameObjectContainer container;
	private boolean finished;
	private boolean caughtSun;
	private long seed;
	private Deque<GameAction> actions;
	private RecordsManager records = new FileRecordsManager(new File("record.txt"));
	private int generatedCoins = 0;
	private int caughtCoins = 0;
	private int score = 0;

	public static final int INITIAL_COINS = 50;

	public Game(long seed, Level level) {
		reset(level, seed);
	}

	public void update() {
		executePendingActions();
		zombiesManager.update();
		sunsManager.update();
		container.update();
		// Removing a dead object can push new actions and an action can kill more objects, so it keeps going until there are no
		// dead objects and no actions left, this way chain explosions end in the same cycle
		boolean deadRemoved = true;
		while (deadRemoved || arePendingActionsLeft()) {
			deadRemoved = this.container.removeDead();
			executePendingActions();
		}
		this.cycle++;
		this.caughtSun = false;
	}

	public boolean addGameObject(GameObject item) {
		if (item == null) {
			return false;
		}
		return container.add(item);
	}

	public boolean addZombie(String name, Position pos) throws CommandExecuteException {
		Zombie zombie = ZombieFactory.spawnZombie(name, this, pos);
		if (zombie == null)
			throw new InvalidGameObjectException(Messages.INVALID_GAME_OBJECT.formatted(name));
		if (!(isInsideBoard(pos) && isEmpty(pos)))
			throw new InvalidPositionException(pos);
		if (!addGameObject(zombie))
			throw new CommandExecuteException("Custom exception if exam requires unit limits");
		zombiesManager.zombieAdded();
		return true;
	}

	private boolean addPlant(String name, Position pos, boolean consumeCoins) throws CommandExecuteException {
		Plant plant = PlantFactory.spawnPlant(name, this, pos);
		if (plant == null)
			throw new InvalidGameObjectException(Messages.INVALID_GAME_OBJECT.formatted(name));
		if (!plant.canBeSpawnedAt(pos))
			throw new InvalidPositionException(pos);
		if (consumeCoins && sunCoins < plant.getCost())
			throw new NotEnoughSuncoinsException(Messages.NOT_ENOUGH_COINS);
		if (!addGameObject(plant))
			throw new CommandExecuteException("Custom exception if exam requires unit limits");
		if (consumeCoins)
			sunCoins -= plant.getCost();
		return true;
	}

	public boolean addPlant(String name, Position pos) throws CommandExecuteException {
		return addPlant(name, pos, true);
	}

	public boolean addPlantForFree(String name, Position pos) throws CommandExecuteException {
		return addPlant(name, pos, false);
	}

	public boolean zombieAttack(Position pos, int damage) {
		return container.zombieAttack(pos, damage);
	}

	public boolean plantAttack(Position pos, int damage) {
		return container.plantAttack(pos, damage);
	}
	
	public boolean explosionAttack(Position pos, int damage) {
		return container.explosionAttack(pos, damage);
	}

	public void generateSun() {
		addGameObject(new Sun(randomPosition(), this));
		generatedCoins += 1;
	}

	public Position randomPosition() {
		return new Position(rand.nextInt(NUM_ROWS), rand.nextInt(NUM_COLS));
	}

	public void reset() {
		reset(level, seed);
	}

	public void reset(Level level, long seed) {
		this.level = level;
		this.seed = seed;
		rand = new Random(seed);
		cycle = 0;
		finished = false;
		sunCoins = INITIAL_COINS;
		this.generatedCoins = 0;
		this.caughtCoins = 0;
		this.caughtSun = false;
		this.score = 0;
		container = new GameObjectContainer();
		zombiesManager = new ZombiesManager(this, level, rand);
		sunsManager = new SunsManager(this);
		this.actions = new ArrayDeque<>();
	}

	public void quit() {
		finished = true;
	}

	public boolean isEmpty(Position pos) {
		return (container.isPositionEmpty(pos));
	}

	public void generateCoins(int coins) {
		sunCoins += coins;
	}

	public String positionToString(Position pos) {
		return container.positionToString(pos);
	}

	public int getCycles() {
		return cycle;
	}

	public int getCoins() {
		return sunCoins;
	}

	public int getRemainingZombies() {
		return zombiesManager.getRemainingZombies();
	}

	public boolean doZombiesReachedTheHouse() {
		return container.anyInColumn(-1);
	}

	public boolean playerWins() {
		return zombiesManager.getRemainingZombies() <= 0 && zombiesManager.areAllZombiesDead();
	}

	public boolean playerQuits() {
		return finished && !playerWins() && !doZombiesReachedTheHouse();
	}

	public boolean hasGameFinished() {
		return finished || playerWins() || doZombiesReachedTheHouse();
	}

	public boolean isInsideBoard(Position pos) {
		return pos.isInside(NUM_COLS, NUM_ROWS);
	}

	public void pushAction(GameAction gameAction) {
		this.actions.addLast(gameAction);
	}

	private void executePendingActions() {
		while (!this.actions.isEmpty()) {
			GameAction action = this.actions.removeFirst();
			action.execute(this);
		}
	}

	private boolean arePendingActionsLeft() {
		return !this.actions.isEmpty();
	}

	public boolean catchObject(Position pos) throws CommandExecuteException {
		if (!isInsideBoard(pos))
			throw new InvalidPositionException(pos);
		if (caughtSun)
			throw new AlreadyCatchSuncoinException(Messages.ALREADY_CAUGHT_SUN);
		int caught = container.catchObject(pos);
		if (caught == 0)
			throw new NotCatchablePositionException(
					Messages.NO_CATCHABLE_IN_POSITION.formatted(pos.column(), pos.row()));
		caughtCoins += caught;
		caughtSun = true;
		return true;
	}

	public int getGeneratedCoins() {
		return generatedCoins;
	}

	public int getCaughtCoins() {
		return caughtCoins;
	}

	public boolean isInBoardLimit(Position position) {
		return position.row() >= 0 && position.row() < NUM_ROWS && position.column() >= -1
				&& position.column() <= NUM_COLS;
	}

	public void zombieKilled() {
		zombiesManager.zombieKilled();
	}
	
	public void addPoints(int points) {
		score += points;
	}
	
	public int getPoints() {
		return score;
	}
	
	public void loadRecords() throws RecordException {
		records.load();
	}

	public void saveRecord() throws RecordException {
		if (records.updateRecord(level, score))
			records.save();
	}
	
	public int getRecord() {
		return records.getRecord(level);
	}
	
	public String getLevel() {
		return this.level.name();
	}
}
