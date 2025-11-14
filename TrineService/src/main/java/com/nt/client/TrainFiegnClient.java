package com.nt.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "BlinkitService")
public interface TrainFiegnClient {

	@GetMapping("/blinkit")
	public String blinkSerDemo();


}
