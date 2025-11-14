package com.nt.controller;



@RestController
public class UserRigisterController {
	@Autowired
	IUserService service;
	@PostMapping("/rigister")
   
public String createUserRegister(@RequestBody UserRegister userRegister) {
	
		@PostMapping("/userregisters")
		public String createUserRegister(@RequestBody UserRegister userRegister) {
			
			userRegisterService.insertUserRegister(userRegister);
			
			
			return "User Register saved successfully";
		}
	}