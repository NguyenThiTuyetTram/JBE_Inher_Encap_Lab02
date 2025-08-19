/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jbe_encap_inher_lab02;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class ItemList {
     private Item[] list;        
    private int numOfItem;      
    private final int MAX = 100; 

    public ItemList() {
        list = new Item[MAX];
        numOfItem = 0;
    }


    public boolean addItem(Item item) {
        if (item == null || numOfItem >= MAX) {
            return false;
        }
        list[numOfItem] = item;
        numOfItem++;
        return true;
    }

  
    public void displayAll() {
        if (numOfItem == 0) {
            System.out.println("Danh sách rỗng.");
            return;
        }
        for (int i = 0; i < numOfItem; i++) {
            System.out.println(list[i].toString());
        }
    }

   
    public Item findItem(String creator) {
        for (int i = 0; i < numOfItem; i++) {
            if (list[i].getCreator().equalsIgnoreCase(creator)) {
                return list[i];
            }
        }
        return null; 
    }


    public boolean updateItem(String id) {
        for (int i = 0; i < numOfItem; i++) {
            if (list[i].getId().equalsIgnoreCase(id)) {
                System.out.println("Nhập thông tin mới cho Item:");
             list[i].input(this);

                return true;
            }
        }
        return false;
    }
    
    
public Item findItemById(String id) {
    for (int i = 0; i < numOfItem; i++) {
        if (list[i].getId().equalsIgnoreCase(id)) {
            return list[i];  // thay
        }
    }
    return null; 
}


public void findItemsByCreator(String creator) {
    boolean found = false;
    for (int i = 0; i < numOfItem; i++) {
        if (list[i].getCreator().equalsIgnoreCase(creator)) {
            System.out.println(list[i]);
            found = true;
        }
    }
    if (!found) {
        System.out.println("No item found with creator: " + creator);
    }
}


public void displayVaseList() {
    boolean found = false;
    for (int i = 0; i < numOfItem; i++) {
        if (list[i] instanceof Vase) {
            System.out.println(list[i]);
            found = true;
        }
    }
    if (!found) {
        System.out.println("No Vase found.");
    }
}






    public void displayItemsByType(String type) {
        boolean found = false;
        for (int i = 0; i < numOfItem; i++) {
            if (type.equalsIgnoreCase("VASE") && list[i] instanceof Vase) {
                System.out.println(list[i]);
                found = true;
            } else if (type.equalsIgnoreCase("STATUE") && list[i] instanceof Statue) {
                System.out.println(list[i]);
                found = true;
            } else if (type.equalsIgnoreCase("PAINTING") && list[i] instanceof Painting) {
                System.out.println(list[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy Item thuộc loại: " + type);
        }
    }
}
