
package com.chrisdev.sb_mvc_api.Controllers;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController{
	@GetMapping("/hello")
	public String hello() {
		return "Hello from controller!";
	}
}
