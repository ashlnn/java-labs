package com.labs;

import java.util.Objects;

/**
 * Телефон: бренд, модель, рік випуску, обсяг пам'яті, ціна, колір і діагональ екрана.
 */
public class Phone {
    private String brand;
    private String model;
    private int year;
    private int memoryGb;
    private double price;
    private String color;
    private double screenSize;

    public Phone(String brand, String model, int year, int memoryGb, double price,
                 String color, double screenSize) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.memoryGb = memoryGb;
        this.price = price;
        this.color = color;
        this.screenSize = screenSize;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getMemoryGb() { return memoryGb; }
    public void setMemoryGb(int memoryGb) { this.memoryGb = memoryGb; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getScreenSize() { return screenSize; }
    public void setScreenSize(double screenSize) { this.screenSize = screenSize; }

    @Override
    public String toString() {
        return "Phone{brand='" + brand + "', model='" + model + "', year=" + year
                + ", memoryGb=" + memoryGb + ", price=" + price
                + ", color='" + color + "', screenSize=" + screenSize + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return year == phone.year
                && memoryGb == phone.memoryGb
                && Double.compare(price, phone.price) == 0
                && Double.compare(screenSize, phone.screenSize) == 0
                && Objects.equals(brand, phone.brand)
                && Objects.equals(model, phone.model)
                && Objects.equals(color, phone.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, year, memoryGb, price, color, screenSize);
    }
}