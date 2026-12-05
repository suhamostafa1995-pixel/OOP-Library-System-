package org.example;

import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;

public class Library {
   private Map<String, LibraryItem>catalog = new HashMap<>();
    private Map<String, Member>members = new HashMap<>();
    private Set<String>borrowedIds = new HashSet<>();
    private boolean borrowed = false;


    public void addItem(LibraryItem item){
        catalog.put(item.getId(), item);
    }
    public void addMember(Member m){
        members.put(m.getMemberId(), m);
    }
    public void borrowItem(String memberId, String itemId)
        throws LibraryException {
            Member member = members.get(memberId);
            LibraryItem item = catalog.get(itemId);
            if (member == null || item == null) {
                throw new LibraryException("Item or Member are invalid!");}
                if (item.isBorrowed()){
                    throw new LibraryException("Item is borrowed!");
                }
                if (!member.canBorrowMore()){
                    throw new LibraryException("Borrowing limit reached!");
                }
                item.setBorrowed(true);
                member.addItems(item);
                borrowedIds.add(itemId);
    }

public void returnItem(String memberId, String itemId) throws LibraryException{

    Member member = members.get(memberId);
    LibraryItem item = catalog.get(itemId);
    if (member == null || item == null) {
        throw new LibraryException("Member or Item not found!");
    }
        if (!member.getBorrowedItems().contains(item))
            throw new LibraryException("Item not borrowed");
        item.setBorrowed(false);
        member.removeItems(item);
        borrowedIds.remove(itemId);
}
public void listCatalog(){
for (LibraryItem item: catalog.values()){
    item.displayInfo();
}
}
public void printReport(){
    System.out.println("Total Items: " + catalog.size());
    System.out.println("Borrowed: " + borrowedIds.size());
    System.out.println("Borrowed IDs: " + borrowedIds);

    Map<String, Integer> typeCount = new HashMap<>();

    for (LibraryItem item: catalog.values()){
        String type = item.getType();
        typeCount.put(type, typeCount.getOrDefault(type, 0) + 1);
    }

    System.out.println("Items by Type:");

    for (String type : typeCount.keySet()) {
        System.out.println(type + ": " + typeCount.get(type));
    }

    System.out.println("Total Items Ever Created: "
            + LibraryItem.getTotalItemsCreated());

}
    }



