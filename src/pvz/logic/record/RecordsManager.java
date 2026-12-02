package pvz.logic.record;

import pvz.control.Level;
import pvz.control.exception.RecordException;

public interface RecordsManager {

	void load() throws RecordException;

	void save() throws RecordException;

	int getRecord(Level level);

	boolean updateRecord(Level level, int points);
}