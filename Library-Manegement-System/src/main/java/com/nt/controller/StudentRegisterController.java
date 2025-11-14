package com.nt.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.StudentRegister;
import com.nt.modal.ResponseMessege;
import com.nt.modal.StudentRequestDto;
import com.nt.service.StudentRegisterService;
import com.nt.utility.Constants;

@RestController
@RequestMapping("/api/student")
public class StudentRegisterController {

    @Autowired
    private StudentRegisterService service;

    @PostMapping("/register")
    public ResponseEntity<ResponseMessege> registerStudent(@RequestBody StudentRequestDto studentRequestDto) {
        try {
            // Validation
            if (studentRequestDto.getEmail() == null || studentRequestDto.getEmail().isEmpty()
                    || studentRequestDto.getPassword() == null || studentRequestDto.getPassword().isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new ResponseMessege(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
                                "Email and Password cannot be empty"));
            }

            //Call service layer
            StudentRegister userRegister = service.insertUserRegister(studentRequestDto);

            // Success / failure response
            if (userRegister != null) {
                return ResponseEntity.status(HttpStatus.OK)
                        .body(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
                                "User registered successfully", userRegister));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new ResponseMessege(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
                                "User registration failed"));
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
                            "Internal server error"));
        }
        
    }

@PostMapping("/login")
public ResponseEntity<ResponseMessege> login(@RequestBody StudentRequestDto dto) {
    try {
        StudentRegister student = service.findByEmailAndPassword(dto.getEmail(), dto.getPassword());
        if (student != null) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS, 
                            "Login successful", dto));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ResponseMessege(HttpURLConnection.HTTP_UNAUTHORIZED, Constants.FAILED, 
                            "Invalid email or password"));
        }
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, 
                        "Internal server error"));
    }
}


@GetMapping("/userDetails/{id}")
public StudentRegister	 getMethodName(@PathVariable Long id) {
	StudentRegister registerDetails = service.getUserRegisterDetails(id);
	 return registerDetails;
}
	 
	     @GetMapping("/getallStudents")
		 public List<StudentRegister>	 getAllUserDetalsData() {
			 List<StudentRegister> allUsersRegisterDetails = service.getAllUsersRegisterDetails();
			 return allUsersRegisterDetails;
	
}
}
 
