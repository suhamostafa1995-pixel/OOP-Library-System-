package org.example;

public class DVD extends LibraryItem{

    private int runTimeMinutes;

    DVD(String title){
        super(title);
        if (runTimeMinutes <= 0) {
            throw new IllegalArgumentException("Invalid duration!");}
    }

    @Override
    public int getLoanPeriodDays() {
        return 3;
    }

    @Override
    public String getType() {
        return "DVD";
    }

}
