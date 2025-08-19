/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jbe_encap_inher_lab02;

import java.util.Scanner;
import jbe_encap_inher_lab02.Vase;
import jbe_encap_inher_lab02.Statue;
import jbe_encap_inher_lab02.Painting;
import jbe_encap_inher_lab02.ItemList;

/**
 *
 * @author HP
 */
public class AntiqueShop {
    public static final byte ADD_VASE = 1;
    public static final byte ADD_STATUE = 2;
    public static final byte ADD_PAINTING = 3;
    public static final byte DISPLAY_ALL = 4;
    public static final byte FIND_BY_CREATOR = 5;
    public static final byte DISPLAY_VASE_LIST = 6;
    public static final byte QUIT = 7;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ItemList itemList = new ItemList();
        byte choice = 0;

        do {
            System.out.println("1. Add a new Vase");
            System.out.println("2. Add a new Statue");
            System.out.println("3. Add a new Painting");
            System.out.println("4. Display all items");
            System.out.println("5. Find the items by the creator");
            System.out.println("6. Display the list of vase items");
            System.out.println("7. Quit");
            System.out.print("Input your choice: ");
            choice = sc.nextByte();

            switch (choice) {
                case ADD_VASE:
                    Vase vase = new Vase();
                    vase.input(itemList);
                    if (itemList.addItem(vase)) {
                        System.out.println("Added a vase.");
                    }
                    break;

                case ADD_STATUE:
                    Statue statue = new Statue();
                    statue.input(itemList);
                    if (itemList.addItem(statue)) {
                        System.out.println("Added a statue.");
                    }
                    break;

                case ADD_PAINTING:
                    Painting painting = new Painting();
                    painting.input(itemList);
                    if (itemList.addItem(painting)) {
                        System.out.println("Added a painting.");
                    }
                    break;

                case DISPLAY_ALL:
                    itemList.displayAll();
                    break;

                case FIND_BY_CREATOR:
                    sc.nextLine(); 
                    System.out.print("Enter creator name: ");
                    String creator = sc.nextLine();
                    itemList.findItemsByCreator(creator);
                    break;

                case DISPLAY_VASE_LIST:
                    itemList.displayVaseList();
                    break;

                case QUIT:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != QUIT);

        sc.close();
    }
    
    
}
