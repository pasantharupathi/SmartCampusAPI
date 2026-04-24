/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartcampusapi.resources;

import com.mycompany.smartcampusapi.dao.SensorDAO;
import com.mycompany.smartcampusapi.models.Sensor;
import com.mycompany.smartcampusapi.models.SensorReading;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/rooms/{roomId}/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorResource {
    private SensorDAO sensorDAO = new SensorDAO();

    @POST
    public Response addSensor(@PathParam("roomId") String roomId, Sensor sensor) {
        sensorDAO.addSensorToRoom(roomId, sensor);
        return Response.status(Response.Status.CREATED).entity(sensor).build();
    }

    @GET
    @Path("/{sensorId}/readings") // Test 17, 19 සඳහා
    public Response getReadings(@PathParam("roomId") String roomId, @PathParam("sensorId") String sensorId) {
        Sensor s = sensorDAO.getSensorsByRoom(roomId).stream().filter(x -> x.getId().equals(sensorId)).findFirst().orElse(null);
        if (s == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(s.getReadings()).build();
    }

    @POST
    @Path("/{sensorId}/readings")
    public Response addReading(@PathParam("roomId") String roomId, @PathParam("sensorId") String sensorId, SensorReading reading) {
        Sensor s = sensorDAO.getSensorsByRoom(roomId).stream().filter(x -> x.getId().equals(sensorId)).findFirst().orElse(null);
        if (s == null) return Response.status(Response.Status.NOT_FOUND).build();
        
        if ("MAINTENANCE".equals(s.getStatus())) {
            return Response.status(Response.Status.FORBIDDEN).entity("{\"error\":\"Maintenance mode\"}").build();
        }
        
        s.getReadings().add(reading);
        s.setCurrentValue(reading.getValue());
        return Response.status(Response.Status.CREATED).build();
    }
}