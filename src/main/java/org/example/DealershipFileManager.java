package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DealershipFileManager {
    private static final String INVENTORY = "src/main/resources/inventory.csv";

    public Dealership getDealership(){
        Dealership dealership = null;
        try (BufferedReader reader = new BufferedReader(new FileReader(INVENTORY))){
            String dealershipLine;
            if ((dealershipLine = reader.readLine()) !=null){
                String[] dealershipData = dealershipLine.split("\\|");
                String name = dealershipData[0].trim();
                String address = dealershipData[1].trim();
                String phone = dealershipData[2].trim();
                dealership = new Dealership(name, address, phone);
            }

            List<Vehicle> vehicles = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null){
                String[] vehicleData = line.split("\\|");

                for (int i = 0; i < vehicleData.length; i++){
                    vehicleData[i] = vehicleData[i].trim();
                }
                if (vehicleData.length == 8){
                    try {
                        int vin = Integer.parseInt(vehicleData[0]);
                        int year = Integer.parseInt(vehicleData[1]);
                        String make = vehicleData[2];
                        String model = vehicleData[3];
                        String vehicleType = vehicleData[4];
                        String color = vehicleData[5];
                        int odometer = Integer.parseInt(vehicleData[6]);
                        double price = Double.parseDouble(vehicleData[7]);

                        vehicles.add(new Vehicle(vin, year, make, model, vehicleType, color, odometer, price));

                    } catch (NumberFormatException e) {
                        System.out.println("error");
                    }
                }
            }

            if (dealership != null) {
                for (Vehicle i : vehicles) {
                    dealership.addVehicle(i);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file.");;
        }
        return dealership;
    }

    public void saveDealership(Dealership dealership){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(INVENTORY))){
            // Write dealership info first
            writer.write(dealership.getName() + "|" +
                    dealership.getAddress() + "|" +
                    dealership.getPhone());
            writer.newLine();

            // Write all vehicles
            for (Vehicle vehicle : dealership.getAllVehicles()){
                writer.write(vehicle.getVin() + "|" +
                        vehicle.getYear() + "|" +
                        vehicle.getMake() + "|" +
                        vehicle.getModel() + "|" +
                        vehicle.getVehicleType() + "|" +
                        vehicle.getColor() + "|" +
                        vehicle.getOdometer() + "|" +
                        vehicle.getPrice());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

}
