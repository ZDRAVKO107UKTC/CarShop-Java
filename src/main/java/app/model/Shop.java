package app.model;

import java.util.ArrayList;

public class Shop {
    private String name;
    private ArrayList<Part> parts;

    public Shop(String name) {
        this.name = name;
        this.parts = new ArrayList<>();
    }

    public void addPart(Part part) {
        parts.add(part);
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("Shop: ").append(name).append("\n\n");
        for (Part part : parts) {
            result.append(part);
        }
        return result.toString();
    }
}