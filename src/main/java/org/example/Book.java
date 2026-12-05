package org.example;

public class Book extends LibraryItem{
   private String author;
   private int pages;

    Book(String title) {
        super(title);
    }

//setters and getters
    public void setAuthor(String author){
        this.author = author;
    }
    public String getAuthor(){
        return author;
    }
    public void setPages(int pages){
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public int getLoanPeriodDays(){
        return 21;
    }
    @Override
    public String getType(){
        return "Book";
    }


}
