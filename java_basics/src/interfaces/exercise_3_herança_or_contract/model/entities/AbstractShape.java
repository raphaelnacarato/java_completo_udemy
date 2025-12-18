package interfaces.exercise_3_herança_or_contract.model.entities;

import interfaces.exercise_3_herança_or_contract.model.enums.Color;

public abstract class AbstractShape implements Shape {

	private Color color;

	public AbstractShape(Color color) {
		this.color = color;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

}
