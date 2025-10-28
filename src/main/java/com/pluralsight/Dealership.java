package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Dealership {

    private String name;
    private String address;
    private String phone;
    private ArrayList<Vehicle> inventory;
//-----------------------------------------------------------------------------------------
    // constructor
    public Dealership(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.inventory = new ArrayList<>();// instantiate list in constructor
    }
//-------------------------------------------------------------------------------------
    //getter methods
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }
//---------------------------------------------------------------
    //setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
    //--------------------------------------------------------------
    //OVERLOADED addVehicle method
    //This version accepts a Vehicle object that was already created elsewhere.
    public boolean addVehicle(Vehicle vehicle){
        if (vehicle == null){
            return false;
        }
        // Add the valid vehicle into this dealership's inventory list
        inventory.add(vehicle);
        // Return true to confirm the vehicle was successfully added
        return true;
    }

    // This overloaded version builds a new Vehicle object
    //using the  detail (vin, year, make, etc.)
    //then calls the first addVehicle() method to actually add it to the list.

    public boolean addVehicle(
            int vin, int year, String make, String model, String vehicleType, String color,
            int odometer, BigDecimal price){

        // Create a new Vehicle object using the given information
        Vehicle vehicle = new Vehicle(vin, year, make, model, vehicleType, color, odometer
                , price);

        //Reuse the first addVehicle(Vehicle vehicle) method
        // to perform the null check and add it to the inventory
        return addVehicle(vehicle);
    }
    //-----------------------------------------------------------------------------------------------

    //We return a copy of the list (new ArrayList<>(inventory)) instead of the original list.
    public List<Vehicle> getAllVehicles(){
        // Create and return a new list that contains all the same Vehicle objects
        return new ArrayList<>(inventory);
    }
    //----------------------------------------------------------------------------------------------

    public List<Vehicle> getVehiclesByPrice(double min, double max) { return null; }
    public List<Vehicle> getVehiclesByMakeModel(String make, String model) { return null; }
    public List<Vehicle> getVehiclesByYear(int minYear, int maxYear) { return null; }
    public List<Vehicle> getVehiclesByColor(String color) { return null; }
    public List<Vehicle> getVehiclesByMileage(int min, int max) { return null; }
    public List<Vehicle> getVehiclesByType(String type) { return null; }
    public void removeVehicle(Vehicle vehicle) { /* empty for now */ }
//-------------------------------------------------------------------------------------------------

}

