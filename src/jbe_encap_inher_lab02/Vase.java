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
public class Vase extends Item {

    private int height;      
    private String material; 

    public Vase() {
        super();
    }

    public Vase(String id, int value, String creator, int height, String material) {
        super(id, value, creator);
        this.setHeight(height);
        this.setMaterial(material);
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if (height < 0 || height > 2000) {
            System.out.println("Height must be between 0 and 2000.");
        } else {
            this.height = height;
        }
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if (material == null || material.trim().isEmpty()) {
            System.out.println("Material cannot be empty.");
        } else {
            this.material = material;
        }
    }


    public void input(ItemList itemList) {
        super.input(itemList); 
        Scanner sc = new Scanner(System.in);

     
        int inputHeight = 0;
        boolean checkHeight;
        do {
            checkHeight = false;
            try {
                System.out.println("Enter Height (0 - 2000): ");
                inputHeight = Integer.parseInt(sc.nextLine());
                if (inputHeight < 0 || inputHeight > 2000) {
                    throw new IllegalArgumentException("Height must be between 0 and 2000");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Height must be an integer.");
                checkHeight = true;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                checkHeight = true;
            }
        } while (checkHeight);
        this.height = inputHeight;

       
        String inputMaterial;
        boolean checkMaterial;
        do {
            checkMaterial = false;
            System.out.println("Enter Material: ");
            inputMaterial = sc.nextLine();

            if (inputMaterial.trim().isEmpty()) {
                System.out.println("Material cannot be empty.");
                checkMaterial = true;
            }
        } while (checkMaterial);
        this.material = inputMaterial;
    }

    @Override
    public String toString() {
        return String.format("%s, Height: %d, Material: %s", 
                super.toString(), height, material);
    }
}
