package com.murilo.modules.user;

import com.murilo.modules.user.dto.RegisterUserRequest;
import com.murilo.modules.user.entity.User;
import com.murilo.modules.user.service.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserService userService;

    @POST
    @Path("/register")
    public User register(RegisterUserRequest request) {
        return userService.register(request);
    }

    @GET
    public List<User> list() {
        return userService.listAll();
    }
}