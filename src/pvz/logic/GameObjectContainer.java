package pvz.logic;

import java.util.List;
import pvz.logic.gameobjects.GameObject;
import utils.Position;
import java.util.ArrayList;

public class GameObjectContainer {

	private List<GameObject> gameObjects;

	public GameObjectContainer() {
		gameObjects = new ArrayList<GameObject>();
	}

	public boolean isPositionEmpty(Position pos) {
		for (GameObject obj : gameObjects) {
			if (obj.isInPosition(pos) && obj.fillsPos() && obj.isAlive())
				return false;
		}
		return true;
	}

	public boolean add(GameObject gameObj) {
		if (gameObjects.add(gameObj)) {
			gameObj.onEnter();
			return true;
		}
		return false;
	}

	public String positionToString(Position pos) {
		StringBuilder icon = new StringBuilder();
		boolean sunDrawn = false;
		for (GameObject obj : gameObjects) {
			if (obj.isInPosition(pos) && obj.isAlive()) {
				if (obj.fillsPos()) {
					icon.append(obj.getIcon());
				} else if (!sunDrawn) {
					icon.append(obj.getIcon());
					sunDrawn = true;
				}
			}
		}
		return icon.toString();
	}

	/*
	 * A for-each loop would cause a ConcurrentModificationException due to
	 * sunflowers adding new objects to the container mid-loop with this method suns
	 * are added at the end of the container, updating the same loop they're created
	 */
	public void update() {
		for (int i = 0; i < gameObjects.size(); i++) {
			gameObjects.get(i).update();
		}
	}

	// The for-each loop works thanks to the return, if it's removed the method will
	// throw a ConcurrentModificationException
	public boolean removeDead() {
		for (GameObject obj : gameObjects) {
			if (!obj.isAlive()) {
				obj.onExit();
				gameObjects.remove(obj);
				return true;
			}
		}
		return false;
	}

	public int catchObject(Position pos) {
		int caught = 0;
		for (GameObject obj : gameObjects) {
			if (obj.catchObject(pos)) {
				caught++;
			}
		}
		return caught;
	}

	public boolean anyInColumn(int column) {
		for (GameObject obj : gameObjects) {
			if (obj.isAlive() && obj.isInColumn(column))
				return true;
		}
		return false;
	}

	public boolean plantAttack(Position pos, int damage) {
		for (GameObject obj : gameObjects) {
			if (obj.isInPosition(pos) && obj.receivePlantAttack(damage))
				return true;
		}
		return false;
	}

	public boolean zombieAttack(Position pos, int damage) {
		for (GameObject obj : gameObjects) {
			if (obj.isInPosition(pos) && obj.receiveZombieAttack(damage))
				return true;
		}
		return false;
	}

	public boolean explosionAttack(Position pos, int damage) {
		for (GameObject obj : gameObjects) {
			if (obj.isInPosition(pos) && obj.receiveExplosionAttack(damage))
				return true;
		}
		return false;
	}

	public GameObject gameItemInPosition(Position pos) {
		for (GameObject obj : gameObjects) {
			if (obj.isInPosition(pos))
				return obj;
		}
		return null;
	}

}
