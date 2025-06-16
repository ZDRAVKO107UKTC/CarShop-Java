package app.model;

public class Car {
    private String brand;
    private String model;
    private String productionYear;

    public Car(String brand, String model, String productionYear) {
        this.brand = brand;
        this.model = model;
        this.productionYear = productionYear;
    }

    @Override
    public String toString() {
        return "<" + brand + "," + model + "," + productionYear + ">";
    }

    @Override
    public int hashCode() {
        return (brand + model + productionYear).hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Car car = (Car) obj;
        return brand.equals(car.brand) && model.equals(car.model) && productionYear.equals(car.productionYear);
    }
}

