package com.sg.ai;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class hellocontroller {
	@GetMapping("/hello")
	@ResponseBody
	public String hello() {
		return "안녕하세요 이것은 임재훈 2025년 10월14일 스프링으로 만든 패이지입니다";
	}
}
