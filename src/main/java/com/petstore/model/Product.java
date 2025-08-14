package com.petstore.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String category;
    private double price;
    private int stock;
    private String description;
    private String imageUrl;

    /**
     * Get the product ID.
     * @return the product ID
     */
    public Long getId() { return id; }

    /**
     * Set the product ID.
     * @param id the product ID
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Get the product name.
     * @return the product name
     */
    public String getName() { return name; }

    /**
     * Set the product name.
     * @param name the product name
     */
    public void setName(String name) { this.name = name; }

    /**
     * Get the product category.
     * @return the product category
     */
    public String getCategory() { return category; }

    /**
     * Set the product category.
     * @param category the product category
     */
    public void setCategory(String category) { this.category = category; }

    /**
     * Get the product price.
     * @return the product price
     */
    public double getPrice() { return price; }

    /**
     * Set the product price.
     * @param price the product price
     */
    public void setPrice(double price) { this.price = price; }

    /**
     * Get the product stock.
     * @return the product stock
     */
    public int getStock() { return stock; }

    /**
     * Set the product stock.
     * @param stock the product stock
     */
    public void setStock(int stock) { this.stock = stock; }

    /**
     * Get the product description.
     * @return the product description
     */
    public String getDescription() { return description; }

    /**
     * Set the product description.
     * @param description the product description
     */
    public void setDescription(String description) { this.description = description; }

    /**
     * Get the product image URL.
     * @return the product image URL
     */
    public String getImageUrl() { return imageUrl; }

    /**
     * Set the product image URL.
     * @param imageUrl the product image URL
     */
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
