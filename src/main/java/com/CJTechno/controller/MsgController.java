package com.CJTechno.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CJTechno.constant.AppConstant;
import com.CJTechno.pros.AppProperties;

@RestController
public class MsgController {	
		@Autowired
		private AppProperties appPros;

		@GetMapping("/")
		public String getWelcomeMsg()
		{
			return appPros.getMessage().get(AppConstant.getWelMsg());
			
		}
	}

