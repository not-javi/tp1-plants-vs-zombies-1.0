package utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Position {

	private final int row;
	private final int col;

	public Position(int row, int col) {
		this.row = row;
		this.col = col;
	}

	public Position(Position pos) {
		this.row = pos.row;
		this.col = pos.col;
	}

	public Position left() {
		return new Position(this.row, this.col - 1);
	}

	public Position right() {
		return new Position(this.row, this.col + 1);
	}

	public Position up() {
		return new Position(this.row - 1, this.col);
	}

	public Position down() {
		return new Position(this.row + 1, this.col);
	}

	public Position upRight() {
		return new Position(this.row - 1, this.col + 1);
	}

	public Position downRight() {
		return new Position(this.row + 1, this.col + 1);
	}

	public Position upLeft() {
		return new Position(this.row - 1, this.col - 1);
	}

	public Position downLeft() {
		return new Position(this.row + 1, this.col - 1);
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(col), Integer.valueOf(row));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Position other = (Position) obj;
		return col == other.col && row == other.row;
	}

	public String positionToString() {
		return "(" + this.col + ", " + this.row + ")";
	}

	public boolean isInCol(int col) {
		return this.col == col;
	}

	public boolean isInside(int maxCols, int maxRows) {
		return this.col >= 0 && this.col < maxCols && this.row >= 0 && this.row < maxRows;
	}

	public List<Position> squareArea(int rad) {
		return area(rad, false);
	}

	public List<Position> diamondArea(int rad) {
		return area(rad, true);
	}

	// Returns the positions surrounding, including its center
	private List<Position> area(int rad, boolean diamond) {
		List<Position> aux = new ArrayList<>(Arrays.asList());
		/*
		 * The code calculates the positions of the square starting by the inner rings
		 * and onwards, first it gets the corners of the i level square and adds the
		 * next positions by advancing on its respective direction
		 */
		int k;
		for (int i = 1; i <= rad; i++) {
			Position ul = new Position(this.row - i, this.col - i);
			Position ur = new Position(this.row - i, this.col + i);
			Position dl = new Position(this.row + i, this.col - i);
			Position dr = new Position(this.row + i, this.col + i);
			if (!diamond || this.distance(dr) <= rad) { // the four positions are symmetric so checking one is enough
				aux.add(ul);
				aux.add(ur);
				aux.add(dl);
				aux.add(dr);
			}
			k = (i - 1) * 2 + 1;
			for (int j = 0; j < k; j++) {
				ul = new Position(ul.row, ul.col + 1);
				ur = new Position(ur.row + 1, ur.col);
				dl = new Position(dl.row - 1, dl.col);
				dr = new Position(dr.row, dr.col - 1);
				if (!diamond || this.distance(dr) <= rad) {
					aux.add(ul);
					aux.add(ur);
					aux.add(dl);
					aux.add(dr);
				}
			}
		}
		return aux;
	}

	public int distance(Position other) {
		return Math.abs(row - other.row) + Math.abs(col - other.col);
	}

	public int column() {
		return col;
	}

	public int row() {
		return row;
	}
}
