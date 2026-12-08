package com.labs;

import java.util.Objects;

/**
 * Телефон: бренд, модель, рік випуску, обсяг памʼяті (ГБ) і ціна.
 */
public class Phone {
    private String brand;
    private String model;
    private int year;
    private int memoryGb;
    private double price;

    public Phone(String brand, String model, int year, int memoryGb, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.memoryGb = memoryGb;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMemoryGb() {
        return memoryGb;
    }

    public void setMemoryGb(int memoryGb) {
        this.memoryGb = memoryGb;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Phone{brand='" + brand + "', model='" + model + "', year=" + year
                + ", memoryGb=" + memoryGb + ", price=" + price + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return year == phone.year
                && memoryGb == phone.memoryGb
                && Double.compare(price, phone.price) == 0
                && Objects.equals(brand, phone.brand)
                && Objects.equals(model, phone.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, year, memoryGb, price);
    }
}