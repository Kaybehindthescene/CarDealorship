package com.pluralsight.data;

import com.pluralsight.Dealership;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;

public class DealershipFileManager {
//------------------------------------------------------------------------------------------
    // field that remembers the location of my csv file
    private final String filePath;

    // Accept the path so we can reuse this class with any inventory file
    public DealershipFileManager(String filePath){
        this.filePath = filePath;

    }
    //---------------------------------------------------------------------------------------------------
    // Reads the pipe-delimited file and returns a fully loaded Dealership
    public Dealership getDealership() throws IOException{
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            // ---- Line 1: dealership info ----
            String header = reader.readLine();
            if (header == null || header.isEmpty()){
                throw new IOException("Inventory is empty or is missing dealership header " + filePath);
            }
            String[] dealerParts = header.split("\\|");
            if (dealerParts.length < 3) {
                throw new IOException("Dealership header must be 'name|address|phone': " + header);
            }
            String name = dealerParts[0].trim();
            String address = dealerParts[1].trim();
            String phone = dealerParts[2].trim();

            Dealership dealership = new Dealership(name, address, phone);

            String line;
            while ((line = reader.readLine()) != null){
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length < 8){
                    continue;
                }

                int vin = Integer.parseInt(parts[0].trim());
                int year = Integer.parseInt(parts[1].trim());
                String make = parts[2].trim();
                String model = parts[3].trim();
                String vehicleType = parts[4].trim();
                String color = parts[5].trim();
                int odometer = Integer.parseInt(parts[6].trim());
                BigDecimal price = new BigDecimal(parts[7].trim());

                dealership.addVehicle(
                        vin,year,make,model,vehicleType,color,odometer,price
                );
            }
            return dealership;
        }

    }
    public void saveDealership(Dealership dealership) throws IOException{

    }

}
