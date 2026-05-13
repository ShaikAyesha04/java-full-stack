package com.transport.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Consignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
private Long supervisorId;
    private String product;
    private int quantity;
    private double weight;
    private String weightType;
    private String rateAsPer;
    private double rate;
    private String status;
private String vehicleType; // SMALL, MEDIUM, LARGE
private String vehicleNumber;
private String currentLocation;
private String lastUpdatedTime;
 private String vehicleNo;
   private String gpsLink;
   private Long customerId;
    // getters & setters

    public Long getId() { return id; }

    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public String getWeightType() { return weightType; }
    public void setWeightType(String weightType) { this.weightType = weightType; }

    public String getRateAsPer() { return rateAsPer; }
    public void setRateAsPer(String rateAsPer) { this.rateAsPer = rateAsPer; }

    public double getRate() { return rate; }
    public void setRate(double rate) { this.rate = rate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    @ManyToOne
@JoinColumn(name = "consigner_id")
private Consigner consigner;

@ManyToOne
@JoinColumn(name = "consignee_id")
private Consignee consignee;
public Consigner getConsigner() { return consigner; }
public void setConsigner(Consigner consigner) { this.consigner = consigner; }

public Consignee getConsignee() { return consignee; }
public void setConsignee(Consignee consignee) { this.consignee = consignee; }
public String getCurrentLocation() {
    return currentLocation;
}

public void setCurrentLocation(String currentLocation) {
    this.currentLocation = currentLocation;
}

public String getLastUpdatedTime() {
    return lastUpdatedTime;
}

public void setLastUpdatedTime(String lastUpdatedTime) {
    this.lastUpdatedTime = lastUpdatedTime;
}
public Long getSupervisorId() {
    return supervisorId;
}

public void setSupervisorId(Long supervisorId) {
    this.supervisorId = supervisorId;
}
 public String getVehicleNo() { return vehicleNo; }
    public void setVehicleNo(String vehicleNo) { this.vehicleNo = vehicleNo; }

    public String getGpsLink() { return gpsLink; }
    public void setGpsLink(String gpsLink) { this.gpsLink = gpsLink; }
    public Long getCustomerId() {
    return customerId;
}

public void setCustomerId(Long customerId) {
    this.customerId = customerId;
}
}