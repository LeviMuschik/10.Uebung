package h1;

import java.util.ArrayList;


public class Cell {
	private int indexRow, indexCol, numLivingNeighbors;
	private boolean alive, isAliveNextGen;
	public int getindexRow() {
		return this.indexRow;
	}
	public void setindexRow(int indexRow) {
		this.indexRow = indexRow;
	}
	public int getindexCol() {
		return this.indexCol;
	}
	public void setindexCol(int indexCol) {
		this.indexCol = indexCol;
	}
	public int getnumLivingNeighbors() {
		return this.numLivingNeighbors;
	}
	public void setnumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}
	public boolean getalive() {
		return this.alive;
	}
	public void setalive(boolean alive) {
		this.alive = alive;
	}
	public boolean getisAliveNextGen() {
		return this.isAliveNextGen;
	}
	public void setisAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}
	public Cell(int indexRow, int indexCol){ 
		this.setindexRow(indexRow);
		this.setindexCol(indexCol);
	}
	public Cell(int indexRow, int indexCol, boolean alive){
		this.setindexRow(indexRow);
		this.setindexCol(indexCol);
		this.setalive(alive);
	}
	public void countLivingNeighbors(ArrayList<ArrayList<Cell>> gridArray) {
		int zeile = 0, spalte = 0;
		for (int i = 0; i < gridArray.size(); i++) {
			if (gridArray.get(i).indexOf(this) != -1) {
				zeile = i;
				spalte = gridArray.get(i).indexOf(this);
				break;
			}}
		if (gridArray.get(zeile).get(spalte - 1).alive == true) {
			this.numLivingNeighbors = this.numLivingNeighbors + 1; 
		}
		if (gridArray.get(zeile).get(spalte + 1).alive == true) {
			this.numLivingNeighbors = this.numLivingNeighbors + 1; 
		}
		if (gridArray.get(zeile -1 ).get(spalte - 1).alive == true) {
			this.numLivingNeighbors = this.numLivingNeighbors + 1; 
		}
		if (gridArray.get(zeile - 1).get(spalte + 1).alive == true) {
			this.numLivingNeighbors = this.numLivingNeighbors + 1; 
		}
		if (gridArray.get(zeile + 1).get(spalte - 1).alive == true) {
			this.numLivingNeighbors = this.numLivingNeighbors + 1; 
		}
		if (gridArray.get(zeile + 1).get(spalte + 1).alive == true) {
			this.numLivingNeighbors = this.numLivingNeighbors + 1; 
		}
		if (gridArray.get(zeile -1).get(spalte).alive == true) {
			this.numLivingNeighbors = this.numLivingNeighbors + 1; 
		}
		if (gridArray.get(zeile + 1).get(spalte).alive == true) {
			this.numLivingNeighbors = this.numLivingNeighbors + 1; 
		}
		this.decideNextStatus();
	}
	private void decideNextStatus() {
		if (this.alive == true) {
			if ((this.numLivingNeighbors == 2) || (this.numLivingNeighbors == 3)) {
				this.isAliveNextGen = true;
			}
			else {
				this.isAliveNextGen = false;
			}
		}
		else {
			if(this.numLivingNeighbors == 3) {
				this.isAliveNextGen = true;
			}
			else {
				this.isAliveNextGen = false;
			}
		}
	}
}
