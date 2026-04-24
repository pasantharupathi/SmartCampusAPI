/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartcampusapi.resources;

import com.mycompany.smartcampusapi.dao.RoomDAO;
import com.mycompany.smartcampusapi.dao.SensorDAO;
import com.mycompany.smartcampusapi.models.Room;
import com.mycompany.smartcampusapi.models.Sensor;
import com.mycompany.smartcampusapi.models.SensorReading;
import java.util.ArrayList;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/v1/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class GlobalSensorResource {

    private SensorDAO sensorDAO = new SensorDAO();
    private RoomDAO roomDAO = new RoomDAO();

    @GET
    public Response getAllSensors(@QueryParam("type") String type) {
        List<Sensor> all = sensorDAO.getAllGlobalSensors();
        if (type != null && !type.trim().isEmpty()) {
            List<Sensor> filtered = new ArrayList<>();
            for (Sensor s : all) {
                if (type.equalsIgnoreCase(s.getType())) {
                    filtered.add(s);
                }
            }
            return Response.ok(filtered).build();
        }
        return Response.ok(all).build();
    }

    @POST
    public Response addGlobalSensor(Sensor sensor) {
        Room room = roomDAO.getRoomById(sensor.getRoomId());
        if (room == null) {
            return Response.status(422).entity("{\"error\": \"Unprocessable Entity\"}").build();
        }
        sensorDAO.addSensorToRoom(sensor.getRoomId(), sensor);
        return Response.status(Response.Status.CREATED).entity(sensor).build();
    }

    @GET
    @Path("/{sensorId}")
    public Response getSensorGlobally(@PathParam("sensorId") String sensorId) {
        Sensor s = sensorDAO.getSensorByIdGlobally(sensorId);
        if (s == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(s).build();
    }

    @GET
    @Path("/{sensorId}/readings") // Test 17, 19
    public Response getSensorReadings(@PathParam("sensorId") String sensorId) {
        Sensor s = sensorDAO.getSensorByIdGlobally(sensorId);
        if (s == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(s.getReadings()).build();
    }

    @POST
    @Path("/{sensorId}/readings")
    public Response addSensorReading(@PathParam("sensorId") String sensorId, SensorReading reading) {
        Sensor s = sensorDAO.getSensorByIdGlobally(sensorId);
        if (s == null) return Response.status(Response.Status.NOT_FOUND).build();
        
        if ("MAINTENANCE".equals(s.getStatus())) {
            return Response.status(Response.Status.FORBIDDEN).entity("{\"error\":\"Maintenance mode\"}").build();
        }
        
        s.getReadings().add(reading);
        s.setCurrentValue(reading.getValue());
        return Response.status(Response.Status.CREATED).build();
    }
}