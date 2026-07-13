package com.assignment;

public class UserController {
    private UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    public void execute() {
        service.process();
    }
}
