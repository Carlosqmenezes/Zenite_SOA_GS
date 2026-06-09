package br.com.fiap.Zenite.entity;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class EntidadeEspacial {

    protected Double latitude;

    protected Double longitude;

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
}