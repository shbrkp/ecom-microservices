package com.demo.consumer;

public class RiderLocation {
    private String riderId;
    private Double latitide;
    private Double longitude;

    public RiderLocation() {

    }

    public RiderLocation(String riderId, Double latitide, Double longitude) {
        this.riderId = riderId;
        this.latitide = latitide;
        this.longitude = longitude;
    }

    public void setRiderId(String riderId) {
        this.riderId = riderId;
    }

    public void setLatitide(Double latitide) {
        this.latitide = latitide;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getRiderId() {
        return riderId;
    }

    public Double getLatitide() {
        return latitide;
    }

    public Double getLongitude() {
        return longitude;
    }
}
