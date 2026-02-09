package com.nutritrack.services;

import com.nutritrack.dto.LoginDTO;
import com.nutritrack.dto.ResponseDTO;
import com.nutritrack.dto.UserDTO;
import com.nutritrack.exception.NitriTrackException;

public interface UserService  {
    public UserDTO registerUser(UserDTO userDTO) throws NitriTrackException;

    public UserDTO loginUser(LoginDTO loginDTO) throws NitriTrackException;

    public void sendOtp(String email) throws Exception;
    public Boolean verifyOtp(String email, String otp) throws NitriTrackException;
    public ResponseDTO changePassword(LoginDTO loginDTO) throws NitriTrackException;
}
