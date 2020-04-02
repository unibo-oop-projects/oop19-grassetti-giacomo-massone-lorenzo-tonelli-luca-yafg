package test;

import model.Character;
import java.awt.Frame;
import java.awt.event.*;

public class TestCharacter {

	public TestCharacter() {
	}

	public static void main(String[] args) {
		 Frame frame = new Frame("Testing Sprite");
		 Character c1 = new Character("C:\\prova.png");
		 
	        frame.addWindowListener((WindowListener) new WindowAdapter() {
	            @Override
	            public void windowClosing(WindowEvent e) {
	                System.exit(0);
	            }
	        });
	        
	        frame.add(c1.getSprite());
	        frame.pack();
	        frame.setLocationRelativeTo(null);
	        frame.setVisible(true);
	}

}
