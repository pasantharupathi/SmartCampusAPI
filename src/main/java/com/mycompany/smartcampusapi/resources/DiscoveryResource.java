/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartcampusapi.resources;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1")
public class DiscoveryResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDiscovery() {
        
        String jsonResponse = "{"
                + "  \"name\": \"Smart Campus Sensor & Room Management API\","
                + "  \"version\": \"v1\","
                + "  \"contact\": {"
                + "    \"owner\": \"Pasan Tharupathi Wijekoon\","
                + "    \"email\": \"w2120591@westminster.ac.uk\""
                + "  },"
                + "  \"resources\": {"
                + "    \"self\": \"/api/v1\","
                + "    \"rooms\": \"/api/v1/rooms\","
                + "    \"sensors\": \"/api/v1/sensors\""
                + "  }"
                + "}";
        
        return Response.ok(jsonResponse).build();
    }
}