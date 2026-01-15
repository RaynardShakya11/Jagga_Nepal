package model;

import java.time.LocalDateTime;

/**
 * Property Model Class
 * Represents a property listing in the Jagga_Nepal system
 * @author Your Name
 */
public class Property {
    private String propertyId;
    private String title;
    private String propertyType; // Land, House, Apartment
    private String location;
    private String district;
    private double areaInAana;
    private double priceInLakhs;
    private String description;
    private String ownerName;
    private String contactNumber;
    private String status; // Available, Sold, Rented
    private LocalDateTime addedDate;
    private int yearBuilt;
    private String category; // Sale, Rent
    
    // Constructor
    public Property() {
        this.addedDate = LocalDateTime.now();
        this.status = "Available";
    }
    
    // Parameterized Constructor
    public Property(String propertyId, String title, String propertyType, 
                   String location, String district, double areaInAana, 
                   double priceInLakhs, String description, String ownerName, 
                   String contactNumber, int yearBuilt, String category) {
        this.propertyId = propertyId;
        this.title = title;
        this.propertyType = propertyType;
        this.location = location;
        this.district = district;
        this.areaInAana = areaInAana;
        this.priceInLakhs = priceInLakhs;
        this.description = description;
        this.ownerName = ownerName;
        this.contactNumber = contactNumber;
        this.addedDate = LocalDateTime.now();
        this.status = "Available";
        this.yearBuilt = yearBuilt;
        this.category = category;
    }
    
    // Getters and Setters
    public String getPropertyId() {
        return propertyId;
    }
    
    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getPropertyType() {
        return propertyType;
    }
    
    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getDistrict() {
        return district;
    }
    
    public void setDistrict(String district) {
        this.district = district;
    }
    
    public double getAreaInAana() {
        return areaInAana;
    }
    
    public void setAreaInAana(double areaInAana) {
        this.areaInAana = areaInAana;
    }
    
    public double getPriceInLakhs() {
        return priceInLakhs;
    }
    
    public void setPriceInLakhs(double priceInLakhs) {
        this.priceInLakhs = priceInLakhs;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getOwnerName() {
        return ownerName;
    }
    
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getAddedDate() {
        return addedDate;
    }
    
    public void setAddedDate(LocalDateTime addedDate) {
        this.addedDate = addedDate;
    }
    
    public int getYearBuilt() {
        return yearBuilt;
    }
    
    public void setYearBuilt(int yearBuilt) {
        this.yearBuilt = yearBuilt;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    @Override
    public String toString() {
        return "Property{" +
                "propertyId='" + propertyId + '\'' +
                ", title='" + title + '\'' +
                ", propertyType='" + propertyType + '\'' +
                ", location='" + location + '\'' +
                ", district='" + district + '\'' +
                ", areaInAana=" + areaInAana +
                ", priceInLakhs=" + priceInLakhs +
                ", status='" + status + '\'' +
                ", category='" + category + '\'' +
                '}';
    }
}