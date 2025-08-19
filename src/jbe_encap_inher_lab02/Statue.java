/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jbe_encap_inher_lab02;

/**
 *
 * @author HP
 */
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Statue extends Item {
    
    private int weight;  
    private String color; 

    public Statue() {
        super();
    }

    public Statue(String id, int value, String creator, int weight, String color) {
        super(id, value, creator);
        this.setWeight(weight);
        this.setColor(color);
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        if (weight < 0 || weight > 1000) {
            System.out.println("Weight must be between 0 and 1000.");
        } else {
            this.weight = weight;
        }
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            System.out.println("Color cannot be empty.");
        } else {
            this.color = color;
        }
    }

   
    public void input(ItemList itemList) {
        super.input(itemList); 
        Scanner sc = new Scanner(System.in);

       
        int inputWeight = 0;
        boolean checkWeight;
        do {
            checkWeight = false;
            try {
                System.out.println("Enter Weight (0 - 1000): ");
                inputWeight = Integer.parseInt(sc.nextLine());
                if (inputWeight < 0 || inputWeight > 1000) {
                    throw new IllegalArgumentException("Weight must be between 0 and 1000.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Weight must be an integer.");
                checkWeight = true;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                checkWeight = true;
            }
        } while (checkWeight);
        this.weight = inputWeight;

     
        String inputColor;
        boolean checkColor;
        do {
            checkColor = false;
            System.out.println("Enter Color: ");
            inputColor = sc.nextLine();

            if (inputColor.trim().isEmpty()) {
                System.out.println("Color cannot be empty.");
                checkColor = true;
            }
        } while (checkColor);
        this.color = inputColor;
    }

    @Override
    public String toString() {
        return String.format("%s, Weight: %d, Color: %s", 
                super.toString(), weight, color);
    }
}
