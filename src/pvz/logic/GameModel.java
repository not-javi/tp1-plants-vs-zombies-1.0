package pvz.logic;

import utils.Position;
import pvz.control.Level;
import pvz.control.exception.CommandExecuteException;
import pvz.control.exception.RecordException;

public interface GameModel {
	void reset(Level level, long seed);

	void reset();

	void update();

	void quit();
	
	int getRecord();
	
	String getLevel();
	
	void loadRecords() throws RecordException;
	
	void saveRecord() throws RecordException;
	
	boolean addPlant(String name, Position pos) throws CommandExecuteException;

	boolean addPlantForFree(String name, Position pos) throws CommandExecuteException;
	
	boolean addZombie(String name, Position pos) throws CommandExecuteException;

	boolean catchObject(Position pos) throws CommandExecuteException;

	boolean isInsideBoard(Position pos);
}
	