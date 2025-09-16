package com.ilamuniz.controller;

import com.ilamuniz.infrastructure.dtos.TaskRequest;
import com.ilamuniz.infrastructure.dtos.TaskResponse;
import com.ilamuniz.services.TaskService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/tasks")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class app {

    @Inject
    TaskService taskService;

    @GET
    public List<TaskResponse> getAllTasks() {
        return taskService.listAllTasks();
    }

    @GET
    @Path("/{id}")
    public TaskResponse getTaskById(@PathParam("id") Long id) {
        return taskService.getTask(id);
    }

    @POST
    public TaskResponse createTask(TaskRequest request) {
        return taskService.createTask(request);
    }

    @PUT
    @Path("/{id}/complete")
    public TaskResponse completeTask(@PathParam("id") Long id) {
        return taskService.markCompleted(id);
    }

    @DELETE
    @Path("/{id}")
    public void deleteTask(@PathParam("id") Long id) {
        taskService.deleteTask(id);
    }

}
