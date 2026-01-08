package h2;

public class Spielstein {
	private int currentRow, currentCol;
	private Spielbrett brett;
	public int getCurrentRow() {
		return currentRow;
	}
	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}
	public int getCurrentCol() {
		return currentCol;
	}
	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}
	public Spielbrett getBrett() {
		return this.brett;
	}
	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.setCurrentRow(indexRow);
		this.setCurrentCol(indexCol);
		this.setBrett(brett);
	}
	private boolean movesOut() {
		char d = this.getBrett().getBrett()[this.currentRow][this.getCurrentCol()].getDirection();
		if (d == 'U') {
			if(this.getCurrentRow() == 0) {
				return true;
			}
			else {
				return false;
			}
		}
		if(d == 'D') {
			if(this.getCurrentRow() >= this.getBrett().getDim() - 1) {
				return true;
			}
			else {
				return false;
			}
		}
		if(d == 'L') {
			if(this.getCurrentCol() == 0) {
				return true;
			}
			else {
				return false;
			}
		}
		else {
			if(this.getCurrentCol() >= this.getBrett().getDim() - 1) {
				return true;
			}
			else {
				return false;
			}
		}
	}
	public void go(int n) {
		if(n != 0) {
			int m = 1;
			while (m <= n) {
				if(!(this.movesOut()) && !(this.getBrett().getBrett()[this.getCurrentRow()][this.getCurrentCol()].isBoese())) {
					if(this.getBrett().getBrett()[this.getCurrentRow()][this.getCurrentCol()].getDirection() == 'U') {
						this.setCurrentRow(this.getCurrentRow() + 1);
					}
					if(this.getBrett().getBrett()[this.getCurrentRow()][this.getCurrentCol()].getDirection() == 'D') {
						this.setCurrentRow(this.getCurrentRow() - 1);
					}
					if(this.getBrett().getBrett()[this.getCurrentRow()][this.getCurrentCol()].getDirection() == 'L') {
						this.setCurrentCol(this.getCurrentCol() - 1);
					}
					else {
						this.setCurrentCol(this.getCurrentCol() + 1);
					}
				}
				m = m + 1;
			}
		}
	}
}
