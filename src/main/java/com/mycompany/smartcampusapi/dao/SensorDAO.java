/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartcampusapi.dao;

import com.mycompany.smartcampusapi.data.Database;
import com.mycompany.smartcampusapi.models.Room;
import com.mycompany.smartcampusapi.models.Sensor;
import java.util.ArrayList;
import java.util.List;

public class SensorDAO {
    
    public List<Sensor> getSensorsByRoom(String roomId) {
        for (Room room : Database.rooms) {
            if (roomId != null && roomId.equals(room.getId())) {
                return room.getSensorIds();
            }
        }
        return null;
    }

    public void addSensorToRoom(String roomId, Sensor sensor) {
        for (Room room : Database.rooms) {
            if (roomId != null && roomId.equals(room.getId())) {
                if (room.getSensorIds() == null) {
                    room.setSensorIds(new ArrayList<>());
                }
                room.getSensorIds().add(sensor);
                return;
            }
        }
    }
    
    public List<Sensor> getAllGlobalSensors(){
        List<Sensor> allSensors = new ArrayList<>();
        for (Room room : Database.rooms) {
            if (room.getSensorIds() != null) {
                allSensors.addAll(room.getSensorIds());
            }
        }
        return allSensors;
    }

    public Sensor getSensorByIdGlobally(String sensorId) {
        for (Room room : Database.rooms) {
            if (room.getSensorIds() != null) {
                for (Sensor s : room.getSensorIds()) {
                    if (s.getId().equals(sensorId)) {
                        return s;
                    }
                }
            }
        }
        return null;
    }
}