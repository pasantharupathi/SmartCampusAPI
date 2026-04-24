package com.mycompany.smartcampusapi.resources;

import com.mycompany.smartcampusapi.dao.RoomDAO;
import com.mycompany.smartcampusapi.models.Room;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/rooms")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoomResource {
    private RoomDAO roomDAO = new RoomDAO();

    @GET
    public Response getRooms() { return Response.ok(roomDAO.getAllRooms()).build(); }

    @GET
    @Path("/{id}") 
    public Response getRoom(@PathParam("id") String id) {
        Room room = roomDAO.getRoomById(id);
        if (room == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(room).build();
    }

    @POST
    public Response addRoom(Room room) {
        if (!roomDAO.addRoom(room)) {
            return Response.status(Response.Status.CONFLICT).entity("{\"error\":\"Duplicate ID\"}").build();
        }
        return Response.status(Response.Status.CREATED).entity(room).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteRoom(@PathParam("id") String id) {
        Room room = roomDAO.getRoomById(id);
        if (room == null) return Response.status(Response.Status.NOT_FOUND).build();
        
        if (roomDAO.deleteRoom(id)) {
            return Response.ok("{\"message\": \"Room deleted successfully\"}").build(); 
        }
        return Response.status(Response.Status.CONFLICT).entity("{\"error\":\"Room has sensors\"}").build();
    }
}