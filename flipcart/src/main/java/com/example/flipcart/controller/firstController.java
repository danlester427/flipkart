package com.example.flipcart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.flipcart.dto.studentDto;
import com.example.flipcart.service.kafkaCon;

@RestController
public class firstController {
	@Autowired
	kafkaCon kf;
	@GetMapping(value = "/getval")
	public void consumer ()
	{
		System.out.println("inside the controller");
	}
	@PostMapping(value = "/senddto")
	public void sendData(@RequestBody  studentDto std)
	{
		System.out.println(std);
		System.out.println("inside the send dto controller");
		kf.sendData(std);
	}

}
