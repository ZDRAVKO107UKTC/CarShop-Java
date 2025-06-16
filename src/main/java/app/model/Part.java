package app.model;

import java.util.HashSet;

public class Part {
    private String name;
    private String code;
    private PartCategory category;
    private HashSet<Car> supportedCars;
    private double buyPrice;
    private double sellPrice;
    private Manufacturer manufacturer;

    public Part(String name, String code, PartCategory category,
                double buyPrice, double sellPrice, Manufacturer manufacturer) {
        this.name = name;
        this.code = code;
        this.category = category;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.manufacturer = manufacturer;
        this.supportedCars = new HashSet<>();
    }

    public void addSupportedCar(Car car) {
        this.supportedCars.add(car);
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("\nPart: ").append(name)
                .append("\n-code: ").append(code)
                .append("\n-category: ").append(category)
                .append("\n-buyPrice: ").append(buyPrice)
                .append("\n-sellPrice: ").append(sellPrice)
                .append("\n-manufacturer: ").append(manufacturer)
                .append("\n---Supported cars---\n");
        for (Car car : supportedCars) {
            result.append(car).append("\n");
        }
        result.append("----------------------\n");
        return result.toString();
    }
}
