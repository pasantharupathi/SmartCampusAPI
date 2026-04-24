/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartcampusapi.dao;

import com.mycompany.smartcampusapi.data.Database;
import com.mycompany.smartcampusapi.models.Room;
import java.util.List;

public class RoomDAO {
    public List<Room> getAllRooms() { return Database.rooms; }

    public Room getRoomById(String id) {
        return Database.rooms.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
    }

    public boolean addRoom(Room room) {
        if (getRoomById(room.getId()) != null) return false;
        Database.rooms.add(room);
        return true;
    }

    public boolean deleteRoom(String id) {
        Room room = getRoomById(id);
        if (room != null && room.getSensorIds().isEmpty()) {
            return Database.rooms.remove(room);
        }
        return false;
    }
}