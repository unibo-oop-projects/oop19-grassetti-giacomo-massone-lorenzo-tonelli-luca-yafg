package model;

public class Indicator {

    public static final int MAX_CAPACITY = 100;
    public static final int MIN_CAPACITY = 0;
    private int capacity;
    
    public Indicator(final int num) {
        this.capacity=num;
    }
    
    public int getCapacity() {
        return this.capacity;
    }
    
    private void setCapacity(int num) {
        this.capacity = num;
    }
    
    
    public void update(int num, boolean type) {
        if(type) {
            this.setCapacity(num);
        }else {
            this.capacity += num;
        }
    }

}
