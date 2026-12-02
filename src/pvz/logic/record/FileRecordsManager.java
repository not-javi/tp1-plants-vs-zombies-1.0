package pvz.logic.record;

import java.io.*;
import pvz.control.Level;
import pvz.control.exception.RecordException;
import pvz.view.Messages;

public class FileRecordsManager implements RecordsManager {

	private final File file;
	private final int[] records = new int[Level.values().length];

	public FileRecordsManager(File file) {
		this.file = file;
	}

	@Override
	public void load() throws RecordException {
		if (!file.exists())
			throw new RecordException(Messages.RECORD_FILE_NOT_FOUND.formatted(file));
		// The file is read into an auxiliary array and copied at the end, so if a line is corrupted the old records don't change
		int[] read = new int[records.length];
		try (BufferedReader in = new BufferedReader(new FileReader(file))) {
			String line = in.readLine();
			while (line != null) {
				if (!line.isBlank())
					processLine(line, read);
				line = in.readLine();
			}
		} catch (IOException e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_READABLE.formatted(file), e);
		}
		for (int i = 0; i < records.length; i++)
			records[i] = read[i];
	}

	private void processLine(String line, int[] read) throws RecordException {
		// The line has to have exactly one ':', if the first and the last one aren't the same there are more than one
		int pos = line.indexOf(':');
		if (pos == -1 || pos != line.lastIndexOf(':'))
			throw corrupted(line, null);
		String levelName = line.substring(0, pos).trim();
		String pointsText = line.substring(pos + 1).trim();
		Level level = Level.valueOfIgnoreCase(levelName);
		if (level == null)
			throw corrupted(line, null);
		int points;
		try {
			points = Integer.parseInt(pointsText);
		} catch (NumberFormatException nfe) {
			throw corrupted(line, nfe);
		}
		if (points < 0)
			throw corrupted(line, null);
		read[level.ordinal()] = points;
	}

	private RecordException corrupted(String line, Throwable cause) {
		return new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(file, line), cause);
	}

	@Override
	public void save() throws RecordException {
		try (BufferedWriter out = new BufferedWriter(new FileWriter(file))) {
			for (Level level : Level.values()) {
				out.write(level.name() + ":" + getRecord(level));
				out.newLine();
			}
		} catch (IOException e) {
			throw new RecordException(Messages.RECORD_FILE_NOT_WRITABLE.formatted(file), e);
		}
	}

	@Override
	public int getRecord(Level level) {
		return records[level.ordinal()];
	}

	@Override
	public boolean updateRecord(Level level, int points) {
		if (points <= getRecord(level))
			return false;
		records[level.ordinal()] = points;
		return true;
	}
}