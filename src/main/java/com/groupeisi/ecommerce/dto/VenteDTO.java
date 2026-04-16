package com.groupeisi.ecommerce.dto;

import java.util.Date;

public class VenteDTO {

    private Long id;
    private Date dateP;
    private double quantity;
    private Long productId;
    private String productRef;
    private Long userId;
    private String userEmail;

    public VenteDTO() {
    }

    public VenteDTO(Long id, Date dateP, double quantity, Long productId, String productRef, Long userId, String userEmail) {
        this.id = id;
        this.dateP = dateP;
        this.quantity = quantity;
        this.productId = productId;
        this.productRef = productRef;
        this.userId = userId;
        this.userEmail = userEmail;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDateP() {
        return dateP;
    }

    public void setDateP(Date dateP) {
        this.dateP = dateP;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductRef() {
        return productRef;
    }

    public void setProductRef(String productRef) {
        this.productRef = productRef;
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
