package org.example;

import java.util.List;
import java.util.ArrayList;

public class Member {
    private String memberId;
    private String name;
    private int maxAllowed = 3;
   private List<LibraryItem>borrowedItems = new ArrayList<>();

// Setters
    public void setMemberID(String memberId){
        if (memberId == null || memberId.isEmpty()){
            throw new IllegalArgumentException("Invalid ID!");
        }
        this.memberId = memberId;
    }
    public void setName(String name){
        if (name == null || name.isEmpty()){
            throw new IllegalArgumentException("Invalid Name!");
        }
        this.name = name;
    }
    public void setMaxAllowed(int maxAllowed){
        if (maxAllowed <=0 ){
            throw new IllegalArgumentException("Maximum must be positive!");
        }
        this.maxAllowed = maxAllowed;
    }
    // Getters
    public String getMemberId(){
        return memberId;
    }
    public String getName(){
        return name;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }
    public List<LibraryItem>getBorrowedItems(){
        return new ArrayList<>(borrowedItems);
    }

    public int getBorrowedCount(){
return borrowedItems.size();
    }
    public boolean canBorrowMore(){
       return borrowedItems.size()<maxAllowed;
    }
    public void removeItems(LibraryItem item){
borrowedItems.remove(item);
        }
    public void addItems(LibraryItem item){
        if (canBorrowMore()) {
            borrowedItems.add(item);
        }

    }


}




