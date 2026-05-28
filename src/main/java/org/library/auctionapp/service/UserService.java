package org.library.auctionapp.service;

import org.library.auctionapp.data.model.User;
import org.library.auctionapp.data.repository.UserRepo;
import org.library.auctionapp.dto.request.CreateUserRequest;
import org.springframework.beans.factory.annotation.Autowired;

public class UserService {
    @Autowired
    private UserRepo userRepo;
    public String createBuyer(CreateUserRequest createUserRequest){
        User user = userRepo.findByEmail(CreateUserRequest.getemail()).orElseThrow(() -> new UserDoesNotExistException("User not Found"));
    };
}
