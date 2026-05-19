package org.example.javafx_tour;

import java.io.Serializable;

public class Tour extends Product implements Serializable {
    private int duration;
    private String destination;
    private String transport; // Đã đổi từ description sang transport

    public Tour() {}

    public Tour(String product_id, String product_name, double product_price, int product_total,
                int duration, String destination, String transport) {
        super(product_id, product_name, product_price, product_total);
        this.duration = duration;
        this.destination = destination;
        this.transport = transport;
    }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getTransport() { return transport; }
    public void setTransport(String transport) { this.transport = transport; }
}