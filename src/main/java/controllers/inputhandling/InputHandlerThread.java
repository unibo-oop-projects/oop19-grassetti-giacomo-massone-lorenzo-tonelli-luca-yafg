package controllers.inputhandling;


public class InputHandlerThread extends Thread {
	
	private volatile boolean alive = true;
	
	public void terminate() {
        this.alive = false;
    }
	
	public void run(){
	    while (true) {
			try {
				
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}
	
}
