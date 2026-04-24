/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartcampusapi.resources;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/v1/debug")
public class DebugResource {

    @GET
    @Path("/error") // Test 26
    @Produces(MediaType.APPLICATION_JSON)
    public String triggerError() {
        throw new RuntimeException("Test Internal Server Error");
    }
}