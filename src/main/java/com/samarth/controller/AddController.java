package com.samarth.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AddController 
{
	@RequestMapping("/add")
	public ModelAndView returnAdd(@RequestParam("science") int i, @RequestParam("maths") int j, @RequestParam("english") int k)
	{
		int tot = i + j + k;
		ModelAndView mv = new ModelAndView("result.jsp");
		mv.addObject("result", tot);
		return mv;
	}
}
