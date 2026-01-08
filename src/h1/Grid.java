package h1;

import java.util.ArrayList;

public class Grid {
	ArrayList<ArrayList<Cell>> gridArray = new ArrayList<>();
	public ArrayList<ArrayList<Cell>> getgridArray() {
		return this.gridArray;
	}
	public void setgridArray(ArrayList<ArrayList<Cell>> gridArray) {
		this.gridArray = gridArray;
	}
	public Grid(Cell[] cells, int gridRows, int gridCols){
		for (int i = 0; i < gridRows; i++) {
			ArrayList<Cell> zeile = new ArrayList<>();
			this.gridArray.add(zeile);
			for(int j = 0; j < gridCols; j++) {
				Cell spalte = new Cell(i,j);
				this.gridArray.get(i).add(spalte);
			}
		}
		for (int i = 0; i < cells.length; i++) {
			if((cells[i].getindexRow() <= gridRows) && (cells[i].getindexCol() <= gridCols)){ 
			this.gridArray.get(cells[i].getindexRow()).get(cells[i].getindexRow()).setalive(true);}
		}
		for (int i = 0; i < gridRows; i++) {
			for (int j = 0; j < gridCols; j++) {
				this.gridArray.get(i).get(j).countLivingNeighbors(this.gridArray);
			}
		}
	}
	public void computeNextGen() {
		for(int i = 0; i < this.gridArray.size(); i++) {
			for(int j = 0; j < this.gridArray.get(0).size(); j++) {
				this.gridArray.get(i).get(j).setalive(this.gridArray.get(i).get(j).getisAliveNextGen());
			}
		}
		for(int i = 0; i < this.gridArray.size(); i++) {
			for(int j = 0; j < this.gridArray.get(0).size(); j++) {
				this.gridArray.get(i).get(j).countLivingNeighbors(this.gridArray);
			}
		}
	}
	public void computeGeneration(int n) {
		if (n != 0) {
			int m = 1;
			while(m <= n) {
				this.computeNextGen();
				m = m + 1;
			}
		}
	}
}