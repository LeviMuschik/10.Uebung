package h2;

public class Feld {
	private boolean boese = false;
	private char direction;
	public boolean isBoese() {
		return boese;
	}
	public void setBoese(boolean boese) {
		this.boese = boese;
	}
	public char getDirection() {
		return direction;
	}
	public void setDirection(char direction) {
		this.direction = direction;
	}
	public Feld(boolean boese, char direction) {
		this.setBoese(boese);
		this.setDirection(direction);
	}

}
