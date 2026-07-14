package com.example.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double buyPrice;
    private Double sellPrice;
    private Integer stockInfo; 

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String image;

    public Product() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Double getBuyPrice() { return buyPrice; }
    public void setBuyPrice(Double buyPrice) { this.buyPrice = buyPrice; }
    
    public Double getSellPrice() { return sellPrice; }
    public void setSellPrice(Double sellPrice) { this.sellPrice = sellPrice; }
    
    public Integer getStockInfo() { return stockInfo; }
    public void setStockInfo(Integer stockInfo) { this.stockInfo = stockInfo; }
    
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}
