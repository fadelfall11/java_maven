package com.groupeisi.ecommerce.dto;

public class ProduitDTO {

    private Long id;
    private String ref;
    private String name;
    private double stock;
    private Long userId;
    private String userEmail;

    public ProduitDTO() {
    }

    public ProduitDTO(Long id, String ref, String name, double stock, Long userId, String userEmail) {
        this.id = id;
        this.ref = ref;
        this.name = name;
        this.stock = stock;
        this.userId = userId;
        this.userEmail = userEmail;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getStock() {
        return stock;
    }

    public void setStock(double stock) {
        this.stock = stock;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
}
