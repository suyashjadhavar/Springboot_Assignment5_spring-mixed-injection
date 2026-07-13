package com.assignment;

public class UserService {
    private UserRepository repo;

    public void setRepo(UserRepository repo) {
        this.repo = repo;
    }

    public void process() {
        repo.getData();
        System.out.println("Processing user data");
    }
}
