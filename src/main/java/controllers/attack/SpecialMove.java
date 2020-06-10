package controllers.attack;

import model.Character;
import javafx.concurrent.ScheduledService;
import javafx.concurrent.Service;
import javafx.concurrent.Task;


public class SpecialMove {

    private int specialDamage = 0;
    private Character c1;
    private Character c2;
    
    public SpecialMove(Character c1, Character c2) {
        this.c1 = c1;
        this.c2 = c2;
        
    }

    
    
    public Service<Void> getService(int id) {
        switch(id) {
            case 0: 
                return new Service<Void>() {
                    @Override
                    protected Task<Void> createTask() {
                        return new Task<Void>() {
                            protected Void call() throws Exception {
                                final double speed=c1.getSpeed();
                                c1.setSpeed(c1.getSpeed()*2);
                                try {
                                    Thread.sleep(10L*1000L);
                                } catch (InterruptedException interrupted) {
                                    if (isCancelled()) {
                                        c1.setSpeed(speed);
                                        updateMessage("Cancelled");
                                    }
                                }
                            c1.setSpeed(speed);
                            return null;
                            
                                
                            }
                        };
                    }
                };
            case 1:
                return new Service<Void>() {
                    @Override
                    protected Task<Void> createTask() {
                        return new Task<Void>() {
                            protected Void call() throws Exception {
                                
                            c1.setY(c2.getY());
                            c1.setJumpStatement(true);
                            
                            return null;
                            
                                
                            }
                        };
                    }
                };
            case 2:
                return new Service<Void>() {
                    @Override
                    protected Task<Void> createTask() {
                        return new Task<Void>() {
                            protected Void call() throws Exception {
                                
                            int actual=c1.getHealt().getCapacity();
                            c1.getHealt().setCapacity((int) (actual*1.7));
                            return null;
                            
                                
                            }
                        };
                    }
                };
            case 4:
                return new Service<Void>() {
                    @Override
                    protected Task<Void> createTask() {
                        return new Task<Void>() {
                            protected Void call() throws Exception {
                                
                            
                            return null;
                            
                                
                            }
                        };
                    }
                };
        }
        return null;
            
            
    }


    
}
