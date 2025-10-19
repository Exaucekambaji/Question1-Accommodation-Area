/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vu.accommodationareaapp;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class AccommodationAreaApp {
    
    private String name;
    private int occupants;
    private boolean[] lights = new boolean[3];

    public AccommodationAreaApp(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public String getName() {
        return name;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }

    public int getOccupants() {
        return occupants;
    }

    public boolean switchOnLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = true;
            return true;
        }
        return false;
    }

    public boolean switchOffLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = false;
            return true;
        }
        return false;
    }

    public void reportStatus() {
        System.out.println("\n--- STATUS REPORT ---");
        System.out.println("Area: " + name);
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < lights.length; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
        
    }
}

class GymArea extends AccommodationAreaApp {
    public GymArea() {
        super("Gym Area");
    }
}

class SwimmingArea extends AccommodationAreaApp {
    public SwimmingArea() {
        super("Swimming Area");
    }
}





