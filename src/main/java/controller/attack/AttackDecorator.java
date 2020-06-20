package controller.attack;

import model.Character;

public abstract class AttackDecorator implements Attack {

    public static enum Damage {
        LIGHT(5),
        STRONG(15),
        CONTACT(1);
        
        private final int damageValue;
        
        private Damage(int damageValue) {
            this.damageValue = damageValue;
        }
        
        public int getValue(Damage d) {
            return damageValue;
        }
    }

    protected Character c1;
    protected Character c2;
    protected int damage;
    
    public AttackDecorator(Character c1, Character c2, Damage type) {
        this.c1 = c1;
        this.c2 = c2;
        this.damage = type.getValue(type);
    }
    
    @Override
    public abstract int hit();
    
    public int getDamage() {
        return this.damage;
    }

}
