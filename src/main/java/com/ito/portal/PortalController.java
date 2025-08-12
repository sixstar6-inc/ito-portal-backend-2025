/* DB ITO 지식 포탈 사용자 화면 Controller */
/* [DBLI START] 신제원 | 2024.07.09 | 최초 작성 */

package com.ito.portal;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/portal")

public class PortalController {
	@Autowired PortalAORepository PortalAORepository;
	@Autowired PortalIORepository PortalIORepository;
	
	private static Logger logger = LoggerFactory.getLogger(PortalController.class);
	/* 프로젝트 계획 메뉴 */
	@GetMapping("/AO/plan")
	public String plan(Model model, @RequestParam(value="menuId", defaultValue="5") int menuId) {
		List<PortalDto> level1List = PortalAORepository.selectLevel1(1);
		List<PortalDto> menuList = PortalAORepository.selectMenu(menuId);
		List<PortalDto> documentList = PortalAORepository.selectDocument(1,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/AO/plan";
	}
	/* 프로젝트 수행 메뉴 */
	@GetMapping("/AO/execute")
	public String manage(Model model, @RequestParam(value="menuId", defaultValue="10") int menuId) {
		List<PortalDto> level1List = PortalAORepository.selectLevel1(2);
		List<PortalDto> menuList = PortalAORepository.selectMenu(menuId);
		List<PortalDto> documentList = PortalAORepository.selectDocument(2,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/AO/execute";
	}
	/* 프로젝트 운영 메뉴 */
	@GetMapping("/AO/manage")
	public String execute(Model model, @RequestParam(value="menuId", defaultValue="18") int menuId) {
		List<PortalDto> level1List = PortalAORepository.selectLevel1(3);
		List<PortalDto> menuList = PortalAORepository.selectMenu(menuId);
		List<PortalDto> documentList = PortalAORepository.selectDocument(3,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/AO/manage";
	}
	/* 프로젝트 유지보수 메뉴 */
	@GetMapping("/AO/maint")
	public String maint(Model model, @RequestParam(value="menuId", defaultValue="19") int menuId) {
		List<PortalDto> level1List = PortalAORepository.selectLevel1(4);
		List<PortalDto> menuList = PortalAORepository.selectMenu(menuId);
		List<PortalDto> documentList = PortalAORepository.selectDocument(4,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/AO/maint";
	}
	
	/* 프로젝트 AO 로드맵 */
	@GetMapping("/AO/roadmap")
	public String roadmapAO(Model model) {
		
		List<PortalDto> level0List = PortalAORepository.selectLevel0(); // 대분류 조회
		List<PortalDto> level1List = PortalAORepository.selectLevel1(); // 중분류 조회
		List<PortalDto> menuList = PortalAORepository.selectMenu(); // 소분류 조회
		List<PortalDto> documentList = PortalAORepository.selectDocument();
		
		//model.addAttribute("menuId", menuId);
		model.addAttribute("level0List", level0List);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/AO/roadmap";
	}

	/* 프로젝트 계획 메뉴 */
	@GetMapping("/IO/plan")
	public String ioPlan(Model model, @RequestParam(value="menuId", defaultValue="5") int menuId) {
		List<PortalDto> level1List = PortalIORepository.selectLevel1(1);
		List<PortalDto> menuList = PortalIORepository.selectMenu(menuId);
		List<PortalDto> documentList = PortalIORepository.selectDocument(1,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/IO/plan";
	}
	/* 프로젝트 수행 메뉴 */
	@GetMapping("/IO/execute")
	public String ioManage(Model model, @RequestParam(value="menuId", defaultValue="10") int menuId) {
		List<PortalDto> level1List = PortalIORepository.selectLevel1(2);
		List<PortalDto> menuList = PortalIORepository.selectMenu(menuId);
		List<PortalDto> documentList = PortalIORepository.selectDocument(2,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/IO/execute";
	}
	/* 프로젝트 운영 메뉴 */
	@GetMapping("/IO/manage")
	public String ioExecute(Model model, @RequestParam(value="menuId", defaultValue="16") int menuId) {
		List<PortalDto> level1List = PortalIORepository.selectLevel1(3);
		List<PortalDto> menuList = PortalIORepository.selectMenu(menuId);
		List<PortalDto> documentList = PortalIORepository.selectDocument(3,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/IO/manage";
	}
	/* 프로젝트 수행 메뉴 */
	@GetMapping("/IO/maint")
	public String ioMaint(Model model, @RequestParam(value="menuId", defaultValue="17") int menuId) {
		List<PortalDto> level1List = PortalIORepository.selectLevel1(4);
		List<PortalDto> menuList = PortalIORepository.selectMenu(menuId);
		List<PortalDto> documentList = PortalIORepository.selectDocument(4,menuId);
		
		model.addAttribute("menuId", menuId);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/IO/maint";
	}
	
	/* 프로젝트 IO 로드맵 */
	@GetMapping("/IO/roadmap")
	public String roadmapIO(Model model) {
		
		List<PortalDto> level0List = PortalIORepository.selectLevel0(); // 대분류 조회
		List<PortalDto> level1List = PortalIORepository.selectLevel1(); // 중분류 조회
		List<PortalDto> menuList = PortalIORepository.selectMenu(); // 소분류 조회
		List<PortalDto> documentList = PortalIORepository.selectDocument();
		
		//model.addAttribute("menuId", menuId);
		model.addAttribute("level0List", level0List);
		model.addAttribute("level1List", level1List);
		model.addAttribute("menuList", menuList);
		model.addAttribute("documentList", documentList);
		
		return "portal/IO/roadmap";
	}
}
