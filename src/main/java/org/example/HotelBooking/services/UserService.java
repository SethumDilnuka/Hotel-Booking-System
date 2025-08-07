package org.example.HotelBooking.services;

import org.example.HotelBooking.dto.LoginRequest;
import org.example.HotelBooking.dto.RegistrationRequest;
import org.example.HotelBooking.dto.Response;
import org.example.HotelBooking.dto.UserDTO;
import org.example.HotelBooking.entities.User;

public interface UserService {

    Response registerUser(RegistrationRequest registrationRequest);
    Response loginUser(LoginRequest loginRequest);
    Response getAllUsers();
    Response getOwnAccountDetails();
    User getCurrentLoggedInUser();
    Response updateOwnAccount(UserDTO userDTO);
    Response deleteOwnAccount();
    Response getMyBookingHistory();
}
