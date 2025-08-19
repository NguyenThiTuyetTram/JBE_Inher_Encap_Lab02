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


import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Painting extends Item {
    
    private int height;       
    private int width;       
    private boolean isWaterColor; 
    private boolean isFramed;

    public Painting() {
        super();
    }

    public Painting(String id, int value, String creator, int height,
            int width, boolean isWaterColor, boolean isFramed) {
        super(id, value, creator);
        this.setHeight(height);
        this.setWidth(width);
        this.isWaterColor = isWaterColor;
        this.isFramed = isFramed;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if (height < 0 || height > 2000) {
            System.out.println("Height must be between 0 and 2000");
        } else {
            this.height = height;
        }
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        if (width < 0 || width > 3000) {
            System.out.println("Width must be between 0 and 3000");
        } else {
            this.width = width;
        }
    }

    public boolean isWaterColor() {
        return isWaterColor;
    }

    public void setWaterColor(boolean waterColor) {
        this.isWaterColor = waterColor;
    }

    public boolean isFramed() {
        return isFramed;
    }

    public void setFramed(boolean framed) {
        this.isFramed = framed;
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
                System.out.println("Error: Height must be an integer");
                checkHeight = true;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                checkHeight = true;
            }
        } while (checkHeight);
        this.height = inputHeight;

     
        int inputWidth = 0;
        boolean checkWidth;
        do {
            checkWidth = false;
            try {
                System.out.println("Enter Width (0 - 3000): ");
                inputWidth = Integer.parseInt(sc.nextLine());
                if (inputWidth < 0 || inputWidth > 3000) {
                    throw new IllegalArgumentException("Width must be between 0 and 3000.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Width must be an integer.");
                checkWidth = true;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                checkWidth = true;
            }
        } while (checkWidth);
        this.width = inputWidth;

  
        System.out.println("Is WaterColor? (true/false): ");
        this.isWaterColor = Boolean.parseBoolean(sc.nextLine());

      
        System.out.println("Is Framed? (true/false): ");
        this.isFramed = Boolean.parseBoolean(sc.nextLine());
    }

    @Override
    public String toString() {
        return String.format("%s, Height: %d, Width: %d, WaterColor: %b, Framed: %b", 
                super.toString(), height, width, isWaterColor, isFramed);
    }
}
