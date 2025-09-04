package com.example.flipcart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.flipcart.dto.studentDto;
@Service
public class kafkaCon {
	@Autowired
	public KafkaTemplate kfk;

	@KafkaListener(topics = "test", groupId = "my-consumer-group")
	public void printkafka(String message)
	{
		
		System.out.println("messages are " + message);
	}
	
	public void sendData(studentDto dt)
	{
		kfk.send("test",dt);
	}

}
