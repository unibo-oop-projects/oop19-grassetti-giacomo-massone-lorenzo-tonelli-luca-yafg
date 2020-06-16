package controllers.attack;

import model.Character;
import javafx.concurrent.Service;
import javafx.concurrent.Task;

public class SpecialMove {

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
                                c1.setSpeed(speed*2);
                                try {
                                    Thread.sleep(10L*1000L);
                                } catch (InterruptedException interrupted) {
                                    if (isCancelled()) {
                                        c1.setSpeed(c1.getDefaultSpeed());
                                        updateMessage("Cancelled");
                                    }
                                }
                            c1.setSpeed(c1.getDefaultSpeed());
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

                            final double speed = c2.getSpeed();
                            c2.setSpeed(speed / 3);
                            try {
                                Thread.sleep(5000);
                            } catch (InterruptedException interrupted) {
                                if (isCancelled()) {
                                    c2.setSpeed(speed);
                                    updateMessage("Cancelled");
                                }
                            }
                            c2.setSpeed(speed);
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

                            int actual = c1.getBar().getHealthCapacity();
                            c1.getBar().setHealthCapacity((int) (actual * 1.7));
                            return null;

                        }
                    };
                }
            };
        case 3:
            return new Service<Void>() {
                @Override
                protected Task<Void> createTask() {
                    return new Task<Void>() {
                        protected Void call() throws Exception {
                            PersonalizedAttack robotHit = new PersonalizedAttack(c1, c2, 3);
                            long t = System.currentTimeMillis();
                            long end = t + 15000;
                            while (System.currentTimeMillis() < end) {
                                robotHit.hit();
                                try {
                                    Thread.sleep(100);
                                } catch (InterruptedException interrupted) {
                                    if (isCancelled()) {
                                        c2.setSpeed(c2.getDefaultSpeed());
                                        updateMessage("Cancelled");
                                    }
                                }
                            c2.setSpeed(c2.getDefaultSpeed());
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
                                
                            int actual=c1.getBar().getHealthCapacity();
                            c1.getBar().updateHealth((int) (-actual*1.7));
                            return null;
                            
                                
                            }
                        };
                    }
                };
            case 3:
                return new Service<Void>() {
                    @Override
                    protected Task<Void> createTask() {
                        return new Task<Void>() {
                            protected Void call() throws Exception {
                            PersonalizedAttack robotHit = new PersonalizedAttack(c1,c2,2);
                            long t= System.currentTimeMillis();
                            long end = t+15000;
                            while(System.currentTimeMillis() < end) {
                              c2.getBar().updateHealth(robotHit.hit());
                              try {
                                  Thread.sleep(100);
                              } catch (InterruptedException interrupted) {
                                  if (isCancelled()) {
                                    
                                      updateMessage("Cancelled");
                                  }
                              }
                            }
                            return null;
                            
                                
                            }
                        };
                    }
                };
        }
        return null;

    }

}
