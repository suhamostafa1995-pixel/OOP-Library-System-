package org.example;

public abstract class LibraryItem {
    private String id;
    private String title;
    private boolean borrowed= false;
    private static int totalItemsCreated=0;
    private static int nextNumber= 0;

    public boolean isBorrowed(){
        return borrowed;
    }


    //Constructor
    LibraryItem(String title) {
        //Checks empty or null

        if ( title == null || title.isEmpty())
            throw new IllegalArgumentException("Invalid Title!");
        //generates ID

        this.borrowed = false;
        this.title = title;
        this.id = String.valueOf(nextNumber);

        // increments

        nextNumber++;
        totalItemsCreated++;


    }

    //Setters and Getters
    public void setId(String id) {
        this.id = id;
    }
    public String getId(){
        return id;
    }

    public void setTitle(String title){
        if (title.isEmpty()) throw new IllegalArgumentException("Invalid Title!");
        this.title = title;
    }
    public String getTitle(){
        return title;
    }
    public void setBorrowed(boolean borrowed){
        this.borrowed = borrowed;
    }
    public static int getTotalItemsCreated(){
        return totalItemsCreated;
    }

    //Boolean method mark borrowed and returned
    public void markBorrowed(){
        this.borrowed = true;
    }

    public void markReturned(){
        this.borrowed = false;
    }

    public abstract int getLoanPeriodDays();

    public abstract String getType();

    //Display info

    public void displayInfo(){
        System.out.println(getId() + " | " + getTitle()
                + " | " + getType()
                + " | loan: " + getLoanPeriodDays() + " days"
                + " | " + (borrowed ? "OUT" : "available"));
    }

}
