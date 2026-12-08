package com.acme.wire.notify;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.json.JSONObject;
import java.util.List;

@Path("/api/notifications")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class NotificationResource {

    @Inject
    NotificationService service;

    @POST
    public Response send(Notification notification) {
        Notification sent = service.send(notification);
        return Response.status(Response.Status.CREATED).entity(sent).build();
    }

    @GET
    public List<Notification> list() {
        return service.list();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") String id) {
        Notification n = service.getById(id);
        if (n == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(n).build();
    }

    @GET
    @Path("/stats")
    @Produces(MediaType.APPLICATION_JSON)
    public String stats() {
        List<Notification> all = service.list();
        JSONObject stats = new JSONObject();
        stats.put("total", all.size());

        JSONObject byChannel = new JSONObject();
        JSONObject byStatus = new JSONObject();
        for (Notification n : all) {
            String ch = n.getChannel() != null ? n.getChannel().name() : "UNKNOWN";
            byChannel.put(ch, byChannel.optInt(ch, 0) + 1);
            String st = n.getStatus() != null ? n.getStatus().name() : "UNKNOWN";
            byStatus.put(st, byStatus.optInt(st, 0) + 1);
        }
        stats.put("byChannel", byChannel);
        stats.put("byStatus", byStatus);
        return stats.toString();
    }
}
