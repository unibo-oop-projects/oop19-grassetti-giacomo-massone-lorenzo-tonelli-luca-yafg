package controller.attack;

import model.Character;

public abstract class AttackDecorator implements Attack {

    protected Character c1;
    protected Character c2;
    
    public AttackDecorator(Character c1, Character c2) {
        this.c1 = c1;
        this.c2 = c2;
    }
    
    @Override
    public abstract int hit();

}
