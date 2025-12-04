package com.demo.controller;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;

import com.demo.service.SessionFinderService;


@Controller
public class SessionOperationController {
@Autowired
        
private SessionFinderService service;
        
@RequestMapping("/")
public String showHome() {
	return "welcome";
}
@RequestMapping("/session")
public String showSession(Map<String,Object>map) {
	//use Service
	String msg = service.findSession();
	map.put("resultMsg", msg);
	//return LVN
	return "display";
}
}
