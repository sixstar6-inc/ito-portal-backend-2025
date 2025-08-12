/* DB ITO 지식 포탈 사용자 화면 Controller */
/* [DBLI START] 신제원 | 2024.07.09 | 최초 작성 */

package com.ito.mobile.controller;

import java.util.*;

import com.ito.mobile.Dto.MobileAORepository;
import com.ito.mobile.Dto.MobileDto;
import com.ito.mobile.Dto.MobileIORepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ajax")

public class MobileController {
	@Autowired
	MobileAORepository MobileAORepository;
	@Autowired
	MobileIORepository MobileIORepository;
	
	private static Logger logger = LoggerFactory.getLogger(MobileController.class);
	/* 프로젝트 계획 메뉴 */
	@GetMapping("/AO/menu")
	@ResponseBody
	public Map<String, Object>  menu() {
		List<MobileDto> level0List = MobileAORepository.selectLevel0(); // 대분류 조회

		Map<String, Object> rm = new HashMap<String, Object>();
		rm.put("menuList", level0List);

		return rm;
	}

	@GetMapping("/AO/subMenu")
	@ResponseBody
	public Map<String, Object>  subMenu() {
		List<MobileDto> level1List = MobileAORepository.selectLevel1(); // 대분류 조회

		Map<String, Object> rm = new HashMap<String, Object>();
		rm.put("menuList", level1List);

		return rm;
	}




	@GetMapping("/AO/sub2DepthMenu/{menuId}")
	@ResponseBody
	public Map<String, Object> sub2DepthMenu(@PathVariable("menuId") int menuId) {
		List<MobileDto> level3List = MobileAORepository.selectMenu(menuId);

		Map<String, Object> rm = new HashMap<String, Object>();
		rm.put("menuList", level3List);

		return rm;
	}

	@GetMapping("/AO/documents/{parentId}/{menuId}")
	@ResponseBody
	public Map<String, Object>  documents(@PathVariable("parentId") int parentId, @PathVariable("menuId") int menuId) {
		List<MobileDto> documentList = MobileAORepository.selectDocument(parentId,menuId);

		Map<String, Object> rm = new HashMap<String, Object>();

		rm.put("documentList", documentList);

		return rm;
	}


	/* 프로젝트 계획 메뉴 */
	@GetMapping("/IO/menu")
	@ResponseBody
	public Map<String, Object>  ioMenu() {
		List<MobileDto> level0List = MobileIORepository.selectLevel0(); // 대분류 조회

		Map<String, Object> rm = new HashMap<String, Object>();
		rm.put("menuList", level0List);

		return rm;
	}

	@GetMapping("/IO/subMenu")
	@ResponseBody
	public Map<String, Object>  ioSubMenu() {
		List<MobileDto> level1List = MobileIORepository.selectLevel1(); // 대분류 조회

		Map<String, Object> rm = new HashMap<String, Object>();
		rm.put("menuList", level1List);

		return rm;
	}

	@GetMapping("/IO/sub2DepthMenu/{menuId}")
	@ResponseBody
	public Map<String, Object> ioSub2DepthMenu(@PathVariable("menuId") int menuId) {
		List<MobileDto> level3List = MobileIORepository.selectMenu(menuId); // 대분류 조회

		Map<String, Object> rm = new HashMap<String, Object>();
		rm.put("menuList", level3List);

		return rm;
	}



	@GetMapping("/IO/documents/{parentId}/{menuId}")
	@ResponseBody
	public Map<String, Object>  ioDocuments(@PathVariable("parentId") int parentId,@PathVariable("menuId") int menuId) {
		List<MobileDto> documentList = MobileIORepository.selectDocument(parentId,menuId);

		Map<String, Object> rm = new HashMap<String, Object>();

		rm.put("documentList", documentList);

		return rm;
	}



	/* 프로젝트 AO 로드맵 */
	@GetMapping("/AO/roadmap")
	@ResponseBody
	public Map<String, Object>  roadmapAO(Model model) {
		
		List<MobileDto> level0List = MobileAORepository.selectLevel0(); // 대분류 조회
		List<MobileDto> level1List = MobileAORepository.selectLevel1(); // 중분류 조회
		List<MobileDto> menuList = MobileAORepository.selectMenu(); // 소분류 조회
		List<MobileDto> documentList = MobileAORepository.selectDocument();

		Map<String, Object> rm = new HashMap<String, Object>();
		rm.put("level0List", level0List);
		rm.put("level1List", level1List);
		rm.put("menuList", menuList);
		rm.put("documentList", documentList);

		return rm;
	}

	
	/* 프로젝트 IO 로드맵 */
	@GetMapping("/IO/roadmap")
	@ResponseBody
	public Map<String, Object>  roadmapIO(Model model) {
		
		List<MobileDto> level0List = MobileIORepository.selectLevel0(); // 대분류 조회
		List<MobileDto> level1List = MobileIORepository.selectLevel1(); // 중분류 조회
		List<MobileDto> menuList = MobileIORepository.selectMenu(); // 소분류 조회
		List<MobileDto> documentList = MobileIORepository.selectDocument();

		Map<String, Object> rm = new HashMap<String, Object>();
		rm.put("level0List", level0List);
		rm.put("level1List", level1List);
		rm.put("menuList", menuList);
		rm.put("documentList", documentList);

		return rm;
	}
}
