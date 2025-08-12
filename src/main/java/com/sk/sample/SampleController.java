package com.sk.sample;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class SampleController {
	
	@Autowired SampleRepository sampleRepository;
	
	private static Logger logger = LoggerFactory.getLogger(SampleController.class);
	
	@GetMapping("/sample")
	public String sample(Model model) {

		List<SampleDto> results = sampleRepository.selectAll();

		System.out.println("--all----------------------");
		logger.debug("----------------");
		for(SampleDto dto : results) {
			logger.info("=>{}", dto);
		}

		System.out.println("--one----------------------");
		Optional<SampleDto> selectOneBy = sampleRepository.selectOneBy(1);
		//if(selectOneBy.isEmpty())
			System.out.println(selectOneBy);

		model.addAttribute("sampleList", results);

		return "sample";
	}
}