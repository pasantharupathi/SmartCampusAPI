/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartcampusapi.models;

import java.util.Date;

public class SensorReading {
    private double value;
    private Date timestamp;

    public SensorReading() { this.timestamp = new Date(); }
    public SensorReading(double value) {
        this.value = value;
        this.timestamp = new Date();
    }

    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }
    public Date getTimestamp() { return timestamp; }
}