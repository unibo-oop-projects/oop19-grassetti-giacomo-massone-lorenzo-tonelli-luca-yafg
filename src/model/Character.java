/**
 * This Class represent a Character model of YAFG
 * It contains all the attributes and methods for the character implementation.
 * 
 * @author Grassetti Giacomo
 * @version 0.0
 */
package model;

public class Character {

	private ImageCanvas sprite;	
	
	public Character(String path) {
		this.sprite = new ImageCanvas(path);
	}
	
	public ImageCanvas getSprite() {
		return this.sprite;
	}

}
