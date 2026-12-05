package org.example;

public class Magazine extends LibraryItem{

private int issueNumber;

//setters and getters
    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber(){
        return issueNumber;
    }

    Magazine(String title){
        super(title);

    }

    @Override
    public int getLoanPeriodDays(){
        return 7;
    }
    @Override
    public String getType(){
        return "Magazine";
    }


}
