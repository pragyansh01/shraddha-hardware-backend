package com.example.demo;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("PRODUCT")
public class Product {
    @Id
    private Long id;
    private String name;
    private double buyPrice;  
    private double sellPrice; 
    private String stockInfo;  
    private byte[] image;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getBuyPrice() { return buyPrice; }
    public void setBuyPrice(double buyPrice) { this.buyPrice = buyPrice; }

    public double getSellPrice() { return sellPrice; }
    public void setSellPrice(double sellPrice) { this.sellPrice = sellPrice; }

    public String getStockInfo() { return stockInfo; }
    public void setStockInfo(String stockInfo) { this.stockInfo = stockInfo; }

    public byte[] getImage() { return image; }
    public void setImage(byte[] image) { this.image = image; }
}