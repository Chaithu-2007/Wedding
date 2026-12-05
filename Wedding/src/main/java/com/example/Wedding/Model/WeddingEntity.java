
package com.example.Wedding.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class WeddingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long packageid;

    private String packageName;
    private String venueType;
    private String decorationType;
    private Integer guestCapacity;
    private Double cateringCost;
    private Double decorationCost;
    private Double totalPackagePrice;

    public long getPackageid() {
        return packageid;
    }

    public void setPackageid(long packageid) {
        this.packageid = packageid;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getVenueType() {
        return venueType;
    }

    public void setVenueType(String venueType) {
        this.venueType = venueType;
    }

    public String getDecorationType() {
        return decorationType;
    }

    public void setDecorationType(String decorationType) {
        this.decorationType = decorationType;
    }

    public Integer getGuestCapacity() {
        return guestCapacity;
    }

    public void setGuestCapacity(Integer guestCapacity) {
        this.guestCapacity = guestCapacity;
    }

    public Double getCateringCost() {
        return cateringCost;
    }

    public void setCateringCost(Double cateringCost) {
        this.cateringCost = cateringCost;
    }

    public Double getDecorationCost() {
        return decorationCost;
    }

    public void setDecorationCost(Double decorationCost) {
        this.decorationCost = decorationCost;
    }

    public Double getTotalPackagePrice() {
        return totalPackagePrice;
    }

    public void setTotalPackagePrice(Double totalPackagePrice) {
        this.totalPackagePrice = totalPackagePrice;
    }
}
